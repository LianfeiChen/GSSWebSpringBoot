package com.getac.gss.web.misc;

 
import java.io.IOException;
 
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.xml.bind.JAXBException;
 
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.LabelValueBean;

import com.getac.gss.service.rma.RMAQueryBean;
import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;
import com.mitac.utils.ListTool;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;
import MSS.Query.InitFormUtilBean;
import org.json.JSONObject;

/**
 * Create USA/Canada RMA action
 * @author LianFei
 *
 */
public class CommonAddressAction extends MSSAction
{
	/**
	 * for send Email, we don't need to check login
	 */
	@Override
	public boolean checkLogin(ActionForm form)
	{
		CommonAddressActionForm actionForm = (CommonAddressActionForm)form;
		String method = actionForm.getMethod();
		if("getEmailContent".equalsIgnoreCase(method)||
				"getStateList".equalsIgnoreCase(method)||
				"getProblemList".equalsIgnoreCase(method)||
				"validatePostalCode".equalsIgnoreCase(method))
			return false;
		
		return true;
	}
	
 
	/**
	 *action process, main entrance of the Action 
	 * @throws JAXBException 
	 */
	@Override
	public ActionForward processAction(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException, MSSException, IOException, JAXBException 
	{
		String nextPage = null;

		CommonAddressActionForm form = (CommonAddressActionForm) actionForm;
		String method = form.getMethod();
		nextPage = "commonAddress";
		RMAQueryBean queryBean = new RMAQueryBean();
		HttpSession session = request.getSession(true);
		String emp_sys_id = (String) session.getAttribute("emp_sys_id");
		String com_sys_id = (String) session.getAttribute("com_sys_id");
		
		if ("layoutAddress".equals(method))
		{
			//show default ship address of the customer
			
			Map<String, Object> shipAddr = queryBean.getDefaultAddress(emp_sys_id, com_sys_id, "1", db);
			request.setAttribute("addressMap", shipAddr);
			//queryBean.getOrgDefaultAddress(com_sys_id, "1", db);
			String country = NullTranslator.avoidNull((String) shipAddr.get("COUNTRY"));
		
			//init country and state list
			List<Map<String, Object>> countryList = queryBean.getGRORMACountry(db,country);
			List<LabelValueBean> lvCountryList = ListTool.convert2LabelValueList(countryList, 
				"COUNTRY", "COUNTRY", false);
			form.setCountryList(lvCountryList);
			
			String selectType="State";
			if("CANADA".equalsIgnoreCase(form.getCountry()))
				selectType="CANADA_PROVINCE";
			List<Map<String, Object>> stateList = InitFormUtilBean.getSelectTypeDetailList(db, selectType);
			List<LabelValueBean> lvStateList = ListTool.convert2LabelValueList(stateList, 
				"SELECT_NAME",  "SELECT_ID", true);
			form.setStateList(lvStateList);
			nextPage = "commonAddress";
		}
		 
		else if("getStateList".equals(method))
		{
			String selectType="State";
			if("CANADA".equalsIgnoreCase(form.getCountry()))
				selectType="CANADA_PROVINCE";
			List<Map<String, Object>> stateList = InitFormUtilBean.getSelectTypeDetailList(db, selectType);
			List<LabelValueBean> lvStateList = ListTool.convert2LabelValueList(stateList, 
				"SELECT_NAME",  "SELECT_ID", true);
			JSONObject root=new JSONObject();
			root.put("success", true);
			root.put("stateList", lvStateList);
			this.outputJson(root, response);			
			return null;
		}
		 
		return mapping.findForward(nextPage);
	}
}
