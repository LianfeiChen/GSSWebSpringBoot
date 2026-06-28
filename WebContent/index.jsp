<!DOCTYPE html>
<%@ page contentType="text/html; charset=UTF-8"  %>
<%@ page import="com.mitac.utils.ConfigSet" %>
<%@ page import="java.util.*"%>
<%@ page import="java.sql.SQLException"%>
<%@ page import="com.mitac.utils.*"%>
<%@ page import="com.mitac.db.DBBean"%>
<%@ page import="MSS.Login.LoginBean"%>

<%
    response.setHeader("Cache-Control", "no-cache"); //HTTP 1.1
    response.setHeader("Pragma", "no-cache"); //HTTP 1.0
    response.setDateHeader("Expires", 0); //prevents caching at the proxy server

	String lang="en";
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
    

    String pid = request.getParameter("username");
    String pwd = request.getParameter("password");
    boolean isGSS2 = false;
    String szTop = "top.jsp";
    String szPage = "content.jsp";
    String moduleUrl = request.getContextPath() ;
    final String gtkSysId = new ConfigSet().getConfig("depot_sys_id");
    //final String addressChangeOrgId = new ConfigSet().getConfig("address_change_org_id");
    final String strTopconSysID = new ConfigSet().getConfig("Topcon_Japan_depot_sys_id");
    
    if (pid != null)
    {//there is a login account
        DBBean db = DBBean.createInstance();
        db.getConnection();
        LoginBean loginBean=new LoginBean();
        Map<String,Object> hash=loginBean.checkLogin(db, pid, pwd);
        
        if (hash != null)
        {
    		
        	if("GRO".equals(hash.get("ORG_TYPE")) || "TPM".equals(hash.get("ORG_TYPE")) ){
        		//GRO or TPM are not allowed to login
        		szPage =  "content.jsp?loginFail=Y";
        	}
        	
        	else{
        		//check TopCon login
				if (strTopconSysID.equals(hash.get("COM_ID")))
	            {
	                //TopCon Login
	                szPage = moduleUrl+"/m3353Action.do?sub=init"; 
	                szTop = "top_Topcon.jsp";
	            }
	            else
	            {
	            	Object country = hash.get("COUNTRY_SYS_ID");
	            	Object countryGroupName=hash.get("GROUP_NAME");
	            	isGSS2 = true;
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
	 					//some exception	 					
	 					String EU_ADVANCE_EX_CUSTOMERS = NullTranslator.avoidNull(new ConfigSet().getConfig("EU_ADVANCE_EX_CUSTOMERS"));
	 					String customerId=NullTranslator.avoidNull(hash.get("COM_ID"));
	 					if(!customerId.isEmpty() && EU_ADVANCE_EX_CUSTOMERS.contains(customerId)){
	 						szPage = moduleUrl+"/MenuInstruction.jsp";
	 						isGSS2 = false;
	 					}	 					
	 					if(!isGDPRAgreed)
	 						szPage +="?checkGDPR=Y";
	 				}
	 				else
	 					szPage = moduleUrl+"/GUSAWeb/web/pages/RestMenuInstruction.jsp";
	            }
	            //login user , set session
	            String empSysId = (String) hash.get("EMP_SYS_ID");
	            loginBean.loginUser(db, empSysId, session);
				if("Y".equals(session.getAttribute("is_KA"))){
					szPage = moduleUrl+"/m1801SearchSNAction.do?method=init";
				}
				if(isGSS2)
					session.setAttribute("isGSS2", isGSS2);
				//set timezone
	            String timeZone = request.getParameter("strTimeZone");
	            session.setAttribute("TIME_ZONE", timeZone);
        	}
        }
        else
        	szPage = "content.jsp?loginFail=Y";

        db.closeConnection();
        if(isGSS2||"Y".equals(session.getAttribute("is_KA")))
        {
        	response.sendRedirect(szPage);
			return;
        }
    }
    else
    {//first login or like logout
		session.invalidate();
    	session = request.getSession(true);
    	session.setAttribute("TAG_LANG", lang);
    	//CHECK https or http
    	String schema=request.getScheme();
    	String host = request.getServerName().toLowerCase();
    	if(host.endsWith("tpm.getacuk.com")){
    		//redirect it to rma.etac.com
			String requestURL = request.getRequestURL().toString();
			requestURL=requestURL.replaceAll("(?i)tpm.getacuk.com", "rma.getac.com");
			if(schema.equalsIgnoreCase("http"))//change http to https
				requestURL = "https"+requestURL.substring(4);
			response.sendRedirect( requestURL);
			return;
    	}
    	else if(host.contains("vip")||host.contains("vw") ){
    		//VW cases
		//redirect VW login
		response.sendRedirect( "https://"+host+"/WEB/GUSAWeb/web/vw_pages/VWLogin.jsp");
		return;
    	}
    	if(schema.equalsIgnoreCase("http") && (host.endsWith(".getac.com")|| host.endsWith(".getacuk.com"))){
    		//redirect to https
			String requestURL = request.getRequestURL().toString();
			requestURL = "https"+requestURL.substring(4);
			requestURL = requestURL .replace(":8080/", "/");
			String queryString = request.getQueryString();
			if(null!=queryString)
				requestURL= requestURL+"?"+queryString;
			//out.println(requestURL);
			response.sendRedirect( requestURL);
			return;
    	}
    }
%>

<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
        <title>Getac Online Service Center</title>
        <meta name="keywords" content="getac mitac rma service customer tech faq online driver software hardware" />
        <meta name="description" content="Getac Online Service Center assists customers with  their service orders, return material authorizations, etc. A registered customer can browse their account and view all invoices and product serial numbers.  Customers can request RMA (Return Merchandize Authorization) numbers online; check shipping or repair status and manage product service history."/>
        <style type="text/css">
            html, body {
                width: 100%;
                height: 100%;
                margin: 0;
                padding: 0;
                overflow: hidden;
            }
            .page-shell {
                height: 100%;
                display: flex;
                flex-direction: column;
            }
            .top-area {
                height: 80px;
                flex: 0 0 80px;
            }
            .content-area {
                flex: 1 1 auto;
                min-height: 0;
            }
            .frame {
                width: 100%;
                height: 100%;
                border: 0;
                display: block;
            }
        </style>
    </head>
    <body>
        <div class="page-shell">
            <div class="top-area">
                <iframe
                    name="top"
                    class="frame"
                    scrolling="no"
                    src="<%=szTop%>"
                    title="Getac Online Service Center"
                ></iframe>
            </div>
            <div class="content-area">
                <iframe
                    name="content"
                    class="frame"
                    src="<%=szPage%>"
                    title="Getac Content"
                ></iframe>
            </div>
        </div>
    </body>
</html>
