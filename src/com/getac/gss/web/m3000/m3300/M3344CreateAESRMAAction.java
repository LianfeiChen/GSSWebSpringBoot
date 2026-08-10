package com.getac.gss.web.m3000.m3300;

import java.io.IOException;
import java.sql.SQLException;
import java.util.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.xml.bind.JAXBException;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.util.LabelValueBean;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.getac.gss.constants.USARMAShipPackage;
import com.getac.gss.service.paypal.PaypalHelper;
import com.getac.gss.service.rma.RMACreationBean;
import com.getac.gss.service.rma.RMAQueryBean;
import com.getac.gss.web.GSSBaseController;
import com.mitac.db.DBBean;
import com.mitac.struts.ActionFormEncoder;
import com.mitac.struts.GSSActionForm;
import com.mitac.utils.*;

import MSS.M3000.M3300.M3347Bean;
import MSS.Query.InitFormUtilBean;
import MSS.Query.UnitWarrantyInfoBean;
import MSS.Query.M3300.getRMAInfoBean;
import org.json.JSONObject;

/**
 * Create USA/Canada RMA action
 * @author LianFei
 *
 */
@Controller
public class M3344CreateAESRMAAction extends GSSBaseController
{
	private final String AES_DEFAULT_SHIP_SERVICE="FEDEX_GROUND";
	private final String GVS_ORG_ID=new ConfigSet().getConfig("GVS_SYS_ID");
	private final Map<String, Object> m3344Map = JavaLangUtil.buildMap(
			"m3344CreateAESRMAProduct", "/GUSAWeb/web/pages/M3344CreateAESRMAProduct",
			"m3344CreateAESRMAProblem", "/GUSAWeb/web/pages/M3344CreateAESRMAProblem",
			"m3344CreateAESRMAAddress", "/GUSAWeb/web/pages/M3344CreateAESRMAAddress",
			"m3344CreateAESRMAConfirmation", "/GUSAWeb/web/pages/M3344CreateAESRMAConfirmation",
			"m3344CreateAESRMASuccess", "/GUSAWeb/web/pages/M3344CreateAESRMASuccess",
			"m3344CreateAESRMASuccessMail", "/M3000/M3300/M3344CreateAESRMASuccessMail"
	);

	@RequestMapping(value = {"/m3344CreateAESRMAAction", "/m3344CreateAESRMAAction.do"}, method = { RequestMethod.POST, RequestMethod.GET })
	public String execute(@ModelAttribute("m3344CreateAESRMAForm") M3344CreateAESRMAActionForm form, HttpServletRequest request,
			HttpServletResponse response, Model model) {
		String fw = super.execute(form, request, response);
		model.addAttribute("m3344CreateAESRMAForm", form);
		Object mapFw = m3344Map.get(fw);
		return null != mapFw ? mapFw.toString() : fw;
	}

	/**
	 * for send Email, we don't need to check login
	 */
	@Override
	public boolean checkLogin(ActionForm form)
	{
		M3344CreateAESRMAActionForm m3344Form = (M3344CreateAESRMAActionForm)form;
        return !"getEmailContent".equalsIgnoreCase(m3344Form.getMethod());
    }

	/**
	 * throw error message when sn was not found
	 * @param actionForm
	 * @param nextPage
	 * @return
	 */
	@SuppressWarnings("unused")
	private String throwError(M3344CreateAESRMAActionForm actionForm, String nextPage
		, HttpSession session )
	{
		String needSystemSn = actionForm.getNeedSystemSN();
		actionForm.setMessage("<span>The serial number you entered was not found.</span><br/>"
			+ ("Y".equals(needSystemSn)? "<span>Please input its DVR serial number if it is a component of a Video Solution. Or </span>":"")
			+ "<span>contact Getac Help Desk at "+new ConfigSet().getConfig("GVS_SERVICE_CONTACT")+"  to submit the RMA.</span>",
			GSSActionForm.ERROR_MESSAGE);
		//clear systemSn action
		actionForm.setSystemSn("");
		return nextPage;
	}
	
	/**
	 * prepare confirmation page information 
	 * @param actionForm
	 * @param db
	 * @throws SQLException
	 */
	private void prepareConfirmInfo(M3344CreateAESRMAActionForm actionForm, DBBean db) throws SQLException
	{
		//get item name
		String vrItemId = actionForm.getChosenVRItemId();
		String sql = "select item_name from  VERETOS_ITEM_CATEGORIES  where VERETOS_ITEM_ID=:VR_ITEM_ID";
		Map<String, Object> params = JavaLangUtil.buildMap("VR_ITEM_ID", vrItemId);
		List<Map<String, Object>> list = db.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isNotEmpty(list))
			actionForm.setItemName(NullTranslator.avoidNull(list.get(0).get("ITEM_NAME")));
		//get state name
		String state = actionForm.getState();
		Map<String, Object> selectMap = InitFormUtilBean.getSelectTypeItem(db, "State", state, null);
		if(null!=selectMap)
			state = (String) selectMap.get("SELECT_NAME");
		else
		{
			selectMap = InitFormUtilBean.getSelectTypeItem(db, "CANADA_PROVINCE", state, null);
			if(null!=selectMap)
				state = (String) selectMap.get("SELECT_NAME");
		}
		actionForm.setStateName(state);
		//set quote price if oow
		if("1".equals(actionForm.getWarrantyId())) {
			String problemCode = actionForm.getProblemCode();
			
			Map<String, Object> rec = new RMAQueryBean().getVideoOOWPriceItem(db, problemCode, vrItemId);
			if(null!=rec)
				actionForm.setTotalPrice(NullTranslator.avoidNull(rec.get("PRICE")));
		}
	}
 
	/**
	 *action process, main entrance of the Action 
	 */
	@Override
	public String processAction(ActionForm oform, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException, MSSException, IOException
	{
		M3344CreateAESRMAActionForm form = (M3344CreateAESRMAActionForm) oform;
		String method = form.getMethod();
        String nextPage = "m3344CreateAESRMAProduct";
		RMAQueryBean queryBean = new RMAQueryBean();
		HttpSession session = request.getSession(true);
		String emp_sys_id = (String) session.getAttribute("emp_sys_id");
		String com_sys_id = (String) session.getAttribute("com_sys_id"); 
//		String orgCountry = (String) session.getAttribute("org_country");
//		boolean isApprove = true;
//		if ("USA".equals(orgCountry) || "CANADA".equals(orgCountry)){
//			isApprove = false;
//		}
//		
		//decode action form, don't overwrite not empty fields
		String systemSn = NullTranslator.avoidNull(form.getSystemSn()).toUpperCase().trim();
		new ActionFormEncoder().decodeActionForm(form, form.getFormEncode(), false);
		
		if ("layoutProduct".equals(method))
		{
			//Layout Product page
			//get SN
			String sn = NullTranslator.avoidNull(form.getSn()).toUpperCase().trim();
			
			if(!sn.isEmpty())
			{
				//check if it is already applied RMA
				M3347Bean m3347Bean = new M3347Bean(db);
	            Vector<Hashtable<String, Object>> duplicatedRMA = m3347Bean.isDuplicatedRMAApply(db, com_sys_id, sn);
	            if (null != duplicatedRMA) {
	                String rmaNo = (String) ( duplicatedRMA.get(0)).get("RMA_LINE_SYS_ID");

	                String msg="<font color=red size=+1> Error: <br> CANNOT create RMA again "
	                        + "because RMA [" + rmaNo + "] was already created for SERIAL NUMBER [" + sn + "]</font>";
	                form.setMessage(msg);
	            }
	            else {
	            	//Check if the user returns the bad device to the Getac service team team
					//If the customer does not send the bad device to Getac service team, 
					//the customer is not allowed to continue to apply for the new RMA
					List <Map<String,Object>> isReturnBadDevice = queryBean.checkIsReturnBadDevice(db, sn);
					//If the set is not empty,This indicates that the customer has a bad device that was not sent to the getac service center.
					//Otherwise the user can continue to apply for RMA 
					if(isReturnBadDevice!=null){
						String msg = "You have applied for RMA("+NullTranslator.avoidNull(isReturnBadDevice.get(0).get("RMA_LINE_SYS_ID"))+") once, "
								+ "and Getac service center has sent you the Good device, "
								+ "but you have not sent back the bad device to Getac service center yet. "
								+ "Please send back the bad device to Getac service center, thank you.";
						form.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
						form.setAvailableItems(null);
						return nextPage;
					}
					//search SN
	            	//get swap original sn
	    			UnitWarrantyInfoBean warrantyBean = new UnitWarrantyInfoBean();
                    // sn = warrantyBean.getOriginSn(db,sn);
		            if(systemSn.isEmpty())
		            {
		            	//get VR info by sn, and get its system sn if there
		            	Map<String,Object> vrItemInfo=queryBean.getVRItemInfo(db, sn);
		            	// systemSn = sn;
		            	if(null!=vrItemInfo)
		            	{
		            		systemSn = NullTranslator.avoidNull(vrItemInfo.get("SYSTEM_SN"));
		            	}
		            	else {
		            		form.setNeedSystemSN("Y");
			            		return throwError(  form,   nextPage, session );
		            	}
		            	
		            	//get warranty expiry date
						warrantyBean.setIsVideo(true);
						Date expiryDate=warrantyBean.getExpiryDate(sn, db,"VIDEO");
						if(null==expiryDate)
						{
							//then calc warranty by systemSn
							if(!systemSn.equals(sn)) {
								expiryDate=warrantyBean.getExpiryDate(systemSn, db,"VIDEO");
							}
							if(null==expiryDate) {
								form.setNeedSystemSN("Y");
								return throwError(  form,   nextPage, session );
							}
						}
						
						if(expiryDate.before(new Date()))
						{
							form.setWarranty("Out of Warranty");
							form.setWarrantyId("1");
							form.setWarrantyExpiryDate(expiryDate);
//							//out of warranty
//							String msg="Error: <br> CANNOT create Advance Exchange RMA for "
//								+ "	this SERIAL NUMBER [" + sn + "] "
//		                        + "because it is out of warranty. Please contact Getac Video Solutions sales team to place order.";
//							form.setSystemSn("");
//			                form.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
						}
//						else
//						{
							//in warranty, search its items
	            			form.setAvailableItems(Collections.singletonList(vrItemInfo));
//						}
		            }
		            else {
		            	//search by systemSn
		            	warrantyBean.setIsVideo(true);
						Date expiryDate=warrantyBean.getExpiryDate(systemSn, db,"VIDEO");
						if(null==expiryDate)
							return throwError(  form,   nextPage, session );
						if(expiryDate.before(new Date()))
						{
							form.setWarranty("Out of Warranty");
							form.setWarrantyId("1");
							form.setWarrantyExpiryDate(expiryDate);
							
//							//out of warranty
//							String msg="Error: <br> CANNOT create Advance Exchange RMA for "
//								+ "	this SERIAL NUMBER [" + sn + "] "
//		                        + "because it is out of warranty. Please contact Getac Video Solutions sales team to place order.";
//			                form.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
						}
//						else {
							List<Map<String, Object>> list = queryBean.getSoldVRItems(db, systemSn, null,   sn);
							form.setAvailableItems(list);
//						}
		            }
	            }
			}
		}
		else if("layoutProblem".equals(method)) {
			//layout problem page
			
			//get problem list
			List<Map<String, Object>> problemList = queryBean.getVideoProblemList(db, form.getChosenVRItemId());
			List<LabelValueBean> lvProblemList = ListTool.convert2LabelValueList(problemList, "SYMTOM_NAME", "SYMPTOM_CODE", true);
			form.setProblemList(lvProblemList);
			
			nextPage = "m3344CreateAESRMAProblem";
		}
		else if ("layoutAddress".equals(method))
		{
			//show default ship address of the customer
			Map<String, Object> shipAddr = queryBean.getDefaultAddress(emp_sys_id, com_sys_id, "1", db);//queryBean.getOrgDefaultAddress(com_sys_id, "1", db);
			String country = NullTranslator.avoidNull((String) shipAddr.get("COUNTRY"));
			form.setContactName((String) shipAddr.get("CONTACT_FIRNAME"));
			form.setCompanyName((String) shipAddr.get("COMPANY_NAME"));
			form.setCountry(country);
			form.setAddress1((String) shipAddr.get("ADDRL1"));
			form.setAddress2((String) shipAddr.get("ADDRL2"));
			form.setCity((String) shipAddr.get("CITY"));
			form.setState((String) shipAddr.get("STATE"));
			form.setPostalcode((String) shipAddr.get("POSTCODE"));
			form.setShipAddressId((String) shipAddr.get("ADDR_SYS_ID"));
			form.setPhone((String) shipAddr.get("TELEPHONE"));
			form.setEmail((String) shipAddr.get("E_MAIL"));
			//init country and state list
			List<Map<String, Object>> countryList = queryBean.getGUSARMACountry(db,true);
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
			nextPage = "m3344CreateAESRMAAddress";
		}
		 
		else if("layoutConfirmation".equals(method))
		{
			prepareConfirmInfo(form,db );
			nextPage = "m3344CreateAESRMAConfirmation";
		}
		else if("finishRMA".equals(method))
		{
			//create an RMA if not created yet
			RMACreationBean createBean=new RMACreationBean();
			String rmaId = form.getRmaId();
			String totalFee=form.getTotalPrice();
			if(StringUtils.isEmpty(rmaId)) {
				String rmaType="AES_SWAP";
				String iow="0";
				if(StringUtils.isNotEmpty(totalFee) ) {
					iow="1";
					rmaType = queryBean.isRepairableVideoProduct(db, form.getChosenVRItemId())?"VIDEO_REPAIR":"VIDEO_SWAP";
				}
				rmaId  = createBean.createVideoRMA(db,form, com_sys_id, emp_sys_id, request, rmaType,iow);
			}
			//navigate to payment if there's any payment
			if(StringUtils.isNotEmpty(totalFee) )
			{
				String encode=new ActionFormEncoder().encodeActionForm(form,"formEncode");
				//save encode to session
				session.setAttribute("m3344Encode", encode);
				System.out.println("start m3344Encode="+encode);
				
				//pay by credit card
				// disable rma status first
				createBean.toggleRMAStatus(db, rmaId, false, null, null, null,null);
				//go to paypal to pay the fee
				nextPage = placeOrder(form,rmaId,db, request, response,GVS_ORG_ID);
				if(null==nextPage)//successfull
					return null;
				else
					//failed, so disable RMA
					createBean.toggleRMAStatus(db, rmaId, false, null, null, null,null);
			}
			else
			{
				//No need to pay by credit card, call fedex logistics WS to create leg
				nextPage=rmaPostAction(request, form,db, rmaId,emp_sys_id,"");
			}
		}
		else if("getEmailContent".equals(method))
		{
            //get reqType
            String rmaId=form.getRmaId();
            Map<String, Object> rmaDetail = queryBean.getRMADetail(db, rmaId);
            if(null!=rmaDetail) {
                String rmaType = (String)rmaDetail.get("REQ_TYPE");
                form.setRmaType(rmaType);
            }
            //get tpm address
            Map<String, Object> recipientAddr = getTpmAddress(rmaId,db);
            form.setTpmAddress(recipientAddr);
            nextPage = "m3344CreateAESRMASuccessMail";
		}
		else if("getProblemList".equals(method))
		{
			JSONObject root=new JSONObject();
			List<Map<String, Object>> problemList = queryBean.getVideoProblemList(db, form.getChosenVRItemId());
			root.put("success", true);
			root.put("problemList", problemList);
			this.outputJson(root, response);			
			return null;
		}
		else if("paySuccess".equals(method))
		{
			nextPage = processPaypalSuccess(request,form,db, emp_sys_id, GVS_ORG_ID);
		}
		else if("payFailure".equals(method))
		{
			//customer cancelled the payment, go back to previous page
			String encode =(String)session.getAttribute("m3344Encode");
			System.out.println("failure m3344Encode="+encode);
			new ActionFormEncoder().decodeActionForm(form, encode, false);
			//disable RMA
			new RMACreationBean().toggleRMAStatus(db, form.getRmaId(), false, null, null,
				null,null);
			nextPage = "m3344CreateAESRMAConfirmation";
		}		
		 
		//encode
		String msg = form.getMessage();
		form.setMessage(null);//not encode message
		String encode=new ActionFormEncoder().encodeActionForm(form,"formEncode");
		form.setFormEncode(encode);
		form.setMessage(msg);
		
		return nextPage;
	}
	
	/**
	 * use Paypal to charge customer
	 * @param form
	 * @param rmaId
	 * @param db
	 * @param request
	 * @param response
	 * @return next page if failed. null if successfully call the PayPal API
	 * @throws SQLException
     */
	@SuppressWarnings("unused")
	private String placeOrder(M3344CreateAESRMAActionForm form,String rmaId, DBBean db,
		HttpServletRequest request, HttpServletResponse response,String groId ) throws SQLException {
		String nextPage;

		//get fee
		List<Double> feeList = new ArrayList<>();
		List<String> itemList = new ArrayList<>();

		//get oow quote name and fee
		Double oowPrice;
		String problemCode = form.getProblemCode();//.getPrimaryFaultArea();
		String warrantyId = form.getWarrantyId();
		if(StringUtils.isNotBlank(problemCode) && "1".equals(warrantyId))
		{
			Map<String, Object> priceItem = new RMAQueryBean().getVideoOOWPriceItem(db, problemCode, form.getChosenVRItemId());
			if(null!=priceItem)
			{
				oowPrice =  JavaLangUtil.parseDouble(priceItem.get("PRICE")+"");
				if(null!=oowPrice)
				{
					feeList.add(oowPrice);
					itemList.add("RMA Service Fee");
				}
			}
		}
		 
		//String groId =new RMAQueryBean().getRMAGroId(db, rmaId);
		PaypalHelper paypal = new PaypalHelper(groId);
		
		String webRoot = WebUtil.getModuleUrl(request);
//		if(webRoot.contains("localhost:8080"))//debug
//			webRoot = webRoot.replaceAll("localhost:8080", "gsstest.getac.com:8080");
		String returnURL = webRoot+"/m3344CreateAESRMAAction.do?method=paySuccess&rmaId="+rmaId;
		String cancelURL = webRoot+"/m3344CreateAESRMAAction.do?method=payFailure&rmaId="+rmaId;
		
		double [] aAmount = ArrayUtils.toPrimitive(feeList.toArray(new Double[0]));
		String [] aItemName = itemList.toArray(new String[0]);
		String currencyName = "USD";
		Map<String,Object> nvp = paypal.CallShortcutExpressCheckout (aAmount,"RMA "+ rmaId,aItemName,  
			currencyName,PaypalHelper.PAYMENT_TYPE, returnURL, cancelURL );
		String strAck = nvp.get("ACK").toString();
		if(strAck !=null && (strAck.equals("Success") || strAck.equals("SuccessWithWarning")))
		{
			String token = nvp.get("TOKEN").toString();
			// Redirect to paypal.com
			paypal.RedirectURL( token, response);
			return null;
		}
		else
		{  
			// Display a user friendly Error on the page using any of the following error information returned by PayPal
//			String ErrorCode = nvp.get("L_ERRORCODE0").toString();
			String ErrorShortMsg = nvp.get("L_SHORTMESSAGE0").toString();
			String ErrorLongMsg = nvp.get("L_LONGMESSAGE0").toString();
//			String ErrorSeverityCode = nvp.get("L_SEVERITYCODE0").toString();
			form.setMessage("<br>Paypal Error Summary: "+ErrorShortMsg+"<br/>"
							+"Detail: "+ErrorLongMsg, GSSActionForm.ERROR_MESSAGE);
			nextPage = "m3344CreateAESRMAFailure";
		}
		return nextPage;
	}
	/**
	 * Paypal direct page when pay request is successful.
	 * GSSWeb will send a confirmation message to complete payment
	 * if confirm successfully, create logistics and direct to m3344CreateRMASuccess
	 * else direct to m3344CreateRMAFailure
	 * @param request
	 * @param form
	 * @return next page
	 * @throws SQLException 
	 */
	private String  processPaypalSuccess(HttpServletRequest request, M3344CreateAESRMAActionForm form,
		DBBean db, String empSysId,String groId ) 
		throws SQLException 
	{
		//get groId
		//decode
		HttpSession session = request.getSession(true);
		String encode =(String)session.getAttribute("m3344Encode");
		new ActionFormEncoder().decodeActionForm(form, encode, false);
		
		PaypalHelper paypal = new PaypalHelper(groId);
		String token = request.getParameter("token");
		String payerId = request.getParameter("PayerID");
		Map<String, Object> nvp = paypal.GetExpressCheckoutDetails(token);
		
		RMACreationBean rmaCreationBean = new RMACreationBean();
		
		//then call DoExpressCheckOut
		String paymentAmount=(String)nvp.get("AMT");
		String currencyCodeType=(String)nvp.get("CURRENCYCODE");
		//out.println("Currency="+currencyCodeType+",<br>Amount="+paymentAmount);
		String serverName =  request.getServerName();
		Map<String, Object> nvp2 = paypal.ConfirmPayment( paymentAmount,  
			token, currencyCodeType,   PaypalHelper.PAYMENT_TYPE,  payerId,   serverName);
		if(null!=nvp2)
			nvp = nvp2;

		String strAck = NullTranslator.avoidNull(nvp.get("ACK")); 
		if(!(strAck.equals("Success") || strAck.equals("SuccessWithWarning")))
		{
			//disable RMA
			rmaCreationBean.toggleRMAStatus(db, form.getRmaId(), false, null,null, null,null);
			//go back to confirmation page
			String msg = NullTranslator.avoidNull(nvp.get("L_LONGMESSAGE0"));
			if(!msg.isEmpty()){
				msg = "PayPal Error: "+msg;
			}
			form.setMessage( msg, GSSActionForm.ERROR_MESSAGE);
			return   "m3344CreateAESRMAConfirmation";
		}
		//get transaction id
		String paypalTransactionId =  NullTranslator.avoidNull(nvp.get("PAYMENTINFO_0_TRANSACTIONID"));
		
		form.setMessage("Thank you for your payment!", GSSActionForm.SUCCESS_MESSAGE);
		return rmaPostAction(request, form,db, form.getRmaId(),empSysId,paypalTransactionId);
	}
	/**
	 * get TPM Address of an RMA
	 * @param rmaId
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	private Map<String,Object> getTpmAddress(String rmaId, DBBean db) throws SQLException
	{
		getRMAInfoBean rmaBean = new getRMAInfoBean();
		rmaBean.setRmaBatchSysId(rmaId);
		Hashtable<String, Object>[] rmaInfo = rmaBean.getRMAInfo(db);
		if(rmaInfo==null)
			return null;
		String depotAddressId = (String)rmaInfo[0].get("DEPOT_SYS_ID");
        return new RMAQueryBean().getOrgDefaultAddress(depotAddressId, "1", db);
	}
	/**
	 * process rma creation post action, return the next page
	 * @param request
	 * @param form
	 * @param db
	 * @param rmaId
	 * @param emp_sys_id
	 * @param paypalTransactionId : optional. 
	 * @return next page
	 * @throws SQLException
	 * @throws MSSException
	 * @throws IOException
	 * @throws JAXBException
	 */
	private String rmaPostAction(HttpServletRequest request, M3344CreateAESRMAActionForm form, DBBean db,String rmaId, 
			String emp_sys_id,  String paypalTransactionId) 
		throws SQLException
	{
		RMACreationBean rmaCreationBean = new RMACreationBean();
		
		//approve RMA
		rmaCreationBean.toggleRMAStatus(db, rmaId, true, "", 
				0, AES_DEFAULT_SHIP_SERVICE, USARMAShipPackage.NO_OWN_PACKAGE, true);		

		//get recipient address (tpm address)
		Map<String, Object> recipientAddr = getTpmAddress(form.getRmaId(),db);
		form.setTpmAddress(recipientAddr);
		
		//create quote for pay by PO
		String totalFee=form.getTotalPrice();
		if(StringUtils.isNotEmpty(totalFee))
		{
			createQuote(db,   form,  paypalTransactionId,  emp_sys_id);
		}
		 
		form.setRmaId(rmaId);
		form.setIsApprove(true);
		
		// commit db, then send mail
		db.commit();

		//get reqType
		Map<String, Object> rmaDetail = new RMAQueryBean().getRMADetail(db, rmaId);
        String rmaTypeDesc="";
		if(null!=rmaDetail) {
			String rmaType = (String)rmaDetail.get("REQ_TYPE");
			form.setRmaType(rmaType);
            rmaTypeDesc = (String)rmaDetail.get("RMA_TYPE");
            if("5".equals(rmaType))
                rmaTypeDesc="Advanced Exchange";
		}
        // send autoemail
        sendRMAMail( form, request, rmaTypeDesc);


        return "m3344CreateAESRMASuccess";
	} 
	/**
	 * create RMA Quote data if customer has paid
	 * @param db
	 * @param form
	 * @param paypalTransactionId
	 * @param empSysId
	 * @throws SQLException
	 */
	private void createQuote(DBBean db, M3344CreateAESRMAActionForm form,String paypalTransactionId, String empSysId )
		throws SQLException
	{
		final String USD_CURRENCY_ID = "2";
		Double shipFee= 0.0;
		//get quotefee
		Double oowPrice=0.0;
		String problemPriceId="";
		String problemCode = form.getProblemCode();
		String warrantyId = form.getWarrantyId();
		if(StringUtils.isNotBlank(problemCode) && "1".equals(warrantyId))
		{ 
			Map<String, Object> priceItem = new RMAQueryBean().getVideoOOWPriceItem(db, problemCode, form.getChosenVRItemId());
			if(null!=priceItem)
			{
				oowPrice =  JavaLangUtil.parseDouble(priceItem.get("PRICE")+"");
				problemPriceId = NullTranslator.avoidNull( priceItem.get("PROBLEM_ID"));
				if(null==oowPrice)
					oowPrice=0.0;
			}
		}
		 
		RMACreationBean creationBean=new RMACreationBean();
		double vatRate = 0.0;
//		String currencyId = new SelectTypeUtil(db).getSelectIdByName("currency", PaypalHelper.DEFAULT_CURRENCY_CODE);
		creationBean.createQuote(db, form.getRmaId(), AES_DEFAULT_SHIP_SERVICE, problemPriceId, shipFee, oowPrice,
			USD_CURRENCY_ID, vatRate, paypalTransactionId,"", "", empSysId,false);
	}
	/**
	 * send auto email to customer and TPM Admin 
	 * @param actionForm
	 * @param request
	 */
	private void sendRMAMail(  M3344CreateAESRMAActionForm actionForm, HttpServletRequest request, String rmaTypeDesc)
	{
        String rma_Line_sys_id=actionForm.getRmaId();
        String funcId ;
		if(!actionForm.getIsApprove()){
			funcId = "M3344_REGISTERED_GUSA_AES_RMA";
		}else{
			funcId = "M3344_APPROVED_GUSA_AES_RMA";
		}
		
        Map<String, Object> params = JavaLangUtil.buildMap("rmaType", rmaTypeDesc,
            "RMA_LINE_SYS_ID", rma_Line_sys_id,
            "SN", actionForm.getSn());
        WebUtil.sendMail(funcId, "en", params, request);
	}
}
