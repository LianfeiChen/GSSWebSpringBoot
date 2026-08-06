package MSS.M1000.M1100;

import org.json.JSONObject;

import org.apache.struts.action.ActionForm;
import org.apache.struts.util.LabelValueBean;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import MSS.Query.InitFormUtilBean;

import com.getac.gss.web.GSSBaseController;
import com.mitac.struts.MSSAction;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.ListTool;
import com.mitac.utils.NullTranslator;
import com.getac.gss.service.rma.RMAQueryBean;
import com.mitac.db.DBBean;

import java.util.List;
import java.util.Map;

@Controller
public class M1190Action extends GSSBaseController
{
	private final Map<String, Object> m1190Map = JavaLangUtil.buildMap(
			"M1190", "/M1000/M1100/M1190.jsp",
			"M1190UserList", "/M1000/M1100/M1190UserList.jsp",
			"M1190UserInfo", "/M1000/M1100/M1190UserInfo.jsp",
			"m1190GUSAUserInfo", "/M1000/M1100/M1190GUSAUserInfo.jsp",
			"m1190GUSAUserProfile", "/GUSAWeb/web/pages/M1190GUSAUserProfile.jsp",
			"m1190GUSAUserAddress", "/GUSAWeb/web/pages/M1190GUSAUserAddress.jsp"
	);

	/**
	 * Controller entry point for M1190 Action
	 */
	@RequestMapping(value = {"/M1190Action", "/M1190Action.do"}, method = { RequestMethod.POST, RequestMethod.GET })
	public String execute(@ModelAttribute("M1190ActionForm") M1190ActionForm form, HttpServletRequest request,
						  HttpServletResponse response, Model model) {
		String fw = super.execute(form, request, response);
		model.addAttribute("M1190ActionForm", form);
		Object mapFw = m1190Map.get(fw);
		return null != mapFw ? mapFw.toString() : fw;
	}

	//load update page
	private void loadPage(DBBean oDB,M1190ActionForm m1190Form,M1190Bean oBean, String sLang, boolean isGUSA ) throws Exception
	{
		// init states selection.
		List<LabelValueBean> usaStateList=InitFormUtilBean.getSelectTypeDetail(oDB,"State",true);
		m1190Form.setUsaStateList(usaStateList);
		// end init states selection.


		// set jsonAddressList
		M1110Bean m1110Bean = new M1110Bean(null, oDB, null);
		List<Map<String, Object>> addressList = m1110Bean.getTPMShipAddressList(null);
		JSONObject root = new JSONObject();
		root.put("addressList", addressList);
		m1190Form.setJsonAddressList(root.toString());

		//load login user addres sinfo
		oBean.setLoginUserInfo(oDB);
		
		// adjust lang
		String selLang = MSSAction.getSelectBoxLang(sLang);
		// init country list
		List<? extends Map<String, Object>> vCountry;
		List<LabelValueBean> countryList;
		if(isGUSA)
		{
			RMAQueryBean queryBean = new RMAQueryBean();
			vCountry=queryBean.getGUSARMACountry(oDB);
			countryList = ListTool.convert2LabelValueList(vCountry, 
				"COUNTRY", "COUNTRY", false);
			if("CANADA".equals(m1190Form.getShiptocountry()))
			{
				List<LabelValueBean> caProvinceList = InitFormUtilBean.getSelectTypeDetail(oDB,"CANADA_PROVINCE",true);
				m1190Form.setUsaStateList(caProvinceList);
			}
		}
		else
		{
			vCountry = 	new InitFormUtilBean().getCountryList(selLang, oDB, m1190Form.getShiptocountry());
			countryList = ListTool.convert2LabelValueList(vCountry, "LABEL", "VALUE", false);
		}
		m1190Form.setCountryList(countryList);
		
		//init currency list
		List<LabelValueBean> currencyList=new InitFormUtilBean().getCurrencyList(oDB, selLang);
		m1190Form.setCurrencyList(currencyList);
		
		//set currency
				
		
		m1190Form.setFlag("update");
	}
	public String processAction(ActionForm form, HttpServletRequest request,
		HttpServletResponse response, DBBean oDB) throws Exception
	{
		// check login
		HttpSession session = request.getSession(true);
		String empSysId = (String) session.getAttribute("emp_sys_id");
		String com_id = (String) session.getAttribute("com_sys_id");
		String sLang = MSSAction.getLang(request, session);
		// get Form
		M1190ActionForm m1190Form = (M1190ActionForm) form;
		String sub = NullTranslator.avoidNull(m1190Form.getSub());
		String nextPage = "M1190";
		

		String webFlag = NullTranslator.avoidNull(m1190Form.getStrWebFlag());

		if (empSysId == null && (!webFlag.equals("Y") || com_id == null) && (!sub.equals("WEBUpdate") || com_id == null))
		{
			throw new Exception("Please login first!");
		}

		M1190Bean oBean = new M1190Bean(m1190Form);
		if (sub.equals("update") || sub.equals("WEBUpdate"))
		{
			if (m1190Form.getEmp_sys_id() == null)
			{
				m1190Form.setEmp_sys_id(empSysId);
				m1190Form.setStrWebFlag("Y");
			}
			if (sub.equals("WEBUpdate"))
			{

				m1190Form.setOrg_id(com_id);
				m1190Form.setEmp_sys_id(empSysId);
				m1190Form.setStrWebFlag("Y");
				m1190Form.setStrActivateReturn("none");
			}
			loadPage(oDB, m1190Form, oBean, sLang,false);
		
			nextPage = "M1190UserInfo";
		}
		else if (sub.equals("doUpdate"))
		{
			oBean.modfiyUser(oDB);

			m1190Form.setEmp_sys_id(empSysId);
			m1190Form.setStrWebFlag("Y");

			loadPage(oDB, m1190Form, oBean, sLang,false);
			nextPage = "M1190UserInfo";
		}
		/*
		else if(sub.equals("layoutGUSAWebUpdate"))
		{
			m1190Form.setOrg_id(com_id);
			m1190Form.setEmp_sys_id(empSysId);
			loadPage(oDB, m1190Form, oBean, sLang,true);
			nextPage = "m1190GUSAUserInfo";
		}

		else if (sub.equals("doUpdateGUSA"))
		{
			oBean.modfiyUser(oDB);
			m1190Form.setEmp_sys_id(empSysId);
			loadPage(oDB, m1190Form, oBean, sLang,true);
			nextPage = "m1190GUSAUserInfo";
		}*/
		else if (sub.equals("layoutGUSAUserProfile")||sub.equals("updateGUSAUserProfile"))
		{
			m1190Form.setOrg_id(com_id);
			m1190Form.setEmp_sys_id(empSysId);
			
			if(sub.equals("updateGUSAUserProfile")){
				boolean isSuc=oBean.modfiyUserProfile(oDB);
				if(!isSuc){
					m1190Form.setMessage(" Password is wrong, unable to update your profile!");
				}
			}
			
			//load login user addres sinfo
			oBean.setLoginUserInfo(oDB);
			nextPage = "m1190GUSAUserProfile";
		}
		else if (sub.equals("layoutGUSAUserAddress")||sub.equals("updateGUSAUserAddress"))
		{
			m1190Form.setOrg_id(com_id);
			m1190Form.setEmp_sys_id(empSysId);
			if(sub.equals("updateGUSAUserAddress")){
				oBean.modfiyUserAddress(oDB);
			}
			//load login user addres sinfo
			oBean.setLoginUserInfo(oDB);
			
			// init states selection.
			String selectType="State";
			if("CANADA".equalsIgnoreCase(m1190Form.getShiptocountry()))
				selectType="CANADA_PROVINCE";
			List<Map<String, Object>> stateList = InitFormUtilBean.getSelectTypeDetailList(oDB, selectType);
			List<LabelValueBean> lvStateList = ListTool.convert2LabelValueList(stateList, 
				"SELECT_NAME",  "SELECT_ID", true);
			m1190Form.setUsaStateList(lvStateList);

			nextPage = "m1190GUSAUserAddress";
		}

		return nextPage;

	}
}
