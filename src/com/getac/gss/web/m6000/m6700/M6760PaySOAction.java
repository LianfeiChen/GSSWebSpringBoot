/**
 * 
 */
package com.getac.gss.web.m6000.m6700;

import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.getac.gss.constants.PaymentType;
import com.getac.gss.service.paypal.Address;
import com.getac.gss.service.paypal.PayPalItem;
import com.mitac.utils.*;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.ActionForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.getac.gss.constants.AddressType;
import com.getac.gss.service.eshop.SOPaymentBean;
import com.getac.gss.service.paypal.PaypalSDKHelper;
import com.getac.gss.service.rma.AddressBean;
import com.getac.gss.service.rma.RMAQueryBean;
import com.getac.gss.web.GSSBaseController;
import com.mitac.db.DBBean;
import com.mitac.mail.DownPage;
import com.mitac.struts.GSSActionForm;
import com.mitac.utils.JavaLangUtil;

import static com.mitac.utils.NullTranslator.avoidNull;

/**
 * @author LianFei
 *
 */
@SuppressWarnings("unused")
@Controller
public class M6760PaySOAction extends GSSBaseController
{
	private final Map<String, Object> m6760Map = JavaLangUtil.buildMap(
			"m6760ReviewOrder", "/M6000/M6700/M6760ReviewOrder.jsp",
			"m6760ReviewVideoOrder", "/M6000/M6700/M6760ReviewVideoOrder.jsp",
			"m6760ReviewQuote", "/M6000/M6700/M6760ReviewQuote.jsp",
			"m6760PaySuccess", "/M6000/M6700/M6760PaySuccess.jsp",
			"m6760ReviewRequote", "/M6000/M6700/M6760ReviewRequote.jsp",
			"m6760ReviewDirectShipOrder", "/M6000/M6700/M6760ReviewDirectShipOrder.jsp"
	);

	/**
	 * Controller entry point for M6760 Pay SO Action
	 */
	@RequestMapping(value = {"/m6760PaySOAction", "/m6760PaySOAction.do"}, method = { RequestMethod.POST, RequestMethod.GET })
	public String execute(@ModelAttribute("m6760PaySOActionForm") M6760PaySOActionForm form, HttpServletRequest request,
						  HttpServletResponse response, Model model) {
		String fw = super.execute(form, request, response);
		model.addAttribute("m6760PaySOActionForm", form);
		Object mapFw = m6760Map.get(fw);
		return null != mapFw ? mapFw.toString() : fw;
	}
	//set request detail in actionForm
	@SuppressWarnings("unused")
	private void setRequestDetail(M6760PaySOActionForm form, SOPaymentBean paymentBean , DBBean db)
		throws MSSException, SQLException
	{
		form.setToday(new Date());
		
		
		//get order info
		List<Map<String, Object>> itemList = paymentBean.getOrderDetail(form.getGgNumber());
		form.setItemList(itemList);
		//check null
		if(null==itemList) {
			throw new MSSException("Cannot find the order: "+form.getGgNumber());
		}
		//item rate item list
		double subTotal=0.0;
		double freight=0.0, tax=0.0;
		String customerPo = "";
		for(Map<String, Object> item : itemList){
			String pn = (String) item.get("PN");
			double toAddVal = ((Number)item.get("UNIT_PRICE")).doubleValue()*
				((Number)item.get("ORDERED_QUANTITY")).doubleValue();
			if(pn.startsWith("FREIGHT"))
				freight += toAddVal;
			else
				subTotal+=toAddVal;
			tax += ((Number)item.get("TAX_VALUE")).doubleValue();
			if(customerPo.isEmpty())
				customerPo = NullTranslator.avoidNull(item.get("CUST_PO_NUMBER"));
		}
		NumberFormat formatter = new DecimalFormat("#0.00");   
		form.setSubtotalFee(formatter.format(subTotal));
		form.setFreightFee(formatter.format(freight) );
		form.setTax(formatter.format(tax)  );
		form.setTotalFee(formatter.format( subTotal+freight+tax));
		form.setCustomerPo(customerPo);
	}
	
	//set service quote detail
	private void setQuoteDetail(M6760PaySOActionForm form,  SOPaymentBean paymentBean , DBBean db)
		throws MSSException, SQLException
	{
		//get quote detail
		String quoteId = form.getQuoteId();
		List<Map<String, Object>> itemList = paymentBean.getQuoteDetail(quoteId);
		if(CollectionUtils.isEmpty(itemList))
			throw new MSSException("Unable to find quote:"+quoteId);
        // check quote status
        if("0".equals(itemList.get(0).get("QUOTE_STATUS"))){
            throw new MSSException("Quote: "+quoteId+" has been cancelled, cannot proceed to payment.");
        }
		
		Map<String,Object> orderDetail = JavaLangUtil.buildMap("today", new Date());
		AddressBean addrBean = new AddressBean(db);
 		//set from address
		String comSysId=NullTranslator.avoidNull(itemList.get(0).get("TPM_SYS_ID"));
		if(comSysId.isEmpty())
			throw new MSSException("Unable to find ship from address!");
		List<Map<String, Object>> addrList = addrBean.getAddressByOrgId(comSysId, AddressType.ORG_SHIPPING_ADDRESS);
		if(CollectionUtils.isEmpty(addrList))
			throw new MSSException("Unable to find your ship from address!");
		String fromAddr = addrBean.formatAddress(addrList.get(0));
		orderDetail.put("shipFromAddress", fromAddr);
		//set quote items
		orderDetail.put("itemList",itemList);
		//set currency
		orderDetail.put("currencyName", itemList.get(0).get("CURRENCY"));
		//add quote remark
		orderDetail.put("quoteRemark", itemList.get(0).get("QUOTE_REMARK"));
		//set quote type
		orderDetail.put("quoteType", itemList.get(0).get("QUOTE_TYPE"));
		//set shipto address and contact
		String shiptoAddrId = NullTranslator.avoidNull(itemList.get(0).get("SHIPTO_ADDRESS_ID"));
		if(shiptoAddrId.isEmpty())
			throw new MSSException("Unable to find ship to address of quote:"+quoteId);
		Map<String, Object> toAddr = addrBean.getAddressByAddressSysId(shiptoAddrId) ;
		if(null==toAddr)
			throw new MSSException ("Unable to find the ship to address");
		
		String strToAddr =addrBean.formatAddress(toAddr);
		orderDetail.put("shipToAddress", strToAddr);
		orderDetail.put("shipToContact", NullTranslator.avoidNull(toAddr.get("CONTACT_NAME"))
			+"/"+NullTranslator.avoidNull(toAddr.get("TELEPHONE")));

 
		//item rate item list
		double subTotal=0.0;
		double freight=0.0, tax=0.0;
		for(Map<String, Object> item : itemList){
			String pn = (String) item.get("PN");
			double toAddVal = ((Number)item.get("REAL_PRICE")).doubleValue()*
				((Number)item.get("QUANTITY")).doubleValue();
			if(pn.startsWith("FREIGHT"))
				freight += toAddVal;
			else
				subTotal+=toAddVal;
			tax += ((Number)item.get("TAX_VALUE")).doubleValue();
		}
		NumberFormat formatter = new DecimalFormat("#0.00");  
		orderDetail.put("subtotalFee", formatter.format(subTotal));
		orderDetail.put("freightFee", formatter.format(freight));
		orderDetail.put("tax", formatter.format(tax));
		orderDetail.put("totalFee", formatter.format(subTotal+freight+tax));

		form.setQuoteDetail(orderDetail);
	}
	/**
	 * place an order using PayPal
	 * we 4 cases: pay standard order, pay direct ship order, pay service quote, pay rma quote. 
	 * must test them all before commit
	 * 
	 * @param form
	 * @param paymentRefId: for standard order or direct ship order, this must not be null, but quoteId is null
	 *                    it is ggNumber or orderNumber
	 * @param quoteId : for service quote or rma quote, this must not be null, but gg is null
	 * @param aAmount : amount to be paid (price)
	 * @param aItemName : items to be paid
	 * @param db
	 * @param request
	 * @param response
	 * @return
	 * @throws SQLException
	 */
	private String placeOrder(M6760PaySOActionForm form,String paymentRefId, String quoteId,
		double[] aAmount,String [] aItemName, int []aItemQty,
		DBBean db,HttpServletRequest request, HttpServletResponse response)
	{
		String nextPage ;
		
		//this function is used by GUSA only
		PaypalSDKHelper paypal = new PaypalSDKHelper(new ConfigSet().getConfig("gusa_sys_id"));
		PaymentType paymentType = this.getPaymentType(form);
		
		String webRoot = WebUtil.getModuleUrl(request);
//		if(webRoot.contains("localhost:8080"))//debug
//			webRoot = webRoot.replaceAll("localhost:8080", "gsstest.getac.com:8080");
		//crom update 2017/09/26 09:13
		String returnURL = webRoot+"/m6760PaySOAction.do?method=paySuccess&ggNumber="+paymentRefId;
		String cancelURL = webRoot+"/m6760PaySOAction.do?method=viewQuote&quoteId="+quoteId;
        String paypalRef = "ORDER " + paymentRefId;
		if(null!=paymentRefId){
			if(paymentType.equals(PaymentType.VIDEO_ORDER)){
				cancelURL = webRoot+"/m6760PaySOAction.do?method=viewVideoOrder&orderNumber="+paymentRefId;
				returnURL = webRoot+"/m6760PaySOAction.do?method=paySuccess&orderNumber="+paymentRefId;
				paypalRef = "VIDEO ORDER " + paymentRefId;
			}
			else if(paymentType.equals(PaymentType.STANDARD_ORDER)){
				cancelURL = webRoot+"/m6760PaySOAction.do?method=viewOrder&ggNumber="+paymentRefId;
			}else{
				cancelURL = webRoot+"/m6760PaySOAction.do?method=viewDirectShipOrders&ggNumber="+paymentRefId;
			}
		}
		else if(quoteId!=null){
			returnURL = webRoot+"/m6760PaySOAction.do?method=paySuccess&quoteId="+quoteId;
			cancelURL = webRoot+"/m6760PaySOAction.do?method=viewQuote&quoteId="+quoteId;
            paypalRef = "ORDER " + quoteId;
			if(paymentType.equals(PaymentType.REQUOTE)){
                cancelURL = webRoot+"/m6760PaySOAction.do?method=viewRequote&quoteId="+quoteId;
				paypalRef = "RMA Requote " + quoteId;
			}
		}

        Address shipAddress = new Address( "", "", "", "", "",
				"", "", "", "", "");

        // prepare paypal items
        List<PayPalItem> paypalItems = new ArrayList<>();
        for(int iPtr=0;iPtr<aItemName.length;iPtr++){
            PayPalItem item = new PayPalItem(aItemName[iPtr],aItemQty[iPtr],JavaLangUtil.round(aAmount[iPtr],2));
            paypalItems.add(item);
        }

        Map<String,Object> nvp = paypal.callShortcutExpressCheckout (
                paypalRef, // reference id
                paypalItems, PaypalSDKHelper.DEFAULT_CURRENCY_CODE,  returnURL, cancelURL,
                shipAddress, shipAddress, "", "",
                0, 0);

		if(nvp !=null && StringUtils.isNotEmpty(avoidNull(nvp.get("approveLink"))) )
		{
			// Redirect to paypal.com
			paypal.redirectURL( avoidNull(nvp.get("approveLink")), response);
			return null;
		}
		else
		{
			// Display a user-friendly Error on the page using any of the following error information returned by PayPal
			String errorShortMsg = nvp.get("message").toString();
			form.setMessage("<br>Paypal Error  :   "+errorShortMsg, GSSActionForm.ERROR_MESSAGE);
			nextPage = this.getNextReviewPage(paymentType);
		}
		return nextPage;
	}		
	/**
	 * for send Email, we don't need to check login
	 * this function is invoked via M6810 Auto email, so we don't check login
	 */
	@Override
	public boolean checkLogin(ActionForm form)
	{
//		M6760PaySOActionForm m3340Form = (M6760PaySOActionForm)form;
//		String method = m3340Form.getMethod();
//		if("getEmailContent".equalsIgnoreCase(method)||"viewOrder".equalsIgnoreCase(method))
//			return false;
		
		return false;
	}
	/**
	 * main entrance of M6760 Payment 
	 */
	@Override
	public String processAction(ActionForm actionForm, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException, MSSException
	{
		String nextPage = "m6760ReviewOrder";

		M6760PaySOActionForm form = (M6760PaySOActionForm) actionForm;
		String method = NullTranslator.avoidNull(form.getMethod());
		SOPaymentBean paymentBean = new SOPaymentBean(db);
//		PaymentType paymentType = this.getPaymentType(form);


		//noinspection IfCanBeSwitch
		if ("viewOrder".equals(method))
		{
			nextPage = "m6760ReviewOrder";
		}
		//crom update
		else if("viewDirectShipOrders".equals(method)){
			nextPage ="m6760ReviewDirectShipOrder"; 
		}
		else if("viewQuote".equals(method)){
			nextPage ="m6760ReviewQuote"; 
		}
		else if("viewRequote".equals(method)){
			nextPage ="m6760ReviewRequote"; 
		}
		else if("viewVideoOrder".equals(method)) {
			// view video order payment request
			nextPage = "m6760ReviewVideoOrder";

		}
		else if ("payOrder".equals(method))
		{
			//goto paypal to pay the order
			nextPage = processPayOrder(  form,   paymentBean,   request,    response,   db );
		}

		else if ("payQuote".equals(method))
		{
			nextPage = processPayQuote(  form,   paymentBean,   request,    response,   db );
		}
		else if ("paySuccess".equals(method))
		{
			//customer successfully paid quote, so approve quote or order in DB
			nextPage=processPaypalSuccess(request,form,paymentBean, db);
		}

		// init data to show the page
		if("m6760ReviewOrder".equals(nextPage)){
			setRequestDetail(form,   paymentBean ,db);
		}
		else if("m6760ReviewVideoOrder".equals(nextPage)){
			setVideoRequestDetail(form,   paymentBean ,db);
		}
		//crom update
		else if("m6760ReviewDirectShipOrder".equals(nextPage)){
			setRequestDirectShipOrderDetail(form,   paymentBean ,db);
		}
		else if("m6760ReviewQuote".equals(nextPage)){
			setQuoteDetail(form,   paymentBean ,db);
		} 
		else if("m6760ReviewRequote".equals(nextPage)){
			setRequoteDetail(form,   paymentBean ,db);
		}
		return nextPage;
	}
	
	/**
	 * send quote approval mail 
	 * @param db
	 * @param form
	 * @param request
	 * @throws SQLException 
	 */
	private void sendPaymentMail(DBBean db, M6760PaySOActionForm form, HttpServletRequest request)
	{
        String ggNumber=form.getGgNumber();
		String orderNumber = avoidNull(form.getOrderNumber());
		PaymentType paymentType = getPaymentType(form);
        String funcId = PaymentType.VIDEO_ORDER.equals(paymentType)? "M6760_PAID_VIDEO_ORDER":"M6760_PAID_ORDER";
        List<Map<String, Object>> itemList = form.getItemList();
		if(null==itemList)
			return;
		Map<String, Object> params = JavaLangUtil.buildMap(
				"ggNumber", ggNumber,
				"orderNumber", orderNumber,
				"paypalTransactionId",form.getPaypalTransactionId(),
				"customerPo",form.getCustomerPo()
		);
		WebUtil.sendMail(funcId,"en", params, request);
	}
	
	/**
	 * send quote approval mail 
	 * @param db
	 * @param form
	 * @param request
	 * @throws SQLException 
	 */
	private void sendQuotePaymentMail(DBBean db, M6760PaySOActionForm form, HttpServletRequest request)
	{
        String quoteId=form.getQuoteId();
        String funcId = "M6760_PAID_QUOTE";
		String url = "/MSS/sendMailAction.do?method=sendMail&funcId=" + funcId
			+ "&lang=en"  
			+ "&quoteId="+ quoteId+"&paypalTransactionId="+form.getPaypalTransactionId();

		String moduleURL = WebUtil.getRootUrl(request);
		Map<String, Object> params = JavaLangUtil.buildMap(
				"quoteId", quoteId,
				"paypalTransactionId",form.getPaypalTransactionId()
		);
		WebUtil.sendMail(funcId,"en", params, request);

	}
	/**
	 * invoked when customer pay via PayPal successfully.
	 * It will update Pay date and Transaction ID, and send auto email to customer.
	 * @param request
	 * @param form
	 * @param paymentBean
	 * @param db
	 * @return
	 * @throws SQLException
	 * @throws MSSException
	 */
	private String  processPaypalSuccess(HttpServletRequest request, M6760PaySOActionForm form,
		SOPaymentBean paymentBean, DBBean db ) 
		throws SQLException, MSSException
	{
		//ex: http://gsstest.getac.com:8080/m3340CreateRMAAction.do?
		//token=EC-52039933BF222754K&PayerID=4BHY843H2X7B2&method=paySuccess&rmaId=xxx
		//This Pay SO is used by GUSA only at the moment
		PaypalSDKHelper paypal = new PaypalSDKHelper(new ConfigSet().getConfig("gusa_sys_id"));
		String token = request.getParameter("token");
		Map<String, Object> nvp = paypal.captureOrder(token);
		PaymentType paymentType = getPaymentType(form);
		String quoteId=form.getQuoteId();
		String orderNumber = form.getOrderNumber();
		String ggNumber = form.getGgNumber();


		if(!avoidNull(nvp.get("message")).isEmpty()){
			System.out.println("PayPal Error: quoteId="+quoteId+",orderNumber ="+orderNumber+" or ggNumber="+ggNumber+", Paypal="+nvp);
			//go back to confirmation page
			String msg = avoidNull(nvp.get("message"));
			if(!msg.isEmpty()){
				msg = "PayPal Error: "+msg;
			}
			form.setMessage( msg, GSSActionForm.ERROR_MESSAGE);

			//go back to previous page
            return getNextReviewPage(paymentType);
		}
		//get transaction id
		String paypalTransactionId =  avoidNull( nvp.get("captureId") );
		form.setPaypalTransactionId(paypalTransactionId);
		if(StringUtils.isNotEmpty(paypalTransactionId))
		{
			if(quoteId==null){
				//crom update 2017/09/26 10:04
				String payRefId = PaymentType.VIDEO_ORDER.equals(paymentType)? orderNumber: ggNumber;
				paymentBean.updatePayment(payRefId, paypalTransactionId);
			}
			//crom update 2017/09/12 16:05
			else if( PaymentType.REQUOTE.equals(paymentType)){
				paymentBean.updateRequotePayment(form.getQuoteId(), paypalTransactionId,null);
				paymentBean.updateRmaDetailPayment(form.getQuoteId());
			}
			else if(PaymentType.QUOTE.equals(paymentType))
				paymentBean.updateQuotePayment(form.getQuoteId(), paypalTransactionId );
		}
		//commit db, then send mail
		db.commit();
		String nextPage="m6760PaySuccess";
		if(quoteId==null){
			//crom update 2017/09/26 10:02
			if(PaymentType.VIDEO_ORDER.equals(paymentType)) {
				setVideoRequestDetail(form,   paymentBean ,db);
				//send email
				sendPaymentMail(db, form,request);
			}
			else if(PaymentType.STANDARD_ORDER.equals(paymentType)){
				setRequestDetail(form,   paymentBean ,db);
				//send email
				sendPaymentMail(db, form,request);
			}else{
				setRequestDirectShipOrderDetail(form,   paymentBean ,db);
				//send email
				sendPaymentDirectShipOrderMail(db, form,request);
			}
		}
		//crom update 2017/09/12 13:00
		else if(PaymentType.REQUOTE.equals(paymentType)){
			String rmaNo =setRequoteDetail(form,   paymentBean ,db);
			//send email
			sendRequotePaymentMail(form,request, rmaNo);
			nextPage="m6760ReviewRequote";
		}
		else if(PaymentType.QUOTE.equals(paymentType)){
			setQuoteDetail(form,   paymentBean ,db);
			//send email
			sendQuotePaymentMail(db, form,request);
			nextPage="m6760ReviewQuote";
		}
		//then direct to success page
		form.setMessage("Thank you for your payment!", GSSActionForm.SUCCESS_MESSAGE);
		return nextPage;		
		
	}

	//Pay the quote by PO
    private void  payByPo(HttpServletRequest request, M6760PaySOActionForm form,SOPaymentBean paymentBean, DBBean db)
            throws SQLException, MSSException
    {
        //This Pay SO is used by GUSA only at the moment
        String quoteId=form.getQuoteId();
        if(quoteId.startsWith("QR")){
            paymentBean.updateRequotePayment(form.getQuoteId(), null,form.getCustomerPo());
            paymentBean.updateRmaDetailPayment(form.getQuoteId());
			//commit db, then send mail
			db.commit();
			String rmaNo =setRequoteDetail(form,   paymentBean ,db);
			//send email
			sendRequotePaymentMail(form,request, rmaNo);
			String nextPage="m6760ReviewRequote";
			//then direct to success page
			form.setMessage("Quote is approved by your PO!", GSSActionForm.SUCCESS_MESSAGE);
        }
		else
			throw new MSSException("Invalid quote Id: "+form.getQuoteId());

    }
	
	/**
	 * crom add 2017/09/12 9:52
	 * set service requote detail
	 * @param db
	 * @param form
	 * @throws SQLException ,MSSException
	 */
	private String setRequoteDetail(M6760PaySOActionForm form, SOPaymentBean paymentBean, DBBean db)
			throws MSSException, SQLException {
		Map<String, Object> orderDetail = JavaLangUtil.buildMap("today", new Date());
		// get quoteId
		String quoteId = form.getQuoteId();
		List<Map<String, Object>> itemList = paymentBean.getQuotaionDetailByQuotationId(quoteId);

		Map<String, Object> quotationOowInfo = paymentBean.getQuotaionOowByQuotationId(quoteId);
		// get remark
		String remark = NullTranslator.avoidNull(quotationOowInfo.get("QUOT_REMARK"));
		orderDetail.put("remark", remark);
		// get tax
		String vatStr = NullTranslator.avoidNull(quotationOowInfo.get("VAT"));
		Double nVat = JavaLangUtil.parseDouble(vatStr);
		double taxRate = null==nVat?0: nVat / 100.0;
		double subtotal = 0.0;
		double freight = 0.0;
		double total;
		double oldPrice = 0.0;
		// calculate total,subtotal,rate
		// get old price,freight
		for (Map<String, Object> quoteItem : itemList) {
			String COST_TYPE_ID = NullTranslator.avoidNull((quoteItem.get("COST_TYPE_ID")));
			if (COST_TYPE_ID.equals("2")) {
				// get freight
				freight = Double.parseDouble(NullTranslator.avoidNull((quoteItem.get("UNIT_PRICE"))));
			} else if (COST_TYPE_ID.equals("10")) {
				// get old price
				oldPrice = Double.parseDouble(NullTranslator.avoidNull((quoteItem.get("UNIT_PRICE"))));
			} else {
				// calculate subtotal
				subtotal += (Double.parseDouble(NullTranslator.avoidNull((quoteItem.get("UNIT_PRICE"))))
						* Double.parseDouble(NullTranslator.avoidNull((quoteItem.get("QUANTITY")))));
			}
		}
		NumberFormat formatter = new DecimalFormat("#0.00");
		// calculate rate
		double taxValue = subtotal * taxRate;
		// calculate total
		total = taxValue + subtotal + freight + oldPrice;
		// set itemList
		orderDetail.put("itemList", itemList);
		//// set oldPrice
		orderDetail.put("oldPrice", formatter.format(oldPrice));
		// set rate
		orderDetail.put("taxValue", formatter.format(taxValue));
		// set subtotal
		orderDetail.put("subtotal", formatter.format(subtotal));
		// set freight
		orderDetail.put("freight", formatter.format(freight));
		// set total
		orderDetail.put("total", formatter.format(total));

		String rmaNo = NullTranslator.avoidNull(quotationOowInfo.get("RMA_NO"));
		//get vendor address
		RMAQueryBean queryBean = new RMAQueryBean();
		Map<String, Object> rmaInfo = queryBean.getRmaInfo(db, rmaNo);
		if(null==rmaInfo)
			throw new MSSException("Unable to find RMA");
		String tpmId = NullTranslator.avoidNull(rmaInfo.get("DEPOT_SYS_ID"));
		String comId = paymentBean.getQuoteAdminSiteId(tpmId);
		List<Map<String,Object>> addressFromList = paymentBean.getAddressByOrgId(comId, AddressType.ORG_SHIPPING_ADDRESS);
		if(CollectionUtils.isEmpty(addressFromList))
			throw new MSSException("Unable to find shipping address!");
		Map<String, Object> shipAddr = addressFromList.get(0);
		//set addressFrom
		String addressFrom = NullTranslator.avoidNull(shipAddr.get("COMPANY_NAME")) + "<br>"
				+ NullTranslator.avoidNull(shipAddr.get("ADDRL1")) + ","
				+ NullTranslator.avoidNull(shipAddr.get("ADDRL2")) + "<br>"
				+ NullTranslator.avoidNull(shipAddr.get("CITY")) + "," + NullTranslator.avoidNull(shipAddr.get("STATE")) + " "
				+ NullTranslator.avoidNull(shipAddr.get("POSTCODE")) + "<br>"
				+ NullTranslator.avoidNull(shipAddr.get("COUNTRY"));
		orderDetail.put("addressFrom", addressFrom);
		List <Map<String,Object>> billToAddressList = paymentBean.getBillToByRmaNo(rmaNo);
		if(CollectionUtils.isEmpty(billToAddressList))
			throw new MSSException("Unable to find your ship from address!");
		Map<String, Object> billAddr = billToAddressList.get(0);
		//set strBillToAddress
		String strBillToAddress = NullTranslator.avoidNull(billAddr.get("COMPANY_NAME")) + "<br>"
				+ NullTranslator.avoidNull(billAddr.get("ADDRL1")) + ","
				+ NullTranslator.avoidNull(billAddr.get("ADDRL2")) + "<br>"
				+ NullTranslator.avoidNull(billAddr.get("CITY")) + "," + NullTranslator.avoidNull(billAddr.get("STATE")) + " "
				+ NullTranslator.avoidNull(billAddr.get("POSTCODE")) + "<br>"
				+ NullTranslator.avoidNull(billAddr.get("COUNTRY"));
		//set shipToAddress
		orderDetail.put("billToAddress", strBillToAddress);
		//set shipToContact
		orderDetail.put("billToContact", NullTranslator.avoidNull(billAddr.get("CONTACT_FIRNAME"))
				+"/"+NullTranslator.avoidNull(billAddr.get("CELL_PHONE")));

		form.setQuoteDetail(orderDetail);
		return rmaNo;
	}
	
	/**
	 * crom add 2017/09/12 10:38
	 * Send mail after payment is completed
	 * @param form
	 * @param request
	 */
	private void sendRequotePaymentMail(M6760PaySOActionForm form, HttpServletRequest request, String rmaNo)   
	{
		//send email to customer
        String quoteId=form.getQuoteId();
        String funcId = "M6760_PAID_REQUOTE";
		Map<String,Object> params = JavaLangUtil.buildMap("quoteId",quoteId,
				"RMA_LINE_SYS_ID", rmaNo,
				"paymentMethod", form.getPaymentMethod(),
				"paypalTransactionId", form.getPaypalTransactionId(),
				"customerPo", form.getCustomerPo()
				); 
		WebUtil.sendMail(funcId, "en", params, request);
		
		//then send mail to TPM to continue to repair 
		funcId = "M6220_TO_TECH";
		params = JavaLangUtil.buildMap("RMA_LINE_SYS_ID", rmaNo,
				"ACTION_NAME", "Approved",
				"engineerName", "Sir/Madam",
				"strWindowRemark", "RMA has been approved, please continue to repair it."
				); 
		WebUtil.sendMail(funcId, "en", params, request);
	}

	private void setVideoRequestDetail(M6760PaySOActionForm form,  SOPaymentBean paymentBean , DBBean db)
			throws  SQLException
	{
		form.setToday(new Date());
		//get order info
		String orderNumber = form.getOrderNumber();
		List<Map<String, Object>> itemList = paymentBean.getVideoOrderDetail(orderNumber);
		//item rate item list
		double subTotal=0.0;
		double freight=0.0, tax=0.0;
		String customerPo = "";
		int flag = 0;
		NumberFormat formatter = new DecimalFormat("#0.00");
		for(Map<String, Object> item : itemList){
			String pn = (String) item.get("PN");
			double toAddVal = NumberUtil.toDouble(item.get("UNIT_PRICE")) *
					NumberUtil.toDouble(item.get("ORDERED_QUANTITY"));
			double taxItem = NumberUtil.toDouble(item.get("TAX_VALUE"));
			if(pn.startsWith("FREIGHT")){
				freight += toAddVal;
			}
			else{
				tax += taxItem;
				subTotal+=toAddVal;
			}

			itemList.get(flag).put("NEW_EXTENDED_PRICE", formatter.format(toAddVal+taxItem));

			if(customerPo.isEmpty())
				customerPo = NullTranslator.avoidNull(item.get("CUST_PO_NUMBER"));
			flag++;
		}
		form.setItemList(itemList);
		form.setOrderNumber(orderNumber);
		form.setSubtotalFee(formatter.format(subTotal+tax));
		form.setFreightFee(formatter.format(freight) );
		form.setTax(formatter.format(tax)  );
		form.setTotalFee(formatter.format( subTotal+freight+tax));
		form.setCustomerPo(customerPo);
	}
	//crom add 2017/09/26
	/**
	 * set request detail in actionForm
	 * @param db
	 * @param form
	 * @param paymentBean
	 * @throws SQLException 
	 */
	private void setRequestDirectShipOrderDetail(M6760PaySOActionForm form,  SOPaymentBean paymentBean , DBBean db)
		throws  SQLException
	{
		form.setToday(new Date());
		
		
		//get order info
		List<Map<String, Object>> itemList = paymentBean.getOrderDetail(form.getGgNumber());
		//item rate item list
		double subTotal=0.0;
		double freight=0.0, tax=0.0;
		String customerPo = "";
		int flag = 0;
		NumberFormat formatter = new DecimalFormat("#0.00");   
		for(Map<String, Object> item : itemList){
			String pn = (String) item.get("PN");
			double toAddVal = ((Number)item.get("UNIT_PRICE")).doubleValue()*
				((Number)item.get("ORDERED_QUANTITY")).doubleValue();
			if(pn.startsWith("FREIGHT")){
				freight += toAddVal;
			}
			else{
				tax += ((Number)item.get("TAX_VALUE")).doubleValue();
				subTotal+=toAddVal;
			}
			
			itemList.get(flag).put("NEW_EXTENDED_PRICE", formatter.format(toAddVal+((Number)item.get("TAX_VALUE")).doubleValue()));
			
			if(customerPo.isEmpty())
				customerPo = NullTranslator.avoidNull(item.get("CUST_PO_NUMBER"));
			flag++;
		}
		form.setItemList(itemList);
		form.setOrderNumber(itemList.get(0).get("ORDER_NUMBER").toString());
		form.setSubtotalFee(formatter.format(subTotal+tax));
		form.setFreightFee(formatter.format(freight) );
		form.setTax(formatter.format(tax)  );
		form.setTotalFee(formatter.format( subTotal+freight+tax));
		form.setCustomerPo(customerPo);
	}
	
	//crom add 2017/09/26
	/**
	 * send quote approval mail 
	 * @param db
	 * @param form
	 * @param request
	 * @throws SQLException 
	 */
	private void sendPaymentDirectShipOrderMail(DBBean db, M6760PaySOActionForm form, HttpServletRequest request)
	{
        String ggNumber=form.getGgNumber();
        
        String funcId = "M6760_PAID_DIRECT_SHIP_ORDER";
        List<Map<String, Object>> itemList = form.getItemList();
		if(null==itemList)
			return;
		
		@SuppressWarnings("deprecation")
		String url = "/MSS/sendMailAction.do?method=sendMail&funcId=" + funcId 
			+ "&lang=en"
			+ "&ggNumber="+ggNumber +"&paypalTransactionId="+form.getPaypalTransactionId()
			+ "&customerPo="+URLEncoder.encode(form.getCustomerPo());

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


	private String  processPayOrder(M6760PaySOActionForm form, SOPaymentBean paymentBean,
								HttpServletRequest request,  HttpServletResponse response, DBBean db ) throws SQLException, MSSException {
//get order info
		PaymentType paymentType = getPaymentType(form);
		String nextPage;
		String orderNumber = form.getOrderNumber();
		List<Map<String, Object>> itemList = PaymentType.VIDEO_ORDER.equals(paymentType) ?
				paymentBean.getVideoOrderDetail(orderNumber): paymentBean.getOrderDetail(form.getGgNumber());
		if (null == itemList)
			throw new MSSException("Unable to find the order to pay!");
		// check if it is already paid or not
		if (itemList.get(0).get("PAID_DATE") instanceof Date) {
			Date paidDate = (Date) itemList.get(0).get("PAID_DATE");
			String msg = "This Order was already paid on " + DateUtils.formatDate(paidDate, "mm-dd-yyyy");
			form.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
			String paypalTransactionId = NullTranslator.avoidNull(itemList.get(0).get("PAYMENT_TRANSACTION_ID"));
			form.setPaypalTransactionId(paypalTransactionId);
			// check by orderNumber or GG Number
			if(PaymentType.VIDEO_ORDER.equals(paymentType)){
				setVideoRequestDetail(form, paymentBean, db);
			}else if(PaymentType.STANDARD_ORDER.equals(paymentType)){
				setRequestDetail(form, paymentBean, db);
			}else{
				setRequestDirectShipOrderDetail(form,   paymentBean ,db);
			}
			nextPage = getNextReviewPage(paymentType);
			return  nextPage;
//			return mapping.findForward(nextPage);
		}
		double freight = 0.0, tax = 0.0;
		List<Double> listAmount = new ArrayList<>();
		List<String> listItems = new ArrayList<>();
		List<Integer> listQty = new ArrayList<>();
		for (Map<String, Object> item : itemList) {
			String pn = NullTranslator.avoidNull(item.get("PN"));
			String pnDesc = NullTranslator.avoidNull(item.get("DESCRIPTION"));
			if (pnDesc.isEmpty())
				pnDesc = pn;
			double price = NumberUtil.toDouble(item.get("UNIT_PRICE"));
			int qty = ((Number) item.get("ORDERED_QUANTITY")).intValue();

			if (pn.startsWith("FREIGHT"))
				freight += price*qty;
			else {
				listItems.add(pnDesc);
				listAmount.add(price);
				listQty.add(qty);
			}
			tax += NumberUtil.toDouble( item.get("TAX_VALUE")) ;
		}
		if (tax > 0) {
			listItems.add("TAX");
			listAmount.add(tax);
			listQty.add(1);
		}
		if (freight > 0) {
			listItems.add("FREIGHT");
			listAmount.add(freight);
			listQty.add(1);
		}

		double[] aMount = ArrayUtils.toPrimitive(listAmount.toArray(new Double[0]));
		int[] aItemQty = ArrayUtils.toPrimitive(listQty.toArray(new Integer[0]));
		String paymentRefId = PaymentType.VIDEO_ORDER.equals(paymentType)? orderNumber : form.getGgNumber();
		nextPage = placeOrder(form, paymentRefId, null, aMount, listItems.toArray(new String[0]), aItemQty, db,
				request, response);
		if (null == nextPage)// successfull
			return null;
		else {
			// failed, do nothing, just let it direct to failure page
			//crom update
			nextPage = getNextReviewPage(paymentType);
		}
		return nextPage;

	}
	private String  processPayQuote(M6760PaySOActionForm form, SOPaymentBean paymentBean,
			HttpServletRequest request,  HttpServletResponse response, DBBean db ) throws SQLException, MSSException {
		String nextPage = null;
		if(form.getQuoteId().startsWith("QR")){
			//goto paypal to pay the order
			//get order info
			Map<String, Object> quoteInfo = paymentBean.getQuotaionOowByQuotationId(form.getQuoteId());
			if(null==quoteInfo)
				throw new MSSException("Unable to find the quote to pay!");
			//check if it is already paid or not
			if(quoteInfo.get("QUOT_STATUS").equals("12")){
				Date paidDate = (Date)quoteInfo.get("QUOTE_PAID_DATE");
				String msg="This Order was already paid on "+ DateUtils.formatDate(paidDate, "mm-dd-yyyy");
				form.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
				String paypalTransactionId=NullTranslator.avoidNull(quoteInfo.get("CUSTOMER_CC"));
				form.setPaypalTransactionId(paypalTransactionId);
				setRequoteDetail(form,   paymentBean ,db);
				nextPage="m6760ReviewRequote";
				return nextPage;
//				return mapping.findForward(nextPage);
			}
			else if("PO".equals(form.getPaymentMethod())){
				//pay by po
				// ???
				this.payByPo(request,form, paymentBean,db);
				String rmaNo=setRequoteDetail(form,   paymentBean ,db);
				//send email
				sendRequotePaymentMail(form,request, rmaNo);
				nextPage="m6760ReviewRequote";
				return nextPage;
//				return mapping.findForward(nextPage);
			}
			//List<Map<String, Object>> rateAndremark = paymentBean.getQuotaionOowByQuotationId(form.getQuoteId());
			String vatStr = NullTranslator.avoidNull(quoteInfo.get("VAT"));
			Double nVat = JavaLangUtil.parseDouble(vatStr);
			double tax = null==nVat?0: nVat / 100.0;

			double freight=0.0, subtotal = 0.0, rate;
			List<Map<String, Object>> quotaionDetailItems = paymentBean.getQuotaionDetailByQuotationId(form.getQuoteId());
			List<Double> listAmount = new ArrayList<>();
			List<String> listItems = new ArrayList<>();
			List<Integer> listQty = new ArrayList<>();

			NumberFormat formatter = new DecimalFormat("#0.00");
			for (Map<String, Object> qdItem :quotaionDetailItems)

			{
				String COST_TYPE_ID = NullTranslator.avoidNull((qdItem.get("COST_TYPE_ID")));
				Double itemPrice =Double.valueOf(NullTranslator.avoidNull((qdItem.get("UNIT_PRICE"))));
				Integer itemQty =Integer.valueOf(NullTranslator.avoidNull((qdItem.get("QUANTITY"))));
				String itemName=NullTranslator.avoidNull((qdItem.get("ITEM_NAME")));

				if (COST_TYPE_ID.equals("2")) {
					// get freight
					freight = itemPrice;
				}  else if (COST_TYPE_ID.equals("10")) {
					// get old price
					listItems.add("PAID AMOUNT");
//						listAmount.add(Double.valueOf(formatter.format(itemPrice)));
					listAmount.add(itemPrice);
					listQty.add(itemQty);
				} else {
					// calculate subtotal
					subtotal += (itemPrice * itemQty);
					listItems.add(itemName);
					listAmount.add(itemPrice);
					listQty.add(itemQty);
				}
			}

			// calculate rate
			rate = subtotal * tax;
			if(rate>0){
				listItems.add("TAX");
				listAmount.add(Double.valueOf(formatter.format(rate)));
			}
			if(freight>0){
				listItems.add("FREIGHT");
				listAmount.add(Double.valueOf(formatter.format(freight)));
			}

			double [] aMount=ArrayUtils.toPrimitive(listAmount.toArray(new Double[0]));
			int[] aItemQty = ArrayUtils.toPrimitive(listQty.toArray(new Integer[0]));
			nextPage = placeOrder(form,null,form.getQuoteId() ,  aMount,
					listItems.toArray(new String[0]),aItemQty, db, request, response);
			if(null==nextPage)//successfull
				return null;
			else{
				//failed, do nothing, just let it direct to failure page
				nextPage ="m6760ReviewRequote";
			}
		}else if(form.getQuoteId().startsWith("Q")){
			//goto paypal to pay the order
			//get order info
			List<Map<String, Object>> itemList = paymentBean.getQuoteDetail(form.getQuoteId());
			if(null==itemList)
				throw new MSSException("Unable to find the quote to pay!");
			//check if it is already paid or not
			if(itemList.get(0).get("PAID_DATE") instanceof Date){
				Date paidDate = (Date)itemList.get(0).get("PAID_DATE");
				String msg="This Order was already paid on "+ DateUtils.formatDate(paidDate, "mm-dd-yyyy");
				form.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
				String paypalTransactionId=NullTranslator.avoidNull(itemList.get(0).get("PAYMENT_TRANSACTION_ID"));
				form.setPaypalTransactionId(paypalTransactionId);
				setQuoteDetail(form,   paymentBean ,db);
				nextPage="m6760ReviewQuote";
				return  nextPage;
				// return mapping.findForward(nextPage);
			}
			double freight=0.0, tax=0.0;
			List<Double> listAmount = new ArrayList<>();
			List<String> listItems = new ArrayList<>();
			List<Integer> listQty = new ArrayList<>();
			for(Map<String, Object> item : itemList){
				String pn =  NullTranslator.avoidNull( item.get("PN"));
				String pnDesc = NullTranslator.avoidNull(item.get("PN_DESC"));
				if(pnDesc.isEmpty())
					pnDesc = pn;
				double price = ((Number)item.get("REAL_PRICE")).doubleValue() ;
				int qty = ((Number) item.get("QUANTITY")).intValue();
				if(pn.startsWith("FREIGHT"))
					freight += price*qty;
				else{
					listItems.add(pnDesc);
					listAmount.add(price);
					listQty.add(qty);
				}
				tax += ((Number)item.get("TAX_VALUE")).doubleValue();
			}
			if(tax>0){
				listItems.add("TAX");
				listAmount.add(tax);
				listQty.add(1);
			}
			if(freight>0){
				listItems.add("FREIGHT");
				listAmount.add(freight);
				listQty.add(1);
			}

			double [] aMount=ArrayUtils.toPrimitive(listAmount.toArray(new Double[0]));
			int[] aItemQty = ArrayUtils.toPrimitive(listQty.toArray(new Integer[0]));
			nextPage = placeOrder(form,null,form.getQuoteId() ,  aMount,
					listItems.toArray(new String[0]),aItemQty, db, request, response);
			if(null==nextPage)//successfull
				return null;
			else{
				//failed, do nothing, just let it direct to failure page
				nextPage ="m6760ReviewQuote";
			}
		}
		return  nextPage;
	}

	private PaymentType getPaymentType(M6760PaySOActionForm form){
		// (ggNumber: String?, orderNumber: String?, quoteId: String?
		return PaymentType.calcPaymentType(form.getGgNumber(), form.getOrderNumber(), form.getQuoteId());
	}

	private String getNextReviewPage(PaymentType paymentType) {
		switch (paymentType) {
			case VIDEO_ORDER: return "m6760ReviewVideoOrder";
			case STANDARD_ORDER: return "m6760ReviewOrder";
			case QUOTE: return "m6760ReviewQuote";
			case REQUOTE: return "m6760ReviewRequote";
			case DIRECT_ORDER: return "m6760ReviewDirectShipOrder";
		}
		return null;
	}
	
}
