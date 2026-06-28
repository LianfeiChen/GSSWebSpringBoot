package MSS.M1000.M1100;

import java.sql.SQLException;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import MSS.Login.LoginBean;
import com.mitac.utils.*;
import com.getac.gss.service.rma.AddressBean;
import com.getac.gss.service.utils.CommonUtil;
import com.getac.gss.service.utils.SupportWSUtil;
import com.mitac.db.DBBean;

import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import com.mitac.mail.Mail;

import MSS.Query.RMAApplyBean;
import com.getac.gss.service.utils.AESCriptionUtil;

public class M1110Bean
{
	M1110ActionForm oForm  ;
	final private DBBean oDB ;
//	private String com_sys_id = null;
//	private String emp_sys_id = null;
//	private String emp_eng_name = null;
//	private String strShortDateFormat = new ConfigSet().getConfig("shortdateformat");
//	private String strLongDateFormat = new ConfigSet().getConfig("longdateformat");
//	HttpServletRequest servletRequest;


	String customer_type ;
	String customer_name;
	//String customer_referno; 
	//private String currency;
//	String firstname;
	//String surname;
//	String phone;
//	String fax;
//	String mobile;
//	String email;
//	String shiptoaddr;
//	String billtoaddr;
//	String shiptocity;
//	String billtocity;
//	String shiptocountry;
//	String billtocountry;
//	String shiptozip;
//	String billtozip;
//	String shiptoState;
//	String billtoState;
//	String shiptoProvince;
//	String billtoProvince;
//	String payment_term;
	String username;
	String password;
//	String other_desc;

//	String shiptoLocation;
//	String billtoLocation;
//
//	String shiptoFirstname;
//	String billtoFirstname;
//	private String shiptoCompany;
//	private String billtoCompany;
	//String shiptoSurname;
	//String billtoSurname;
//	String shiptoFax;
//	String billtoFax;
//	String shiptoMobile;
//	String billtoMobile;
//	String shiptophone;
//	String billtophone;
//	String shiptoEmail;
//	String billtoEmail;
//	String shiptoCounty;
//	String billtoCounty;
//	String shiptoaddr2;
//	String billtoaddr2;

//	String avai;
	
	String customerOrgId;
	private String userEmpSysId;
	
//	private List<Map<String,Object>> notRegisteredSNList;

	/**
	 * contructor of M1110Bean 
	 * @param form
	 * @param db
	 * @param sRequest
	 */
	public M1110Bean(M1110ActionForm form, DBBean db,  HttpServletRequest ignoreRequest)
	{
		oForm = form;
		oDB = db;
//		com_sys_id = com_id;
//		emp_sys_id = emp_id;
//		emp_eng_name = emp_name;
//		servletRequest = sRequest;
	}

	//set default country and currency by language
	public void setDefaultValues(String lang)
	{
		//default country 
		String selectionCountry = "USA";
		String selectedCurrencyID = "2";
		String [] aLang = 		{"cn",   "tw",    "de",      "es",    "fr",    "it",   "jp",   "ru"};
		String [] aCountry =	{"CHINA","TAIWAN","GERMANY", "SPAIN", "FRANCE","ITALY","JAPAN","RUSSIA"};
		String [] aCurrencyId = {"5",    "4",     "1",       "1",     "1",     "1",    "6",    "2"};
		for(int iPtr=0;iPtr<aLang.length;iPtr++)
		{
			if(aLang[iPtr].equals(lang))
			{
				selectionCountry =aCountry[iPtr];
				selectedCurrencyID =aCurrencyId[iPtr];
				break;
			}
		}
		oForm.setShiptocountry(selectionCountry);
		oForm.setBilltocountry(selectionCountry);
		oForm.setCurrency(selectedCurrencyID);
	}

	/**
	 * create a branch, and link it to a parent org
	 * @param parentComId
	 * @throws SQLException
	 */
	public void createBranch(String parentComId) throws SQLException
	{
		createNewCustomer();
		//update organization
		String sql = "update organization set ORG_PARENT_ID=:PARENT_ID where org_id=:ORG_ID";
		Map<String, Object> params = JavaLangUtil.buildMap("PARENT_ID",parentComId,
			"ORG_ID", customerOrgId);
		oDB.executeDMLByNamedParam(sql, params);
		//update currency
		sql = "update organization set currency=(select currency from organization where org_id=:PARENT_ID ) "
			+ "	where org_id=:ORG_ID and currency is null";
			    
		oDB.executeDMLByNamedParam(sql, params);
	}
	
 
	//create new customer
	// create records in organization, org_address, org_relation, employee and emp_agent
	// customer_tpm_link
	public String createNewCustomer() throws SQLException 
	{
		String getac_org_id = ConfigSetfile.Depot_com_id;
		String getac_org_name =ConfigSetfile.Depot_Inventory_site;

		customer_type = NullTranslator.avoidNull(oForm.getCustomer_type());
		customer_name = NullTranslator.avoidNull(oForm.getCustomer_name());
		//customer_referno = NullTranslator.avoidNull(oForm.getCustomer_referno()); 
		String currency = NullTranslator.avoidNull(oForm.getCurrency());
		if(currency.isEmpty())
			currency="1";//USD

		String phone = NullTranslator.avoidNull(oForm.getShiptophone());
		String fax = NullTranslator.avoidNull(oForm.getShiptoFax());
		String mobile = NullTranslator.avoidNull(oForm.getShiptoMobile());
		String email = NullTranslator.avoidNull(oForm.getShiptoEmail());

		String shiptoaddr = NullTranslator.avoidNull(oForm.getShiptoaddr());
		String billtoaddr = NullTranslator.avoidNull(oForm.getBilltoaddr());
		String shiptocity = NullTranslator.avoidNull(oForm.getShiptocity());
		String billtocity = NullTranslator.avoidNull(oForm.getBilltocity());
		String shiptocountry = NullTranslator.avoidNull(oForm.getShiptocountry());
		String billtocountry = NullTranslator.avoidNull(oForm.getBilltocountry());
		String shiptozip = NullTranslator.avoidNull(oForm.getShiptozip());
		String billtozip = NullTranslator.avoidNull(oForm.getBilltozip());
		String shiptoState = NullTranslator.avoidNull(oForm.getShiptoState());
		String billtoState = NullTranslator.avoidNull(oForm.getBilltoState());
		String payment_term = NullTranslator.avoidNull(oForm.getPayment_term());
		username = NullTranslator.avoidNull(oForm.getUsername());
		password = NullTranslator.avoidNull(oForm.getPassword());
		String other_desc = NullTranslator.avoidNull(oForm.getOther_desc());

		String shiptoLocation = NullTranslator.avoidNull(oForm.getShiptolocation());
		String billtoLocation = NullTranslator.avoidNull(oForm.getBilltolocation());

		String shiptoFirstname = NullTranslator.avoidNull(oForm.getShiptoFirstname());
		String billtoFirstname = NullTranslator.avoidNull(oForm.getBilltoFirstname());
		String shiptoSurname = NullTranslator.avoidNull(oForm.getShiptoSurname());
		String billtoSurname = NullTranslator.avoidNull(oForm.getBilltoSurname());
		String shiptoCompany =  NullTranslator.avoidNull(oForm.getShiptoCompanyName());
		String billtoCompany =  NullTranslator.avoidNull(oForm.getBilltoCompanyName());
		
		String shiptoMobile = NullTranslator.avoidNull(oForm.getShiptoMobile());
		String billtoMobile = NullTranslator.avoidNull(oForm.getBilltoMobile());
		String shiptophone = NullTranslator.avoidNull(oForm.getShiptophone());
		String billtophone = NullTranslator.avoidNull(oForm.getBilltophone());
		String shiptoEmail = NullTranslator.avoidNull(oForm.getShiptoEmail());
		String billtoEmail = NullTranslator.avoidNull(oForm.getBilltoEmail());

		String avai = NullTranslator.avoidNull(oForm.getAvai());
		String shiptoCounty = NullTranslator.avoidNull(oForm.getShiptoCounty());
		String billtoCounty = NullTranslator.avoidNull(oForm.getBilltoCounty());
		String shiptoaddr2 = NullTranslator.avoidNull(oForm.getShiptoaddr2());
		String billtoaddr2 = NullTranslator.avoidNull(oForm.getBilltoaddr2());
		
		//check if username already exists
		String sql = "select * from emp_agent where emp_pid=:USER_ID";
		Map<String, Object> params=JavaLangUtil.buildMap("USER_ID",username);
		List<Map<String, Object>> recs = oDB.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isNotEmpty(recs)) {
			return "Username already exists!";
		}
		
		//validate email address
		if(!email.isEmpty() && !JavaLangUtil.isValidEmailAddress(email)) {
			return "Invalid Email Address :"+email;
		}
		
		//validate user name (must be an email address)
		if(!JavaLangUtil.isValidEmailAddress(username)) {
			return "Please use an email address as your user name!";
		}

		//customer id is from OTS system
		String customerId=NullTranslator.avoidNull(oForm.getCustomerId());
		//check if this customer can be available by its shipto country
		String calcTpmId = new RMAApplyBean().calcTPM(oDB, oForm.getShiptocountry(), null, null, null, "RTB");
		if(StringUtils.isNotEmpty(calcTpmId))
		{
			avai = "1";
		}
		customerOrgId = oDB.getSequence("com", "ORG_SEQ", 7);
		String shipAddrId = oDB.getSequence("ADDR", "ADDR_SYS_ID", 10);
		String billAddrId = oDB.getSequence("ADDR", "ADDR_SYS_ID", 10);
		String applySysId = oDB.getSequence("R", "APPLY_SEQ", 10);

		//add organization
		String strSQL = "insert into ORGANIZATION(ORG_ID, ORG_TP, ORG_ENG_NAME, ORG_LOCAL_NAME, ORG_TEL," +
			" ORG_MOBIL, ORG_FAX_ID, ORG_MAIL, ORG_PASSWD, ORG_PASSID, " +
			" ORG_INEX_TP, ORG_VIRTUAL, ORG_DESC, ORG_TITLE_LEVEL, STATUS, " +
			" START_DATE, ORG_TREE_LEVEL, COUNTRY_SYS_ID, CONTACT_PERSON_NAME, APPLY_DATE,"+
			" VAT_NUMBER, VAT_TYPE,CURRENCY, customer_id,MAIN_BUSINESS ) " +
			" values(?, 'com', ?, ?, ?, " +
			" ?, ?, ?, ?, ?," +
			" '2','0',?,'0',?," +
			" sysdate,'0', ?, ?, sysdate," +
			" null,null,?, ?, ?)";

		String verticalMarket=NullTranslator.avoidNull(oForm.getVerticalMarket());
		Object[] oParams ={customerOrgId , customer_name.toUpperCase(), customer_name.toUpperCase(), phone,
			mobile, fax ,email ,password ,"" ,other_desc ,avai ,shiptocountry, shiptoFirstname  , currency, customerId,
			verticalMarket};
		oDB.executeDML(strSQL, oParams);

		//add ship-to address
		String state = shiptoState;
	 

//		strSQL = "insert into ORG_ADDRESS(ADDR_SYS_ID,ORG_ID,ADDR_TYPE,ADDRL1,ADDRL2,"
//		                + "DISTRICT,CITY,COUNTY,STATE,COUNTRY,POSTCODE,TELEPHONE,"
//		                + "CONTACT_FIRNAME, BUILDING,ROOM,CELL_PHONE,WEB_ADDR,"
//		                + "E_MAIL,TITLE,OE_ADDR_ID,PRIMARY_FLAG,PAYMENT_TERM,VAT_CODE,LOCATION_NAME,COMPANY_NAME)"
//		                + " values('" + shipAddrId + "','" + customerOrgId + "','1','" + shiptoaddr + "','" + shiptoaddr2 + "',"
//		                + "'','" + shiptocity + "','" + shiptoCounty + "','" + state + "'";
//		      
//		strSQL+= ",'" + shiptocountry + "','" + shiptozip + "',"
//		                +  "'" + shiptophone + "','" + shiptoFirstname + "', '','','"
//		                + shiptoMobile + "',"
//		                + "'','" + shiptoEmail + "','','','Y','','','" + shiptoLocation + "','" + shiptoCompany + "')";
//		oDB.executeDML(strSQL, null);
//		strSQL = "select TZ_OFFSET (SESSIONTIMEZONE) timezone from dual";
//		oDB.getQueryByNamedParam(strSQL, null);
//		String timeZone = (String) oDB.queryColumnOfFirstRecord(strSQL, null, "TIMEZONE");
		Calendar now = DateUtils.getCurrentDate(oDB);
		Map<String,Object> addrMap = JavaLangUtil.buildMap("ADDR_SYS_ID",shipAddrId,
			"ORG_ID",customerOrgId,
			"ADDR_TYPE","1",
			"ADDRL1",shiptoaddr,
			"ADDRL2",shiptoaddr2,
			"CITY",shiptocity,
			"COUNTY",shiptoCounty,
			"STATE",state,
			"COUNTRY",shiptocountry,
			"POSTCODE",shiptozip,
			"TELEPHONE",shiptophone,
			"CONTACT_FIRNAME",shiptoFirstname,
			"CONTACT_SURNAME",shiptoSurname,
			"CELL_PHONE",shiptoMobile,
			"E_MAIL",shiptoEmail,
			"PRIMARY_FLAG","Y",
			"LOCATION_NAME",shiptoLocation,
			"COMPANY_NAME",shiptoCompany ,
			"CREATE_DATE",  now,
			"LAST_UPDATE_DATE", now
			);
		new AddressBean(oDB).createAddress(customerOrgId, addrMap, null);
		        
		//create org_relation
		strSQL = "insert into ORG_RELATION(APP_SYS_ID,ORG_ID,ORG_REG_ID,EX_ORG_ID,"+
			"EX_ORG_REG_ID,STATUS,DATE_FROM,DATE_TO,RELATION_ID,APP_STATUS) values("+
			" ?, ?, ?,?,'','1','','',?,'1')";
		Object[] oParams_3 ={applySysId, getac_org_id, getac_org_name, customerOrgId, customer_type};
		oDB.executeDML(strSQL, oParams_3);

		// add bill-to address
		if ( !((billtoaddr.equalsIgnoreCase("")) && (billtocity.equalsIgnoreCase(""))
		&& (billtocountry.equalsIgnoreCase("")) && (billtozip.equalsIgnoreCase(""))
		&& (fax.equalsIgnoreCase("")) && (phone.equalsIgnoreCase(""))
		&& (shiptoFirstname.equalsIgnoreCase(""))  
		&& (mobile.equalsIgnoreCase("")) && (email.equalsIgnoreCase(""))
		&& (payment_term.equalsIgnoreCase("")))){
			
			state = billtoState;
			addrMap = JavaLangUtil.buildMap("ADDR_SYS_ID",billAddrId,
				"ORG_ID",customerOrgId,
				"ADDR_TYPE","2",
				"ADDRL1",billtoaddr,
				"ADDRL2",billtoaddr2,
				"CITY",billtocity,
				"COUNTY",billtoCounty,
				"STATE",state,
				"COUNTRY",billtocountry,
				"POSTCODE",billtozip,
				"TELEPHONE",billtophone,
				"CONTACT_FIRNAME",billtoFirstname,
				"CONTACT_SURNAME",billtoSurname,
				"CELL_PHONE",billtoMobile,
				"E_MAIL",billtoEmail,
				"PRIMARY_FLAG","Y",
				"PAYMENT_TERM",payment_term,
				"LOCATION_NAME",billtoLocation,
				"COMPANY_NAME",billtoCompany ,
				"CREATE_DATE",  now,
				"LAST_UPDATE_DATE", now
				);
			new AddressBean(oDB).createAddress(customerOrgId, addrMap, null);
			
//			strSQL = "insert into ORG_ADDRESS(ADDR_SYS_ID,ORG_ID,ADDR_TYPE,ADDRL1,ADDRL2,"
//				+ "DISTRICT,CITY,COUNTY,STATE,COUNTRY,POSTCODE,FAX,TELEPHONE,"
//				+ "CONTACT_FIRNAME,CONTACT_SURNAME,BUILDING,ROOM,CELL_PHONE,WEB_ADDR,"
//				+ "E_MAIL,TITLE,OE_ADDR_ID,PRIMARY_FLAG,PAYMENT_TERM,VAT_CODE,LOCATION_NAME,COMPANY_NAME)" 
//				+ " values('"
//				+ billAddrId + "','" + customerOrgId + "','2','" + billtoaddr + "','" + billtoaddr2 + "'," + "'','"
//				+ billtocity + "','" + billtoCounty + "',";
//
//			strSQL += "'" + state + "','" + billtocountry + "','" + billtozip + "'," + "'','" + billtophone + "','" + billtoFirstname
//				+ "','','','','" + billtoMobile + "'," + "'','" + billtoEmail + "','','','Y','" + payment_term
//				+ "','','" + billtoLocation + "','" + billtoCompany + "')";
//			oDB.executeDML(strSQL, null);
		}
		
		//create record into tpm_customer_link if customer selected a tpm
		String tpmId = oForm.getTpmId();
		if(StringUtils.isNotEmpty(tpmId))
		{
			strSQL = "insert into tpm_customer_link(sys_id, tpm_sys_id,customer_sys_id, rma_category)"
				+"values ( (select max(to_number(sys_id))+1 from tpm_customer_link), :TPM_ID,:CUSTOMER_SYS_ID,'RUG')";
			params = new HashMap<>();
			params.put("TPM_ID", tpmId);
			params.put("CUSTOMER_SYS_ID", customerOrgId);
			oDB.executeDMLByNamedParam(strSQL, params);
		}
	 
		// if user shipto first name as employee name
		String empName = shiptoFirstname.trim().isEmpty()?customer_name:shiptoFirstname.trim();
		//add login
		addUser(customerOrgId, empName.toUpperCase(), username, password, shipAddrId, billAddrId);
		
	    if (avai.equals("0"))
			this.sendEmail();
		return null;
	}

	 
 
	//add login (employee and emp_agent)
	public boolean addUser(String szComID, String szEmployeeName, String szUserID, String szPWD, String addrsysidship, String addrsysidbill) 
		throws SQLException
	{
		//create org_type if not exists
		String szSQL = "SELECT * from ep.ORG_TYPE where ORG_ID=? and org_tp_name='normal' and org_tp_desc='normal'";
		Object[] oParam = {szComID};
		Vector<Hashtable<String, Object>> vResult = oDB.getQuery(szSQL, oParam);
		if (vResult == null)
		{
			szSQL= "           insert into ep.ORG_TYPE (ORG_ID,ORG_TP_NAME,ORG_TP_DESC,ORG_TP,status)" +
				"               values (?,'normal','normal','ortp'||lpad(ORG_TP_SEQ.nextval,6,'0'),'1')";
			oDB.executeDML(szSQL, oParam);
		}

		String empSysId = oDB.getSequence("emp", "EMP_SEQ", 7);
//		//get emp_email
//		szSQL = "SELECT e_mail from org_address where addr_sys_id=:ADDR_ID";
//		Map<String, ?> params=JavaLangUtil.buildMap("ADDR_ID", NullTranslator.avoidNull(addrsysidship));
//		List<Map<String, Object>> list = oDB.getQueryByNamedParam(szSQL, params);
//		if(null!=list)
//			email = NullTranslator.avoidNull(list.get(0).get("E_MAIL"));
		String email = NullTranslator.avoidNull(oForm.getShiptoEmail());
		szSQL = "           insert into ep.employee" +
			"               (emp_sys_id,emp_id,emp_eng_name,emp_local_name,status,com_id, "
			+ "				default_ship_address_id, default_bill_address_id, emp_mail, JOB_TITLE_SYS_ID,"
			+ "					CONTACT_PREF,receive_getac_news )" +
			"               values" +
			"               (?,' ',?,?,1,?,?, ?,?, ?, ?, ?)";
		String job = NullTranslator.avoidNull(oForm.getJob());
		String contactPref= NullTranslator.avoidNull(oForm.getContactPref());
		String recvNews =  NullTranslator.avoidNull(oForm.getRecvNews());
		Object[] oParam_insert = { empSysId, szEmployeeName, szEmployeeName, szComID, addrsysidship, addrsysidbill,email, 
			job,contactPref, recvNews};
		oDB.executeDML(szSQL, oParam_insert);

		String gdprAgreeFlag = oForm.getGdprAgreed();
		String gdprAgreeDate = "Y".equals(gdprAgreeFlag)?"sysdate":"null";
		szSQL = "           insert into ep.emp_agent" +
			"               (EMP_SYS_ID, emp_id,org_id,com_id,ORG_TP, "
			+ "					emp_header, emp_pwd,emp_pid,self_or_agent,status,register_from,GDPR_AGREED,GDPR_AGREE_DATE, "
			+ "					EMP_AGENT_SYS_ID, PWD_CIPHER_TEXT, pwd_cipher, pwd_salt)" +
			"               values" +
			"               (:EMP_SYS_ID,' ',:ORG_ID,:ORG_ID," +
			"               null,'0','x',:EMP_PID,'1','1',:REGISTER_FROM, :GDPR_AGREED, " +gdprAgreeDate+
			"               ,'agent'||lpad(emp_agent_seq.nextval,7,'0'), :PWD_CIPHER, :CIPHER, :SALT)";
		String registerFrom=oForm.getRegisterFrom();
		if(StringUtils.isEmpty(registerFrom))
			registerFrom="WEB";
		AESCriptionUtil util = new AESCriptionUtil();
		String cipherText = util.encrypt(szPWD);
		Pair<String, String> pair = new LoginBean().cipherPassword(szPWD);
		Map<String, Object> params = JavaLangUtil.buildMap("EMP_SYS_ID",empSysId,
			"ORG_ID",szComID,
			"EMP_PID",szUserID,
			"REGISTER_FROM",registerFrom,
			"GDPR_AGREED", gdprAgreeFlag,
			"PWD_CIPHER",cipherText,
			"SALT", pair.getLeft(),
			"CIPHER", pair.getRight());
		oDB.executeDMLByNamedParam(szSQL, params);
		//store user emp sys id
		userEmpSysId = empSysId;
		
		//send synchronization to Support site
		try {
			new SupportWSUtil().syncUser(oDB, empSysId,szPWD,true);
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
		return true;
	}

	//send auto email to SAM (tony and stephen) 
	private boolean sendEmail() throws SQLException
	{
		String sqlMail = "select aes.EMAIL from auto_email_setup aes " +
			" where aes.EMAIL_NAME='WEB Customer Registe' and aes.FUNC_ID='M1110'";
		Vector<Hashtable<String, Object>> vResult = oDB.getQuery(sqlMail, null);
		if (vResult != null)
		{
			String[] sendto = new String[vResult.size()];
			for (int i = 0; i < vResult.size(); i++)
			{
				sendto[i] = (String) (  vResult.get(i)).get("EMAIL");
			}
			ConfigSet conf = new ConfigSet(); 
			Mail mail = new Mail(NullTranslator.avoidNull(conf.getConfig("smtpServer")));
			String sendFrom = NullTranslator.avoidNull(conf.getConfig("sendFrom")); 
			mail.setFrom(sendFrom); //sendFrom
			mail.setTos(sendto);
			String mailsubject = "[" + customer_name + "] is register!";
			String mailcontent = "Dear All,<br>"
				+ "<br><b>[" + customer_name + "]</b> is registered!"
				+ "<br><br>Contact " + NullTranslator.avoidNull(oForm.getShiptoFirstname()) 
				+ "<br>Mobile " + NullTranslator.avoidNull(oForm.getShiptoMobile())
				+ "<br>Phone " + NullTranslator.avoidNull(oForm.getShiptophone())
				+ "<br>eMail " + NullTranslator.avoidNull(oForm.getShiptoEmail())
				+ "<br><br>Ship to Address<br> " + NullTranslator.avoidNull(oForm.getShiptoaddr()) 
				+ "&nbsp;&nbsp;&nbsp;" + NullTranslator.avoidNull(oForm.getShiptoaddr2()) +
				"&nbsp;&nbsp;&nbsp;" + NullTranslator.avoidNull(oForm.getShiptocity()) + "&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;" +
				NullTranslator.avoidNull(oForm.getShiptocountry()) + "&nbsp;&nbsp;&nbsp;" + NullTranslator.avoidNull(oForm.getShiptozip())
				+ "<br><br>Bill to Address<br> " + NullTranslator.avoidNull(oForm.getBilltoaddr()) 
				+ "&nbsp;&nbsp;&nbsp;" + NullTranslator.avoidNull(oForm.getBilltoaddr2()) +
				"&nbsp;&nbsp;&nbsp;" + NullTranslator.avoidNull(oForm.getBilltocity()) + "&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;" +
				NullTranslator.avoidNull(oForm.getBilltocountry()) + "&nbsp;&nbsp;&nbsp;" + NullTranslator.avoidNull(oForm.getBilltozip())
				+ "<br><br>====================================="
				+ "<br><a href='http://tpm.getacuk.com/'>http://tpm.getacuk.com/</a>"
				+ "<br>=====================================";

			mail.setSubject(mailsubject);
			mail.setMessage(mailcontent);
			mail.startSend();
		}
		return true;
	}
	
	/**
	 * send auto email to customer and TPM Admin 
	 * @param db
	 * @param actionForm
	 * @param request
	 * @param list 
	 */
	/*
	public void sendOTSMail(DBBean db,   HttpServletRequest request, List<Map<String, Object>> registeredSNList)  
	{
        final String funcId = "M1110_REGISTER_OTS_SN";
		 
		
		String url = "/MSS/sendMailAction.do?method=sendMail&funcId=" + funcId 
			+ "&lang=en"  
			+ "&CUSTOMER_ORG_ID="+ oForm.getCustomerOrgId() 
			+ "&CUSTOMER_NAME=Customer" 
			+ "&OTS_TRACKING_NUMBER="+oForm.getOtsTrackingNumber()
			+ "&userEmail="+oForm.getShiptoEmail();

		String moduleURL = WebUtil.getRootUrl(request);

		// send auto mail to SAM
		DownPage downPage = new DownPage();
		try
		{
			URL oUrl = new URL(moduleURL + url);
			downPage.setUrl(oUrl);
			// send mail by invoking web url
			downPage.download();			
		}
		catch (MalformedURLException e)
		{
			e.printStackTrace();
		}
			
	}
	*/
	
	//get tpm addresss list by country
	public List<Map<String, Object>> getTPMShipAddressList(String country) throws SQLException
	{
		String sql = "select  concatStrings(',', TStrings(oa.company_name, oa.addrl1, oa.addrl2, oa.city, oa.state, oa.postcode, oa.country)) address"
			+ "	, oa.org_id, v.country   "
			+ "    from TPM_RMA_SETUP  v, org_address oa  "
			+ "    where v.com_sys_id = oa.org_id and oa.addr_type='1'  "
			+ "    and oa.primary_flag='Y'  ";
		if(StringUtils.isNotEmpty(country))
		{
			sql += " AND v.country='"+country+"' ";
		}
		sql = sql	+ "    order by v.country ";
		List<Map<String, Object>> data = oDB.getQueryByNamedParam(sql, null);
		return data;
	}
	/**
	 * get branch company list
	 * @param parentOrgId
	 * @return
	 * @throws SQLException 
	 */
	public List<Map<String, Object>> getBranchList(String parentOrgId) throws SQLException
	{
//		String sql = "select o.org_id, o.org_eng_name, o.start_date create_date, oa.city, oa.postcode, oa.country  "
//			+ "  from organization o, (  select oa.org_id, oa.city, oa.postcode, oa.country ,  "
//			+ "     rank() over (partition by org_id order by decode(oa.primary_flag,'Y',0,'1',0,1), addr_sys_id) rnk  "
//			+ "   from org_address oa where addr_type='1' ) oa   "
//			+ "  where o.ORG_PARENT_ID=:PARENT_ID and o.status='1'  "
//			+ "    and oa.org_id(+)=o.org_id  "
//			+ "    order by upper(o.org_eng_name) ";
		String sql ="select o.org_id, o.org_eng_name, o.start_date create_date, oa.city, oa.postcode, oa.country, "
			+ "	e.emp_sys_id, ea.emp_pid    "
			+ "  from organization o,   org_address oa, emp_agent ea, employee e   "
			+ "  where oa.org_id=o.org_id    "
			+ "    and e.emp_sys_id=ea.emp_sys_id  "
			+ "    and e.DEFAULT_SHIP_ADDRESS_ID=oa.addr_sys_id  "
			+ "    and o.ORG_PARENT_ID=:PARENT_ID   "
			+ "    and e.status='1' and o.status='1'   and ea.status='1'  "
			+ "    order by upper(o.org_eng_name)  ";
		Map<String, Object> params = JavaLangUtil.buildMap("PARENT_ID",parentOrgId);
		return  oDB.getQueryByNamedParam(sql, params);
	}

	private boolean isAddressChanged(String orgId, String addrType,
		String firstname, String ignoreSurname, String phone, String mobile, String email,
		String company, String addr, String addr2, String city, String state, String zip, String country) throws SQLException
	{
    	String sql = "select addr_sys_id from org_address where org_id=:ORG_ID and addr_type=:ADDR_TYPE "
    		+" AND upper(ADDRL1)=upper(:ADDRL1) "
    		+" AND upper(ADDRL2)=upper(:ADDRL2) "
    		+" AND upper(CITY)=upper(:CITY) "
    		+" AND upper(STATE)=upper(:STATE) "
    		+" AND upper(COUNTRY)=upper(:COUNTRY) "
    		+" AND upper(POSTCODE)=upper(:POSTCODE) "
    		+" AND upper(TELEPHONE)=upper(:TELEPHONE) "
    		+" AND upper(E_MAIL)=upper(:E_MAIL) "
    		+" AND upper(CONTACT_FIRNAME)=upper(:CONTACT_FIRNAME) "
    		//+" AND upper(CONTACT_SURNAME)=upper(:CONTACT_SURNAME) "
    		+" AND upper(CELL_PHONE)=upper(:CELL_PHONE) "
    		+" AND upper(COMPANY_NAME)=upper(:COMPANY_NAME) ";
    	
    	Map<String, Object> params = JavaLangUtil.buildMap(
    		"ORG_ID", orgId, "ADDR_TYPE",addrType,
    		"ADDRL1",addr,
			"ADDRL2",addr2,
			"CITY", city,
			"STATE",state,
			"COUNTRY",country,
			"POSTCODE",zip,
			"TELEPHONE",phone,
			"E_MAIL", email,
			"CONTACT_FIRNAME",firstname,
			//"CONTACT_SURNAME",surname,
			"CELL_PHONE",mobile,
			"COMPANY_NAME", company);
    	List<Map<String, Object>> list = oDB.getQueryByNamedParam(sql, params);
    	return null==list;
    	
    }
	

	public void getBranchInfo(String ignoreBranchOrgId, String branchEmpSysId) throws SQLException
	{
	    //get login user organization info by its org_id

		String sql =    "select distinct o.org_eng_name,o.org_id, OB.payment_term,ea.emp_pid,  "
            + " o.contact_person_name,o.org_fax_id,o.org_mail,o.org_tel,o.org_mobil,"
            + " os.location_name, os.addrl1,os.addrl2,os.city,os.county,os.state,os.country,os.postcode,"
            + " os.fax,os.telephone,os.contact_firname,os.contact_surname,os.cell_phone,os.e_mail,"
            + " ob.location_name location_name_b, ob.addrl1 addrl1_b,ob.addrl2 addrl2_b,ob.city city_b,"
            + "	ob.county county_b,ob.state state_b,ob.country country_b,ob.postcode postcode_b,"
            + " ob.fax fax_b,ob.telephone telephone_b,ob.contact_firname contact_firname_b,"
            + "ob.contact_surname contact_surname_b,ob.cell_phone cell_phone_b,ob.e_mail e_mail_b "
            + ",os.PROVINCE ship_province,ob.PROVINCE bill_province, "
            + "os.company_name ship_company_name, ob.company_name bill_company_name, o.currency "
            + " from employee e,org_address os,org_address ob ,organization o, emp_agent ea "
            + " where e.default_ship_address_id=os.addr_sys_id(+) and e.default_bill_address_id = ob.addr_sys_id(+) "
            + " and ea.COM_ID = o.org_id and e.emp_sys_id = ea.emp_sys_id "
            + " and e.emp_sys_id = :EMP_SYS_ID ";
		Map<String, Object> params = JavaLangUtil.buildMap("EMP_SYS_ID", branchEmpSysId);
		List<Map<String, Object>> branchList = oDB.getQueryByNamedParam(sql, params);
		
		if (branchList != null) {
			Map<String,Object> branchInfo = branchList.get(0);
            oForm.setCustomer_name(NullTranslator.avoidNull(branchInfo.get("ORG_ENG_NAME")));
            oForm.setShiptolocation(NullTranslator.avoidNull(branchInfo.get("LOCATION_NAME")));
            oForm.setBilltolocation(NullTranslator.avoidNull(branchInfo.get("LOCATION_NAME_B")));
            oForm.setShiptoaddr(NullTranslator.avoidNull(branchInfo.get("ADDRL1")));
            oForm.setShiptoaddr2(NullTranslator.avoidNull(branchInfo.get("ADDRL2")));
            oForm.setShiptocity(NullTranslator.avoidNull(branchInfo.get("CITY")));
            oForm.setShiptoCounty(NullTranslator.avoidNull(branchInfo.get("COUNTY")));
            oForm.setShiptocountry(NullTranslator.avoidNull(branchInfo.get("COUNTRY")));
            
            oForm.setShiptoState(NullTranslator.avoidNull(branchInfo.get("STATE")));
            oForm.setShiptoCompanyName(NullTranslator.avoidNull(branchInfo.get("SHIP_COMPANY_NAME")));

          
            oForm.setShiptozip(NullTranslator.avoidNull(branchInfo.get("POSTCODE")));
            oForm.setBilltoaddr(NullTranslator.avoidNull(branchInfo.get("ADDRL1_B")));
            oForm.setBilltoaddr2(NullTranslator.avoidNull(branchInfo.get("ADDRL2_B")));
            oForm.setBilltocity(NullTranslator.avoidNull(branchInfo.get("CITY_B")));
            oForm.setBilltoCounty(NullTranslator.avoidNull(branchInfo.get("COUNTY_B")));
            oForm.setBilltocountry(NullTranslator.avoidNull(branchInfo.get("COUNTRY_B")));
            
            oForm.setBilltoState(NullTranslator.avoidNull(branchInfo.get("STATE_B")));
            oForm.setBilltoCompanyName(NullTranslator.avoidNull(branchInfo.get("BILL_COMPANY_NAME")));

            
            oForm.setBilltozip(NullTranslator.avoidNull(branchInfo.get("POSTCODE_B")));
            oForm.setUsername(NullTranslator.avoidNull(branchInfo.get("EMP_PID")));

            oForm.setPayment_term(NullTranslator.avoidNull(branchInfo.get("PAYMENT_TERM")).trim());

            oForm.setShiptoFirstname(NullTranslator.avoidNull(branchInfo.get("CONTACT_FIRNAME")));
            oForm.setBilltoFirstname(NullTranslator.avoidNull(branchInfo.get("CONTACT_FIRNAME_B")));
            oForm.setShiptoSurname(NullTranslator.avoidNull(branchInfo.get("CONTACT_SURNAME")));
            oForm.setBilltoSurname(NullTranslator.avoidNull(branchInfo.get("CONTACT_SURNAME_B")));
            oForm.setShiptophone(NullTranslator.avoidNull(branchInfo.get("TELEPHONE")));
            oForm.setBilltophone(NullTranslator.avoidNull(branchInfo.get("TELEPHONE_B")));
            oForm.setShiptoFax(NullTranslator.avoidNull(branchInfo.get("FAX")));
            oForm.setBilltoFax(NullTranslator.avoidNull(branchInfo.get("FAX_B")));
            oForm.setShiptoMobile(NullTranslator.avoidNull(branchInfo.get("CELL_PHONE")));
            oForm.setBilltoMobile(NullTranslator.avoidNull(branchInfo.get("CELL_PHONE_B")));
            oForm.setShiptoEmail(NullTranslator.avoidNull(branchInfo.get("E_MAIL")));
            oForm.setBilltoEmail(NullTranslator.avoidNull(branchInfo.get("E_MAIL_B")));
            
 
            
            //set currency
            oForm.setCurrency((String) branchInfo.get("CURRENCY"));
        }
	}	
	
	
	//cancel an organization
	public void cancelOrganization(String orgId, String empSysId) throws SQLException
	{
		String sql = "update organization set status='0', update_date=sysdate where org_id=:ORG_ID";
		Map<String, Object> params =  JavaLangUtil.buildMap("ORG_ID", orgId);
    	oDB.executeDMLByNamedParam(sql, params);
    	//add a log
    	CommonUtil.addCommonMessageLog(empSysId, "Organization "+orgId+" is cancelled.","DISABLE ORG",orgId, oDB);
	}
    //update user account:
    //1. update address
    //2. update login
    //3. update customer default TPM, and login user default ship address
    public void modfiyBranch(String branchId, String branchEmpSysId) throws SQLException {
        String org_id = branchId;
        String sql ;
        Map<String,Object> params;

        String shiptoLocation = Translator.EncodeHtml(oForm.getShiptolocation());
        String billtoLocation = Translator.EncodeHtml(oForm.getBilltolocation());

        String shiptofirstname = Translator.EncodeHtml(oForm.getShiptoFirstname());
        String shiptosurname = Translator.EncodeHtml(oForm.getShiptoSurname());
        String shiptophone = Translator.EncodeHtml(oForm.getShiptophone());
        String shiptofax = Translator.EncodeHtml(oForm.getShiptoFax());
        String shiptomobile = Translator.EncodeHtml(oForm.getShiptoMobile());
        String shiptoemail = Translator.EncodeHtml(oForm.getShiptoEmail());

        String billtofirstname = Translator.EncodeHtml(oForm.getBilltoFirstname());
        String billtosurname = Translator.EncodeHtml(oForm.getBilltoSurname());
        String billtophone = Translator.EncodeHtml(oForm.getBilltophone());
        String billtofax = Translator.EncodeHtml(oForm.getBilltoFax());
        String billtomobile = Translator.EncodeHtml(oForm.getBilltoMobile());
        String billtoemail = Translator.EncodeHtml(oForm.getBilltoEmail());

        String shiptoaddr = Translator.EncodeHtml(oForm.getShiptoaddr());
        String billtoaddr = Translator.EncodeHtml(oForm.getBilltoaddr());
        String shiptocity = Translator.EncodeHtml(oForm.getShiptocity());
        String billtocity = Translator.EncodeHtml(oForm.getBilltocity());
        String shiptostate = Translator.EncodeHtml(oForm.getShiptoState());
        String billtostate = Translator.EncodeHtml(oForm.getBilltoState());
        String shiptoCompany = Translator.EncodeHtml(oForm.getShiptoCompanyName());
        String billtoCompany = Translator.EncodeHtml(oForm.getBilltoCompanyName());

        String shiptocountry = Translator.EncodeHtml(oForm.getShiptocountry());
        String billtocountry = Translator.EncodeHtml(oForm.getBilltocountry());
        String shiptozip = Translator.EncodeHtml(oForm.getShiptozip());
        String billtozip = Translator.EncodeHtml(oForm.getBilltozip());
        String payment_term = Translator.EncodeHtml(oForm.getPayment_term());
        String shiptoCounty = Translator.EncodeHtml(oForm.getShiptoCounty());
        String billtoCounty = Translator.EncodeHtml(oForm.getBilltoCounty());
        String shiptoaddr2 = Translator.EncodeHtml(oForm.getShiptoaddr2());  
        String billtoaddr2 = Translator.EncodeHtml(oForm.getBilltoaddr2());  
        String currency = NullTranslator.avoidNull(oForm.getCurrency());

        if(isAddressChanged(  org_id, "1",
			shiptofirstname, shiptosurname, shiptophone, shiptomobile, shiptoemail,
			shiptoCompany, shiptoaddr, shiptoaddr2, shiptocity, shiptostate, shiptozip, shiptocountry))
        {
	        //clear all ship to primary flag
	        sql = "update org_address set primary_flag='N' where org_id=:ORG_ID and addr_type='1'";
	       	params = new HashMap<>();
	    	params.put("ORG_ID", org_id);
	    	oDB.executeDMLByNamedParam(sql, params);
	    	
	        String addrsysidship = oDB.getSequence("ADDR", "ADDR_SYS_ID", 10);
	        sql = "insert into ORG_ADDRESS(ADDR_SYS_ID,ORG_ID,ADDR_TYPE,ADDRL1,ADDRL2,"
	                + "DISTRICT,CITY,COUNTY,STATE,COUNTRY,POSTCODE,FAX,TELEPHONE,"
	                + "CONTACT_FIRNAME,CONTACT_SURNAME,BUILDING,ROOM,CELL_PHONE,WEB_ADDR,"
	                + "E_MAIL,TITLE,OE_ADDR_ID,PRIMARY_FLAG,PAYMENT_TERM,VAT_CODE,LOCATION_NAME,company_name)"
	                + " values('" + addrsysidship + "','" + org_id + "','1','" + shiptoaddr + "','" + shiptoaddr2 + "',"
	                + "'','" + shiptocity + "','" + shiptoCounty + "','" + shiptostate + "'";
	      
	        sql+= ",'" + shiptocountry + "','" + shiptozip + "',"
	                + "'" + shiptofax + "','" + shiptophone + "','" + shiptofirstname + "','" + shiptosurname + "','','','"
	                + shiptomobile + "',"
	                + "'','" + shiptoemail + "','','','Y','','','" + shiptoLocation + "','" + shiptoCompany + "')";
	        oDB.executeDML(sql, null);
	        
	        sql = " update employee set DEFAULT_SHIP_ADDRESS_ID='" + addrsysidship 
	        	+ "' where EMP_SYS_ID = '" + branchEmpSysId + "'";
	        oDB.executeDML(sql, null);
        }

        if(isAddressChanged(  org_id, "2",
			billtofirstname, billtosurname, billtophone, billtomobile, billtoemail,
			billtoCompany, billtoaddr, billtoaddr2, billtocity, billtostate, billtozip, billtocountry))
        {
            String addrsysidbill = oDB.getSequence("ADDR", "ADDR_SYS_ID", 10);
        	
	        sql = "insert into ORG_ADDRESS(ADDR_SYS_ID,ORG_ID,ADDR_TYPE,ADDRL1,ADDRL2,"
	                + "DISTRICT,CITY,COUNTY,STATE,COUNTRY,POSTCODE,FAX,TELEPHONE,"
	                + "CONTACT_FIRNAME,CONTACT_SURNAME,BUILDING,ROOM,CELL_PHONE,WEB_ADDR,"
	                + "E_MAIL,TITLE,OE_ADDR_ID,PRIMARY_FLAG,PAYMENT_TERM,VAT_CODE,LOCATION_NAME,company_name)"
	                + " values('" + addrsysidbill + "','" + org_id + "','2','" + billtoaddr + "','" + billtoaddr2 + "',"
	                + "'','" + billtocity + "','" + billtoCounty + "',";
	       
	            sql+="'" + billtostate + "'";
	        
	        sql+=",'" + billtocountry + "','" + billtozip + "',"
	                + "'" + billtofax + "','" + billtophone + "','" + billtofirstname + "','" + billtosurname + "','','','"
	                + billtomobile + "',"
	                + "'','" + billtoemail + "','','','Y','" + payment_term + "','','" + billtoLocation + "','" + billtoCompany + "')";
	        oDB.executeDML(sql, null);
	        
	        sql = " update employee set  DEFAULT_BILL_ADDRESS_ID='" + addrsysidbill + "' where EMP_SYS_ID = '" + branchEmpSysId + "'";
	        oDB.executeDML(sql, null);
        }
        
        String pwd =NullTranslator.avoidNull(oForm.getPassword());
		new LoginBean().changePassword(oDB, pwd,branchEmpSysId);

 
        //update currency and org name
        sql ="Update organization set currency=:CURRENCY, org_eng_name=:ORG_NAME where org_id=:CUSTOMER_SYS_ID";
        params = JavaLangUtil.buildMap("CURRENCY",currency,
        	"ORG_NAME", NullTranslator.avoidNull(oForm.getCustomer_name()),
        	"CUSTOMER_SYS_ID", org_id);
        oDB.executeDMLByNamedParam(sql, params);
        
 
    }

    //get login user list of a customer organization
	public List<Map<String, Object>> getUserList(String comSysId) throws SQLException
	{
		String sql="select o.org_id, o.org_eng_name, e.emp_eng_name, ea.emp_pid,  e.enter_time create_date  "
			+ " ,e.emp_sys_id from organization o, employee e, emp_agent ea  "
			+ " where o.org_id=e.com_id  "
			+ " and e.emp_sys_id=ea.emp_sys_id  "
			+ " and o.org_id=:ORG_ID"
			+ " and e.status='1' and ea.status='1'"
			+ " ORDER BY e.emp_eng_name";
		Map<String, Object> params = JavaLangUtil.buildMap("ORG_ID",comSysId);
		return oDB.getQueryByNamedParam(sql, params);
	}
	//cancel a user
	public void cancelUser(String toCancelUser, String cancelBy) throws SQLException
	{
		String sql = "update employee e set e.status='0', e.update_date=sysdate where e.emp_sys_id=:EMP_SYS_ID";
		Map<String, Object> params =  JavaLangUtil.buildMap("EMP_SYS_ID", toCancelUser);
    	oDB.executeDMLByNamedParam(sql, params);
    	sql = "update emp_agent ea set ea.status='0'  where ea.emp_sys_id=:EMP_SYS_ID";
		params =  JavaLangUtil.buildMap("EMP_SYS_ID", toCancelUser);
    	oDB.executeDMLByNamedParam(sql, params);
    	//add a log
    	CommonUtil.addCommonMessageLog(cancelBy, "User "+toCancelUser+" is cancelled.","DISABLE USER", toCancelUser, oDB);		
	}

	/**
	 * check OTS customer against GSS login and customer sn registration
	 * @param customerId: OTS Customer Id
	 * @return "0" if customer email address doesn't exist in GSS login
	 * 			"1" if customer email address exists in GSS Login but one or more sn was not registered yet
	 * 		    "2" if customer email address exists in GSS Login but all sn were registered.
	 * 		  "-1" if customer Id doesn't find in OTS
	 * @throws SQLException 
	 */
//	public final static String OTS_INVALID_CUSTOMER_ID="-1";
//	public final static String OTS_CUSTOMER_EMAIL_NOT_REGISTERED="0";
//	public final static String OTS_SN_NOT_REGISTERED="1";
//	public final static String OTS_ALL_SN_REGISTERED="2";

	/*
	public String checkOTSCustomer(String customerId, String otsTrackingNum) throws SQLException
	{
		//get data from OTS by its customer Id
		String sql = "SELECT b.customer_id , a.ots_tracking_number , f.attribute15 company_name,  "
			+ "    NVL (h.last_name, NVL (i.end_user_contact, i.ship_to_contact)) contact_person,  "
			+ "    NVL (i.end_user_telephone, i.ship_to_telephone) phone, a.email_address, g.name country, f.address1, f.address2,  "
			+ "    f.city, f.county, f.state, f.province, f.postal_code, b.password, a.ots_tracking_number  "
			+ "  FROM apps.getac_ots_mail_list_all@mtc_new_erp a, apps.getac_ots_mail_account_all@mtc_new_erp b,  "
			+ "    apps.getac_ots_lines_all@mtc_new_erp c, apps.oe_order_headers_all@mtc_new_erp d,  "
			+ "    apps.ra_site_uses_all@mtc_new_erp e, apps.ra_addresses_all@mtc_new_erp f, apps.pa_country_v@mtc_new_erp g,  "
			+ "    apps.ar_contacts_v@mtc_new_erp h, apps.getac_ots_po_interface_h_all@mtc_new_erp i  "
			+ " WHERE    a.email_address = b.email_address  "
			+ "    AND a.ots_tracking_number = c.ots_tracking_number  "
			+ "    AND c.so_header_id = d.header_id  "
			+ "    AND d.ship_to_org_id = e.site_use_id  "
			+ "    AND e.address_id = f.address_id  "
			+ "    AND f.country = g.country_code  "
			+ "    AND NVL (d.ship_to_contact_id, d.sold_to_contact_id) = h.contact_id(+)  "
			+ "    AND a.ots_tracking_number = i.ots_tracking_number  "
			+ "    AND a.customer_type = 'EndUser'  "
			+ "    AND b.status = 'Enable'  "
			+ "    AND NVL (b.login_num, 0) > 0  "
			+ "    AND b.customer_id = :CUSTOMER_ID  "
			+ "    AND a.ots_tracking_number = :OTS_NUMBER  "
			+ "    AND ROWNUM = 1 ";

		Map<String, ?> params=JavaLangUtil.buildMap("CUSTOMER_ID",customerId, "OTS_NUMBER",otsTrackingNum);
		List<Map<String, Object>> list = oDB.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isEmpty(list))
			return OTS_INVALID_CUSTOMER_ID;
		Map<String,?> customerInfo = list.get(0);
		//copy customer info to form
		oForm.setCustomer_name(NullTranslator.avoidNull(customerInfo.get("COMPANY_NAME")));
		oForm.setShiptoFirstname(NullTranslator.avoidNull(customerInfo.get("CONTACT_PERSON")));
		oForm.setShiptoEmail(NullTranslator.avoidNull(customerInfo.get("EMAIL_ADDRESS")));
		oForm.setShiptophone(NullTranslator.avoidNull(customerInfo.get("PHONE")));
		oForm.setShiptoMobile(NullTranslator.avoidNull(customerInfo.get("PHONE")));
		oForm.setShiptoCompanyName(NullTranslator.avoidNull(customerInfo.get("COMPANY_NAME")));
		oForm.setShiptocountry(NullTranslator.avoidNull(customerInfo.get("COUNTRY")));
		oForm.setShiptoaddr(NullTranslator.avoidNull(customerInfo.get("ADDRESS1")));
		oForm.setShiptoaddr2(NullTranslator.avoidNull(customerInfo.get("ADDRESS2")));
		oForm.setShiptocity(NullTranslator.avoidNull(customerInfo.get("CITY")));
		oForm.setShiptoCounty(NullTranslator.avoidNull(customerInfo.get("COUNTY")));
		oForm.setShiptoState(NullTranslator.avoidNull(customerInfo.get("STATE")));
		oForm.setShiptozip(NullTranslator.avoidNull(customerInfo.get("POSTAL_CODE")));
		//copy bill to
		oForm.setBilltoFirstname(NullTranslator.avoidNull(customerInfo.get("CONTACT_PERSON")));
		oForm.setBilltoEmail(NullTranslator.avoidNull(customerInfo.get("EMAIL_ADDRESS")));
		oForm.setBilltophone(NullTranslator.avoidNull(customerInfo.get("PHONE")));
		oForm.setBilltoMobile(NullTranslator.avoidNull(customerInfo.get("PHONE")));
		oForm.setBilltoCompanyName(NullTranslator.avoidNull(customerInfo.get("COMPANY_NAME")));
		oForm.setBilltocountry(NullTranslator.avoidNull(customerInfo.get("COUNTRY")));
		oForm.setBilltoaddr(NullTranslator.avoidNull(customerInfo.get("ADDRESS1")));
		oForm.setBilltoaddr2(NullTranslator.avoidNull(customerInfo.get("ADDRESS2")));
		oForm.setBilltocity(NullTranslator.avoidNull(customerInfo.get("CITY")));
		oForm.setBilltoCounty(NullTranslator.avoidNull(customerInfo.get("COUNTY")));
		oForm.setBilltoState(NullTranslator.avoidNull(customerInfo.get("STATE")));
		oForm.setBilltozip(NullTranslator.avoidNull(customerInfo.get("POSTAL_CODE")));
		//get SO
		//String so = NullTranslator.avoidNull(list.get(0).get("SO_NUMBER"));
		
		//get email to check
		String email = NullTranslator.avoidNull(customerInfo.get("EMAIL_ADDRESS")).toUpperCase().trim();
		if(email.isEmpty())
			return OTS_INVALID_CUSTOMER_ID;
		String pwd =  NullTranslator.avoidNull(customerInfo.get("PASSWORD"));
		oForm.setUsername(email);
		oForm.setPassword(pwd);
		oForm.setCfmpwd(pwd);
		oForm.setSoNumber(NullTranslator.avoidNull(customerInfo.get("SO_NUMBER")));
		sql = "select emp_sys_id, com_id from emp_agent where upper(emp_pid)=:EMAIL";
		params=JavaLangUtil.buildMap("EMAIL",email);
		list = oDB.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isEmpty(list))//customer not registered yet
			return OTS_CUSTOMER_EMAIL_NOT_REGISTERED;
		String customerOrgId = (String)list.get(0).get("COM_ID");
		oForm.setCustomerOrgId(customerOrgId);
		oForm.setUserEmpSysId((String)list.get(0).get("EMP_SYS_ID"));
		//check if all serial numbers were registered or not
		sql = "select g.* from CUSTOMER_SN_REGISTRATION csr,   "
			+ "(SELECT a.ots_tracking_number, a.so_number, b.serial_number,b.model  "
			+ "  FROM apps.getac_ots_lines_all@mtc_new_erp a, apps.gs_dw_warranty_details@mtc_new_erp b  "
			+ "WHERE     a.so_header_id = b.so_header_id  "
			+ "       AND a.so_line_id = b.so_line_id  "
			+ "       AND a.ots_tracking_number = :OTS_NUM) g  "
			+ " where csr.customer_sys_id(+)=:CUSTOMER_ORG_ID and csr.sn(+)=g.serial_number    "
			+ " and csr.sn is null  ";
		params=JavaLangUtil.buildMap("CUSTOMER_ORG_ID",customerOrgId,"OTS_NUM",otsTrackingNum );
		notRegisteredSNList = oDB.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isEmpty(notRegisteredSNList))//all registered
			return OTS_ALL_SN_REGISTERED;
		else//some not registered 
			return OTS_SN_NOT_REGISTERED;
	}
	*/

//	public List<Map<String, Object>> getNotRegisteredSNList()
//	{
//		return notRegisteredSNList;
//	}
	
	/**
	 * get OTS registered SN list
	 * @param customerOrgId
	 * @param otsTrackingNum
	 * @return
	 * @throws SQLException

	public  List<Map<String, Object>> getOTSRegisteredSNList(String customerOrgId, String otsTrackingNum) throws SQLException
	{
		String sql = "SELECT csr.SN SERIAL_NUMBER, csr.ref_id OTS_TRACKING_NUMBER, MAX (gdd.MODEL) model  "
			+ " FROM CUSTOMER_SN_REGISTRATION csr, GS_DW_WARRANTY_DETAILS gdd  "
			+ "   WHERE  csr.status = '1'  "
			+ "     AND csr.sn = gdd.serial_number(+)  "
			+ "     AND csr.ref_id = :REF_ID  "
			+ "     AND csr.customer_sys_id = :CUSTOMER_ORG_ID  "
			+ "GROUP BY csr.SN, csr.ref_id  "
			+ "ORDER BY csr.sn   ";
		Map<String, Object> params = JavaLangUtil.buildMap("CUSTOMER_ORG_ID",customerOrgId,"REF_ID",otsTrackingNum );
		return oDB.getQueryByNamedParam(sql, params);
	}
	 */

	public String getUserEmpSysId(){
		return userEmpSysId;
	}

	//agree GDPR
	public void agreeGDPR(String empSysId) throws SQLException {
		String sql = "update emp_agent set GDPR_AGREED='Y',  GDPR_AGREE_DATE=sysdate "
			+ " where emp_sys_id=:EMP_ID";
		Map<String, Object> params=JavaLangUtil.buildMap("EMP_ID",empSysId);
		oDB.executeDMLByNamedParam(sql, params);
		
	}
}

