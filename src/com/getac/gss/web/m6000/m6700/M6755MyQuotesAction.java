/**
 * 
 */
package com.getac.gss.web.m6000.m6700;

import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.ActionForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;


import com.getac.gss.service.paypal.PaypalHelper;
import com.getac.gss.service.rma.PreRMAQuoteBean;

import com.getac.gss.service.rma.RMAQueryBean;
import com.getac.gss.service.rma.RMAQuoteBean;
import com.getac.gss.web.GSSBaseController;
import com.mitac.db.DBBean;
import com.mitac.mail.DownPage;
import com.mitac.struts.GSSActionForm;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.ListTool;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;
import com.mitac.utils.WebUtil;

/**
 * @author LianFei
 *
 */
@Controller
public class M6755MyQuotesAction extends GSSBaseController
{
	private final Map<String, Object> m6755Map = JavaLangUtil.buildMap(
			"m6755MyQuotes", "/GUSAWeb/web/pages/M6755MyQuotes.jsp",
			"m6755ConfirmQuote", "/GUSAWeb/web/pages/M6755ConfirmQuote.jsp",
			"m6755ApproveQuoteSuccess", "/GUSAWeb/web/pages/M6755ApproveQuoteSuccess.jsp",
			"m6755PayFailure", "/GUSAWeb/web/pages/M6755PayFailure.jsp"
	);

	/**
	 * Controller entry point for M6755 My Quotes Action
	 */
	@RequestMapping(value = {"/m6755MyQuotesAction", "/m6755MyQuotesAction.do"}, method = { RequestMethod.POST, RequestMethod.GET })
	public String execute(@ModelAttribute("m6755MyQuotesForm") M6755MyQuotesActionForm form, HttpServletRequest request,
						  HttpServletResponse response, Model model) {
		String fw = super.execute(form, request, response);
		model.addAttribute("m6755MyQuotesForm", form);
		Object mapFw = m6755Map.get(fw);
		return null != mapFw ? mapFw.toString() : fw;
	}

	/**
	 * for send Email, we don't need to check login
	 */
	@Override
	public boolean checkLogin(ActionForm form)
	{
		M6755MyQuotesActionForm m3340Form = (M6755MyQuotesActionForm)form;
		String method = m3340Form.getMethod();
		return !"getEmailContent".equalsIgnoreCase(method);
	}
	/**
	 * main entrance of M6755 My Quotes
	 */
	@Override
	public String processAction(ActionForm actionForm, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException, MSSException
	{
		String nextPage = "m6755MyQuotes";

		M6755MyQuotesActionForm form = (M6755MyQuotesActionForm) actionForm;
		String method = NullTranslator.avoidNull(form.getMethod());
		PreRMAQuoteBean preRMAQuoteBean = new PreRMAQuoteBean();
		RMAQuoteBean rmaQuoteBean = new RMAQuoteBean();
		HttpSession session = request.getSession(true);
		String comSysId = (String) session.getAttribute("com_sys_id");
		String empSysId = (String) session.getAttribute("emp_sys_id");

		//noinspection IfCanBeSwitch
		if("acceptQuote".equals(method))
		{
			//continue RMA, guide it to new RMA function
			Map<String,Object> quoteInfo=preRMAQuoteBean.getPreRMAQuoteDetail(form.getQuoteId(), db);
			if(null==quoteInfo)
				throw new MSSException("Unable to find the Quote");
			String actionEncode = NullTranslator.avoidNull(quoteInfo.get("ACTION_ENCODE"));
			String funcId=actionEncode.contains("M3341")?"M3341":"M3340";
			String isVW = NullTranslator.avoidNull(session.getAttribute("isVWLogin"));
			String url = "/m3340CreateRMAAction.do?method=layoutConfirmation&funcId="+funcId;
			if("true".equals(isVW) && funcId.equals("M3340"))
				url = "/m3342CreateVWRMAAction.do?method=layoutConfirmation&funcId="+funcId;
			if(funcId.equals("M3340")) 
				url+="&warrantyId=1";

			String utf8 = StandardCharsets.UTF_8.toString();
			url+="&sn="+ quoteInfo.get("SN");
			url+="&pn="+ quoteInfo.get("PN");
			url+="&model="+ quoteInfo.get("MODEL");
			url+="&primaryFaultArea="+ quoteInfo.get("PRIMARY_FAULT_CATEGORY_ID");
			url+="&problemCode="+ quoteInfo.get("SYMPTOM_ID");
			try
			{
				url+="&formEncode="+ URLEncoder.encode(actionEncode,utf8);
			}
			catch (UnsupportedEncodingException e)
			{
				e.printStackTrace();
			}

			return "redirect:" + url;

		}
		else if ("cancelQuote".equals(method))
		{
			//cancel quote
			preRMAQuoteBean.cancelPreRMAQuote(form.getQuoteId(), empSysId, db);
		}
		else if ("enterRMAQuote".equals(method))
		{
			//going to approve RMA Quote, layout approve/reject page
			//set isPOCustomer 
			RMAQueryBean queryBean = new RMAQueryBean();
			boolean isPOCustomer = queryBean.isPOCustomer(comSysId, db);
			String strIsPOCust = isPOCustomer?"1":"0";
			form.setIsPOCustomer(strIsPOCust);
			//set rmaQuoteInfo
			//quoteInfo.SN,quoteInfo.MODEL,quoteInfo.REPORTED_PROBLEM,quoteInfo.ACTUAL_SYMPTOM, quoteInfo.TOTAL_FEE
			String quoteId = form.getQuoteId();
			Map<String, Object> quoteInfo = rmaQuoteBean.getRMAQuoteInfo(quoteId, db);
			//check actual symptom
			if(null!=quoteInfo){
				String actualSymptom = (String) quoteInfo.get("ACTUAL_SYMPTOM");
				if(StringUtils.isEmpty(actualSymptom)){
					//this is old rma quote, get all the price item list 
					List<Map<String, Object>> quotePriceList = rmaQuoteBean.getQuotePriceList(db, quoteId);
					List<String> fields = db.getFields();
					String html = ListTool.convert2HTMLTable(quotePriceList,fields);
					quoteInfo.put("ACTUAL_SYMPTOM",html);
				}
			}
			form.setRmaQuoteInfo(quoteInfo);
			nextPage = "m6755ConfirmQuote";
		}
		
		
		else if ("approveRMAQuote".equals(method))
		{
			//approve current quote 
			boolean isPayByPO=  "PO".equalsIgnoreCase(form.getPaymentMethod());
			String quoteId = form.getQuoteId();
			Map<String, Object> quoteInfo = rmaQuoteBean.getRMAQuoteInfo(quoteId, db);
			String totalToPay = NullTranslator.avoidNull(quoteInfo.get("TOTAL_TO_PAY"));
			if(StringUtils.isNotEmpty(totalToPay) )
			{

                /*
				//pay by credit card
				double nToPay = Double.parseDouble(totalToPay);
				//go to paypal to pay the fee
				String currencyName = (String) quoteInfo.get("CURRENCY");
				nextPage = placeOrder(mapping,form,quoteId ,nToPay ,currencyName, db, request, response);
				if(null==nextPage)//successfull
					return null;
				else{
					//failed, do nothing, just let it direct to failure page
				}
                 */

				rmaQuoteBean.approveQuote(quoteId, NullTranslator.avoidNull(form.getCustomerPo()), "",
					NullTranslator.avoidNull(form.getCustomerRemark()) ,empSysId, db, !isPayByPO);

			}
			//commit db, then send mail
			db.commit();
			//send autoemail
			sendQuoteMail(db, form,request);

			prepareResultInfo(form,db );
			nextPage="m6755ApproveQuoteSuccess";
		}
		else if ("paySuccess".equals(method))
		{
			//customer successfully paid quote, so approve quote in DB
			nextPage=processPaypalSuccess(request,form, db, empSysId);
	
		}
		else if ("rejectRMAQuote".equals(method))
		{
			//reject current quote and return it back
			String quoteId = form.getQuoteId();
			rmaQuoteBean.rejectQuote(quoteId, NullTranslator.avoidNull(form.getCustomerRemark()) , empSysId, db);
		}
		else if("getEmailContent".equals(method)){
			prepareResultInfo(form,db );
			nextPage="m6755ApproveQuoteSuccess";
		}
		
		
		if(nextPage.equals("m6755MyQuotes")){
			List<Map<String,Object>> quoteList=preRMAQuoteBean.getOpenPreRMAQuotes(comSysId,db);
			form.setRecentQuoteList(quoteList);
			quoteList= rmaQuoteBean.getOpenRMAQuotes(comSysId,db);
			form.setOpenRMAQuoteList(quoteList);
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
	private void sendQuoteMail(DBBean db, M6755MyQuotesActionForm form, HttpServletRequest request) throws SQLException  
	{
        String quoteId=form.getQuoteId();
        String funcId = "M6755_APPROVED_GUSA_QUOTE";
		Map<String, Object> quoteInfo = new RMAQuoteBean().getRMAQuoteInfo(quoteId, db);	
		if(null==quoteInfo)
			return;
		Object rmaLineId = quoteInfo.get("RMA_LINE_SYS_ID");
		
		String url = "/MSS/sendMailAction.do?method=sendMail&funcId=" + funcId 
			+ "&lang=en"  
			+ "&QUOTE_SYS_ID="+ quoteId+"&RMA_LINE_SYS_ID="+rmaLineId;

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
	 * procedure whe PayPal succeeded
	 * @param request
	 * @param form
	 * @param db
	 * @param empSysId
	 * @return
	 * @throws SQLException
	 * @throws MSSException
	 */
	private String  processPaypalSuccess(HttpServletRequest request, M6755MyQuotesActionForm form,
		DBBean db, String empSysId) 
		throws SQLException, MSSException
	{
		//ex: http://gsstest.getac.com:8080/m3340CreateRMAAction.do?
		//token=EC-52039933BF222754K&PayerID=4BHY843H2X7B2&method=paySuccess&rmaId=xxx
		String groId = new RMAQuoteBean().getQuoteGroId(db, form.getQuoteId());
		PaypalHelper paypal = new PaypalHelper(groId);
		String token = request.getParameter("token");
		String payerId = request.getParameter("PayerID");
		Map<String, Object> nvp = paypal.GetExpressCheckoutDetails(token);
		
		//then call DoExpressCheckOut
		String paymentAmount=(String)nvp.get("AMT");
		String currencyCodeType=(String)nvp.get("CURRENCYCODE");
		//out.println("Currency="+currencyCodeType+",<br>Amount="+paymentAmount);
		String serverName =  request.getServerName();
		nvp = paypal.ConfirmPayment( paymentAmount,  
			token, currencyCodeType,   PaypalHelper.PAYMENT_TYPE,  payerId,   serverName);
		
		String strAck = NullTranslator.avoidNull(nvp.get("ACK")); 
		if(!(strAck.equals("Success") || strAck.equals("SuccessWithWarning")))
		{
			 
			return   "m6755ConfirmQuote";
		}
		//get transaction id
		String paypalTransactionId =  NullTranslator.avoidNull(nvp.get("PAYMENTINFO_0_TRANSACTIONID"));
		
		if(StringUtils.isNotEmpty(paymentAmount))
		{
			RMAQuoteBean rmaQuoteBean = new RMAQuoteBean();
			rmaQuoteBean.approveQuote(form.getQuoteId(), "", paypalTransactionId,
				NullTranslator.avoidNull(form.getCustomerRemark()) ,empSysId, db);
			
		}
		//commit db, then send mail
		db.commit();		
		//send email
		sendQuoteMail(db, form,request);
		//then direct to success page
		form.setMessage("Thank you for your payment!", GSSActionForm.SUCCESS_MESSAGE);
		prepareResultInfo(form,db );		
		return "m6755ApproveQuoteSuccess";		
		
	}
	
	//prepare result info
	private void prepareResultInfo(M6755MyQuotesActionForm form, DBBean db) throws SQLException
	{
		String quoteId = form.getQuoteId();
		RMAQuoteBean rmaQuoteBean = new RMAQuoteBean();
		Map<String, Object> quoteInfo = rmaQuoteBean.getRMAQuoteInfo(quoteId, db);
		form.setRmaQuoteInfo(quoteInfo);		
	}

	/**
	 * place an order using PayPal
	 * @param mapping
	 * @param form
	 * @param quoteId
	 * @param totalToPay
	 * @param db
	 * @param request
	 * @param response
	 * @return
	 * @throws SQLException
	 * @throws MSSException 
	 */
	@SuppressWarnings("unused")
	private String placeOrder(M6755MyQuotesActionForm form, String quoteId, double totalToPay,
						  String currencyName, DBBean db, HttpServletRequest request, HttpServletResponse response)
		throws SQLException, MSSException
	{
		String nextPage;
		String groId = new RMAQuoteBean().getQuoteGroId(db, quoteId);
		PaypalHelper paypal = new PaypalHelper(groId);
		String webRoot = WebUtil.getModuleUrl(request);
//		if(webRoot.contains("localhost:8080"))//debug
//			webRoot = webRoot.replaceAll("localhost:8080", "gsstest.getac.com:8080");
		String returnURL = webRoot+"/m6755MyQuotesAction.do?method=paySuccess&quoteId="+quoteId;
		String cancelURL = webRoot+"/m6755MyQuotesAction.do?method=enterRMAQuote&quoteId="+quoteId;
		
		double [] aAmount = {totalToPay};
		String [] aItemName = { "RMA Quote"};
		Map<String,Object> nvp = paypal.CallShortcutExpressCheckout (aAmount,"RMA Quote - "+quoteId,aItemName,  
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
			nextPage = "m6755PayFailure";
		}
		return nextPage;
	}	
}
