package MSS.Login;

import com.getac.gss.service.rma.RMAQueryBean;
import com.getac.gss.service.utils.SupportWSUtil;
import com.getac.gss.utils.AESEncryptionUtil;
import com.mitac.db.DBBean;
import com.mitac.utils.*;

import MSS.Query.InitFormUtilBean;
import org.json.JSONObject;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import static com.mitac.utils.NullTranslator.avoidNull;

/**
 * <p>Title: WEB Login</p>
 *
 * <p>Description: </p>
 *
 * <p>Copyright: Copyright (c) 2010</p>
 *
 * <p>Company: Getac UK</p>
 *
 * @author not attributable
 * @version 1.0
 */
public class LoginBean
{
	//redirect token size
	private static final int TOKEN_SIZE = 64;


	public LoginBean()
	{
	}

	/**
	 * check if login user id and password are correct.
	 * @param oDB DBBean
	 * @param uid String
	 * @param pwd String
	 * @return Hashtable: If correct return hash table including information, else return null
	 */
	public Map<String,Object> checkLogin(DBBean oDB,String uid, String pwd) throws SQLException
	{
		//check if it is customer
        String sql= "SELECT NVL (ORG_INEX_TP, 2) emptp, b.org_reg_id, emp_eng_name, C.COM_ID, c.emp_sys_id,  "
        + "     ol.org_id tpm_sys_id,b.country_sys_id, UPPER (b.org_type) org_type, b.ORG_HEAD_ID, b.ORG_ENG_NAME,  "
        + "    NVL (oa.country, b.country_sys_id) country, oa.addr_sys_id, cg.group_name, a.REGISTER_FROM,a.GDPR_AGREED,"
		+ " a.PWD_CIPHER, a.PWD_SALT   "
        + "  FROM employee c, ep.emp_agent a, organization b, org_relation ol, org_address oa,   "
        + "    (select a.area_en_name country, c.* from country_group c, area a "
        + "		where c.country_abbr_name=a.area_abbr_name and c.group_name='EEA') cg  "
        + " WHERE     UPPER (EMP_PID)=:UID "
        + "    AND a.org_id = b.org_id  "
        + "    AND ol.ex_org_id(+) = c.com_id  "
        + "    AND ol.relation_id(+) = '4'  "
        + "    AND c.emp_sys_id = a.emp_sys_id  "
        + "    AND c.DEFAULT_SHIP_ADDRESS_ID = oa.addr_sys_id(+)  "
        + "       AND oa.country = cg.country(+)  "
        + "    AND c.status = '1'  "
        + "    AND b.status = '1'  "
        + "    AND a.status = '1'  "
        + "    AND ROWNUM = 1 ";
        Map<String, Object> params = JavaLangUtil.buildMap("UID",uid.toUpperCase());
		List<Map<String, Object>> list = oDB.getQueryByNamedParam(sql, params);
		Map<String, Object> mapRec = null;
		if(list!=null) {
			for (Map<String, Object> item : list) {
				String cipher = avoidNull(item.get("PWD_CIPHER"));
				String salt = avoidNull(item.get("PWD_SALT"));
				if(!salt.isEmpty()) {
					AESEncryptionUtil encUtil = new AESEncryptionUtil(salt);
					if (cipher.equals(encUtil.encrypt(pwd))) {
						mapRec = item;
						break;
					}
				}
			}
		}

		if(null==mapRec) {
			//check by SSO 
			
			//send synchronization to Support site
			try {
				String tkn = new SupportWSUtil().sendVerifyUser(uid.toUpperCase(), pwd, oDB);
				if(StringUtils.isEmpty(tkn))
					return null;//not valid
				//get emp_sys_id by tkn
				String empSysId=new SupportWSUtil().checkToken(tkn, oDB);
				if(StringUtils.isEmpty(empSysId))
					return null;//not found the user
				sql= "SELECT NVL (ORG_INEX_TP, 2) emptp, b.org_reg_id, emp_eng_name, C.COM_ID, c.emp_sys_id,  "
				        + "     ol.org_id tpm_sys_id,b.country_sys_id, UPPER (b.org_type) org_type, b.ORG_HEAD_ID, b.ORG_ENG_NAME,  "
				        + "    NVL (oa.country, b.country_sys_id) country, oa.addr_sys_id, cg.group_name, a.REGISTER_FROM,a.GDPR_AGREED   "
				        + "  FROM employee c, ep.emp_agent a, organization b, org_relation ol, org_address oa,   "
				        + "    (select a.area_en_name country, c.* from country_group c, area a "
				        + "		where c.country_abbr_name=a.area_abbr_name and c.group_name='EEA') cg  "
				        + " WHERE     c.emp_sys_id=:EMP_SYS_ID "
				        + "    AND a.org_id = b.org_id  "
				        + "    AND ol.ex_org_id(+) = c.com_id  "
				        + "    AND ol.relation_id(+) = '4'  "
				        + "    AND c.emp_sys_id = a.emp_sys_id  "
				        + "    AND c.DEFAULT_SHIP_ADDRESS_ID = oa.addr_sys_id(+)  "
				        + "       AND oa.country = cg.country(+)  "
				        + "    AND c.status = '1'  "
				        + "    AND b.status = '1'  "
				        + "    AND a.status = '1'  "
				        + "    AND ROWNUM = 1 ";
				params = JavaLangUtil.buildMap("EMP_SYS_ID",empSysId);
				mapRec= oDB.queryFirstRecord(sql, params);
			}
			catch(Exception ex) {
				ex.printStackTrace();
			}
		}
		return mapRec;
	}
	
	//GUSA Customer Login
	public boolean loginGUSACustomer(DBBean ignoredDb, String ignoredUid, String ignoredPwd, HttpServletRequest ignoredRequest) {

		return false;
	}

	/**
	 * check if customer is within PSS country list
	 * @param db
	 * @param orgId
	 * @param availableCountries
	 * @return
	 * @throws SQLException
	 */
	private String isPSSCountry(DBBean db, String orgId, String availableCountries)
		throws SQLException
	{
		String sql = "select * from organization where  upper(trim(COUNTRY_SYS_ID)) in (" + availableCountries + ") "
		    + "and  org_id = :ORG_ID and STATUS = '1'";
		Map<String, Object> params = JavaLangUtil.buildMap("ORG_ID",orgId);
		List<? extends Map<String,Object>> sqlResult = db.getQueryByNamedParam(sql,params);
		String isPSSResult = "NO";
		if (null != sqlResult)
			isPSSResult = "YES";
		return isPSSResult;
	}

	/**
	 * enable the user if it is disabled
	 * @param db
	 * @param empSysId
	 * @throws SQLException
	 */
	public void enableUser(DBBean db, String empSysId) throws SQLException
	{
		String sql = "update emp_agent set status='1' where status='0' and emp_sys_id=:EMP_SYS_ID";
		Map<String, Object> params = JavaLangUtil.buildMap("EMP_SYS_ID",empSysId);
		db.executeDMLByNamedParam(sql, params);
		sql = "update employee set status='1' , update_date=current_date where status='0' and emp_sys_id=:EMP_SYS_ID";
		db.executeDMLByNamedParam(sql, params);
		sql = "update organization set status='1', update_date=sysdate where status='0' "
			+ " and org_id in (select com_id from employee where emp_sys_id=:EMP_SYS_ID)";
		db.executeDMLByNamedParam(sql, params);
	}
	/**
	 * used to login WEB from other site
	 * @param db
	 * @param empSysId
	 * @throws SQLException 
	 */
	public void loginUser(DBBean db, String empSysId,HttpSession session) throws SQLException
	{
        String query ="SELECT NVL (ORG_INEX_TP, 2) emptp, b.org_reg_id, emp_eng_name, C.COM_ID, c.emp_sys_id ,  "
        	+ "    b.country_sys_id, UPPER (b.org_type) org_type, b.ORG_HEAD_ID, b.ORG_ENG_NAME,  "
        	+ "    NVL (oa.country, b.country_sys_id) country, a.PROJECT_PATTERN, b.KA_CUSTOMER_NAME,  "
        	+ "    NVL2 (b.KA_CUSTOMER_NAME, a.IS_KA_LOGIN, 'N') IS_KA_LOGIN, b.logo_url, cg.group_name , c.is_admin "
        	+ "  FROM employee c, ep.emp_agent a, organization b,  org_address oa,  "
        	+ "    (SELECT a.area_en_name country, c.*  "
        	+ "    FROM country_group c, area a  "
        	+ "   WHERE c.country_abbr_name = a.area_abbr_name AND c.group_name = 'EEA') cg  "
        	+ " WHERE    c.emp_sys_id = :EMP_SYS_ID  "
        	+ "    AND a.org_id = b.org_id  "
        	+ "    AND c.emp_sys_id = a.emp_sys_id  "
        	+ "    AND c.DEFAULT_SHIP_ADDRESS_ID = oa.addr_sys_id(+)  "
        	+ "    AND oa.country = cg.country(+)  "
        	+ "    AND c.status = '1'  "
        	+ "    AND b.status = '1'  "
        	+ "    AND a.status = '1'  "
        	+ "    AND ROWNUM = 1  ";
        
        Map<String, Object> params = JavaLangUtil.buildMap("EMP_SYS_ID",empSysId);
        List<Map<String, Object>> list = db.getQueryByNamedParam(query, params);
        if(null==list)
        	return;
		 //for car service login country
        String CAR_SERVICE_AVALABLE_COUNTRY = new ConfigSet().getConfig("CAR_SERVICE_AVALABLE_COUNTRY");
        String AES_SERVICE_AVALABLE_COUNTRY = new ConfigSet().getConfig("AES_SERVICE_AVALABLE_COUNTRY");
        String DOA_SERVICE_AVALABLE_COUNTRY = new ConfigSet().getConfig("DOA_SERVICE_AVALABLE_COUNTRY");

        //for check whether user belong to UK
        String isCARUserStr = isPSSCountry(db, (String)list.get(0).get("COM_ID") ,CAR_SERVICE_AVALABLE_COUNTRY);
        String isAESUserStr = isPSSCountry(db, (String)list.get(0).get("COM_ID") ,AES_SERVICE_AVALABLE_COUNTRY);
        String isDOAUserStr = isPSSCountry(db, (String)list.get(0).get("COM_ID") ,DOA_SERVICE_AVALABLE_COUNTRY);
        
        
        session.setAttribute("iSCARSERVICE_COUNTRY", isCARUserStr);
        session.setAttribute("is_AES_COUNTRY", isAESUserStr);
        session.setAttribute("is_DOA_UPGRADE_COUNTRY", isDOAUserStr);
        String isAdminUser="0";
        
        // Modify the logic. There can be multiple administrator users in an organization, so use the employee.is_admin field to mark whether a user is an administrator. 
		/*if (NullTranslator.avoidNull(list.get(0).get("EMP_SYS_ID")).equals(list.get(0).get("ORG_HEAD_ID")))
        	isAdminUser = "1";*/
		if("Y".equalsIgnoreCase(avoidNull(list.get(0).get("IS_ADMIN")))){
        	isAdminUser = "1";
		}
        session.setAttribute("isAdminUser", isAdminUser);
        
        session.setAttribute("emp_ioe_type", avoidNull(list.get(0).get("EMPTP")));
        session.setAttribute("com_sys_id", list.get(0).get("COM_ID"));
        session.setAttribute("emp_sys_id", list.get(0).get("EMP_SYS_ID"));
        session.setAttribute("emp_eng_name", list.get(0).get("EMP_ENG_NAME"));
        session.setAttribute("org_eng_name", list.get(0).get("ORG_ENG_NAME"));
        session.setAttribute("org_type", list.get(0).get("ORG_TYPE"));
        session.setAttribute("org_country", list.get(0).get("COUNTRY"));
    	session.setAttribute("is_KA", list.get(0).get("IS_KA_LOGIN"));//key account
    	session.setAttribute("ka_customer_name", list.get(0).get("KA_CUSTOMER_NAME"));//key account
    	session.setAttribute("ka_project_pattern", list.get(0).get("PROJECT_PATTERN"));//key account
    	session.setAttribute("logo_url", avoidNull(list.get(0).get("LOGO_URL")));//key account
    	session.setAttribute("country_group", avoidNull(list.get(0).get("GROUP_NAME")));//key account
		logSignin(  db,   empSysId);
    	//get GRO ID by country
    	String country =  (String)list.get(0).get("COUNTRY");
    	String groId = new RMAQueryBean().getGroIdbyCountry(db, country);
    	if(null!=groId){
    		session.setAttribute("gro_id", groId);//GSS 2.0
    		//get service contact
    		Map<String, Object> mapContact = InitFormUtilBean.getSelectTypeItem(db, "GRO_SERVICE_CONTACT", groId, null);
    		if(null!=mapContact){
    			session.setAttribute("gro_service_contact", mapContact.get("SELECT_NAME"));
    		}
    	}
    	
    	//check if it is EMEA eshop customer
    	query = "select EX_ORG_ID from org_relation o_r where :CUSTOMER_ORG_ID=  o_r.EX_ORG_ID " +
    		" and o_r.RELATION_ID = '7' and o_r.STATUS ='1' and o_r.WEB_STATUS = '1' and org_id=:GUK_ID";
    	String comId = avoidNull(list.get(0).get("COM_ID"));
    	
    	params = JavaLangUtil.buildMap("CUSTOMER_ORG_ID",comId, "GUK_ID", new ConfigSet().getConfig("depot_com_id"));
    	list = db.getQueryByNamedParam(query, params);
    	if(CollectionUtils.isNotEmpty(list))
    		session.setAttribute("isEShopCustomer", "Y");

    	String lang = (String)session.getAttribute("TAG_LANG");
    	if(null==lang)
    	{
    		session.setAttribute("TAG_LANG", "en");
    	}
    	
	}

	/**
	 * calculate USRMA.getac.com redirect URL
	 * @param db: DBBean
	 * @param empSysId : customer id
	 * @return the url
	 * @throws SQLException 
	 * created on Jun 4, 2019
	 */
	public String getUSRedirectURL(DBBean db,  String empSysId) throws SQLException {
		String token = TokenGenerator.nextToken(TOKEN_SIZE);
		String url = new ConfigSet().getConfig("TEST_US_GSS_WEB_URL"); // "http://uat.usrma.getac.com:8079";//"http://10.68.90.169:5055";//http://10.168.81.237:8090";
		if(ConfigSet.IS_LIVE_SERVER) {
			url = new ConfigSet().getConfig("LIVE_US_GSS_WEB_URL");//"https://usrma.getac.com";
		}
		url = url+"?emp_sys_id="+empSysId+"&token="+token;
		//store the token into TABLE LOGIN_REDIRECT_LOG
		String sql = "Insert into LOGIN_REDIRECT_LOG" + 
	    	"   (LOG_ID, EMP_SYS_ID, REDIRECT_TOKEN, CREATE_DATE)" + 
	    	" Values (USER_SEQ.nextval, :EMP_ID,:TOKEN,sysdate)";
	    Map<String, Object> params = JavaLangUtil.buildMap("EMP_ID",empSysId, "TOKEN", token);
	    db.executeDMLByNamedParam(sql, params);
		return url;
	}
	
	//check the token from service portal
    public String  checkToken(String servicePortalToken,DBBean db, HttpSession session) throws SQLException
    {
        String emp_sys_id = "";

        //Call ServicePortal web api : api/Token to get UserValidationObject
        //API name
        String strUrl ;
        if(ConfigSet.IS_LIVE_SERVER)
        	strUrl=new ConfigSet().getConfig("LIVE_SUPPORT_URL");
        else
        	strUrl=new ConfigSet().getConfig("TEST_SUPPORT_URL");
        System.out.println(strUrl);
        //data
        String bodyText = "={\"TKN\":\""+servicePortalToken+"\"}";
        String contentType="application/x-www-form-urlencoded";
        StringBuilder result=new StringBuilder();
        strUrl=strUrl+"/api/Admin";//verify login
        System.out.println(bodyText);
        if(WebUtil.postHttpRequest(strUrl,   bodyText,   contentType, result)>=0)
        {
            System.out.println("result="+result);
        	
        	//convert string to json
	        	JSONObject json = new JSONObject(result.toString());
        	String isSuccess = avoidNull(JSONUtil.findItemValue(json, "IS_SUCCESS"));
        	if("true".equalsIgnoreCase(isSuccess)) {
        		String dataStr = json.getString("DATA");
	        		JSONObject dataJson = new JSONObject(dataStr);
	        	String email = avoidNull(JSONUtil.findItemValue(dataJson, "User_Data.F_EMAIL"));
	        	if(!email.isEmpty()) {
					String sql = "select emp_sys_id from ep.emp_agent where upper(emp_pid)=upper(:EMP_PID)";
					Map<String, ?> sqlParams = JavaLangUtil.buildMap("EMP_PID",email);
					emp_sys_id= avoidNull(db.queryColumnOfFirstRecord(sql, sqlParams , "EMP_SYS_ID"));
//					if (!emp_sys_id.isEmpty()) {
//						loginUser(db, emp_sys_id, session);
//					}
	        	}
        	}
        }
		return emp_sys_id;
	}
    
    //calculate next page by emp_sys_id
    public String calcNextPage(DBBean db, String emp_sys_id, HttpSession session, HttpServletRequest request ) throws SQLException {
            
    	String sql = "SELECT a.COM_ID, a.emp_sys_id, ol.org_id GRO_SYS_ID, b.country_sys_id, Upper (b.org_type) org_type, " + 
    			"	   cg.group_name, a.REGISTER_FROM, a.GDPR_AGREED " + 
    			"  FROM ep.emp_agent a, " + 
    			"	   organization b, " + 
    			"	   org_relation ol, " + 
    			"	   (SELECT a.area_en_name country, c.* " + 
    			"		  FROM country_group c, area a " + 
    			"		 WHERE c.country_abbr_name = a.area_abbr_name AND c.group_name = 'EEA') cg " + 
    			" WHERE a.org_id = b.org_id " + 
    			"	   AND ol.ex_org_id(+) = a.com_id " + 
    			"	   AND ol.relation_id(+) = '4' " + 
    			"	   AND :EMP_SYS_ID = a.emp_sys_id " + 
    			"	   AND b.country_sys_id = cg.country(+) " + 
    			"	   AND b.status = '1' " + 
    			"	   AND a.status = '1'";
    	Map<String, Object> params = JavaLangUtil.buildMap("EMP_SYS_ID", emp_sys_id);
    	Map<String, Object> hash = db.queryFirstRecord(sql, params);
        String nextPage = null;
        if (hash != null)
        {

        	if("GRO".equals(hash.get("ORG_TYPE")) || "TPM".equals(hash.get("ORG_TYPE")) ){
        		//GRO or TPM are not allowed to login
        		nextPage =  "content.jsp?loginFail=Y";
        	}
        	else{
        	    //final String addressChangeOrgId = new ConfigSet().getConfig("address_change_org_id");
        	    final String strTopconSysID = new ConfigSet().getConfig("Topcon_Japan_depot_sys_id");
        	    String moduleUrl = "";// request.getContextPath() ;
        	
        		//check video login
        	    boolean isGSS2=false;
				boolean isRedirect = false;

				if (strTopconSysID.equals(hash.get("COM_ID")))
				{
					//TopCon Login
					nextPage = moduleUrl+"/m3353Action.do?sub=init";
//		                szTop = "top_Topcon.jsp";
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
						nextPage = this.getUSRedirectURL(db, empSysId);
					//save emp_sys_id
						session.setAttribute("emp_sys_id", hash.get("EMP_SYS_ID"));
						isRedirect = true;
					}
					else if("EEA".equals(countryGroupName) ){
						boolean isGDPRAgreed="Y".equals(hash.get("GDPR_AGREED"));
						//for EEA customers, go to EMEA GSS 2.0 Web Portal
						nextPage = moduleUrl+"/GUSAWeb/web/pages/EMEAMenuInstruction.jsp";
						//some exception
						String EU_ADVANCE_EX_CUSTOMERS = avoidNull(new ConfigSet().getConfig("EU_ADVANCE_EX_CUSTOMERS"));
						String customerId= avoidNull(hash.get("COM_ID"));
						if(!customerId.isEmpty() && EU_ADVANCE_EX_CUSTOMERS.contains(customerId)){
							nextPage = moduleUrl+"/MenuInstruction.jsp";
							isGSS2 = false;
						}
						if(!isGDPRAgreed)
							nextPage +="?checkGDPR=Y";
					}
					else
						nextPage = moduleUrl+"/GUSAWeb/web/pages/RestMenuInstruction.jsp";
				}
	            //login user , set session
				if(!isRedirect)
	            	this.loginUser(db, emp_sys_id, session);

				if("Y".equals(session.getAttribute("is_KA"))){
					nextPage = moduleUrl+"/m1801SearchSNAction.do?method=init";
				}
				if(isGSS2)
					session.setAttribute("isGSS2", isGSS2);
				//set timezone
	            String timeZone = request.getParameter("strTimeZone");
	            session.setAttribute("TIME_ZONE", timeZone);
        	}
        }
        else
        	nextPage = "content.jsp?loginFail=Y";
        return nextPage;
    }

	/**
	 * create log record for every login
	 * @param db
	 * @param empSysId : login user
	 * @throws SQLException
	 */
	private void logSignin(DBBean db, String empSysId) throws SQLException {
		String sql ="insert into signin_log (LOG_ID, EMP_SYS_ID, LOGIN_DATE, APP) " +
				"values (log_id_seq.nextval, :EMP_SYS_ID, sysdate, 'WEB') ";
		Map<String, Object> params = JavaLangUtil.buildMap("EMP_SYS_ID", empSysId);
		db.executeDMLByNamedParam(sql, params);
	}

	// return a pair of string (left = salt, right=cipher)
	public Pair<String, String> cipherPassword(String pwd) {
		String salt =  RandomStringUtils.random(16, true, true);
		AESEncryptionUtil util = new AESEncryptionUtil(salt);
		String cipher = util.encrypt(pwd);
		return new Pair<>(salt,cipher);
	}

	public boolean changePassword(DBBean db, String pwd, String empSysId) throws SQLException {
		if(StringUtils.isNotEmpty(pwd)) {
			String salt =  RandomStringUtils.random(16, true, true);
			AESEncryptionUtil util = new AESEncryptionUtil(salt);
			String cipher = util.encrypt(pwd);
//			System.out.println("update "+empSysId);
			String sql = " update emp_agent set pwd_cipher=:CIPHER, pwd_salt=:SALT where emp_sys_id=:EMP_SYS_ID";
			Map<String, Object> params = JavaLangUtil.buildMap("CIPHER", cipher,
					"SALT",salt,
					"EMP_SYS_ID", empSysId
			);
			db.executeDMLByNamedParam(sql, params);
			return true;
		}
		return false;
	}

	public boolean checkPassword(DBBean oDB,String empSysId, String pwd) throws SQLException
	{
		//check if it is customer
		String sql = " SELECT   ea.pwd_cipher, ea.pwd_salt " +
				"   FROM emp_agent ea " +
				"  WHERE  ea.status = '1'" +
				"    AND ea.emp_sys_id = :EMP_SYS_ID";
		Map<String, Object> params = JavaLangUtil.buildMap("EMP_SYS_ID", empSysId);
		Map<String, Object> rec = oDB.queryFirstRecord(sql, params);
		if(null==rec) return false;
		String cipher = avoidNull(rec.get("PWD_CIPHER"));
		String salt = avoidNull(rec.get("PWD_SALT"));
		if(salt.isEmpty())
			return false;
		AESEncryptionUtil encUtil = new AESEncryptionUtil(salt);
		return cipher.equals(encUtil.encrypt(pwd));
	}
}
