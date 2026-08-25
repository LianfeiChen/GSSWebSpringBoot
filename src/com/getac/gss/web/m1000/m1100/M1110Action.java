/**
 * @author Abbie.Ai
 * @version 1.0
 * @Create Date: 2004/10
 * @get parameters from M1110ActionForm,then insert into db
 */
package com.getac.gss.web.m1000.m1100;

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
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.http.*;


import MSS.Query.InitFormUtilBean;

import com.getac.gss.web.GSSBaseController;
import com.mitac.struts.GSSActionForm;
import com.mitac.struts.MSSAction;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.ListTool;
import com.mitac.utils.NullTranslator;
import com.mitac.utils.Translator;
import com.getac.gss.service.rma.RMAQueryBean;
import com.mitac.db.DBBean;

@Controller
public class M1110Action extends GSSBaseController
{
	private final Map<String, Object> m1110Map = JavaLangUtil.buildMap(
			"m1110", "/M1000/M1100/M1110",
			"addcompany", "/M1000/M1100/M1110_success",
			"m1110ViewOTSRegisteredSN", "/M1000/M1100/M1110ViewOTSRegisteredSN",
			"registerSuccessful", "/M1000/M1100/M1110_success",
			"addModifyBranch", "/GUSAWeb/web/pages/M1110AddModifyBranch",
			"listBranch", "/GUSAWeb/web/pages/M1110ListBranch",
			"addModifyUser", "/GUSAWeb/web/pages/M1110AddModifyUser",
			"listUser", "/GUSAWeb/web/pages/M1110ListUsers"
	);

	/**
	 * Controller entry point for M1110 Action
	 */
	@RequestMapping(value = "/M1110action", method = { RequestMethod.POST, RequestMethod.GET })
	public String execute(@ModelAttribute("M1110ActionForm") M1110ActionForm form, HttpServletRequest request,
						  HttpServletResponse response, Model model) {
		String fw = super.execute(form, request, response);
		model.addAttribute("M1110ActionForm", form);
		Object mapFw = m1110Map.get(fw);
		return null != mapFw ? mapFw.toString() : fw;
	}
	//init create customer page
	private String initCreateCompany(String method,M1110ActionForm oForm ,M1110Bean oBean,String lang,String countryGroup, DBBean oDB)
		throws SQLException
	{
		final String EEA_GROUP = "EEA"; // European Economic Area
		//adjust lang
		String selLang=MSSAction.getSelectBoxLang(lang);
		//init country list
		Vector<Hashtable<String, Object>> vCountry;
		// EMEA customer branch country list. It should be all countries, not (USA, Canada) only.
		if (method.equals("init") || ((method.equals("init_modify_gusa_branch") || method.equals("init_gusa_branch"))
				&& EEA_GROUP.equalsIgnoreCase(countryGroup)))
			vCountry=new InitFormUtilBean().getCountryList(selLang,oDB, null);
		else
		{
			//for GUSA, only cover 2 countries
			vCountry = new Vector<>();
			String gusCountries=new ConfigSet().getConfig("GUSA_COVER_COUNTRIES");
			String[] aCountry=gusCountries.split(",");
			for(String country: aCountry){
				Hashtable<String,Object> hash = new Hashtable<>();
				hash.put("VALUE", country);
				hash.put("LABEL", country);
				vCountry.add(hash);
			}
		}
		//init usa state list or canada province list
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
	public String processAction(ActionForm actionForm,
		HttpServletRequest request, HttpServletResponse response, DBBean oDB) throws SQLException, IOException
	{
		M1110ActionForm oForm = (M1110ActionForm) actionForm;
		String method = NullTranslator.avoidNull(oForm.getMethod());
		M1110Bean oBean = new M1110Bean(oForm, oDB, null);
		String next_page = "m1110";
		if(method.equals("init")||method.equals("init_gusa_branch")||method.equals("init_modify_gusa_branch"))
		{
			HttpSession session = request.getSession(true);
			String lang = MSSAction.getLang(request, session);
			String countryGroup = (String) session.getAttribute("country_group");
			next_page = initCreateCompany(method,oForm ,oBean,lang,countryGroup, oDB);
		}
		else if(method.equals("createCompany"))
		{
			String msg=oBean.createNewCustomer();
			if(null!=msg) {
				request.setAttribute("flag", "false");
				next_page = "addcompany";
				oForm.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
				return next_page;
			}

			request.setAttribute("flag", "true");
			next_page = "addcompany";
		}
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
        switch (next_page) {
            case "listBranch": {
                HttpSession session = request.getSession(true);
                String comSysId = (String) session.getAttribute("com_sys_id");
                String customerName = new InitFormUtilBean().getTpmNameByCustomerId(oDB, comSysId);
                oForm.setCustomer_name(customerName);
                List<Map<String, Object>> branchList = oBean.getBranchList(comSysId);
                oForm.setBranchList(branchList);
                break;
            }
            case "listUser": {
                //list users
                HttpSession session = request.getSession(true);
                String comSysId = (String) session.getAttribute("com_sys_id");
                List<Map<String, Object>> userList = oBean.getUserList(comSysId);
                oForm.setUserList(userList);
                break;
            }
            case "addModifyUser":
                //init modify page
                String userEmpSysId = oForm.getUserEmpSysId();
                List<Hashtable<String, Object>> userInfoList = new M1190Bean(null).getLoginUserById(oDB, userEmpSysId);
                if (null != userInfoList) {
                    oForm.setUsername((userInfoList.get(0)).get("EMP_PID").toString());


                    oForm.setFirstname(NullTranslator.avoidNull(userInfoList.get(0).get("EMP_ENG_NAME")));
                }
                break;
        }

		return next_page;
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

