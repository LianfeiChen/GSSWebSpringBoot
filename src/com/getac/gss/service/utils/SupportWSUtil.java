package com.getac.gss.service.utils;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Map;


import org.apache.commons.lang3.StringUtils;

import com.mitac.db.DBBean;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.HTTPAgent;
import com.mitac.utils.JSONUtil;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.NullTranslator;

import org.json.JSONException;
import org.json.JSONObject;

public class SupportWSUtil {
    final private String SUPPORT_SITE_URL ;//  ="http://en.getac.com:8079"
    //val PRODUCTION_SUPPORT_SITE="https://support.getac.com"
    {
        ConfigSet cs = new ConfigSet();
        SUPPORT_SITE_URL = ConfigSet.IS_LIVE_SERVER?
            cs.getConfig("LIVE_SUPPORT_URL"):
            cs.getConfig("TEST_SUPPORT_URL");
    }

    /**
     * sync new users from gss to support.getac.com
     * @throws SQLException 
     * @throws IOException 
     */
    public void syncUser(DBBean db, String empSysId , String pwd, boolean isAdd) throws SQLException, IOException {
        String sql = "SELECT '03' F_GROUP, ea.emp_pid F_EMAIL, :PWD F_PASSWORD, e.emp_sys_id F_CUSTOMERID, NULL F_PARTNER_GROUP,\n" +
                "\t   oa.company_name F_COMPANY, oa.CONTACT_FIRNAME F_FIRSTNAME, oa.CONTACT_SURNAME F_LASTNAME, oa.telephone F_PHONE,\n" +
                "\t   oa.cell_phone f_cell_phone, oa.country f_country, oa.addrl1 F_ADDRESS, oa.addrl2 F_ADDRESS2, oa.city f_city,\n" +
                "\t   oa.county f_county, oa.state f_state, oa.postcode f_zip,regexp_substr(ea.emp_pid,'([^@]+)@',1,1,'',1) f_nickname \n" +
                " FROM  emp_agent ea, employee e, organization o, org_address oa\n" +
                "    where ea.emp_sys_id = e.emp_sys_id and o.org_id=e.com_id \n" +
                "    and oa.addr_sys_id = e.default_ship_address_id\n" +
                "    and ea.status='1' and e.status='1' and o.status='1'\n" +
                "    and o.org_inex_tp='2' \n" +
                "    and ea.sycn_to_support_date is null\n" +
                "    and ea.emp_sys_id=:EMP_SYS_ID ";
        Map<String, Object> params = JavaLangUtil.buildMap("EMP_SYS_ID",empSysId, "PWD", pwd);
        Map<String, Object> empRec = db.queryFirstRecord(sql, params);
        //check empty
        if(null==empRec)
            return;
        String msg = sendUserData(empRec, db,isAdd);
        //convert msg to json
        System.out.println(msg);
        JSONObject jsonRes = new JSONObject(msg);
        if(jsonRes.length() > 0 && jsonRes.optBoolean("IS_SUCCESS")){
            //update record
            sql = "UPDATE emp_agent set sycn_to_support_date = sysdate " +
            		" where emp_sys_id=:EMP_SYS_ID and sycn_to_support_date is null ";
            params = JavaLangUtil.buildMap("EMP_SYS_ID",empSysId);
            db.executeDMLByNamedParam(sql, params);
            db.commit();
        }

    }
    /**
     * send user data to API to create/change user on SSO 
     * @param emp
     * @param db
     * @param isAdd
     * @return
     * @throws IOException
     * @throws SQLException
     */
    private String sendUserData(Map<String, ?> emp , DBBean db, boolean isAdd) throws IOException, SQLException  {
    	JSONObject json =new JSONObject();
        //put all map items to json
        for(String itemKey : emp.keySet()){
            json.put(itemKey, emp.get(itemKey));
        }
        //then set other default data
        json.put("F_FORUM_ADMIN", 0);
        json.put("F_ELIBRARY_ADMIN", 0);
        json.put("F_ELEARNING_ADMIN", 0);
        json.put("F_LANGUAGE_CODE", "en-gb");
        json.put("F_ENCRYPT", "true");
        

        //start to send data to API, and record log
        String jsonStr = "="+json;
		String apiUrl = SUPPORT_SITE_URL+"/api/AddAdmin";
		if(!isAdd)//edit
			apiUrl = SUPPORT_SITE_URL+"/api/EditAdmin";
        String msg = new HTTPAgent().sendPOST(apiUrl,jsonStr, null,null,"application/x-www-form-urlencoded");
        System.out.println(msg);
        //write log
        //(DBBean db,   String siteId, String requestString, String responseString, String remoteHost )
        new WSLog().addWSClientLog(db, "SUPPORT", jsonStr, msg, SUPPORT_SITE_URL);
        
        return msg;
    }
    
    /**
     * send changing password signal to SSO to change password
     * @param userName
     * @param oldPwd
     * @param newPwd
     * @param db
     * @return
     * @throws IOException
     * @throws SQLException
     */
    public String sendChangingPassword(String userName , String oldPwd, String newPwd, DBBean db) throws IOException, SQLException {
    	JSONObject json =new JSONObject();
        //then set other default data
        json.put("account", userName);
        json.put("password", oldPwd);
        json.put("new_password", newPwd);
        json.put("need_encrypt", "true");

        //start to send data to API, and record log
        String jsonStr = "="+json;
		String apiUrl = SUPPORT_SITE_URL+"/api/ChangePassword";
        String msg = new HTTPAgent().sendPOST(apiUrl,jsonStr, null,null,"application/x-www-form-urlencoded");
        System.out.println(msg);
        //write log
        //(DBBean db,   String siteId, String requestString, String responseString, String remoteHost )
        new WSLog().addWSClientLog(db, "SUPPORT", jsonStr, msg, SUPPORT_SITE_URL);
        
        return msg;
    }
    
    //get emp_sys_id by token
    public String  checkToken(String servicePortalToken,DBBean db) throws IOException,SQLException
    {
        String emp_sys_id = "";

        //Call ServicePortal web api : api/Token to get UserValidationObject
        //API name
        String strUrl =SUPPORT_SITE_URL+"/api/Admin";//verify login
         
        //data
        String bodyText = "={\"TKN\":\""+servicePortalToken+"\"}";
        String contentType="application/x-www-form-urlencoded";
        System.out.println(bodyText);
        String result = new HTTPAgent().sendPOST(strUrl,bodyText, null,null,contentType);
        if(StringUtils.isNotEmpty(result))
        {
            System.out.println("result="+result);
        	
        	//convert string to json
          JSONObject json = new JSONObject(result);
        	String isSuccess = NullTranslator.avoidNull(JSONUtil.findItemValue(json, "IS_SUCCESS"));
        	if("true".equalsIgnoreCase(isSuccess)) {
        		String dataStr = json.getString("DATA");
            JSONObject dataJson = new JSONObject(dataStr);
        		emp_sys_id = NullTranslator.avoidNull(JSONUtil.findItemValue(dataJson, "User_Data.F_CUSTOMERID"));
        	}
        }
        new WSLog().addWSClientLog(db, "SUPPORT", bodyText, result, SUPPORT_SITE_URL);
		return emp_sys_id;
	}
	/**
	 * verify if the user name or password correct in SSO
	 * @param userName
	 * @param pwd
	 * @param db
	 * @return token if successful, else empty string
	 * @throws IOException
	 * @throws SQLException
	 */
    public String sendVerifyUser(String userName , String pwd, DBBean db) throws IOException, SQLException {
    	JSONObject json =new JSONObject();
        //then set other default data
        json.put("account", userName);
        json.put("password", pwd);
        String tkn = "";

        //start to send data to API, and record log
        String jsonStr = "="+json;
		String apiUrl = SUPPORT_SITE_URL+"/api/TokenByAccount";
        String msg = new HTTPAgent().sendPOST(apiUrl,jsonStr, null,null,"application/x-www-form-urlencoded");
        System.out.println(msg);
        try {
          JSONObject jsonRes = new JSONObject(msg);
	        String isSuccess = NullTranslator.avoidNull(JSONUtil.findItemValue(jsonRes, "IS_SUCCESS"));
        	if("true".equalsIgnoreCase(isSuccess)) {
        		
        		String dataStr = jsonRes.getString("DATA");
              JSONObject dataJson = new JSONObject(dataStr);
        		tkn = NullTranslator.avoidNull(JSONUtil.findItemValue(dataJson, "TKN"));
        	}
        }
        catch(JSONException ex) {
            ex.printStackTrace();
        	
        }
        //write log
        //(DBBean db,   String siteId, String requestString, String responseString, String remoteHost )
        new WSLog().addWSClientLog(db, "SUPPORT", jsonStr, msg, SUPPORT_SITE_URL);
        
        return tkn;
    }
}
