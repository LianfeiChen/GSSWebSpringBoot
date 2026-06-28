package com.getac.gss.web.m3000.m3300;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.Map; 

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
 
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.LabelValueBean;

import com.fedex.ws.cnty.v5.CarrierCodeType;
import com.fedex.ws.cnty.v5.Notification;
import com.fedex.ws.cnty.v5.ValidatePostalReply;

import com.getac.gss.constants.USARMAShipPackage;
import com.getac.gss.service.logistics.PostalCodeValidation;
import com.getac.gss.service.rma.RMACreationBean;
import com.getac.gss.service.rma.RMAQueryBean;

import com.mitac.db.DBBean;
import com.mitac.mail.DownPage;
import com.mitac.struts.ActionFormEncoder;
import com.mitac.struts.MSSAction;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.ListTool;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;
import com.mitac.utils.Pair;
import com.mitac.utils.WebUtil;
 
import MSS.Query.InitFormUtilBean; 
import org.json.JSONObject;

/**
 * Create USA/Canada RMA action
 * @author LianFei
 *
 */

public class M3341RequestUpgradeAction extends MSSAction
{

	/**
	 *action process, main entrance of the Action 
	 */
	@Override
	public ActionForward processAction(ActionMapping mapping, ActionForm form, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException, MSSException, IOException 
	{
		String nextPage = null;

		M3341RequestUpgradeActionForm actionForm = (M3341RequestUpgradeActionForm) form;
		String method = actionForm.getMethod();
		nextPage = "m3341RequestUpgradeProduct";
		RMAQueryBean queryBean = new RMAQueryBean();
		HttpSession session = request.getSession(true);
		String emp_sys_id = (String) session.getAttribute("emp_sys_id");
		String com_sys_id = (String) session.getAttribute("com_sys_id"); 
		
		//decode action form, don't overwrite not empty fields
		new ActionFormEncoder().decodeActionForm(actionForm, actionForm.getFormEncode(), false);
		
		if ("layoutProduct".equals(method))
		{
			//Layout Product page
			 
		}
		else if ("layoutAddress".equals(method))
		{
			//show default ship address of the customer
			Map<String, Object> shipAddr = queryBean.getDefaultAddress(emp_sys_id, com_sys_id, "1", db);//queryBean.getOrgDefaultAddress(com_sys_id, "1", db);
			String country = NullTranslator.avoidNull((String) shipAddr.get("COUNTRY"));
			actionForm.setContactName((String) shipAddr.get("CONTACT_FIRNAME"));
			actionForm.setCompanyName((String) shipAddr.get("COMPANY_NAME"));
			actionForm.setCountry(country);
			actionForm.setAddress1((String) shipAddr.get("ADDRL1"));
			actionForm.setAddress2((String) shipAddr.get("ADDRL2"));
			actionForm.setCity((String) shipAddr.get("CITY"));
			actionForm.setState((String) shipAddr.get("STATE"));
			actionForm.setPostalcode((String) shipAddr.get("POSTCODE"));
			actionForm.setShipAddressId((String) shipAddr.get("ADDR_SYS_ID"));
			actionForm.setPhone((String) shipAddr.get("TELEPHONE"));
			actionForm.setEmail((String) shipAddr.get("E_MAIL"));
			//init country and state list
			List<Map<String, Object>> countryList = queryBean.getGUSARMACountry(db);
			List<LabelValueBean> lvCountryList = ListTool.convert2LabelValueList(countryList, 
				"COUNTRY", "COUNTRY", false);
			actionForm.setCountryList(lvCountryList);
			
			String selectType="State";
			if("CANADA".equalsIgnoreCase(actionForm.getCountry()))
				selectType="CANADA_PROVINCE";
			List<Map<String, Object>> stateList = InitFormUtilBean.getSelectTypeDetailList(db, selectType);
			List<LabelValueBean> lvStateList = ListTool.convert2LabelValueList(stateList, 
				"SELECT_NAME",  "SELECT_ID", true);
			actionForm.setStateList(lvStateList);
			nextPage = "m3341RequestUpgradeAddress";
		}
		 
		else if ("layoutShipment".equals(method))
		{
			//init shipServiceList 
			//get Gro Id by country
			String country=actionForm.getCountry();
			String groId =queryBean.getGroIdbyCountry(db,country);
			actionForm.setGroId(groId);//save GRO ID
			
			//check if serial number has premium service 
			List<Map<String, Object>> shipList = InitFormUtilBean.getSelectTypeDetailList(db, "USA_RMA_SHIP_BY");
			actionForm.setShipServiceList(shipList);
		 
			nextPage = "m3341RequestUpgradeShipment";
		}
		else if("layoutConfirmation".equals(method))
		{
			prepareConfirmInfo(actionForm,db, com_sys_id );
			nextPage = "m3341RequestUpgradeConfirmation";
		}
		else if("finishRMA".equals(method))
		{
			//create an RMA  
//			String   rmaId = new RMACreationBean().createRMA(db, actionForm, com_sys_id, emp_sys_id, request);
//			 
//			actionForm.setRmaId(rmaId);
			
			 
			// commit db, then send mail
			db.commit();
			// send autoemail
			sendRMAMail(db, actionForm, request);

			nextPage = "m3341RequestUpgradeSuccess";
		}
		 
		else if("getEmailContent".equals(method))
		{

			//get label labelFileId
//			Map<String, Object> rmaInfo = new RMAQueryBean().getRmaInfo(db, actionForm.getRmaId());
			 
			nextPage = "m3341RequestUpgradeSuccessMail";
		}
		else if("validatePostalCode".equals(method))
		{
			//Ajax calling to validate postcode
			validatePostalCode(actionForm,db, response);
			return null;
		}
		else if("getStateList".equals(method))
		{
			String selectType="State";
			if("CANADA".equalsIgnoreCase(actionForm.getCountry()))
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
		//encode
		String msg = actionForm.getMessage();
		actionForm.setMessage(null);//not encode message
		String encode=new ActionFormEncoder().encodeActionForm(actionForm,"formEncode");
		actionForm.setFormEncode(encode);
		actionForm.setMessage(msg);
		
		return mapping.findForward(nextPage);
	}
	
	/**
	 * for send Email, we don't need to check login
	 */
	@Override
	public boolean checkLogin(ActionForm form)
	{
		M3341RequestUpgradeActionForm m3340Form = (M3341RequestUpgradeActionForm)form;
		if("getEmailContent".equalsIgnoreCase(m3340Form.getMethod()))
			return false;
		
		return true;
	}
 
	
	/**
	 * prepare confirmation page information 
	 * @param actionForm
	 * @param db
	 * @throws SQLException
	 */
	private void prepareConfirmInfo(M3341RequestUpgradeActionForm actionForm, DBBean db,String customerSysId) throws SQLException
	{
 
		//${m3341RequestUpgradeForm.stateName}
		String state = actionForm.getState();
		Map<String, Object> selectMap = InitFormUtilBean.getSelectTypeItem(db, "State", state, null);
		if(null!=selectMap)
			state = (String) selectMap.get("SELECT_NAME");
		actionForm.setStateName(state);
		
 
		
		//${m3341RequestUpgradeForm.shipServiceInfo}  
		String shipService = actionForm.getShipService();
		String groId = actionForm.getGroId();
		String currencyId = actionForm.getCurrencyId();
		Pair<String,Double> shipServiceInfo 
			= new RMAQueryBean().getShipServiceInfo(db, shipService,null,currencyId, groId,customerSysId );

		double nTotal = 0;
		if(null!=shipServiceInfo)
		{
			shipService = shipServiceInfo.getLeft();
			Double shipFee = shipServiceInfo.getRight();
			if(null!=shipFee)
				nTotal += shipFee;
		}
		 
		
		actionForm.setShipServiceInfo(shipService);
		
		//${m3341RequestUpgradeForm.packagingInfo}
		USARMAShipPackage shiPackage = new RMACreationBean().getShipPackage(
			actionForm.getSelfPackaging(), actionForm.getScheduledPickup());
		Map<String, Object> packageInfo = InitFormUtilBean.getSelectTypeItem(db, 
			"USA_RMA_SHIP_PACKAGE", shiPackage.toString(), null);
		String packInfo = null==packageInfo?"":NullTranslator.avoidNull(packageInfo.get("SELECT_NAME"));
		actionForm.setPackagingInfo(packInfo);
		
		//${m3341RequestUpgradeForm.quoteInfo}
	 
		//${m3341RequestUpgradeForm.totalFee}
		if(nTotal>0)
			actionForm.setTotalFee("USD " +nTotal);
	}
 
	
	/**
	 * validate postal code against state/city
	 * @param form
	 * @throws SQLException 
	 * @throws IOException 
	 */
	private void validatePostalCode(M3341RequestUpgradeActionForm form, DBBean db,HttpServletResponse response) 
		throws SQLException, IOException
	{
		//get country, then convert it to country code
		String country=form.getCountry();
		String countryCode=new RMAQueryBean().getCountryCode(db, country);
		String city = form.getCity();
		String postcode = form.getPostalcode();
		String state = form.getState();
		PostalCodeValidation validation = new PostalCodeValidation();
		Map<String,Object> addrMap = JavaLangUtil.buildMap("AREA_ABBR_NAME",countryCode,
			"CITY",city,
			"STATE",state,
			"POSTCODE",postcode);
		ValidatePostalReply reply = validation.validateAddress(addrMap, CarrierCodeType.FDXG);
		JSONObject root=new JSONObject();
        if(validation.isResponseOk(reply.getHighestSeverity())){
			root.put("success", true);
			
        	
        } else{
			root.put("success", false);
			String msg="";
			for(Notification note:reply.getNotifications())
			{
				msg += note.getMessage()+"<br/>";
			}
			root.put("message", msg);
		}
		this.outputJson(root, response);
		
	}
	 
 
	/**
	 * send auto email to customer and TPM Admin 
	 * @param db
	 * @param actionForm
	 * @param request
	 */
	private void sendRMAMail(DBBean db, M3341RequestUpgradeActionForm actionForm, HttpServletRequest request)  
	{
        String rma_Line_sys_id=actionForm.getRmaId();
        String funcId = "M3340_APPROVED_GUSA_RMA";
		 
		
		String url = "/MSS/sendMailAction.do?method=sendMail&funcId=" + funcId 
			+ "&lang=en"  
			+ "&RMA_LINE_SYS_ID="+ rma_Line_sys_id;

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

	
 
 
 
}
