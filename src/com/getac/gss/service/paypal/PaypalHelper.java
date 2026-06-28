package com.getac.gss.service.paypal;

/**
 * Document   : PaypalHelper.java
 * Description: 
 * Created	  : Sep 10, 2016
 * @author    : lianfei.chen
 * 
 */

import java.util.*;
import java.io.*;
import java.math.RoundingMode;
import java.net.*;
import java.text.DecimalFormat;

import javax.servlet.http.HttpServletResponse;

import com.mitac.utils.ConfigSet;
import com.mitac.utils.JavaLangUtil;
/**
 * Class      : PaypalHelper
 * Description: 
 * Created	  : Sep 10, 2016
 * @author    : lianfei.chen
 *
 */
public class PaypalHelper
{
	//paypal default transaction parament
	final public static String PAYMENT_TYPE="Sale";
	final public static String DEFAULT_CURRENCY_CODE = "USD";
	final public static double DEfAULT_VAT=0.0;
	
	//GUK
//	private String gv_APIUserName	= "shopguk-facilitator_api1.gmail.com";//"lawrencehold-facilitator_api1.yahoo.com";//"lawrencehold-facilitator_api1.outlook.com";//
//	private String gv_APIPassword	= "C8PCGZSXTR697EBV";//"68N3RDH42AR2BBVG";//"VTR7Q6Q7GXLUYT3U";//
//	private String gv_APISignature = "AFcWxV21C7fd0v3bYYYRCpSSRl31AZU1K9RYxxCdY7jlYFMgJoCApvAz";//"AQDNeOQN2dOhX7TA1He0H76LvQKoAG7xA5CEmZf1vEx1sa5uxijcu54e";//"AEW64yU.-Sp7S9wZ8fqjwnLJD5XkAnHoGC8nbBP0m8xrTiKxm.LVjeUW";//
	//GUSA Business Account
	private String gv_APIUserName;//	= "shopgetacusa-facilitator_api1.gmail.com";
	private String gv_APIPassword;//	= "Y7FGBUNFUATRGQVG";
	private String gv_APISignature;// = "AFcWxV21C7fd0v3bYYYRCpSSRl31A1JMQU2h45JcLlo82-AybxQHr51q";
	
	private String gv_APIEndpoint=null;
	private String PAYPAL_URL=null;
	private final String DEFAULT_ENCODE="UTF-8";
	
	//BN Code is only applicable for partners
	//private String gv_BNCode		= "PP-ECWizard"; 
	
 
		
	/*
	Servers for NVP API
	Sandbox: https://api-3t.sandbox.paypal.com/nvp
	Live: https://api-3t.paypal.com/nvp
	*/
	 
	/*
	Redirect URLs for PayPal Login Screen
	Sandbox: https://www.sandbox.paypal.com/webscr?cmd=_express-checkout&token=XXXX
	Live: https://www.paypal.com/cgi-bin/webscr?cmd=_express-checkout&token=XXXX
	*/
	
	private String gv_Version	="109.0";//"93";// 
	public PaypalHelper(String groId)
	{
 
		ConfigSet cs = new ConfigSet();
		if (!ConfigSet.IS_LIVE_SERVER)
		{
			//sandbox environment
			gv_APIEndpoint = "https://api-3t.sandbox.paypal.com/nvp";
			PAYPAL_URL = "https://www.sandbox.paypal.com/webscr?cmd=_express-checkout&token=";
			
			gv_APIUserName = cs.getConfig("TEST_PAYPAL_GUSA_API_USERNAME");
			gv_APIPassword = cs.getConfig("TEST_PAYPAL_GUSA_API_PASSWORD");
			gv_APISignature = cs.getConfig("TEST_PAYPAL_GUSA_API_SIGNATURE");
		}
		else
		{
			//product/live environment
			gv_APIEndpoint = "https://api-3t.paypal.com/nvp";
			PAYPAL_URL = "https://www.paypal.com/cgi-bin/webscr?cmd=_express-checkout&token=";
			if(new ConfigSet().getConfig("gusa_sys_id").equals(groId)){
				gv_APIUserName = cs.getConfig("LIVE_PAYPAL_GUSA_API_USERNAME");
				gv_APIPassword = cs.getConfig("LIVE_PAYPAL_GUSA_API_PASSWORD");
				gv_APISignature = cs.getConfig("LIVE_PAYPAL_GUSA_API_SIGNATURE");
			}
			else if(new ConfigSet().getConfig("GUK_SYS_ID").equals(groId)){
				gv_APIUserName = cs.getConfig("LIVE_PAYPAL_GUK_API_USERNAME");
				gv_APIPassword = cs.getConfig("LIVE_PAYPAL_GUK_API_PASSWORD");
				gv_APISignature = cs.getConfig("LIVE_PAYPAL_GUK_API_SIGNATURE");
			}
			else if(new ConfigSet().getConfig("GVS_SYS_ID").equals(groId)){
				gv_APIUserName = cs.getConfig("LIVE_PAYPAL_GVS_API_USERNAME");
				gv_APIPassword = cs.getConfig("LIVE_PAYPAL_GVS_API_PASSWORD");
				gv_APISignature = cs.getConfig("LIVE_PAYPAL_GVS_API_SIGNATURE");
				
			}
		} 
	}
	
	
	/**
	 * encode URL using UTF-8 
	 * @param s
	 * @return
	 */
	private String encodeString(String s)
	{
		String str = null;

        try {
            str = URLEncoder.encode(s, DEFAULT_ENCODE);
        } catch (UnsupportedEncodingException e) {
            // The system should always have the platform default
        }
        return str;
	}
	/**
	 * decode String using UTF-8 
	 * @param s
	 * @return
	 */
    public  String decodeString(String s) {

        String str = null;

        try {
            str =  URLDecoder.decode(s, DEFAULT_ENCODE);
        } catch (UnsupportedEncodingException e) {
            // The system should always have the platform default
        }

        return str;
    }
	
	/*********************************************************************************
	  * CallShortcutExpressCheckout: Function to perform the SetExpressCheckout API call 
	  *
	  * Inputs:  
	  *		paymentAmount:  	Total value of the shopping cart
	  *		currencyCodeType: 	Currency code value the PayPal API
	  *		paymentType: 		paymentType has to be one of the following values: Sale or Order or Authorization
	  *		returnURL:			the page where buyers return to after they are done with the payment review on PayPal
	  *		cancelURL:			the page where buyers return to when they cancel the payment review on PayPal	  
	  *
	  * Output: Returns a HashMap<String,Object> object containing the response from the server.
	  *  if nvp.get("ACK").equalsIgnoreCase("Success") means this call successfully
	*********************************************************************************/
	public Map<String,Object> CallShortcutExpressCheckout( double[] aItemAmount, String paymentDesc, String [] aItemName,
		String currencyCodeType, String paymentType, String returnURL, String cancelURL )
	{
		int[] aItemQty = new int[aItemName.length];
		for(int iPtr=0;iPtr<aItemQty.length;iPtr++)
			aItemQty[iPtr]=1;
		return CallShortcutExpressCheckout(aItemAmount, paymentDesc,aItemName,aItemQty,currencyCodeType,paymentType ,returnURL,cancelURL);
	}
	public Map<String,Object> CallShortcutExpressCheckout( double[] aItemPrice, String paymentDesc, String [] aItemName,
			int [] aItemQty,String currencyCodeType, String paymentType, String returnURL, String cancelURL )
	{
		/* 
		Construct the parameter string that describes the PayPal payment
		the varialbes were set in the web form, and the resulting string
		is stored in $nvpstr
		*/
		//calculate total amount
		double ttlAmount=0;
		for(int iPtr=0;iPtr<aItemPrice.length;iPtr++)
		{
			aItemPrice[iPtr] = JavaLangUtil.round(aItemPrice[iPtr], 2);
			ttlAmount += aItemPrice[iPtr]*aItemQty[iPtr];
		}
		ttlAmount = JavaLangUtil.round(ttlAmount,2);
		
		DecimalFormat df = new DecimalFormat("#.##");
		df.setRoundingMode(RoundingMode.HALF_UP);
	    String nvpstr = "&PAYMENTREQUEST_0_AMT=" + df.format(ttlAmount) 
	    	+ "&PAYMENTREQUEST_0_PAYMENTACTION=" + paymentType  
	    	+ "&PAYMENTREQUEST_0_DESC="+encodeString(paymentDesc)
	    	+ "&PAYMENTREQUEST_0_CURRENCYCODE=" + currencyCodeType;
	    for(int item=0;item<aItemPrice.length;item++){
	    	nvpstr+= "&L_PAYMENTREQUEST_0_NAME"+item+"="+encodeString(aItemName[item])  
	    	+ "&L_PAYMENTREQUEST_0_QTY"+item+"="+aItemQty[item]
	    	+ "&L_PAYMENTREQUEST_0_AMT"+item+"="+df.format(aItemPrice[item]);
	    }
	    nvpstr	+= "&NOSHIPPING=1" 
	    	+ "&RETURNURL=" + encodeString( returnURL ) 
	    	+ "&CANCELURL=" + encodeString( cancelURL ) 
	    	+ "&LANDINGPAGE=Billing";

		/* 
		Make the call to PayPal to get the Express Checkout token
		If the API call succeded, then redirect the buyer to PayPal
		to begin to authorize payment.  If an error occured, show the
		resulting errors
		*/
		
	    Map<String,Object> nvp = httpcall("SetExpressCheckout", nvpstr);
//		String strAck = nvp.get("ACK").toString();
//		if(strAck !=null && strAck.equalsIgnoreCase("Success"))
//		{
//			session.setAttribute("TOKEN", nvp.get("TOKEN").toString());
//		}
		
		return nvp;
	}

	/*********************************************************************************
	  * CallMarkExpressCheckout: Function to perform the SetExpressCheckout API call 
	  *
	  * Inputs:  
	  *		paymentAmount:  	Total value of the shopping cart
	  *		currencyCodeType: 	Currency code value the PayPal API
	  *		paymentType: 		paymentType has to be one of the following values: Sale or Order or Authorization
	  *		returnURL:			the page where buyers return to after they are done with the payment review on PayPal
	  *		cancelURL:			the page where buyers return to when they cancel the payment review on PayPal
	  *		shipToName:		the Ship to name entered on the merchant's site
	  *		shipToStreet:		the Ship to Street entered on the merchant's site
	  *		shipToCity:			the Ship to City entered on the merchant's site
	  *		shipToState:		the Ship to State entered on the merchant's site
	  *		shipToCountryCode:	the Code for Ship to Country entered on the merchant's site
	  *		shipToZip:			the Ship to ZipCode entered on the merchant's site
	  *		shipToStreet2:		the Ship to Street2 entered on the merchant's site
	  *		phoneNum:			the phoneNum  entered on the merchant's site  
	  *
	  * Output: Returns a HashMap<String,Object> object containing the response from the server.
	  * 	if nvp.get("ACK").equalsIgnoreCase("Success") means this call successfully
	*********************************************************************************/
	public Map<String,Object> CallMarkExpressCheckout( String paymentAmount, String currencyCodeType, String paymentType, String returnURL, 
								String cancelURL, String shipToName, String shipToStreet, String shipToStreet2,String shipToCity, String shipToState,
								String shipToCountryCode, String shipToZip,  String phoneNum , String itemName )
	{

		
		/* 
		Construct the parameter string that describes the PayPal payment
		the varialbes were set in the web form, and the resulting string
		is stored in $nvpStr
		*/
	    String nvpStr = "ADDROVERRIDE=1&PAYMENTREQUEST_0_AMT=" + paymentAmount 
	    	+ "&PAYMENTREQUEST_0_PAYMENTACTION=" + paymentType 
	    	+ "&PAYMENTREQUEST_0_CURRENCYCODE=" + currencyCodeType 
	    	+ "&PAYMENTREQUEST_0_DESC="+encodeString(itemName)
	    	+ "&L_PAYMENTREQUEST_0_NAME0="+encodeString(itemName)  
	    	+ "&L_PAYMENTREQUEST_0_QTY0=1"  
	    	+ "&L_PAYMENTREQUEST_0_AMT0="+paymentAmount
	    	+ "&RETURNURL=" + encodeString( returnURL ) 
	    	+ "&CANCELURL=" + encodeString( cancelURL );
		nvpStr = nvpStr + "&PAYMENTREQUEST_0_SHIPTONAME=" + shipToName 
						+ "&PAYMENTREQUEST_0_SHIPTOSTREET=" + shipToStreet 
						+ "&PAYMENTREQUEST_0_SHIPTOSTREET2=" + shipToStreet2;
		nvpStr = nvpStr + "&PAYMENTREQUEST_0_SHIPTOCITY=" + shipToCity 
						+ "&PAYMENTREQUEST_0_SHIPTOSTATE=" + shipToState 
						+ "&PAYMENTREQUEST_0_SHIPTOCOUNTRYCODE=" + shipToCountryCode;
		nvpStr = nvpStr + "&PAYMENTREQUEST_0_SHIPTOZIP=" + shipToZip 
						+ "&PAYMENTREQUEST_0_SHIPTOPHONENUM" + phoneNum;

		/* 
		Make the call to PayPal to set the Express Checkout token
		If the API call succeded, then redirect the buyer to PayPal
		to begin to authorize payment.  If an error occured, show the
		resulting errors
		*/
		
	    Map<String,Object> nvp = httpcall("SetExpressCheckout", nvpStr);
//		String strAck = nvp.get("ACK").toString();
//	    if(strAck !=null && (strAck.equalsIgnoreCase("Success") || strAck.equalsIgnoreCase("SuccessWithWarning")))
//		{
//			session.setAttribute("TOKEN", nvp.get("TOKEN").toString());
//		}			
		return nvp;
	}


	/*********************************************************************************
	  * GetExpressCheckoutDetails: Function to perform the GetExpressCheckoutDetails API call 
	  *
	  * Inputs:  None
	  *
	  * Output: Returns a HashMap<String,Object> object containing the response from the server.
	  * 	nvp.get("ACK").toString().equalsIgnoreCase("Success") ||.equalsIgnoreCase("SuccessWithWarning")
	  * 	it return successfully
	*********************************************************************************/
	public Map<String,Object> GetExpressCheckoutDetails( String token)
	{
		/* 
		Build a second API request to PayPal, using the token as the
		ID to get the details on the payment authorization
		*/
	    
		String nvpstr= "&TOKEN=" + token;

	   /*
	    Make the API call and store the results in an array.  If the
		call was a success, show the authorization details, and provide
		an action to complete the payment.  If failed, show the error
		*/
	    
		Map<String,Object> nvp = httpcall("GetExpressCheckoutDetails", nvpstr);
		if(null==nvp)
			return nvp;
//		String strAck = nvp.get("ACK").toString();
//	    if(strAck !=null && (strAck.equalsIgnoreCase("Success") || strAck.equalsIgnoreCase("SuccessWithWarning")))
//		{
//	    	if(null!=nvp.get("PAYERID"))
//	    		session.setAttribute("PAYERID", nvp.get("PAYERID").toString());
//		}			
		return nvp;
	}
	
	/*********************************************************************************
	  * ConfirmPayment: Function to perform the DoExpressCheckoutPayment API call 
	  *
	  * Inputs:  None
	  *
	  * Output: Returns a HashMap<String,Object> object containing the response from the server.
	*********************************************************************************/
	public Map<String,Object> ConfirmPayment( String finalPaymentAmount,  
		String token, String currencyCodeType, String paymentType, String payerID, String serverName)
	{

		/*
		'----------------------------------------------------------------------------
		'----	Use the values stored in the session from the previous SetEC call	
		'----------------------------------------------------------------------------
		*/
//		String token 			=  session.getAttribute("TOKEN").toString();
//		String currencyCodeType	=  session.getAttribute("currencyCodeType").toString();
//		String paymentType 		=  session.getAttribute("paymentType").toString();
//		String payerID 			=  session.getAttribute("PAYERID").toString();
//		String serverName 		=  request.getServerName();

		String nvpstr  = "&TOKEN=" + token 
						+ "&PAYERID=" + payerID 
						+ "&PAYMENTREQUEST_0_PAYMENTACTION=" + paymentType 
						+"&PAYMENTREQUEST_0_AMT=" + finalPaymentAmount;
		nvpstr = nvpstr + "&PAYMENTREQUEST_0_CURRENCYCODE=" + currencyCodeType 
						+ "&IPADDRESS=" + serverName;
		
	    /* 
		Make the call to PayPal to finalize payment
		If an error occured, show the resulting errors
	    */
		Map<String,Object> nvp = httpcall("DoExpressCheckoutPayment", nvpstr);
		
		return nvp;
	}

	/**
	 * do Direct payment with credit/debit card detail
	 * @param paymentType
	 * @param paymentAmount
	 * @param creditCardType
	 * @param creditCardNumber
	 * @param expDate
	 * @param cvv2
	 * @param firstName
	 * @param lastName
	 * @param street
	 * @param city
	 * @param state
	 * @param zip
	 * @param countryCode
	 * @param currencyCode
	 * @param IPAddress
	 * @return
	 */
	Map<String, Object> DirectPayment(String paymentType, String paymentAmount, String creditCardType,
		String creditCardNumber, String expDate, String cvv2, String firstName, String lastName, String street,
		String city, String state, String zip, String countryCode, String currencyCode, String IPAddress)
	{
		String nvpStr = "Amt=" + paymentAmount + "&PAYMENTACTION=" + paymentType;
		nvpStr += "&IPADDRESS=" + IPAddress;
		nvpStr += "&CREDITCARDTYPE=" + creditCardType 
				+ "&ACCT=" + creditCardNumber 
				+ "&EXPDATE=" + expDate + "&CVV2="+ cvv2;
		nvpStr += "&FIRSTNAME=" + firstName + "&LASTNAME=" + lastName + "&STREET=" + street + "&CITY=" + city
			+ "&STATE=" + state + "&COUNTRYCODE=" + countryCode + "&ZIP=" + zip;
		nvpStr += "&CURRENCYCODE=" + currencyCode;

		return httpcall("DoDirectPayment", nvpStr);
	}
	
	/**
	 * get transaction detail
	 * @param transactionId
	 * @return
	 */
	public Map<String,Object> GetTransactionDetails( String transactionId)
	{
		/* 
		Build a second API request to PayPal, using the token as the
		ID to get the details on the payment authorization
		*/
	    
		String nvpstr= "&TRANSACTIONID=" + transactionId;

	   /*
	    Make the API call and store the results in an array.  If the
		call was a success, show the authorization details, and provide
		an action to complete the payment.  If failed, show the error
		*/
	    
		Map<String,Object> nvp = httpcall("GetTransactionDetails", nvpstr);
		if(null==nvp)
			return nvp;
//		String strAck = nvp.get("ACK").toString();
//	    if(strAck !=null && (strAck.equalsIgnoreCase("Success") || strAck.equalsIgnoreCase("SuccessWithWarning")))
//		{
//	    	if(null!=nvp.get("PAYERID"))
//	    		session.setAttribute("PAYERID", nvp.get("PAYERID").toString());
//		}			
		return nvp;
	}	
	
	/*********************************************************************************
	  * httpcall: Function to perform the API call to PayPal using API signature
	  * 	@methodName is name of API  method.
	  * 	@nvpStr is nvp string.
	  * returns a NVP string containing the response from the server.
	*********************************************************************************/
	public Map<String,Object> httpcall( String methodName, String nvpStr)
	{
//		String version = "2.3";
		String agent = "Mozilla/4.0";
		String respText = "";
		Map<String,Object> nvp=null;

		//deformatNVP( nvpStr );	
		String encodedData = "METHOD=" + methodName + "&VERSION=" + gv_Version + "&PWD=" + gv_APIPassword 
			+ "&USER=" + gv_APIUserName + "&SIGNATURE=" + gv_APISignature + nvpStr+"&SOLUTIONTYPE=Sole";// + "&BUTTONSOURCE=" + gv_BNCode;

		try 
		{
			URL postURL = new URL( gv_APIEndpoint );
			HttpURLConnection conn = (HttpURLConnection)postURL.openConnection();

			// Set connection parameters. We need to perform input and output, 
	        // so set both as true. 
			conn.setDoInput (true);
			conn.setDoOutput (true);

			// Set the content type we are POSTing. We impersonate it as 
			// encoded form data 
			conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
			conn.setRequestProperty( "User-Agent", agent );

			//conn.setRequestProperty( "Content-Type", type );
			conn.setRequestProperty( "Content-Length", String.valueOf( encodedData.length()) );
			conn.setRequestMethod("POST");
			
	        // get the output stream to POST to. 
			DataOutputStream output = new DataOutputStream( conn.getOutputStream());
			output.writeBytes( encodedData );
			output.flush();
	        output.close ();
			
			// Read input from the input stream.
			//DataInputStream  in = new DataInputStream (conn.getInputStream()); 
	    	int rc = conn.getResponseCode();
			if ( rc != -1)
			{
				BufferedReader is = new BufferedReader(new InputStreamReader( conn.getInputStream()));
				String _line = null;
				while(((_line = is.readLine()) !=null))
				{
					respText = respText + _line;
				}			
				nvp = deformatNVP( respText );
			}
			return nvp;
		}
		catch( IOException e )
		{
			// handle the error here
			e.printStackTrace();
			return null;
		}
	}
	
	/*********************************************************************************
	  * deformatNVP: Function to break the NVP string into a HashMap
	  * 	pPayLoad is the NVP string.
	  * returns a HashMap<String,Object> object containing all the name value pairs of the string.
	*********************************************************************************/
	public Map<String,Object> deformatNVP( String pPayload )
	{
		HashMap<String,Object> nvp = new HashMap<String,Object>(); 
		StringTokenizer stTok = new StringTokenizer( pPayload, "&");
		while (stTok.hasMoreTokens())
		{
			StringTokenizer stInternalTokenizer = new StringTokenizer( stTok.nextToken(), "=");
			if (stInternalTokenizer.countTokens() == 2)
			{
				String key = decodeString( stInternalTokenizer.nextToken());
				String value = decodeString( stInternalTokenizer.nextToken());
				nvp.put( key.toUpperCase(), value );
			}
		}
		return nvp;
	}
	
	/*********************************************************************************
	  * RedirectURL: Function to redirect the user to the PayPal site
	  * 	token is the parameter that was returned by PayPal
	  * returns a HashMap<String,Object> object containing all the name value pairs of the string.
	*********************************************************************************/
	public void RedirectURL( String token, HttpServletResponse response )
	{
		String payPalURL = PAYPAL_URL + token+"&xo_node_fallback=true&force_sa=true&fallback=1&landing=guest"; 
		
		//response.sendRedirect( payPalURL );
		response.setStatus(302);
		response.setHeader( "Location", payPalURL );
		response.setHeader( "Connection", "close" );
	}
	
	
 
}
