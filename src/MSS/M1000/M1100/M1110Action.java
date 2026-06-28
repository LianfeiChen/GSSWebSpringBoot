/**
 * @author Abbie.Ai
 * @version 1.0
 * @Create Date: 2004/10
 * @get parameters from M1110ActionForm,then insert into db
 */
package MSS.M1000.M1100;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.json.JSONObject;

import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.*;
import org.apache.struts.util.LabelValueBean;

import javax.servlet.http.*;


import MSS.Query.InitFormUtilBean;

import com.mitac.struts.GSSActionForm;
import com.mitac.struts.MSSAction;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.ListTool;
import com.mitac.utils.NullTranslator;
import com.mitac.utils.Translator;
import com.getac.gss.service.rma.RMAQueryBean;
import com.mitac.db.DBBean;

public class M1110Action extends MSSAction
{
	//init create customer page
	private String initCreateCompany(String method,M1110ActionForm oForm ,M1110Bean oBean,String lang,String countryGroup, DBBean oDB) 
		throws SQLException
	{
		final String EEA_GROUP = "EEA"; // European Economic Area
		//adjust lang
		String selLang=MSSAction.getSelectBoxLang(lang);
		//init country list
		Vector<Hashtable<String, Object>> vCountry=null;
		// EMEA customer branch country list. It should be all countries, not (USA, Canada) only.
		if (method.equals("init") || ((method.equals("init_modify_gusa_branch") || method.equals("init_gusa_branch"))
				&& EEA_GROUP.equalsIgnoreCase(countryGroup)))
			vCountry=new InitFormUtilBean().getCountryList(selLang,oDB, null);
		else
		{
			//for GUSA, only cover 2 countries
			vCountry = new Vector<Hashtable<String, Object>> ();
			String gusCountries=new ConfigSet().getConfig("GUSA_COVER_COUNTRIES");
			String[] aCountry=gusCountries.split(",");
			for(String country: aCountry){
				Hashtable<String,Object> hash = new Hashtable<String,Object> ();
				hash.put("VALUE", country);
				hash.put("LABEL", country);
				vCountry.add(hash);
			}
		}
		//init usa state list or canada province list
//		List<Map<String, Object>> usaStateList = new InitFormUtilBean().getUSAStateList(oDB);
//		List<LabelValueBean>  lstUsaState= ListTool.convert2LabelValueList(usaStateList, "SELECT_NAME", "SELECT_ID", false);
//		oForm.setStateList(lstUsaState);
		String selectType="State";
		if("CANADA".equalsIgnoreCase(oForm.getShiptocountry()))
			selectType="CANADA_PROVINCE";
		List<Map<String, Object>> stateList = InitFormUtilBean.getSelectTypeDetailList(oDB, selectType);
		List<LabelValueBean> lvStateList = ListTool.convert2LabelValueList(stateList, 
			"SELECT_NAME",  "SELECT_ID", true);
		oForm.setStateList(lvStateList);
		
		List<LabelValueBean>  countryList = ListTool.convert2LabelValueList(vCountry, "LABEL", "VALUE", false);
		oForm.setCountryList(countryList);
		
		//init currency list
		List<LabelValueBean> currencyList=new InitFormUtilBean().getCurrencyList(oDB, selLang);
		oForm.setCurrencyList(currencyList);
		
		//set default country and currency
		oBean.setDefaultValues(lang);
		
		//set jsonAddressList
		List<Map<String, Object>> addressList = oBean.getTPMShipAddressList(null);
		JSONObject root=new JSONObject();
		root.put("addressList", addressList);
		oForm.setJsonAddressList(root.toString());
		
		//get EEA country list and set jsonEEACountryList
		List<String> eeaCountryList = new InitFormUtilBean().getGroupCountryList(oDB, "EEA");
		root = new JSONObject();
		root.put("eeaCountryList", eeaCountryList);
		oForm.setJsonEEACountryList(root.toString());
		
		if(method.equals("init_gusa_branch")){
			oForm.setMethod("addBranch");
		}
		else if (method.equals("init_modify_gusa_branch"))
		{
			oBean.getBranchInfo(oForm.getBranchOrgId(), oForm.getBranchEmpSysId());
			oForm.setMethod("updateBranch");
			String gusCountries = new ConfigSet().getConfig("GUSA_COVER_COUNTRIES");
			if(!NullTranslator.avoidNull(gusCountries).contains(Translator.EncodeHtml(oForm.getShiptocountry()))){
				oForm.setTxtShiptoProvince(oForm.getShiptoState());
				oForm.setShiptoState(null);
			}
			if(!NullTranslator.avoidNull(gusCountries).contains(Translator.EncodeHtml(oForm.getBilltocountry()))){
				oForm.setTxtBilltoProvince(oForm.getBilltoState());
				oForm.setBilltoState(null);
			}
		}
		return method.equals("init_gusa_branch")||method.equals("init_modify_gusa_branch")?"addModifyBranch":"m1110";
	}
	//redirect page instead of sending forward
//	private void redirectPage(HttpServletRequest request,HttpServletResponse response, String url) throws IOException
//	{
//		response.sendRedirect(request.getContextPath()+url);
//	}
	//main function entrance to process actions
	public ActionForward processAction(ActionMapping actionMapping, ActionForm actionForm,
		HttpServletRequest request, HttpServletResponse response, DBBean oDB) throws SQLException, IOException
	{
		M1110ActionForm oForm = (M1110ActionForm) actionForm;
		String method = NullTranslator.avoidNull(oForm.getMethod());
		M1110Bean oBean = new M1110Bean(oForm, oDB, null);
		String next_page = "m1110";
		if(method.equals("init")||method.equals("init_gusa")
			||method.equals("init_gusa_branch")||method.equals("init_modify_gusa_branch"))
		{
			HttpSession session = request.getSession(true);
			String lang = MSSAction.getLang(request, session);
			String countryGroup = (String) session.getAttribute("country_group");
			next_page = initCreateCompany(method,oForm ,oBean,lang,countryGroup, oDB); 
		}
		/*else if(method.equalsIgnoreCase("initByOTS"))
		{
			//url from OTS: http://rma.getac.com/WEB/M1110action.do?method=initByOTS&customerId=?
			//check customer id validity
			String customerId = NullTranslator.avoidNull(oForm.getCustomerId()).trim();
			String otsNum = NullTranslator.avoidNull(oForm.getOtsTrackingNumber()).trim();
			if(customerId.isEmpty()||otsNum.isEmpty()){
				request.setAttribute("message","<font color='red'>Invalid Request!</font>");
				return actionMapping.findForward("errormsg");
			}
			//check customer 
			String result = oBean.checkOTSCustomer(customerId,otsNum);
			LoginBean loginBean = new LoginBean();
			if(result.equals(M1110Bean.OTS_ALL_SN_REGISTERED)){
				ProductRegistrationBean prBean = new ProductRegistrationBean();
				String empSysId=oForm.getUserEmpSysId();
				String comSysId=oForm.getCustomerOrgId();
				System.out.println("empsysid="+empSysId+", com_sys_id="+comSysId);
				prBean.syncOTS(oDB, comSysId, otsNum, empSysId);
				//do nothing and show message since all sns were registered
				HttpSession session = request.getSession(true);
				loginBean.enableUser(  oDB,   empSysId); 
				loginBean.loginUser(oDB, empSysId, session);
				redirectPage(request, response, "/m3230RegisterProductAction.do?"
					+ "method=listSN&message=Serial numbers were already registered!");
				return null;
			}
			else if (result.equals(M1110Bean.OTS_CUSTOMER_EMAIL_NOT_REGISTERED)){
				//go to registration page to create company
				HttpSession session = request.getSession(true);
				String lang = MSSAction.getLang(request, session);
				next_page = initCreateCompany(method,oForm ,oBean,lang, oDB);
			}
			else if(result.equals(M1110Bean.OTS_SN_NOT_REGISTERED))
			{
				//some serial number registered, so add them in
				ProductRegistrationBean prBean = new ProductRegistrationBean();
				List<Map<String, Object>> list = oBean.getNotRegisteredSNList();
				String empSysId=oForm.getUserEmpSysId();
				String comSysId=oForm.getCustomerOrgId();
				for(Map<String, Object> snItem:list){
					prBean.addSn(oDB, comSysId, (String)snItem.get("SERIAL_NUMBER"), empSysId,otsNum);
				}
				//synchronize OTS table
				prBean.syncOTS(oDB, comSysId, otsNum, empSysId);
				
				oDB.commit();
				oBean.sendOTSMail(oDB, request, list);
				loginBean.enableUser(  oDB,   empSysId); 
				HttpSession session = request.getSession(true);
				loginBean.loginUser(oDB, empSysId, session);
				redirectPage(request, response,  "/m3230RegisterProductAction.do?"
					+ "method=listSN&message=All Serial Numbers have been registered!");
				return null;
			}
			else
			{
				request.setAttribute("message","<font color='red'>Invalid Request!</font>");
				return actionMapping.findForward("errormsg");
			}
			next_page = "m1110";
		}*/
		else if(method.equals("createCompany"))
		{
			String msg=oBean.createNewCustomer();
			if(null!=msg) {
				request.setAttribute("flag", "false");
				next_page = "addcompany";
				oForm.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
				return actionMapping.findForward(next_page);
			}
			//check if it is from OTS
			//String so = NullTranslator.avoidNull(oForm.getSoNumber());
			/*
			String customerId = NullTranslator.avoidNull(oForm.getCustomerId());
			String otsNum = NullTranslator.avoidNull(oForm.getOtsTrackingNumber()).trim();
			if(!otsNum.isEmpty()&&!customerId.isEmpty()){
				oBean.checkOTSCustomer(customerId,otsNum);
				ProductRegistrationBean prBean = new ProductRegistrationBean();
				String empSysId=oForm.getUserEmpSysId();
				String comSysId=oForm.getCustomerOrgId();
				List<Map<String, Object>> list = oBean.getNotRegisteredSNList();
				if(null!=list){
					for(Map<String, Object> snItem:list){
						prBean.addSn(oDB, comSysId, (String)snItem.get("SERIAL_NUMBER"), empSysId,otsNum);
					}
				}
				//synchronize OTS table
				prBean.syncOTS(oDB, comSysId, otsNum, empSysId);
				
				//commit db, then send mail
				oDB.commit();
				oBean.sendOTSMail(oDB, request, list);
				
				HttpSession session = request.getSession(true);
				LoginBean loginBean = new LoginBean();
				loginBean.loginUser(oDB, oForm.getUserEmpSysId(), session);
				response.sendRedirect(request.getContextPath()+"/m3230RegisterProductAction.do?"
					+ "method=listSN&message=All Serial Numbers have been registered!");
				return null;
//				return new ActionForward("/m3230RegisterProductAction.do?"
//					+ "method=listSN&message=All Serial Numbers have been registered!");
			}
			*/
			request.setAttribute("flag", "true");
			next_page = "addcompany";
		}
		/*
		else if(method.equals("viewOTSRegisteredSN"))
		{
			//show OTS registered SN using OTS Tracking Number to check
			String otsTrackingNum = oForm.getOtsTrackingNumber();
			String customerOrgId = oForm.getCustomerOrgId();
			List<Map<String, Object>> list = oBean.getOTSRegisteredSNList(customerOrgId, otsTrackingNum);
			oForm.setRegisteredSNList(list);
			next_page="m1110ViewOTSRegisteredSN";			
		}
		*/
		else if(method.equals("addBranch"))
		{
			//create a new branch
			HttpSession session = request.getSession(true);
			String comSysId = (String) session.getAttribute("com_sys_id");
			oForm.setAvai("");
			switchStateProvince(oForm);
			oBean.createBranch(comSysId);
			next_page = "listBranch";
		}
		else if(method.equals("updateBranch"))
		{
			//update a branch
			oForm.setAvai("");
			switchStateProvince(oForm);
			oBean.modfiyBranch(oForm.getBranchOrgId(), oForm.getBranchEmpSysId());
			
			next_page = "listBranch";
		}
		else if(method.equals("listBranch"))
		{
			next_page = "listBranch";
		}
		else if (method.equals("cancelBranch"))
		{
			HttpSession session = request.getSession(true);
			String empSysId = NullTranslator.avoidNull(session.getAttribute("emp_sys_id"));
			
			oBean.cancelOrganization(oForm.getBranchOrgId(),empSysId );
			next_page = "listBranch";
		}
		// admin users
		else if(method.equals("listUser"))
		{
			next_page = "listUser";
		}
		else if(method.equals("initUser"))
		{
			// Init user page
			
			next_page = "addModifyUser";
		}
		else if(method.equals("addUser"))
		{
			//create a new user
			HttpSession session = request.getSession(true);
			String comSysId = (String) session.getAttribute("com_sys_id");
			//get default address id
			RMAQueryBean queryBean = new RMAQueryBean();
			Map<String, Object> addr = queryBean.getOrgDefaultAddress( comSysId, "1", oDB);
			String shipAddrId = (addr==null?"":NullTranslator.avoidNull(addr.get("ADDR_SYS_ID")));
			addr = queryBean.getOrgDefaultAddress( comSysId, "2", oDB);
			String billAddrId = (addr==null?"":NullTranslator.avoidNull(addr.get("ADDR_SYS_ID")));
			//add user
			oBean.addUser(  comSysId,   oForm.getFirstname(),   oForm.getUsername(),   oForm.getPassword(),
				shipAddrId,   billAddrId);
			next_page = "listUser";
		}
		else if(method.equals("updateUser"))
		{
			//  update user
			M1190ActionForm m1190Form = new M1190ActionForm();
			m1190Form.setEmp_sys_id(oForm.getUserEmpSysId());
			m1190Form.setFirstname(oForm.getFirstname());
			m1190Form.setUsername(oForm.getUsername());
			m1190Form.setPassword(oForm.getPassword());
			m1190Form.setOldPassword(oForm.getOldPassword());
			M1190Bean m1190Bean = new M1190Bean(m1190Form);
			boolean isSuc=m1190Bean.modfiyUserProfile(oDB);
			if(!isSuc){
				m1190Form.setMessage("Old Password is wrong, unable to update user profile!");
				next_page="addModifyUser";
			}
			else
				next_page = "listUser";
		}
		else if (method.equals("cancelUser"))
		{
			//cancel user
			HttpSession session = request.getSession(true);
			String cancelBy = NullTranslator.avoidNull(session.getAttribute("emp_sys_id"));
			String toCancelUser =  NullTranslator.avoidNull(oForm.getUserEmpSysId());
			
			oBean.cancelUser(toCancelUser,cancelBy );
			next_page = "listUser";
		}
		else if(method.equals("agreeGDPR")) {
			//ajax action
			String empSysId = oForm.getUserEmpSysId();
			JSONObject root=new JSONObject();
			root.put("success", false);
			if(StringUtils.isNotEmpty(empSysId)) {
				oBean.agreeGDPR(empSysId);
				root.put("success", true);
			}
			this.outputJson(root, response);
			return null;
		}
		
		
		//set branch list
		if("listBranch".equals(next_page)){
			HttpSession session = request.getSession(true);
			String comSysId = (String) session.getAttribute("com_sys_id");
			String customerName = new InitFormUtilBean().getTpmNameByCustomerId(oDB,comSysId);
			oForm.setCustomer_name(customerName);
			List<Map<String, Object>> branchList = oBean.getBranchList(comSysId);
			oForm.setBranchList(branchList);
		}
		else if("listUser".equals(next_page)){
			//list users
			HttpSession session = request.getSession(true);
			String comSysId = (String) session.getAttribute("com_sys_id");
			List<Map<String, Object>> userList=oBean.getUserList(comSysId);
			oForm.setUserList(userList);
		}
		else if ("addModifyUser".equals(next_page)){
			//init modify page
			String userEmpSysId = oForm.getUserEmpSysId();
			List<Hashtable<String, Object>> userInfoList = new M1190Bean(null).getLoginUserById(oDB, userEmpSysId);
			if(null!=userInfoList){
				oForm.setUsername((userInfoList.get(0)).get("EMP_PID").toString());


				oForm.setFirstname(NullTranslator.avoidNull(userInfoList.get(0).get("EMP_ENG_NAME")));
			}
		}
		
		return actionMapping.findForward(next_page);
	}

	//no need to login for create new customer, but need login to create branch or user
	public boolean checkLogin(ActionForm actionForm)
	{
		M1110ActionForm oForm = (M1110ActionForm) actionForm;
		String method = NullTranslator.avoidNull(oForm.getMethod());
		return  method.contains("branch")||method.contains("Branch")||method.contains("User");
	}
	
	private void switchStateProvince(M1110ActionForm oForm){
		String gusCountries = new ConfigSet().getConfig("GUSA_COVER_COUNTRIES");
		if(!NullTranslator.avoidNull(gusCountries).contains(Translator.EncodeHtml(oForm.getShiptocountry()))){
			oForm.setShiptoState(oForm.getTxtShiptoProvince());
		}
		if(!NullTranslator.avoidNull(gusCountries).contains(Translator.EncodeHtml(oForm.getBilltocountry()))){
			oForm.setBilltoState(oForm.getTxtBilltoProvince());
		}
	}

}
