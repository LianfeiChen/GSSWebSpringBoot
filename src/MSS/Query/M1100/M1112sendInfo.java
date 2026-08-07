package MSS.Query.M1100;

import com.getac.gss.web.m1000.m1100.M1112ActionForm;
import org.json.JSONException;
import org.json.JSONObject;

import javax.servlet.http.*;

import com.mitac.db.DBBean;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import com.mitac.struts.MSSAction;
import com.mitac.utils.ListTool;
import com.mitac.utils.NullTranslator;
import com.mitac.utils.Translator;
import com.mitac.utils.WebUtil;
import com.mitac.utils.JSONUtil;
import com.mitac.utils.JavaLangUtil;

/*
 * search customer by email address. if found, send email address to customer
 */
public class M1112sendInfo
{
	/**
	 * send auto mails to users by an email address
	 * @param myform
	 * @param request
	 * @param db
	 * @throws SQLException
	 * @throws UnsupportedEncodingException
	 */
	public void sendInfo(M1112ActionForm myform, HttpServletRequest request,  DBBean db) throws SQLException, UnsupportedEncodingException 
	{

			
		String email = Translator.EncodeHtml(myform.getEmail());
		String sql ="select emp_eng_name, emp_mail, emp_pid,  e.emp_sys_id from employee e, emp_agent ea "
			+" where e.emp_sys_id=ea.emp_sys_id and lower(e.emp_mail)=lower('"+email+"') and e.status='1' and ea.status='1'";
		String result = "fail";
		String mailResult = "";
		Hashtable<String, Object>[] has = ListTool.convertList2Array(db.getQuery(sql, null));

		if (has != null)
		{
			result = "success";
            for (Hashtable<String, Object> item : has) {
                mailResult = sendMail(item, request, email, db) ? "success" : "fail";
            }
		}

		request.setAttribute("result", result);
		request.setAttribute("mailResult", mailResult);
		request.setAttribute("emailAddress", email);
	}

	/*
	 *send reset password email
	 */
	private boolean sendMail(Map<String,Object> empInfo, HttpServletRequest request, String email, DBBean db) throws UnsupportedEncodingException, SQLException
	{
		HttpSession session = request.getSession(true);
		String lang=MSSAction.getLang(request, session );
		
		//calc resetcode
		String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
		String resetCode =JavaLangUtil.getMD5(timeStamp);
		//update reset code
		String empSysId = (String)empInfo.get("EMP_SYS_ID");
		String sql = "update emp_agent set reset_code=:RESETCODE where emp_sys_id=:EMP_ID";
		Map<String, Object> params = JavaLangUtil.buildMap("EMP_ID",empSysId, "RESETCODE",resetCode);
		db.executeDMLByNamedParam(sql, params);
		db.commit();
        
		String mailFuncId="M1112_RESET_PWD_MAIL";
		//URL:/WEB/M1112action.do?method=automail_content&empSysId=${empSysid}&customerName=${empName}&userId=${empPid}&resetCode=${resetCode}&lang_code=${lang}
		params = JavaLangUtil.buildMap("email", email,
				"empSysid", empSysId,
				"empName",URLEncoder.encode((String)empInfo.get("EMP_ENG_NAME"),"UTF-8"),
				"empPid",URLEncoder.encode((String)empInfo.get("EMP_PID"),"UTF-8"),
				"resetCode", resetCode,
				"lang_code", lang);
		String result = NullTranslator.avoidNull(WebUtil.sendMail(mailFuncId, lang, params, request));
//		System.out.println(result);
		try {
			JSONObject json = new JSONObject(result);
			String isSuc = NullTranslator.avoidNull(JSONUtil.findItemValue(json, "success"));
//			System.out.println(isSuc);
			if("true".equals(isSuc))
				return true;
		}
		catch(JSONException   ex) {
			ex.printStackTrace();
		}
		return false;
	}
	
	
	/**
	 * get user info
	 * @param db
	 * @param emp_sys_id
	 * @return if found, return the user info, else return null
	 * @throws SQLException
	 */
	public Map<String, Object> getUserInfoById(DBBean db, String emp_sys_id) throws SQLException {
		String sql="select mss_util.get_forwarder(e.com_id) org_eng_name,e.com_id org_id,"
			+ "	ea.emp_pid, e.emp_eng_name ,  ea.reset_code  "
			+ " from emp_agent ea, employee e   "
			+ " where e.emp_sys_id=ea.emp_sys_id and ea.emp_sys_id = :EMP_ID ";

        Map<String, Object> params = JavaLangUtil.buildMap("EMP_ID",emp_sys_id);
        List<Map<String, Object>> list = db.getQueryByNamedParam(sql, params);
        if(null==list) return null;
        return list.get(0);
    }

}
