package com.getac.gss.web.m3000.m3200;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.LabelValueBean;

import com.getac.gss.service.rma.ProductRegistrationBean;
import com.mitac.db.DBBean;
import com.mitac.excel.HandleExcel;
import com.mitac.mail.DownPage;
import com.mitac.struts.GSSActionForm;
import com.mitac.struts.MSSAction;
import com.mitac.utils.ListTool;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;
import com.mitac.utils.WebUtil;

import MSS.Login.LoginBean;
import com.getac.gss.web.m1000.m1100.M1110ActionForm;
import com.getac.gss.web.m1000.m1100.M1110Bean;
import com.getac.gss.web.m1000.m1100.M1190ActionForm;
import com.getac.gss.web.m1000.m1100.M1190Bean;
import MSS.Query.Export2Excel;
import MSS.Query.InitFormUtilBean;

public class M3240PRSRegisterProductAction extends MSSAction
{
	/**
	 * over checkLogin, 
	 * we don't need to check login
	 */
	@Override
	public boolean checkLogin(ActionForm actionForm)
	{
		return false;
//"downloadResult"
//"checkSN"
//"checkUploadExcel"
//"finishRegistration"
	}
	/**
	 * for method "init","initRegisterSNStep","login","submitContact","confirmContact", "showMail", we need login
	 * @param form
	 * @return true if need login
	 */
	private boolean isNeedLogin(M3240PRSRegisterProductActionForm form){
		String [] aNoCheckMethods = {"init","initRegisterSNStep","login","submitContact","confirmContact", "showMail"};
		return !Arrays.asList(aNoCheckMethods).contains(form.getMethod());
	}
	
	
	// init contact page lists
	private void initContactPage(DBBean db,M3240PRSRegisterProductActionForm form, String lang) throws SQLException{
		//set PRS job 
		List<LabelValueBean> list = InitFormUtilBean.getSelectTypeDetailList(  db, "PRS_JOB",  lang, true); 
		form.setJobList(list);
		//set PRS Vertical Market
		list = InitFormUtilBean.getSelectTypeDetailList(  db, "PRS_VERTICAL_MARKET",  lang, true); 
		form.setVerticalMarketList(list);
		//set contact pref
		list = InitFormUtilBean.getSelectTypeDetailList(  db, "CONTACT_PREFERENCE",  lang, true); 
		form.setContactPrefList(list);
		
		//set country list
		Vector<Hashtable<String, Object>> vCountry = new InitFormUtilBean(true).getCountryList(lang,db, null);
		list =  ListTool.convert2LabelValueList(vCountry, "LABEL", "VALUE", false);
		form.setCountryList(list);
		//set state or province list
		String selectType="State";
		if("CANADA".equalsIgnoreCase(form.getShiptocountry()))
			selectType="CANADA_PROVINCE";
		List<Map<String, Object>> stateList = InitFormUtilBean.getSelectTypeDetailList(db, selectType);
		List<LabelValueBean> lvStateList = ListTool.convert2LabelValueList(stateList, 
			"SELECT_NAME",  "SELECT_ID", true);
		form.setStateList(lvStateList);		
	}
	
	//create a customer and its login
	private String createUser(M3240PRSRegisterProductActionForm form, DBBean db) throws SQLException
	{
		M1110ActionForm m1110Form = new M1110ActionForm();
		//convert data from M3240Form to M1110 Form
		m1110Form.setCustomer_type("4");//end customer
		m1110Form.setCustomer_name(form.getShiptoCompanyName());
		
		

		m1110Form.setShiptophone(form.getShiptophone());
//		m1110Form.setShiptoFax(form.getShiptoFax());
//		m1110Form.setShiptoMobile(form.getShiptoMobile());
		m1110Form.setShiptoEmail(form.getEmailAddress());

		m1110Form.setShiptoaddr(form.getShiptoaddr());
		m1110Form.setBilltoaddr(form.getShiptoaddr());
		m1110Form.setShiptocity(form.getShiptocity());
		m1110Form.setBilltocity(form.getShiptocity());
		m1110Form.setShiptocountry(form.getShiptocountry());
		m1110Form.setBilltocountry(form.getShiptocountry());
//		m1110Form.setShiptozip(form.getShiptozip());
//		m1110Form.setBilltozip(form.getBilltozip());
		m1110Form.setShiptoState(form.getShiptoState());
		m1110Form.setBilltoState(form.getShiptoState());
//		m1110Form.setPayment_term(form.getPayment_term());
		m1110Form.setUsername(form.getEmailAddress());
		//generate a password
		String pwd = RandomStringUtils.randomAlphanumeric(10);
		m1110Form.setPassword(pwd);
//		m1110Form.setOther_desc(form.getOther_desc());

		m1110Form.setShiptolocation(form.getShiptocity());
		m1110Form.setBilltolocation(form.getShiptocity());

		m1110Form.setShiptoFirstname(form.getShiptoFirstname());
		m1110Form.setBilltoFirstname(form.getShiptoFirstname());
		m1110Form.setShiptoSurname(form.getShiptoSurname());
		m1110Form.setBilltoSurname(form.getShiptoSurname());
		m1110Form.setShiptoCompanyName(form.getShiptoCompanyName());
		m1110Form.setBilltoCompanyName(form.getShiptoCompanyName());
		
//		m1110Form.setShiptoMobile(form.getShiptoMobile());
//		m1110Form.setBilltoMobile(form.getBilltoMobile());
		m1110Form.setShiptophone(form.getShiptophone());
		m1110Form.setBilltophone(form.getShiptophone());
		m1110Form.setShiptoEmail(form.getEmailAddress());
		m1110Form.setBilltoEmail(form.getEmailAddress());

		m1110Form.setAvai("1");
//		m1110Form.setShiptoCounty(form.getShiptoCounty());
//		m1110Form.setBilltoCounty(form.getBilltoCounty());
//		m1110Form.setShiptoaddr2(form.getShiptoaddr2());
//		m1110Form.setBilltoaddr2(form.getBilltoaddr2());		
		
		m1110Form.setVerticalMarket(form.getVerticalMarket());
		m1110Form.setJob(form.getJob());
		m1110Form.setContactPref(form.getContactPreference());
		m1110Form.setRecvNews(form.getRecvNews());
		M1110Bean m1110Bean = new M1110Bean(m1110Form , db, null);
		m1110Bean.createNewCustomer();
		return m1110Bean.getUserEmpSysId();
	}
	
	//update a customer and its login
	private   void updateUser(M3240PRSRegisterProductActionForm form,String empSysId,  String comSysId,DBBean db) throws SQLException
	{
		M1190ActionForm m1190Form = new M1190ActionForm();
		M1190Bean m1190Bean = new M1190Bean(m1190Form);
		//convert data from M3240Form to M1190 Form
		String addrSysId = form.getShiptoAddrSysId();
		if(StringUtils.isEmpty(addrSysId)){
			//address updated, so create new address
			m1190Form.setEmp_sys_id(empSysId);
			m1190Form.setOrg_id(comSysId);
			m1190Form.setCustomer_name(form.getShiptoCompanyName());
			m1190Form.setShiptophone(form.getShiptophone());
			m1190Form.setShiptoEmail(form.getEmailAddress());
	
			m1190Form.setShiptoaddr(form.getShiptoaddr());
			m1190Form.setShiptocity(form.getShiptocity());
			m1190Form.setShiptocountry(form.getShiptocountry());
			m1190Form.setShiptoState(form.getShiptoState());
			m1190Form.setUsername(form.getEmailAddress());
			//generate a password
			String pwd = RandomStringUtils.randomAlphanumeric(10);
			m1190Form.setPassword(pwd);
	
			m1190Form.setShiptolocation(form.getShiptocity());
	
			m1190Form.setShiptoFirstname(form.getShiptoFirstname());
			m1190Form.setShiptoSurname(form.getShiptoSurname());
			m1190Form.setShiptoCompanyName(form.getShiptoCompanyName());
			
			m1190Form.setShiptophone(form.getShiptophone());
			m1190Form.setShiptoEmail(form.getEmailAddress());
	
			m1190Form.setAvai("1");
			
			m1190Bean.modfiyUserShipAddress(db);
		}
		//update other stuff
		String vm = NullTranslator.avoidNull(form.getVerticalMarket());
		String job = NullTranslator.avoidNull(form.getJob());
		String contactPref = NullTranslator.avoidNull(form.getContactPreference());
		m1190Bean.modfiyUsePRSInfo(db, empSysId, vm, job, contactPref);
	}
	/**
	 * send auto email to customer and TPM Admin 
	 * @param db
	 * @param actionForm
	 * @param request
	 */
	private void sendRegistrationMail(DBBean ignoreDb, String userEmpSysId, String lang, HttpServletRequest request)
	{
        String funcId = "M3240_PRS_REGISTER_PRODUCT";
		 
		
		String url = "/MSS/sendMailAction.do?method=sendMail&funcId=" + funcId 
			+ "&lang="+lang  
			+ "&USER_EMP_SYS_ID="+ userEmpSysId;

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
	/**
	 *action process, main entrance of the Action 
	 */
	@Override
	public ActionForward processAction(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException, MSSException, IOException 
	{
		String nextPage = null;

		M3240PRSRegisterProductActionForm form = (M3240PRSRegisterProductActionForm) actionForm;
		String method = form.getMethod();
		HttpSession session = request.getSession(true);
		String emp_sys_id = (String) session.getAttribute("emp_sys_id");
		String com_sys_id = (String) session.getAttribute("com_sys_id"); 
		ProductRegistrationBean prBean = new ProductRegistrationBean();
		String lang =   getLang(request, session);
		
		//check login
		if(isNeedLogin(form) && emp_sys_id==null)
		{
			//go to first page
			nextPage = "contactStep";
			//init contact page lists
			initContactPage(db, form,lang);
			form.setMessage("Session Lost!", GSSActionForm.ERROR_MESSAGE);
			return mapping.findForward(nextPage);			
		}
		
		if ("init".equals(method))
		{
			//register contact and address
			nextPage = "contactStep";			
			String fromSite = request.getParameter("from_site");
			final String SUPPORT_SITE = "support.getac.com";
			if(SUPPORT_SITE.equalsIgnoreCase(fromSite)) {
				//redirected from support site, check token
				String tkn = request.getParameter("tkn");
				if(StringUtils.isNotEmpty(tkn)) {
					//login user, so verify with SSO
					LoginBean oLogin = new LoginBean();
					String newEmpSysId = oLogin.checkToken(tkn, db, session);
					if(StringUtils.isNotEmpty(newEmpSysId)) {
						nextPage = "registerSNStep";
						MSSAction.getLang(request, session);//reset language
					}
				}
			}
		}
		else if("initRegisterSNStep".equals(method)){
			if(null==com_sys_id)
				nextPage = "contactStep";
			else
				nextPage = "registerSNStep";
		}
		else if ("login".equals(method)){
			LoginBean loginBean = new LoginBean();
			Map<String, Object> checkInfo = loginBean.checkLogin(db,form.getEmailAddress(), form.getPassword());
			if(null==checkInfo){
				//invalid password
				form.setMessage("Invalid User ID/Email or Password!", GSSActionForm.ERROR_MESSAGE);
			}
			else{
				//check login
				if("1".equals(checkInfo.get("EMPTP"))){
					//TPM or GRO
					form.setMessage("TPM User can't register product!", GSSActionForm.ERROR_MESSAGE);
				}
				else{
					String empSysId = NullTranslator.avoidNull(checkInfo.get("EMP_SYS_ID"));
					loginBean.loginUser(db, empSysId , session);
					String addrSysId = NullTranslator.avoidNull(checkInfo.get("ADDR_SYS_ID"));
					form.setShiptoAddrSysId(addrSysId);
					form.setIsLoggedIn("Y");
					if(!addrSysId.isEmpty())
					{
						List<? extends Map<String, Object>> vLoginInfo = new M1190Bean(null).getLoginUserById(db,empSysId);
						
						if(null!=vLoginInfo && !vLoginInfo.isEmpty()){
							Map<String, Object> addrInfo = vLoginInfo.get(0);
							//set address information
							form.setShiptoCompanyName(NullTranslator.avoidNull(addrInfo.get("SHIP_COMPANY_NAME")));
							form.setShiptoFirstname(NullTranslator.avoidNull(addrInfo.get("CONTACT_FIRNAME")));
							form.setShiptoSurname(NullTranslator.avoidNull(addrInfo.get("CONTACT_SURNAME")));
							form.setShiptophone(NullTranslator.avoidNull(addrInfo.get("TELEPHONE")));
							form.setJob(NullTranslator.avoidNull(addrInfo.get("JOB_TITLE_SYS_ID")));
							form.setShiptocountry(NullTranslator.avoidNull(addrInfo.get("COUNTRY")));
							form.setTxtShiptoProvince(NullTranslator.avoidNull(addrInfo.get("SHIP_PROVINCE")));
							form.setShiptoState(NullTranslator.avoidNull(addrInfo.get("STATE")));
							form.setShiptocity(NullTranslator.avoidNull(addrInfo.get("CITY")));
							form.setShiptoaddr(NullTranslator.avoidNull(addrInfo.get("ADDRL1")));
							form.setVerticalMarket(NullTranslator.avoidNull(addrInfo.get("MAIN_BUSINESS")));
							form.setContactPreference(NullTranslator.avoidNull(addrInfo.get("CONTACT_PREF")));
						}
					}
				}
			}
			//register contact and address
			nextPage = "contactStep";
		}
		else if("submitContact".equals(method)){
			//show verticalMarketName
			nextPage = "contactStepConfirm";
		}
		else if("confirmContact".equals(method)){
			if(StringUtils.isEmpty(emp_sys_id)){
				// add contact
				String userEmpSysId = createUser(form,db);
				//commit db then send mail
				db.commit();
				sendRegistrationMail(db, userEmpSysId,lang,request);
				//then login user
				LoginBean loginBean = new LoginBean();
				loginBean.loginUser(db, userEmpSysId, session);
			}
			else{
				//update customer info
				
				updateUser(form,  emp_sys_id,com_sys_id,   db);
			}
			//go to next page
			nextPage = "registerSNStep";
		}
		else if("showMail".equals(method)){
			String userEmpSysId = form.getUserEmpSysId();
			List<Hashtable<String, Object>> userInfoList = new M1190Bean(null).getLoginUserById(db, userEmpSysId);
			if(null!=userInfoList){
				form.setEmailAddress(NullTranslator.avoidNull(userInfoList.get(0).get("EMP_PID")));
				form.setShiptoFirstname(NullTranslator.avoidNull(userInfoList.get(0).get("CONTACT_FIRNAME")));
				form.setShiptoSurname(NullTranslator.avoidNull(userInfoList.get(0).get("CONTACT_SURNAME")));
			}
			nextPage = "registerMail";
		}
		else if ("downloadResult".equals(method))
		{
			List<Map<String, Object>> snList = prBean.getRegisteredSNList(db, com_sys_id, 0,null,false);
			if(null!=snList)
			{
				String[]aTitle={"SERIAL_NUMBER","CREATE_DATE","STATUS"};
				String[]aPrintOrder={"SN","CREATE_DATE","STATUS"};
				HSSFWorkbook wb = Export2Excel.ExportExcel(snList, 
					Arrays.asList(aTitle), Arrays.asList(aPrintOrder), null);
				response.setContentType(HandleExcel.HSSF_CONTENT_TYPE);
				response.addHeader("Content-Disposition", "Attachment; Filename=\"RegisteredSNList.xls\"");
				//output excel to web
		        wb.write(response.getOutputStream());
				return null;				
			}
			else
			{
				form.setMessage("No Serial Number registered yet!", GSSActionForm.ERROR_MESSAGE);
				nextPage = "registerSNStep";
			}
		}
		else if("checkSN".equals(method))
		{
			String sn = NullTranslator.avoidNull(form.getSn()).toUpperCase().trim();
			//add a new sn
			ArrayList<String> errList = new ArrayList<>();
			form.setErrorSNList(errList);
			if(prBean.checkSnFormat(sn)){
				if(prBean.isExistedSn(db, com_sys_id, sn))
				{
					String msg ="SN : "+sn +" was already registered!";
					errList.add(msg);
					form.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
				}
			}
			else{
				String msg ="Invalid SN Format : "+sn;
				errList.add(msg);
				form.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
			}
			//if successfull, set sn list
			if(errList.isEmpty()){
				form.setSnList(new String[]{sn});
			}
			nextPage = "registerSNStepConfirm";
		}
		else if ("checkUploadExcel".equals(method))
		{
			String[] aSN = prBean.checkUploadSNs(db, form.getFileExcel(), com_sys_id, emp_sys_id);
			if(!prBean.getErrList().isEmpty()){
				form.setErrorSNList(prBean.getErrList());
				//form.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
			}
			else{
				form.setSnList(aSN);
			}
			nextPage = "registerSNStepConfirm";
		}
		else if ("finishRegistration".equals(method))
		{
			//customer click "confirm and submit" button
			String [] aSN = form.getSnList();
			if(null==aSN){
				form.setMessage("System Error!", GSSActionForm.ERROR_MESSAGE);
				nextPage = "registerSNStepConfirm";
			}
			else {
				String refId="";
				for(String sn:aSN){
					prBean.addSn(db, com_sys_id, sn, emp_sys_id, refId);
				}
				nextPage = "registerSNSuccess";
			}
		}
		
		//check nextPage
		if("contactStep".equals(nextPage)){
			//init contact page lists
			initContactPage(db, form,lang);
		}

		 
		 
		return mapping.findForward(nextPage);
	}
	
	
	
}
