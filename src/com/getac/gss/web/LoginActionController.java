package com.getac.gss.web;

import com.getac.gss.service.login.LoginBean;
import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;
import com.mitac.utils.NullTranslator;
import org.json.JSONObject;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.Map;
import java.util.function.Supplier;

@Controller
public class LoginActionController {

    private static final String DOWNLOAD_COOKIE_NAME = "DownloadID";

    private final Supplier<DBBean> dbBeanSupplier;
    private final LoginBean loginBean;

    public LoginActionController() {
        this(DBBean::createInstance, new LoginBean());
    }

    LoginActionController(Supplier<DBBean> dbBeanSupplier, LoginBean loginBean) {
        this.dbBeanSupplier = dbBeanSupplier;
        this.loginBean = loginBean;
    }

    @RequestMapping(value = {"/loginAction", "/loginAction.do"}, method = {RequestMethod.GET, RequestMethod.POST})
    public void loginAction(HttpServletRequest request, HttpServletResponse response) throws IOException, SQLException, ServletException {
        DBBean db = dbBeanSupplier.get();
        JSONObject root = new JSONObject();
        String nextPage = null;
        boolean writeJsonResponse = false;

        try {
            response.addCookie(new Cookie(DOWNLOAD_COOKIE_NAME, "1"));

            HttpSession session = request.getSession(true);
            db.getConnection();
            db.beginTransaction();

            String sessionTimeZone = (String) session.getAttribute("TIME_ZONE");
            if (StringUtils.isNotEmpty(sessionTimeZone)) {
                String strSQL = " alter session set time_zone ='" + sessionTimeZone + "'";
                db.executeDML(strSQL, null);
            }

            String sub = NullTranslator.avoidNull(request.getParameter("sub"));
            String username = request.getParameter("username");
            String password = request.getParameter("password");

            if ("checkLogin".equals(sub)) {
                if (username != null && password != null) {
                    Map<String, Object> hash = loginBean.checkLogin(db, username, password);
                    if (hash != null) {
                        root.put("success", true);
                    } else {
                        root.put("success", false);
                        root.put("message", "You have entered an invalid User name and/or Password.");
                    }
                } else {
                    root.put("success", false);
                    root.put("message", "You have entered an invalid User name and/or Password.");
                }
                writeJsonResponse = true;
            } else if ("ajaxLogin".equals(sub)) {
                boolean isSuc = loginBean.loginGUSACustomer(db, username, password, request);
                root.put("success", isSuc);
                if (!isSuc) {
                    root.put("message", "Invalid user name and/or password.");
                }
                writeJsonResponse = true;
            } else if ("loginFromServicePortal".equals(sub)) {
                String empSysId = loginBean.checkToken(request.getParameter("tkn"), db, session);
                if (StringUtils.isNotEmpty(empSysId)) {
                    nextPage = loginBean.calcNextPage(db, empSysId, session, request, true);
                    MSSAction.getLang(request, session);
                } else {
                    nextPage = "/index.jsp";
                }
            } else if("doLogin".equals(sub)) {
                processLogin(db, username, password, session, request,response);
                nextPage = null;
            }
            else if(sub.isEmpty()){
                String empSysId = (String) session.getAttribute("emp_sys_id");
                if(null!=empSysId) {
                    nextPage = loginBean.calcNextPage(dbBeanSupplier.get(), empSysId, session, request, false);
                }
                else nextPage = "/index.jsp";
            }

            db.commit();
        } catch (Error ex) {
            db.rollback();
            throw ex;
        } catch (Exception ex) {
            db.rollback();
            if (ex instanceof SQLException) {
                throw (SQLException) ex;
            }
            if (ex instanceof IOException) {
                throw (IOException) ex;
            }
            if (ex instanceof RuntimeException) {
                throw (RuntimeException) ex;
            }
            throw new IllegalStateException(ex);
        } finally {
            db.closeConnection();
        }

        if (writeJsonResponse) {
            outputJson(root, response);
            return;
        }

        if (nextPage != null) {
//            response.sendRedirect(buildRedirectTarget(request, nextPage));
            RequestDispatcher rd = request.getRequestDispatcher(nextPage);
            rd.forward(request, response);
        }
    }

    private void processLogin(DBBean db, String username, String password,
        HttpSession session, HttpServletRequest request, HttpServletResponse response
    ) throws SQLException, IOException {
        Map< String,Object> hash=loginBean.checkLogin(db, username, password);
        String szPage;
        String moduleUrl = request.getContextPath() ;
        String lang;
        if (request.getParameter("lang_code") != null)
        {
            lang = request.getParameter("lang_code");
            session.setAttribute("TAG_LANG", lang);
        }
        else
        {
            lang = (String)session.getAttribute("TAG_LANG");
            if(null==lang)
            {
                session.setAttribute("TAG_LANG", "en");
            }
        }
        if (hash != null)
        {

            if("GRO".equals(hash.get("ORG_TYPE")) || "TPM".equals(hash.get("ORG_TYPE")) ){
                //GRO or TPM are not allowed to login
                szPage =  "index.jsp?loginFail=Y";
            }

            else{

                Object country = hash.get("COUNTRY_SYS_ID");
                Object countryGroupName=hash.get("GROUP_NAME");
                if("CANADA".equals(country)||"USA".equals(country))
                {
                    //canada/USA customer, goto GUSA WEB Portal
                    //redirect to usrma.getac.com, and don't login
                    String empSysId = (String) hash.get("EMP_SYS_ID");
                    szPage = loginBean.getUSRedirectURL(db, empSysId);
                    //save emp_sys_id
                    session.setAttribute("emp_sys_id", hash.get("EMP_SYS_ID"));
                    //set timezone
                    String timeZone = request.getParameter("strTimeZone");
                    if(null!=timeZone)
                        session.setAttribute("TIME_ZONE", timeZone);
                    db.closeConnection();
                    response.sendRedirect(szPage);
                    return;
                }
                else if("EEA".equals(countryGroupName) ){
                    boolean isGDPRAgreed="Y".equals(hash.get("GDPR_AGREED"));
                    //for EEA customers, go to EMEA GSS 2.0 Web Portal
                    szPage = moduleUrl+"/GUSAWeb/web/pages/EMEAMenuInstruction.jsp";
                    if(!isGDPRAgreed)
                        szPage +="?checkGDPR=Y";
                }
                else
                    szPage = moduleUrl+"/GUSAWeb/web/pages/RestMenuInstruction.jsp";

                //login user , set session
                String empSysId = (String) hash.get("EMP_SYS_ID");
                loginBean.loginUser(db, empSysId, session);
                if("Y".equals(session.getAttribute("is_KA"))){
                    szPage = moduleUrl+"/m1801SearchSNAction.do?method=init";
                }
                session.setAttribute("isGSS2", true);
                //set timezone
                String timeZone = request.getParameter("strTimeZone");
                session.setAttribute("TIME_ZONE", timeZone);
            }
        }
        else
            szPage = "index.jsp?loginFail=Y";

        response.sendRedirect(szPage);
    }


//    private String buildRedirectTarget(HttpServletRequest request, String nextPage) {
//        if (nextPage.startsWith("http://") || nextPage.startsWith("https://")) {
//            return nextPage;
//        }
//
//        String contextPath = request.getContextPath();
//        if (nextPage.startsWith("/")) {
//            return contextPath + nextPage;
//        }
//        return contextPath + "/" + nextPage;
//    }

    private void outputJson(JSONObject jo, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println(jo.toString());
        out.flush();
    }
}


