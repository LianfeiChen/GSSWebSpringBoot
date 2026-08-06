package com.getac.gss.web.m6000.m6700;

import com.getac.gss.constants.AddressType;
import com.getac.gss.service.eshop.SOPaymentBean;
import com.getac.gss.service.rma.RMAQueryBean;
import com.getac.gss.service.rma.RMAQuoteBean;
import com.getac.gss.service.utils.SelectTypeUtil;
import com.getac.gss.web.GSSBaseController;
import com.mitac.db.DBBean;
import com.mitac.struts.GSSActionForm;
import com.mitac.utils.*;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.*;

import com.getac.gss.service.paypal.Address;
import com.getac.gss.service.paypal.PayPalItem;
import com.getac.gss.service.paypal.PaypalSDKHelper;
import static com.mitac.utils.NullTranslator.avoidNull;

/**
 * @author LianFei
 *
 */
@Controller
public class M6780PayGUKQuoteAction extends GSSBaseController
{
	private final Map<String, Object> m6780Map = JavaLangUtil.buildMap(
			"m6780ReviewRequote", "/M6000/M6700/M6780ReviewGUKRequote.jsp"
	);

	/**
	 * Controller entry point for M6780 Pay GUK Quote Action
	 */
	@RequestMapping(value = {"/m6780PayGUKQuoteAction", "/m6780PayGUKQuoteAction.do"}, method = { RequestMethod.POST, RequestMethod.GET })
	public String execute(@ModelAttribute("m6780PayGUKQuoteActionForm") M6780PayGUKQuoteActionForm form, HttpServletRequest request,
						  HttpServletResponse response, Model model) {
		String fw = super.execute(form, request, response);
		model.addAttribute("m6780PayGUKQuoteActionForm", form);
		Object mapFw = m6780Map.get(fw);
		return null != mapFw ? mapFw.toString() : fw;
	}
	/**
	 * main entrance of M6780 GUK RMA Quote Payment (and for GUSA RMA Requote)
	 */
	@Override
	public String processAction(ActionForm actionForm, HttpServletRequest request,
								   HttpServletResponse response, DBBean db) throws SQLException, MSSException
	{
		String nextPage = "m6780ReviewRequote";

		M6780PayGUKQuoteActionForm form = (M6780PayGUKQuoteActionForm) actionForm;
		String method = avoidNull(form.getMethod());
		SOPaymentBean paymentBean = new SOPaymentBean(db);


		//noinspection IfCanBeSwitch
		if("viewRequote".equals(method)){
			nextPage ="m6780ReviewRequote";
		}
		else if ("payQuote".equals(method))
		{
			nextPage = payQuote(form, db, request,response);
			if(nextPage ==null)
				return null;
		}
		else if ("paySuccess".equals(method))
		{
			//customer successfully paid quote, so approve quote or order in DB
			nextPage=processPaypalSuccess(request,form,paymentBean, db);
		}


		if("m6780ReviewRequote".equals(nextPage)){
			setRequoteDetail(form,   paymentBean ,db);
		}
		return nextPage;
	}


	/**
	 * place an order using PayPal
	 * we 4 cases: pay standard order, pay direct ship order, pay service quote, pay rma quote. 
	 * must test them all before commit
	 * 
	 * @param form
	 * @param quoteId : for service quote or rma quote, this must not be null, but gg is null
	 * @param rmaNo : for service quote or rma quote, this must not be null, but gg is null
	 * @param aAmount : amount to be paid
	 * @param aItemName : items to be paid
	 * @param db
	 * @param request
	 * @param response
	 * @return
	 * @throws SQLException
	 */
	private String placeOrder(M6780PayGUKQuoteActionForm form, String quoteId,String rmaNo,
		String currencyName,double[] aAmount,String [] aItemName, int []aItemQty,
		double freight, double tax,
		HttpServletRequest request, HttpServletResponse response, DBBean db) throws MSSException, SQLException {
		String nextPage ;
		
		//this function is used by GUK and GUSA
		String groId = new RMAQuoteBean().getQuoteGroId(db, quoteId);
		PaypalSDKHelper paypal = new PaypalSDKHelper(groId);
		String webRoot = WebUtil.getModuleUrl(request);
		String returnURL = webRoot+"/m6780PayGUKQuoteAction.do?method=paySuccess&quoteId="+quoteId;
		String cancelURL = webRoot+"/m6780PayGUKQuoteAction.do?method=viewRequote&quoteId="+quoteId;

		// get quoteId
		SOPaymentBean paymentBean = new SOPaymentBean(db);
		//get vendor address
		RMAQueryBean queryBean = new RMAQueryBean();
		Map<String, Object> rmaInfo = queryBean.getRmaInfo(db, rmaNo);
		if(null==rmaInfo)
			throw new MSSException("Unable to find RMA");
		String tpmId = avoidNull(rmaInfo.get("DEPOT_SYS_ID"));
		groId = paymentBean.getQuoteAdminSiteId(tpmId);
		List<Map<String,Object>> addressFromList = paymentBean.getAddressByOrgId(groId, AddressType.ORG_SHIPPING_ADDRESS);
		if(CollectionUtils.isEmpty(addressFromList))
			throw new MSSException("Unable to find shipping address!");
		Map<String, Object> shipAddr = addressFromList.get(0);
		String countryCode =   avoidNull(shipAddr.get("AREA_ABBR_NAME"));
		Address shipAddress = new Address( avoidNull(shipAddr.get("CONTACT_FIRNAME")),
				avoidNull(shipAddr.get("CONTACT_SURNAME")),
				avoidNull(shipAddr.get("COMPANY_NAME")),
				avoidNull(shipAddr.get("ADDRL1")),
				avoidNull(shipAddr.get("ADDRL2")),
				avoidNull(shipAddr.get("CITY")),
				avoidNull(shipAddr.get("STATE")),
				avoidNull(shipAddr.get("POSTCODE")),
				avoidNull(shipAddr.get("COUNTRY")),
				countryCode);
		List<PayPalItem> paypalItems = new ArrayList<>();
		for(int iPtr=0;iPtr<aAmount.length;iPtr++){
			double newAmount = JavaLangUtil.round(aAmount[iPtr], 2);
			PayPalItem item = new PayPalItem(aItemName[iPtr],aItemQty[iPtr],newAmount);
			paypalItems.add(item);
		}
		Map<String,Object> nvp = paypal.callShortcutExpressCheckout (
				rmaNo, // RMA ID
				paypalItems, currencyName,  returnURL, cancelURL,
				shipAddress, shipAddress, avoidNull(shipAddr.get("E_MAIL")), "",
				freight, tax);

		if(nvp !=null && StringUtils.isNotEmpty(avoidNull(nvp.get("approveLink"))) )
		{
			paypal.redirectURL( avoidNull(nvp.get("approveLink")), response);
			return null;
		}
		else
		{  
			// Display a user-friendly Error on the page using any of the following error information returned by PayPal
			String errorShortMsg = nvp.get("message").toString();
			form.setMessage("<br>Paypal Error  :   "+errorShortMsg, GSSActionForm.ERROR_MESSAGE);
			nextPage = "m6780ReviewRequote";
		}
		return nextPage;
	}


	/**
	 * for send Email, we don't need to check login
	 * this function is invoked via M6230 Auto email, so we don't check login
	 */
	@Override
	public boolean checkLogin(ActionForm form)
	{
		return false;
	}

	// pay quote by PayPal or PO
	private String payQuote(M6780PayGUKQuoteActionForm form, DBBean db,HttpServletRequest request,
							HttpServletResponse response) throws MSSException, SQLException {
		//goto paypal to pay the order
		//get order info
		SOPaymentBean paymentBean = new SOPaymentBean(db);
		Map<String, Object> quoteInfo = paymentBean.getQuotaionOowByQuotationId(form.getQuoteId());
		if(null==quoteInfo)
			throw new MSSException("Unable to find the quote to pay!");
		//check if it is already paid or not
		if(quoteInfo.get("QUOT_STATUS").equals("12")){
			Object paidDate = StringUtils.isNotEmpty(avoidNull(quoteInfo.get("QUOTE_PAID_DATE")))?
					quoteInfo.get("QUOTE_PAID_DATE"): quoteInfo.get("QUOTE_AUTH_DATE");
			String dateStr = (paidDate instanceof Date)?
					DateUtils.formatDate((Date)paidDate, "MMM-dd-yyyy"): avoidNull(paidDate);
			String msg="This Order was already paid on "+ dateStr;
			form.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
			String paypalTransactionId= avoidNull(quoteInfo.get("CUSTOMER_CC"));
			form.setPaypalTransactionId(paypalTransactionId);
			// setRequoteDetail(form,   paymentBean ,db);
			return "m6780ReviewRequote";
		}
		else if("PO".equals(form.getPaymentMethod())){
			//pay by po
			// ???
			this.payByPo(request,form, paymentBean,db);
			String rmaNo=setRequoteDetail(form,   paymentBean ,db);
			//send email
			sendRequotePaymentMail(form,request, rmaNo);
			return "m6780ReviewRequote";
		}
		String rmaNo = avoidNull(quoteInfo.get("RMA_NO"));
		String vatStr = avoidNull(quoteInfo.get("VAT"));
		Double nVat = JavaLangUtil.parseDouble(vatStr);
		double taxRate = null==nVat?0: nVat / 100.0;

		double freight=0.0, subtotal = 0.0, taxAmount;
		List<Map<String, Object>> quotaionDetailItems = paymentBean.getQuotaionDetailByQuotationId(form.getQuoteId());
		List<Double> listAmount = new ArrayList<>();
		List<String> listItems = new ArrayList<>();
		List<Integer> listQty = new ArrayList<>();

        long negItemCount = quotaionDetailItems.stream().
                filter( detailItem-> Double.parseDouble(avoidNull((detailItem.get("UNIT_PRICE"))))<=0).count();
        if(negItemCount>0) {
            // there's negative item, combine them together
            String itemName = "SERVICE FEE";
			Double totalAmount = quotaionDetailItems.stream().map(qdItem -> Double.parseDouble(avoidNull((qdItem.get("UNIT_PRICE")))) *
							Integer.parseInt(avoidNull((qdItem.get("QUANTITY")))))
					.reduce(0.0, Double::sum);
			listAmount.add(totalAmount);
			listQty.add(1);
			listItems.add(itemName);
        }
        else {
			// no need to combine, list all items
            for (Map<String, Object> qdItem : quotaionDetailItems) {
                String COST_TYPE_ID = avoidNull((qdItem.get("COST_TYPE_ID")));
                Double itemPrice = Double.valueOf(avoidNull((qdItem.get("UNIT_PRICE"))));
                Integer itemQty = Integer.valueOf(avoidNull((qdItem.get("QUANTITY"))));
                String itemName = avoidNull((qdItem.get("ITEM_NAME")));
                if (COST_TYPE_ID.equals("2")) {
                    // get freight
                    freight = itemPrice;
                } else if (COST_TYPE_ID.equals("10")) {
                    // get old price
                    listItems.add("PAID AMOUNT");
//						listAmount.add(Double.valueOf(formatter.format(itemPrice)));
                    listAmount.add(itemPrice);
                    subtotal += (itemPrice * itemQty);
                    listQty.add(itemQty);
                } else {
                    // calculate subtotal
                    subtotal += (itemPrice * itemQty);
                    listItems.add(itemName);
                    listAmount.add(itemPrice);
                    listQty.add(itemQty);
                }
            }
        }

        // calculate rate
		taxAmount = subtotal * taxRate;
		double [] aMount=ArrayUtils.toPrimitive(listAmount.toArray(new Double[0]));
		int[] aItemQty = ArrayUtils.toPrimitive(listQty.toArray(new Integer[0]));
		String currencyId = avoidNull(quoteInfo.get("CURRENCY"));
		SelectTypeUtil util = new SelectTypeUtil(db);
		String currencyName= util.getSelectNameById("currency", currencyId);
		String nextPage = placeOrder(form,form.getQuoteId() ,rmaNo, currencyName, aMount,
				listItems.toArray(new String[0]),aItemQty, freight, taxAmount, request, response,db);

		if(null==nextPage)//successfull
			return null;
		else{
			//failed, do nothing, just let it direct to failure page
			return "m6780ReviewRequote";
		}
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
	private String  processPaypalSuccess(HttpServletRequest request, M6780PayGUKQuoteActionForm form,
		SOPaymentBean paymentBean, DBBean db ) 
		throws SQLException, MSSException
	{
		//This Pay SO is used by GUSA and GUK
		String quoteId=form.getQuoteId();
		String groId = new RMAQuoteBean().getQuoteGroId(db, quoteId);
		PaypalSDKHelper paypal = new PaypalSDKHelper(groId);
		String orderId = request.getParameter("token");

		Map<String, Object> nvp = paypal.captureOrder(orderId);
		//then call DoExpressCheckOut
		if(!avoidNull(nvp.get("message")).isEmpty()){
			String msg = "PayPal Error: "+ nvp.get("message");
			form.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
			return   "m6780ReviewRequote";
		}
		//get transaction id
		String paypalTransactionId =  avoidNull( nvp.get("captureId") );
		form.setPaypalTransactionId(paypalTransactionId);
		if(quoteId.startsWith("QR")){
			paymentBean.updateRequotePayment(form.getQuoteId(), paypalTransactionId,null);
			paymentBean.updateRmaDetailPayment(form.getQuoteId());
		}
		//commit db, then send mail
		db.commit();


		String nextPage="m6780ReviewRequote";
		String rmaNo =setRequoteDetail(form,   paymentBean ,db);
		//send email
		sendRequotePaymentMail(form,request, rmaNo);

		//then direct to success page
		form.setMessage("Thank you for your payment!", GSSActionForm.SUCCESS_MESSAGE);
		return nextPage;		
		
	}

	//Pay the quote by PO
    private void  payByPo(HttpServletRequest request, M6780PayGUKQuoteActionForm form,SOPaymentBean paymentBean, DBBean db)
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
			// String nextPage="m6780ReviewRequote";

			//then direct to success page
			form.setMessage("Quote is approved by your PO!", GSSActionForm.SUCCESS_MESSAGE);
        }
		else
			throw new MSSException("Invalid quote Id: "+form.getQuoteId());
    }
	
	/**
	 * set service requote detail
	 * @param db
	 * @param form
	 * @throws SQLException ,MSSException
	 */
	private String setRequoteDetail(M6780PayGUKQuoteActionForm form, SOPaymentBean paymentBean, DBBean db)
			throws MSSException, SQLException {
		Map<String, Object> orderDetail = JavaLangUtil.buildMap("today", new Date());
		// get quoteId
		String quoteId = form.getQuoteId();
		List<Map<String, Object>> itemList = paymentBean.getQuotaionDetailByQuotationId(quoteId);

		Map<String, Object> quotationOowInfo = paymentBean.getQuotaionOowByQuotationId(quoteId);

		// get remark
		String remark = avoidNull(quotationOowInfo.get("QUOT_REMARK"));
		orderDetail.put("remark", remark);
		// get tax
		String vatStr = avoidNull(quotationOowInfo.get("VAT"));
		Double nVat = JavaLangUtil.parseDouble(vatStr);
		double taxRate = null==nVat?0: nVat / 100.0;
		double subtotal = 0.0;
		double freight = 0.0;
		double total;
		double oldPrice = 0.0;
		// calculate total,subtotal,rate
		// get old price,freight
		for (Map<String, Object> quoteItem : itemList) {
			String COST_TYPE_ID = avoidNull((quoteItem.get("COST_TYPE_ID")));
			if (COST_TYPE_ID.equals("2")) {
				// get freight
				freight = Double.parseDouble(avoidNull((quoteItem.get("UNIT_PRICE"))));
			} else if (COST_TYPE_ID.equals("10")) {
				// get old price
				oldPrice = Double.parseDouble(avoidNull((quoteItem.get("UNIT_PRICE"))));
			} else {
				// calculate subtotal
				subtotal += (Double.parseDouble(avoidNull((quoteItem.get("UNIT_PRICE"))))
						* Double.parseDouble(avoidNull((quoteItem.get("QUANTITY")))));
			}
		}
		NumberFormat formatter = new DecimalFormat("#0.00");
		RMAQueryBean queryBean = new RMAQueryBean();
		String rmaNo = avoidNull(quotationOowInfo.get("RMA_NO"));
		Map<String, Object> rmaInfo = queryBean.getRmaInfo(db, rmaNo);
		if(null==rmaInfo)
			throw new MSSException("Unable to find RMA");
		String tpmId = avoidNull(rmaInfo.get("DEPOT_SYS_ID"));
		String groId = paymentBean.getQuoteAdminSiteId(tpmId);
		// calculate rate
		double taxValue = (subtotal + freight)* taxRate; // for GUK, freight will be taxed
		if(new ConfigSet().getConfig("gusa_sys_id").equals(groId)){
			// recalculate tax
			taxValue = subtotal*taxRate + freight;// GUSA doesn't charge tax on freight
		}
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

		//get vendor address
		List<Map<String,Object>> addressFromList = paymentBean.getAddressByOrgId(groId, AddressType.ORG_SHIPPING_ADDRESS);
		if(CollectionUtils.isEmpty(addressFromList))
			throw new MSSException("Unable to find shipping address!");
		Map<String, Object> shipAddr = addressFromList.get(0);
		//set addressFrom
		String addressFrom = avoidNull(shipAddr.get("COMPANY_NAME")) + "<br>"
				+ avoidNull(shipAddr.get("ADDRL1")) + ","
				+ avoidNull(shipAddr.get("ADDRL2")) + "<br>"
				+ avoidNull(shipAddr.get("CITY")) + "," + avoidNull(shipAddr.get("STATE")) + " "
				+ avoidNull(shipAddr.get("POSTCODE")) + "<br>"
				+ avoidNull(shipAddr.get("COUNTRY"));
		orderDetail.put("addressFrom", addressFrom);
		List <Map<String,Object>> billToAddressList = paymentBean.getBillToByRmaNo(rmaNo);
		if(CollectionUtils.isEmpty(billToAddressList))
			throw new MSSException("Unable to find your ship from address!");
		Map<String, Object> billAddr = billToAddressList.get(0);
		//set strBillToAddress
		String strBillToAddress = avoidNull(billAddr.get("COMPANY_NAME")) + "<br>"
				+ avoidNull(billAddr.get("ADDRL1")) + ","
				+ avoidNull(billAddr.get("ADDRL2")) + "<br>"
				+ avoidNull(billAddr.get("CITY")) + "," + avoidNull(billAddr.get("STATE")) + " "
				+ avoidNull(billAddr.get("POSTCODE")) + "<br>"
				+ avoidNull(billAddr.get("COUNTRY"));
		//set shipToAddress
		orderDetail.put("billToAddress", strBillToAddress);
		//set shipToContact
		orderDetail.put("billToContact", avoidNull(billAddr.get("CONTACT_FIRNAME"))
				+"/"+ avoidNull(billAddr.get("CELL_PHONE")));

		form.setQuoteDetail(orderDetail);
		return rmaNo;
	}
	
	/**
	 * crom add 2017/09/12 10:38
	 * Send mail after payment is completed
	 * @param form
	 * @param request
	 */
	private void sendRequotePaymentMail(M6780PayGUKQuoteActionForm form, HttpServletRequest request, String rmaNo)   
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
}
