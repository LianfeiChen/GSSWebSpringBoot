package com.getac.gss.web.m3000.m3300;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.xml.bind.JAXBException;

import com.getac.gss.constants.*;
import com.getac.gss.service.paypal.Address;
import com.getac.gss.service.paypal.PayPalItem;
import com.getac.gss.service.paypal.PaypalSDKHelper;
import com.getac.gss.service.rma.*;
import com.getac.gss.web.GSSBaseController;
import com.ups.service.pickup.UPSPickupRESTResponse;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.util.LabelValueBean;

import com.dhl.da.elpprocess.TypeElpProcessResponse;
import com.fedex.ws.cnty.v5.CarrierCodeType;
import com.fedex.ws.cnty.v5.Notification;
import com.fedex.ws.cnty.v5.ValidatePostalReply;
import com.fedex.ws.ship.v19.ProcessShipmentReply;
import com.fedex.ws.ship.v19.ServiceType;
import com.getac.gss.service.logistics.CreateFedExShip;
import com.getac.gss.service.logistics.PostalCodeValidation;
import com.getac.gss.service.utils.CommonUtil;
import com.getac.gss.service.utils.LogisticsUtil;
import com.getac.gss.service.utils.SelectTypeUtil;
import com.mitac.db.DBBean;
import com.mitac.mail.DownPage;
import com.mitac.struts.ActionFormEncoder;
import com.mitac.struts.GSSActionForm;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.ListTool;
import com.mitac.utils.MSSException;
import com.mitac.utils.Pair;
import com.mitac.utils.WebUtil;

import MSS.M3000.M3300.M3347ActionForm;
import MSS.M3000.M3300.M3347Bean;
import MSS.Query.InitFormUtilBean;
import MSS.Query.UnitWarrantyInfoBean;
import MSS.Query.UploadUtilBean;
import MSS.Query.M3300.getRMAInfoBean;
import org.json.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import static com.mitac.utils.JavaLangUtil.round;

import static com.mitac.utils.NullTranslator.avoidNull;

/**
 * Create GSS 2.0 RMA action
 * @author LianFei
 *
 */
@Controller
public class M3340CreateRMAAction  extends GSSBaseController
{
	final private String M3341_UPGRADE_FUNC_ID="M3341";

	Map<String, Object>  m3340Map = JavaLangUtil.buildMap(
			"m3340CreateRMAProduct", "GUSAWeb/web/pages/M3340CreateRMAProduct",
			"m3340CreateRMAAddress", "GUSAWeb/web/pages/M3340CreateRMAAddress",
			"m3340CreateRMAProblem", "GUSAWeb/web/pages/M3340CreateRMAProblem",
			"m3340CreateRMAShipment", "GUSAWeb/web/pages/M3340CreateRMAShipment",
			"m3340CreateRMAConfirmation", "GUSAWeb/web/pages/M3340CreateRMAConfirmation",
			"m3340CreateRMASuccess", "GUSAWeb/web/pages/M3340CreateRMASuccess",
			"m3340CreateBankTransferRMAResult", "GUSAWeb/web/pages/M3340CreateBankTransferRMAResult",
			"m3340CreatePACRMASuccess", "GUSAWeb/web/pages/M3340CreatePACRMASuccess",
			"m3340CreateRMAFailure", "GUSAWeb/web/pages/M3340CreateRMAFailure",
			"m3340CreateRMASuccessMail", "/M3000/M3300/M3340CreateRMASuccessMail",
			"m3340CreateQuoteResult", "GUSAWeb/web/pages/M3340CreateQuoteResult"
	);

	/**
	 * for send Email, we don't need to check login
	 */
	public boolean checkLogin(ActionForm form)
	{
		M3340CreateRMAActionForm m3340Form = (M3340CreateRMAActionForm)form;
		String method = m3340Form.getMethod();
		return !"getEmailContent".equalsIgnoreCase(method) &&
				!"getStateList".equalsIgnoreCase(method) &&
				!"getProblemList".equalsIgnoreCase(method) &&
				!"validatePostalCode".equalsIgnoreCase(method);
	}

	/**
	 * throw error message when sn was not found
	 * @param form
	 * @param nextPage
	 * @return
	 */
	private String throwError(M3340CreateRMAActionForm form, String nextPage, 
		String msg,HttpSession session )
	{
		if(msg==null){
			msg = "<span>The serial number you entered was not found.</span><br/>"
			+ "<span>Please contact Getac Help Desk at "+session.getAttribute("gro_service_contact")+" to submit the RMA or Upgrade.</span>";
		}
		form.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
		return nextPage;
	}
	
	/**
	 * reset VAT Rate and VAT number for GUK Customers after finished the RMA
	 * @param form
	 * @param groId : GRO Id
	 * @param empSysId : login user id 
	 * @param customerSysId : login customer Org id (if it is null, don't update VAT number)
	 * @param db
	 * @throws SQLException
	 * @created on Jun 19, 2018
	 */
	private void resetVAT(M3340CreateRMAActionForm form, String groId, String empSysId, String customerSysId, DBBean db) throws SQLException {
		if(new ConfigSet().getConfig("GUK_SYS_ID").equals(groId)) {
			//set vat
			form.setVatRate(form.getGroVatRate());
			
			if(StringUtils.isNotBlank(form.getVatNumber())) {
				//calc vat for GUK
				String billCountry = form.getCustomerBillCountry();
				String groCountry = form.getGroCountry();
				//check if ship or bill country is NOT = GUK country
				//noinspection StatementWithEmptyBody
				if(groCountry.equals(form.getCountry()) || groCountry.equals(billCountry)){
					//for GUK customer, no need VAT number, he must pay VAT
					//form.setVatNumber("");
				}
				else {
					form.setVatRate(0.0);
				}
				//reset VAT num if not empty
				if(null!=customerSysId)
					new AddressBean(db).updateVATNumber(empSysId, customerSysId, form.getVatNumber());
			}
		}		
	}
	/**
	 * get vat rate and calc vat fee by customer and gro (UK customer will have vat fee, while vat Rate is the rate of GUK
	 * @param form
	 * @param groId
	 * @param nTotal
	 * @param db
	 * @return vat rate (0 for other eu countries) to be charged to customer
	 * @throws SQLException
	 * @created on May 18, 2018
	 */
	private Double calcVATRate(M3340CreateRMAActionForm form,String groId, double nTotal, DBBean db) throws SQLException {
		Double vatRate=null;
		form.setVatFee("");
		form.setEuVATStatus("N");//optional
		if(new ConfigSet().getConfig("GUK_SYS_ID").equals(groId)) {
			//calc vat for GUK
			InitFormUtilBean initBean = new InitFormUtilBean();
			Map<String, Object> groInfo = initBean.getOrgInfoByOrgId(db, groId);
			if(null==groInfo)
				return null;
			//check if ship country is same as GUK country
			vatRate = JavaLangUtil.parseDouble(avoidNull(groInfo.get("VAT_RATE")));
			form.setGroVatRate(vatRate);//set GRO Vat rate 
			
			//calc vat rate and vat fee
			String billCountry = form.getCustomerBillCountry();
			String groCountry = form.getGroCountry();
			
			if(avoidNull(form.getCountry()).equals(groCountry) ||
				StringUtils.equals(billCountry, groCountry)){
				//UK customer, vat is required
				form.setEuVATStatus("Y");//mandatory
			}
			else {
				//other country
				vatRate=null;
			}
			//calc vat fee
			if(vatRate!=null) {
				double vatFee = nTotal*vatRate ;
				form.setVatFee(form.getCurrencyName()+" "+String.format("%.2f", vatFee));
			}
			form.setVatRate(vatRate);
		}
		return vatRate;
	}
	
	private String getProblemDescription(M3340CreateRMAActionForm form,DBBean db) throws SQLException {
		String problem = form.getProblemCode();
		String problemDescription="";
		Map<String, Object> selectMap = InitFormUtilBean.getSelectTypeItem(db, "RMA_SYMPTOM", problem, null);
		if(null!=selectMap)
			problemDescription = (String) selectMap.get("SELECT_NAME");
		problem = form.getSecondProblemCode();
		if(StringUtils.isNotEmpty(problem)) {
			selectMap = InitFormUtilBean.getSelectTypeItem(db, "RMA_SYMPTOM", problem, null);
			if (null != selectMap)
				problemDescription += ", "+ selectMap.get("SELECT_NAME");
		}
		return  problemDescription;
	}
	/**
	 * prepare confirmation page information 
	 * @param form
	 * @param db
	 * @throws SQLException
	 */
	private void prepareConfirmInfo(M3340CreateRMAActionForm form,String groId, DBBean db, String customerOrgId, String empSysId, boolean isFinished) throws SQLException
	{
		List<Map<String, Object>> accList = new RMAQueryBean().getGUSAAccessoryList(db);
		List<LabelValueBean> lvAccList = ListTool.convert2LabelValueList(accList, 
			"SELECT_NAME", "SELECT_ID", false);
		form.setAccList(lvAccList);
		
		//${m3340CreateRMAForm.stateName}
		String state = form.getState();
		Map<String, Object> selectMap = InitFormUtilBean.getSelectTypeItem(db, "State", state, null);
		if(null!=selectMap)
			state = (String) selectMap.get("SELECT_NAME");
		form.setStateName(state);
		
		//${m3340CreateRMAForm.problemDescription}
		String problemDescription=getProblemDescription(form,db);
		form.setProblemDescription(problemDescription);
		
		//${m3340CreateRMAForm.shipServiceInfo}  
		String shipService = form.getShipService();
		String shipPrice = StringUtils.isEmpty(form.getExpressShipCover())?null:"0";
		String currencyId = form.getCurrency();
		Pair<String,Double> shipServiceInfo =
			new RMAQueryBean().getShipServiceInfo(db, shipService,shipPrice,currencyId, groId,customerOrgId);

		//calc ship fee (total = ship + sr quote + vat)
		double nTotal = 0;
		if(null!=shipServiceInfo)
		{
			shipService = shipServiceInfo.getLeft();
			Double shipFee = shipServiceInfo.getRight();
			if(null!=shipFee)
				nTotal += shipFee;
		}
		
		form.setShipServiceInfo(shipService);
		
		nTotal += getQuoteInfo(  form, groId,  db);
		
		//get currency
		Map<String, Object> currencyInfo =   InitFormUtilBean.getSelectTypeItem(db, "currency",currencyId,null);
		String currencyName = null==currencyInfo?"":(String)currencyInfo.get("SELECT_NAME");
		form.setCurrencyName(currencyName);
		
		//calc vat rate and vat fee
		Double nVatRate;
		if(isFinished) {
			nVatRate = form.getVatRate();
		}
		else {
			nVatRate = calcVATRate(form, groId,nTotal,db);
		}
		if(null!=nVatRate)
			nTotal = nTotal*(1.0+nVatRate);
		
		//get VAT Number if not finished
		if(!isFinished) {
			AddressBean addrBean = new AddressBean(db);
			String vatNumber = addrBean.getVATNumber(empSysId,customerOrgId);
			form.setVatNumber(vatNumber);
		}
		//${m3340CreateRMAForm.totalFee}
		if(nTotal>0)
			form.setTotalFee(String.format("%.2f", nTotal));
			//form.setTotalFee(currencyName+" " +String.format("%.2f", nTotal));
	}
	
	/**
	 * get RMA quote info and set it actionForm. Return the Quote Total Price
	 * @param form
	 * @param db
	 * @return Quote Total Price
	 * @throws SQLException
	 */
	private double getQuoteInfo(M3340CreateRMAActionForm form,String groId , DBBean db) throws SQLException
	{
		double nTotal = 0.0;
		//${m3340CreateRMAForm.quoteInfo}
		String problemCode = form.getProblemCode();
		String warrantyId= form.getWarrantyId();
		String currencyName="";
		if(StringUtils.isNotBlank(problemCode) && "1".equals(warrantyId))
		{
			Map<String, Object> priceItem = new RMAQueryBean().getOOWPriceItem(db, problemCode, form.getPn(),
				groId , form.getCurrency());
			if(null!=priceItem)
			{
				currencyName =  avoidNull(priceItem.get("CURRENCY_NAME"));
				Double oowPrice =  JavaLangUtil.parseDouble(priceItem.get("PRICE")+"");
				if(null!=oowPrice)
					nTotal += oowPrice;
			}
			problemCode = form.getSecondProblemCode();
			if(StringUtils.isNotBlank(problemCode)){
				priceItem = new RMAQueryBean().getOOWPriceItem(db, problemCode, form.getPn(),
						groId , form.getCurrency());
				if(null!=priceItem)
				{
					Double oowPrice =  JavaLangUtil.parseDouble(priceItem.get("PRICE")+"");
					if(null!=oowPrice)
						nTotal += oowPrice;
				}
			}
			form.setQuoteInfo(currencyName+" "+JavaLangUtil.round(nTotal,2));
		}
		
		//get upgrade information
		String []upgradeOption = form.getUpgradeOption();
		if(null!=upgradeOption&&
			StringUtils.isNotEmpty(upgradeOption[0]))
		{
			StringBuilder quoteInfo = new StringBuilder();
			for(String optionItem: upgradeOption){
				String upgradeItem = optionItem.split("-")[0];
				String price = optionItem.split("-")[1];
				if(quoteInfo.length()>0)
					quoteInfo.append("<br/>");
				quoteInfo.append(upgradeItem + " - "+form.getCurrencyName()+" " + price);
				Double oowPrice =  JavaLangUtil.parseDouble(price);
				if(null!=oowPrice)
					nTotal += oowPrice;
			}
			//apply discount if any
			String currencyId=form.getCurrency();
			if(StringUtils.isEmpty(currencyId)){
				//reset currency
				currencyId=resetCurrency(form, groId,form.getCustomerBillCountry());
				form.setCurrency(currencyId);
			}
			double discount = getUpgradeDiscount(db, groId, currencyId);
			if(discount>0 && upgradeOption.length>1) {
				quoteInfo.append("<br>Multiple Upgrade Discount - "+form.getCurrencyName()+" -" + (discount*(upgradeOption.length-1)));
				nTotal -= discount*(upgradeOption.length-1);
			}
			
			if(quoteInfo.length()>0)
				form.setQuoteInfo(quoteInfo.toString());
		}
		return nTotal;
	}
 
	/**
	 * search SN warranty and other info and verify the data
	 * @param sn
	 * @param actionForm
	 * @param db
	 * @param nextPage
	 * @param session
	 * @param funcId
	 * @return
	 * @throws SQLException
	 */
	private String searchSn(String sn, M3340CreateRMAActionForm actionForm, DBBean db, String nextPage, HttpSession session, String funcId)
			throws SQLException {
		String countryGroup = (String) session.getAttribute("country_group");
		String tagLang = (String) session.getAttribute("TAG_LANG");
		final String EEA_GROUP = "EEA"; // European Economic Area
		boolean EEACustomer = EEA_GROUP.equalsIgnoreCase(countryGroup);
		String com_sys_id = (String) session.getAttribute("com_sys_id");
		String groId = (String) session.getAttribute("gro_id");
		RMAQueryBean queryBean = new RMAQueryBean();

		//clear form
		actionForm.setModel(null);
		actionForm.setPn(null);
		actionForm.setModelId(null);
		boolean specialSerialNumber = false;
		actionForm.setSpecialSerialNumber(specialSerialNumber);
		
		
		//check if it is already applied RMA
		M3347Bean m3347Bean = new M3347Bean(db);
        Vector<Hashtable<String, Object>> duplicatedRMA = m3347Bean.isDuplicatedRMAApply(db, com_sys_id, sn,false);
        if (null != duplicatedRMA) {
            String rmaNo = (String) ( duplicatedRMA.get(0)).get("RMA_LINE_SYS_ID");

            String msg="<font color=red size=+1> Error: <br> CANNOT create RMA again "
                    + "because RMA [" + rmaNo + "] was already created for SERIAL NUMBER [" + sn + "]</font>";
            actionForm.setMessage(msg);
            actionForm.setPn("");
        }
        else
        {
			//search SN
			UnitWarrantyInfoBean warrantyBean = new UnitWarrantyInfoBean();

        	//check if the sn is video serial, then error to create video sr
			String msg = new RMACreationUtil().checkVideoSN(sn, db);
			if(null!=msg){
				return throwError(actionForm, nextPage, msg,session);
			}
            // check if it is a battery
            String productType = warrantyBean.getProductType(db,sn);
            if("BATTERY".equals(productType)){
                msg=" Error: <br> Can NOT create RMA for battery, please "
                        + " use menu item <b>Order Parts</b> to request the battery. ";
                return throwError(  actionForm,   nextPage,  msg,session );
            }
        	//check SN starts with "CK" (and other detachable kc)
        	String sysSn=null;
        	String kcPn = null;
            List<Map<String, Object>> prodInfo = warrantyBean.getProductInfoList(sn, db);
            //not found shipment info, check if it is detachable KC
            if(CollectionUtils.isEmpty(prodInfo)&& warrantyBean.isDetachableKC(sn,db)){
                //check key component sn
                Map<String, Object> snInfo = warrantyBean.getSystemSNByKCSN(db, sn);
                if(null!=snInfo) {
        			sysSn = (String)snInfo.get("SN");
        			kcPn = avoidNull(snInfo.get("PART_NO"));
        			String kcPnSysId = (String)snInfo.get("COM_PART_SYS_ID"); 
        			if(kcPn.length()!=12 || StringUtils.isEmpty(kcPnSysId))//invalid PN
        				kcPn = null;
        		}
        	}
        	if(StringUtils.isEmpty(sysSn))
        		sysSn = sn;
			List<Map<String, Object>> warrantyList = warrantyBean.getWarrantyInfoList(sysSn,db);
			
			Date expiryDate = null;
			Date shipDate = null;
			// If it's an EEA customer,If the warrantyList is empty,match it according to the following rules
			if ("EEA".equals(countryGroup) && CollectionUtils.isEmpty(warrantyList)
					&& !M3341_UPGRADE_FUNC_ID.equalsIgnoreCase(funcId)) {
				String strPattern = new ConfigSet().getConfig("VEHICLE_DOCK_SN_PATTERN");
				Pattern pattern1 = Pattern.compile(strPattern);
				if (!pattern1.matcher(sn).matches()) {
					return throwError(actionForm, nextPage,  null, session);
				}else{
					specialSerialNumber = true;
					actionForm.setSpecialSerialNumber(specialSerialNumber);
				}
			}else{
				//Date expiryDate = warrantyBean.getExpiryDate(sn, db);
				//check expiry date or warranty info
				if(CollectionUtils.isEmpty(warrantyList))
				{
					return throwError(  actionForm,   nextPage,  null,session );
				}
				Object oDate = warrantyList.get(0).get("WARRANTY_EXPIRED_DATE") ;
				expiryDate = (oDate instanceof Date)?(Date)oDate:null;		
				Object sDate = warrantyList.get(0).get("SHIP_DATE") ;
				shipDate = (sDate instanceof Date)?(Date)sDate:null;		
				if(null==expiryDate)
				{
					return throwError(  actionForm,   nextPage,  null,session );
				}
				actionForm.setWarrantyExpiryDate(expiryDate);
				// we don't process RMA for OOW charger
				msg = new RMACreationUtil().checkChargerOOW(expiryDate, productType,sn, tagLang, db);
				if(null!=msg){
					return throwError(actionForm, nextPage, msg,session);
				}

				//search validated pn
				String pn = kcPn;
				if(StringUtils.isEmpty(pn)) {
					pn =warrantyList.get(0).get("PN")+"";
					for(Map<String, Object> warItem : warrantyList)
					{
						pn =warItem.get("PN")+"";
						if(pn.length()==12)
							break;
					}
				}
				actionForm.setPn(pn);
			}
			
			//get Model name and Id
			warrantyList=warrantyBean.getProductInfoList(sysSn, db);
			String modelName = "";
			
			if(specialSerialNumber){
				actionForm.setSpecialSerialNumber(specialSerialNumber);
			}else{
				actionForm.setSpecialSerialNumber(false);
            	//check if EEA Upgrade and ATEX, if so , reject it
				String atex = avoidNull(warrantyList.get(0).get("ATEX"));
				if(EEACustomer && funcId.equals(M3341_UPGRADE_FUNC_ID) && atex.contains("EX")) {
					msg=" Error: <br>   <b>ATEX</b> device CAN NOT be upgraded! ";
					return throwError(  actionForm,   nextPage,  msg,session );
				}
				modelName=warrantyList.get(0).get("MODEL")+"";
				actionForm.setModel(modelName);
				actionForm.setModelId((String)warrantyList.get(0).get("COM_MODEL_ID"));

				// check EOL Model
				msg = new RMACreationUtil().checkEOLModel(expiryDate, shipDate, EEACustomer, actionForm, tagLang, db);
				if(null!=msg){
					return throwError(actionForm, nextPage, msg,session);
				}

				// check EX80 OOW
				String contact = avoidNull(session.getAttribute("gro_service_contact"));
				msg = new RMACreationUtil().checkUnrepairableOOW(expiryDate, shipDate,  modelName,contact, tagLang, db);
				if(null!=msg){
					return throwError(actionForm, nextPage, msg,session);
				}
			}
			
			if(funcId.equals(M3341_UPGRADE_FUNC_ID))
			{
				//init currency list
				String country=(String) session.getAttribute("org_country");
				List<LabelValueBean>  currencyList=new RMAQueryBean().getCurrencyListByCountry(db,country,com_sys_id);
				actionForm.setCurrencyList(currencyList);

				//to upgrade, show upgradeOptionList
				String currencyId=actionForm.getCurrency();
				if(StringUtils.isEmpty(currencyId)){
					//reset currency
					currencyId=resetCurrency(actionForm, groId, country);
					actionForm.setCurrency(currencyId);
				}
				
				//get multiple upgrade discount options
				double discount = getUpgradeDiscount(db, groId, currencyId);
				actionForm.setDiscount(discount);
				
				List<Map<String, Object>> upgradeList = queryBean.getUpgradeOptionList(db, modelName, groId, currencyId);
				if(CollectionUtils.isEmpty(upgradeList))
				{
					actionForm.setMessage("<span>No upgrade option available for the serial number you entered.</span><br/>"
						+ "<span>Please contact Getac Help Desk at "+session.getAttribute("gro_service_contact")
						+"  to submit the RMA.</span>",
						GSSActionForm.ERROR_MESSAGE);
					return nextPage;
				}	
				List<LabelValueBean> lvUpgradeList = ListTool.convert2LabelValueList(upgradeList,  
					"UPGRADE_ITEM","PRICE_ID" ,true);
				actionForm.setUpgradeOptionList(lvUpgradeList);
				//init upgradeOption
				actionForm.setTotalFee("");
				String selUpgrade = actionForm.getSelUpgradeOption();
				if(StringUtils.isNotEmpty(selUpgrade)){
					String upgradeName = selUpgrade.split("-")[0];
					for(LabelValueBean lvUpgrade:lvUpgradeList){
						if(upgradeName.equalsIgnoreCase(lvUpgrade.getLabel())){
							actionForm.setSelUpgradeOption(lvUpgrade.getValue());
							actionForm.setUpgradeOption(new String[]{lvUpgrade.getValue()});
							break;
						}
					}
				}
				//set warranty as oow
				actionForm.setWarrantyId("1");
			}
			else
			{
				if(specialSerialNumber){
					actionForm.setWarranty("Check on Arrival");
					actionForm.setWarrantyId("3");
				}else{
					//to normal rma, show warranty and primary fault area
					if(expiryDate!=null &&expiryDate.after(new Date()))
					{
						actionForm.setWarranty("In Warranty");
						actionForm.setWarrantyId("0");
					}
					else
					{
						actionForm.setWarranty("Out of Warranty");
						actionForm.setWarrantyId("1");
					}
				}

				//check eol pn
				final String EOL_PN_PATTERN = avoidNull(new ConfigSet().getConfig("M3340_EOL_PN"));
				if ("1".equals(actionForm.getWarrantyId()) //OOW
						&& !EOL_PN_PATTERN.isEmpty()
						&& JavaLangUtil.containsRegEx(actionForm.getPn(), EOL_PN_PATTERN,true))  //EOL PN
				{
					return throwError(actionForm, nextPage, 
							CommonUtil.getMultiLanguageMsgTag("WEB.M3340.EOL_DEVICE_PN", tagLang, db),
							session);
				}
				// check AES
				if("0".equals(actionForm.getWarrantyId())) {
					// check IW AES
					String aesInfo = avoidNull(new M3347Bean(db).checkAESLUSWarranty(sn, db));
					if (!aesInfo.isEmpty()) {
						// add warning
						String aesWarning = CommonUtil.getMultiLanguageMsgTag("WEB.CREATERMAPRODUCT.AESWARNING", tagLang, db);
						actionForm.setAesWarningMessage(aesWarning);
					}
				}
			}
        }
        return null;
	}
	/**
	 *action process, main entrance of the Action 
	 * @throws Exception 
	 */
	@RequestMapping(value = {"/m3340CreateRMAAction", "/m3340CreateRMAAction.do"}, method = { RequestMethod.POST, RequestMethod.GET })
	public String execute(@ModelAttribute("m3340CreateRMAForm") M3340CreateRMAActionForm form, HttpServletRequest request,
	                            HttpServletResponse response, Model model) {
		String fw =  super.execute(form,request, response);
		model.addAttribute("m3340CreateRMAForm", form);
		Object mapFw =  m3340Map.get(fw);
		return null!=mapFw?mapFw.toString():fw;
	}

	@Override
	public String processAction(@ModelAttribute ActionForm form, HttpServletRequest request,
	                            HttpServletResponse response, DBBean db) throws Exception
	{
		M3340CreateRMAActionForm actionForm = (M3340CreateRMAActionForm)form;
		String method = actionForm.getMethod();
		String nextPage = "m3340CreateRMAProduct";
		RMAQueryBean queryBean = new RMAQueryBean();
		RMACreationBean rmaCreationBean = new RMACreationBean();
		HttpSession session = request.getSession(true);
		String emp_sys_id = (String) session.getAttribute("emp_sys_id");
		String com_sys_id = (String) session.getAttribute("com_sys_id");
		String groId = (String) session.getAttribute("gro_id");
		String funcId = avoidNull(actionForm.getFuncId());
		String countryGroup = (String) session.getAttribute("country_group");
		//decode action form, don't overwrite not-empty fields
		final String CHARGER_CATEGORY_ID = "pc00000097";
		new ActionFormEncoder().decodeActionForm(actionForm, actionForm.getFormEncode(), false);
		
		if ("layoutProduct".equals(method))
		{
			//Layout Product page
			//get SN
			String sn = avoidNull(actionForm.getSn()).toUpperCase().trim();
			if(!sn.isEmpty())
			{
				String nextPageForward = this.searchSn(sn, actionForm, db, nextPage,  session, funcId);
				if(null!=nextPageForward)
					return nextPageForward;
			}
		}
		else if ("layoutAddress".equals(method))
		{
			//show default ship address of the customer
			if(StringUtils.isBlank(actionForm.getCountry())){
				Map<String, Object> shipAddr = queryBean.getDefaultAddress(emp_sys_id, com_sys_id, "1", db);
				//queryBean.getOrgDefaultAddress(com_sys_id, "1", db);
				String country = avoidNull((String) shipAddr.get("COUNTRY"));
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
			}
			//init country and state list
			String lang = getLang(request, session);
			List<LabelValueBean> lvCountryList =getCountryList(com_sys_id, db, lang, actionForm.getCountry(),queryBean);
			actionForm.setCountryList(lvCountryList);
			
			String selectType="State";
			if("CANADA".equalsIgnoreCase(actionForm.getCountry()))
				selectType="CANADA_PROVINCE";
			List<Map<String, Object>> stateList = InitFormUtilBean.getSelectTypeDetailList(db, selectType);
			List<LabelValueBean> lvStateList = ListTool.convert2LabelValueList(stateList, 
				"SELECT_NAME",  "SELECT_ID", true);
			actionForm.setStateList(lvStateList);
			nextPage = "m3340CreateRMAAddress";
		}
		else if ("layoutProblem".equals(method))
		{
			nextPage = "m3340CreateRMAProblem";
			
			//init accessory list and problem list (RMA_SYMPTOM)
			List<Map<String, Object>> accList = new RMAQueryBean().getGUSAAccessoryList(db);
			List<LabelValueBean> lvAccList = ListTool.convert2LabelValueList(accList, 
				"SELECT_NAME", "SELECT_ID", false);
			actionForm.setAccList(lvAccList);

			//get fault area list
			List<LabelValueBean> faultAreaList = InitFormUtilBean.getSelectTypeDetail(db, "RMA_PROBLEM_CATEGORY", true);
			List<Map<String, Object>> problemList = queryBean.getProblemList(db, null, actionForm.getPn(),groId);
			List<LabelValueBean> lvProblemList = new ArrayList<>();
			if(CollectionUtils.isEmpty(problemList) )
			{
				if( "0".equals(actionForm.getWarrantyId())) {
					//in warranty without problem list, add OTHER option
					LabelValueBean otherItem=new LabelValueBean("OTHER","other");
					faultAreaList.clear();
					faultAreaList.add(otherItem);
					lvProblemList.add(otherItem);
				}else {
					if(!actionForm.getSpecialSerialNumber()){
						//prompt error message
						actionForm.setMessage("SERIAL NUMBER ["+actionForm.getSn()+"] is out of warranty. <br>\r\n" + 
							"Getac recommends to contact your relevant route to purchase a replacement.", GSSActionForm.ERROR_MESSAGE);
						nextPage = "m3340CreateRMAProduct";
					}
				}
			}
			else {
				lvProblemList = problemList.stream().map(
					item-> new LabelValueBean(avoidNull(item.get("SYMPTOM")),avoidNull(item.get("SYMPTOM_CODE"))))
					.distinct()
					.collect(Collectors.toList());
				lvProblemList.add(0, new LabelValueBean("Please Select",""));
			}

			// Special serial number(Vehicle Dock Serial Number),The Primary Fault are shown only DOCK (VEHICLE/OFFICE)
			List <LabelValueBean> vehcleDockList = new ArrayList<>();
			// new ActionFormEncoder().decodeActionForm(oForm, actionEncode, false);
			if(actionForm.getSpecialSerialNumber()){
				String[] dock = new ConfigSet().getConfig("Primary_Fault_Dock").split("-");
				// vehcleDockList.add(new LabelValueBean("Please Select",""));
				vehcleDockList.add(new LabelValueBean(dock[1],dock[0]));
				actionForm.setFaultAreaList(vehcleDockList);
			}else{
				// check category
				UnitWarrantyInfoBean warrantyBean = new UnitWarrantyInfoBean();
				List<Map<String, Object>> prodInfo = warrantyBean.getProductInfoList(actionForm.getSn(), db);
				if(CollectionUtils.isNotEmpty(prodInfo)
						&& CHARGER_CATEGORY_ID.equals(prodInfo.get(0).get("PM_PART_CATEGORY_SYS_ID"))){
					LabelValueBean chargerItem=new LabelValueBean("Charger","charger");
					faultAreaList.clear();
					faultAreaList.add(chargerItem);
				}
				actionForm.setFaultAreaList(faultAreaList);
			}
			actionForm.setProblemList(lvProblemList);
			
			//init currency List
			String country=(String) session.getAttribute("org_country");
			List<LabelValueBean>  currencyList=new RMAQueryBean().getCurrencyListByCountry(db,country,com_sys_id);
			actionForm.setCurrencyList(currencyList);
		}
		else if ("layoutShipment".equals(method))
		{
			//init shipServiceList 
			//check if serial number has premium service 
			String sn = avoidNull(actionForm.getSn()).toUpperCase().trim();
			
			//set currency name
			String currencyId = actionForm.getCurrency();
			if(StringUtils.isEmpty(currencyId)){
				//reset currency
				String country=(String) session.getAttribute("org_country");
				currencyId=resetCurrency(actionForm, groId, country);
			}
			Map<String, Object> currencyInfo =   InitFormUtilBean.getSelectTypeItem(db, "currency",currencyId,null);
			String currencyName = null==currencyInfo?"":(String)currencyInfo.get("SELECT_NAME");
			actionForm.setCurrencyName(currencyName);
			
			//init country list
			String lang = getLang(request, session);
			List<LabelValueBean> lvCountryList =getCountryList(com_sys_id, db, lang, actionForm.getCountry(),queryBean);
			actionForm.setCountryList(lvCountryList);
			
			
			if(queryBean.isGUSA(groId)){
				//layout of GUSA shipment
				List<Map<String, Object>> shipList = getGUSAShipServiceList(db,sn, actionForm.getWarrantyId());
				actionForm.setShipServiceList(shipList);
				if(shipList.size()==1){
					String expressShipCover = avoidNull(shipList.get(0).get("SELECT_ID"));
					actionForm.setExpressShipCover(expressShipCover);
				}
			}
			else{
				//layout GUK shipment
				List<Map<String, Object>> shipList = getEMEAShipServiceList(db,sn, actionForm.getWarrantyId(),currencyId
					, actionForm.getCountry(), actionForm.getPostalcode(),com_sys_id);
				List<Map<String, Object>> vhichehDockShipList = new ArrayList<>();
				// Special serial number(Vehicle Dock Serial Number),The ship List are shown only Return to Base
				if(isSpecialSerialNumber(sn, countryGroup, db,funcId)){
					for(Map<String, Object> map : shipList){
						if("RTB".equals(map.get("SELECT_ID"))){
							vhichehDockShipList.add(map);
						}
					}
					actionForm.setShipServiceList(vhichehDockShipList);
				}else{
					actionForm.setShipServiceList(shipList);
				}
				
				//copy shipto address to pickup address field
				actionForm.setPickupContactName(actionForm.getContactName());
				actionForm.setPickupCompanyName(actionForm.getCompanyName());
				actionForm.setPickupCountry(actionForm.getCountry());
				actionForm.setPickupAddress1(actionForm.getAddress1());
				actionForm.setPickupAddress2(actionForm.getAddress2());
				actionForm.setPickupCity(actionForm.getCity());
				actionForm.setPickupState(actionForm.getState());
				actionForm.setPickupPostalcode(actionForm.getPostalcode());
				actionForm.setPickupPhone(actionForm.getPhone());
				actionForm.setPickupEmail(actionForm.getEmail());
				
				
			}
			nextPage = "m3340CreateRMAShipment";
		}
		else if("layoutConfirmation".equals(method))
		{
			//initialize bill country and groCountry
			Map<String, Object> billAddr = new RMAQueryBean().getDefaultAddress(emp_sys_id, com_sys_id, "2", db);
			String billCountry = null==billAddr?"":billAddr.get("COUNTRY").toString();
			actionForm.setCustomerBillCountry(billCountry);
			//init groCountry
			InitFormUtilBean initBean = new InitFormUtilBean();
			Map<String, Object> groInfo = initBean.getOrgInfoByOrgId(db, groId);
			if(null!=groInfo) {
				String groCountry = avoidNull(groInfo.get("COUNTRY_SYS_ID"));
				actionForm.setGroCountry(groCountry);
			}

			
			prepareConfirmInfo(actionForm,groId,db,com_sys_id, emp_sys_id, false);
			//set if it is PO Customer
			boolean isPOCustomer = queryBean.isPOCustomer(com_sys_id, db);
			String strIsPOCust = isPOCustomer?"1":"0";
			actionForm.setIsPOCustomer(strIsPOCust);
			nextPage = "m3340CreateRMAConfirmation";
		}
		else if("finishRMA".equals(method))
		{
			//create an RMA if not created yet
			String rmaId = actionForm.getRmaId();
			if(StringUtils.isEmpty(rmaId))
				rmaId = rmaCreationBean.createRMA(db, actionForm, com_sys_id, emp_sys_id, request);
			actionForm.setRmaId(rmaId);
			String encode=new ActionFormEncoder().encodeActionForm(actionForm,"formEncode");
			//save encode to session
			session.setAttribute("m3340Encode", encode);
			System.out.println("start m3340Encode="+encode);
			
			// reset vat rate by country and vat number
			resetVAT( actionForm, groId, emp_sys_id, com_sys_id, db);			
			
			//navigate to payment if there's any payment
			String totalFee=actionForm.getTotalFee();
			boolean isPayByPO="1".equals(actionForm.getIsPOCustomer())&&
				"PO".equalsIgnoreCase(actionForm.getPaymentMethod());
            boolean isPayByBT = "BANK_TRANSFER".equals(actionForm.getPaymentMethod());
			if(StringUtils.isNotEmpty(totalFee) && !isPayByPO)
			{
                // disable rma status first
                if(isPayByBT){
                    // pay by bank transfer
                    nextPage=rmaPostAction(request, actionForm,db, rmaId,emp_sys_id,"", groId);
                }
                else {
                    //pay by credit card
                    rmaCreationBean.toggleRMAStatus(db, rmaId, false, null, null, null, null);

                    //go to paypal to pay the fee
                    nextPage = placeOrder( actionForm, rmaId, db, request, response, groId);
                    if (null == nextPage)//successfull
                        return null;
                    else
                        //failed, so disable RMA
                        rmaCreationBean.toggleRMAStatus(db, rmaId, false, null, null, null, null);
                }
			}
			else
			{
				//No need to pay by credit card, call FedEx logistics WS to create leg
				nextPage=rmaPostAction(request, actionForm,db, rmaId,emp_sys_id,"", groId);
			}
			// Special serial number(Vehicle Dock Serial Number),update
			// rmaStatus = 0
			if (isSpecialSerialNumber(actionForm.getSn(), countryGroup, db,funcId)) {
				sendRMAMail(rmaId, "M3347_REGISTERED_RTB_RMA", com_sys_id, request);
			}
		}
		else if("paySuccess".equals(method))
		{
			nextPage = processPaypalSuccess(request,actionForm,db, emp_sys_id, groId);
		}
		else if("payFailure".equals(method))
		{
			//customer cancelled the payment, go back to previous page
			String encode =(String)session.getAttribute("m3340Encode");
			System.out.println("failure m3340Encode="+encode);
			new ActionFormEncoder().decodeActionForm(actionForm, encode, false);
			//disable RMA
			rmaCreationBean.toggleRMAStatus(db, actionForm.getRmaId(), false, null, null,
				null,null);
			nextPage = "m3340CreateRMAConfirmation";
		}
		else if("getEmailContent".equals(method))
		{
			Map<String, Object> recipientAddr = getTpmAddress(actionForm.getRmaId(),db);
			actionForm.setTpmAddress(recipientAddr);
			//get label labelFileId
			Map<String, Object> rmaInfo = new RMAQueryBean().getRmaInfo(db, actionForm.getRmaId());
			if(rmaInfo!=null)
			{
				if(rmaInfo.get("CAR_LOG_ID") instanceof Number)
				{
					Integer labelFileId= ((Number)rmaInfo.get("CAR_LOG_ID")).intValue();
					actionForm.setLabelFileId(labelFileId);
				}
				
				//set service contact
				Map<String, Object> rmaAddr=new RMAQueryBean().getRMAShippingAddress( actionForm.getRmaId(), db, AddressType.ORG_SHIPPING_ADDRESS);
				if(null!=rmaAddr){
				//${m3340CreateRMAForm.phone} 
					groId = new RMAQueryBean().getGroIdbyCountry(db, (String)rmaAddr.get("COUNTRY"));
					Map<String, Object> mapContact = InitFormUtilBean.getSelectTypeItem(db, "GRO_SERVICE_CONTACT", groId, null);
		    		if(null!=mapContact){
		    			actionForm.setPhone( (String)mapContact.get("SELECT_NAME"));
		    		}
				}
				//set tracking number
				String serviceType = avoidNull(rmaInfo.get("NEC_SERVICE_TYPE"));
				String reqType = (String) rmaInfo.get("REQ_TYPE");
				actionForm.setShipService(reqType);

				if("CAR".equals(serviceType)) {
					String trackingNumber= avoidNull(rmaInfo.get("LEG_TWO_NUM"));
					actionForm.setTrackingNumber(trackingNumber);
					//add action form info for EMEA email
					//set pickup address
					rmaAddr=new RMAQueryBean().getRMAShippingAddress( actionForm.getRmaId(), db, AddressType.PICKUP_ADDRESS);
					if(null!=rmaAddr){
						actionForm.setCompanyName(avoidNull(rmaAddr.get("COMPANY_NAME")));
						actionForm.setAddress1(avoidNull(rmaAddr.get("ADDRL1")));
						actionForm.setAddress2(avoidNull(rmaAddr.get("ADDRL2")));
						actionForm.setCity(avoidNull(rmaAddr.get("CITY")));
						actionForm.setPostalcode(avoidNull(rmaAddr.get("POSTCODE")));
						actionForm.setStateName(avoidNull(rmaAddr.get("STATE")));
						actionForm.setCountry(avoidNull(rmaAddr.get("COUNTRY")));
					}
				
				}
			}
			
			nextPage = "m3340CreateRMASuccessMail";
		}
		else if("saveQuote".equals(method))
		{
			 
			PreRMAQuoteBean quoteBean = new PreRMAQuoteBean(actionForm.getFormEncode());
			//close old quotes
			quoteBean.closeExpiredQuotes(actionForm.getSn(), com_sys_id,emp_sys_id,db);
			//search not expired quoes
			String quoteId = quoteBean.findPreRMAQuote(actionForm.getSn(),com_sys_id, db);
			double nTotal = 0;
			//calc ship fee
			String shipService = actionForm.getShipService();
			String shipPrice = StringUtils.isEmpty(actionForm.getExpressShipCover())?null:"0";
			String currencyId = actionForm.getCurrency();
			Pair<String,Double> shipServiceInfo =
				new RMAQueryBean().getShipServiceInfo(db, shipService,shipPrice,currencyId, groId,com_sys_id);

			if(null!=shipServiceInfo)
			{
//				shipService = shipServiceInfo.getLeft();
				Double shipFee = shipServiceInfo.getRight();
				if(null!=shipFee)
					nTotal += shipFee;
			}
			
			nTotal += getQuoteInfo(  actionForm, groId,  db);

			resetVAT( actionForm, groId, emp_sys_id, com_sys_id, db);	
			//calc vat rate
			double nVatRate = 0;
			if(null!=actionForm.getVatRate())
				nVatRate=actionForm.getVatRate();
			if(quoteId==null)
			{
//				Map<String, Object> defaultAddr = queryBean.getDefaultAddress(emp_sys_id, com_sys_id, "1", db);
				String country = avoidNull(actionForm.getCountry());
				quoteId=quoteBean.createPreRMAQuote(actionForm.getSn(),com_sys_id,emp_sys_id,country,
					actionForm.getPrimaryFaultArea(), actionForm.getProblemCode(),nTotal, 
					actionForm.getCurrency(), nVatRate,db);
			}
			else
			{
				quoteBean.updatePreRMAQuote(quoteId,actionForm.getPrimaryFaultArea(),
					actionForm.getProblemCode(),nTotal,emp_sys_id,com_sys_id,actionForm.getCurrency(), nVatRate , db);
			}
			actionForm.setPreRMAQuoteId(quoteId);
			
			//${m3340CreateRMAForm.problemDescription}
			String problemDescription=getProblemDescription(actionForm,db);
			actionForm.setProblemDescription(problemDescription);
			if(nTotal>0)
				actionForm.setTotalFee(String.format("%.2f", nTotal*(1.0+nVatRate)));
				//actionForm.setTotalFee(actionForm.getCurrencyName()+" " +String.format("%.2f", nTotal));

			nextPage = "m3340CreateQuoteResult";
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
		else if("getProblemList".equals(method))
		{
			JSONObject root=new JSONObject();
			if(null==groId){
				root.put("success", false);
				return null;
			}
			List<Map<String, Object>> problemList;
			if (actionForm.getSpecialSerialNumber()) {
				problemList = new ArrayList<>();
				String[] dockProblem = new ConfigSet().getConfig("Primary_Fault_Dock_problem").split(",");
				for(String problem : dockProblem){
					String[] problemArr = problem.split("-");
					problemList.add(JavaLangUtil.buildMap("SYMPTOM_CODE",problemArr[0],"SYMPTOM",problemArr[1]));
				}
			} else {
				problemList = queryBean.getProblemList(db, actionForm.getPrimaryFaultArea(), actionForm.getPn(), groId);
			}
			root.put("success", true);
			root.put("problemList", problemList);
			this.outputJson(root, response);			
			return null;
		}
		else if("uploadPicture".equals(method)){
			// upload picture to file
			JSONObject root=new JSONObject();
			root.put("success", false);
			if(null!=actionForm.getProblemPicture()) {
				Integer fileId = rmaCreationBean.uploadProblemPicture(db, actionForm.getProblemPicture(), emp_sys_id, null);
				if(fileId!=null) {
					root.put("success", true);
					root.put("pictureFileName", actionForm.getProblemPicture().getFileName());
					root.put("pictureFileId", fileId);
				}
			}
			this.outputJson(root, response);
			return null;
		}
		//encode
		String msg = actionForm.getMessage();
		actionForm.setMessage(null);//not encode message
		String encode=new ActionFormEncoder().encodeActionForm(actionForm,"formEncode");
		actionForm.setFormEncode(encode);
		actionForm.setMessage(msg);
		
		return nextPage;
	}
	//get upgrade discount
	private double getUpgradeDiscount(DBBean db, String groId, String currencyId) 
		throws SQLException {
		SelectTypeUtil util = new SelectTypeUtil(db);
		double discountFee = 0;
		String strFee = util.getSelectNameById("QUOTATION_LABOR_MAP", currencyId+"."+groId);
		if(null!=strFee&& null!=JavaLangUtil.parseInt(strFee))
			discountFee += Integer.parseInt(strFee);
		strFee = util.getSelectNameById("QUOTATION_LOGISTICS_MAP", currencyId+"."+groId);
		if(null!=strFee&& null!=JavaLangUtil.parseInt(strFee))
			discountFee += Integer.parseInt(strFee);
		else 
			return 0;//if no logsitcs discount set, then no discount
		return discountFee;
	}

	//reset currency id by gro id
	@SuppressWarnings("unused")
    private String resetCurrency(M3340CreateRMAActionForm form, String groId, String customerCountry)
	{
		String currencyId;
		if(new RMAQueryBean().isGUSA(groId)){
			currencyId="2";//USD
		}
		else{
			if("UK".equals(customerCountry))
				currencyId="3";//GBP
			else
				currencyId="1";//EUR
		}
		return currencyId;
	}
	/**
	 * validate postal code against state/city
	 * @param form
	 * @throws SQLException 
	 * @throws IOException 
	 */
	private void validatePostalCode(M3340CreateRMAActionForm form, DBBean db,HttpServletResponse response) 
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
                //noinspection StringConcatenationInLoop
                msg += note.getMessage()+"<br/>";
			}
			root.put("message", msg);
		}
		this.outputJson(root, response);
		
	}
	
	/**
	 * create EMEA shipment
	 * @param form
	 * @param db
	 * @param empSysId
	 * @return
	 * @throws SQLException 
	 * @throws MSSException 
	 * @throws JAXBException 
	 * @throws IOException 
	 */
	private String createEMEAShipment(M3340CreateRMAActionForm form, DBBean db, String empSysId) 
		throws SQLException, MSSException, IOException, JAXBException
	{
		M3347Bean oBean = new M3347Bean(db);
		String rma_Line_sys_id = form.getRmaId();
		// calculate logistics
		String logisticsCom = oBean.getCARLogistics(db, rma_Line_sys_id);
        form.setLogisticsCom(logisticsCom);
        Map<String, Object> rmaInfo = new RMAQueryBean().getRmaInfo(db, rma_Line_sys_id);
        if (null == rmaInfo)
            throw new MSSException("Unable to find RMA info of :" + rma_Line_sys_id);
		String tpm_id = (String) rmaInfo.get("DEPOT_SYS_ID");
		//create M3347Form
		M3347ActionForm m3347Form = new M3347ActionForm();
		m3347Form.setModel(form.getModelId());
		
		//should use pickup address. Changed from ship address to pickup address
		m3347Form.setpCompanyName(form.getPickupCompanyName());
		m3347Form.setpAttention1(form.getPickupContactName());
		m3347Form.setpPhone(form.getPickupPhone());
		m3347Form.setpAddress(form.getPickupAddress1());
		m3347Form.setpAddress2(form.getPickupAddress2());
		m3347Form.setpCity(form.getPickupCity());
		m3347Form.setpZip(form.getPickupPostalcode());
		m3347Form.setpCountry(form.getPickupCountry());
		m3347Form.setpMobile(form.getPickupPhone());
		m3347Form.setpEmail(form.getPickupEmail());
		
        //2. Apply DHL/UPS collection
		String trackingNo;
		final String carErrorMsg =  
			"<center><font color=red size=+1> Fail to Apply RMA with CAR Service, Please Contact Account Manager.<br>"
            + "Stephen Shi<br>"
            + "Tel:+44 01952 207223<br/>"
            + "Email:stephen.shi@getac.com</font></center>";
        if("DHL".equals(logisticsCom))
        {
        	//DHL CAR
	        TypeElpProcessResponse dhlResponse = oBean.applyDHL_ELP_Pickup_Service(db, m3347Form, rma_Line_sys_id, tpm_id);
	        //String responseCode=dhlResponse.getData().get(0).getResponseData().get(0).getNotification().get(0).getCode();
	        String responseCode =LogisticsUtil.getDHLResponseCode(dhlResponse);
	        
	        if ("0".equals(responseCode)) {
	            //upsReturnValue = upsResponse.RETURN_VALUE;
	        	trackingNo =dhlResponse.getData().get(0).getResponseData().get(0).getShipmentDetails().get(0).getShpId();
	        	String pickupDate=dhlResponse.getData().get(0).getResponseData().get(0).getShipmentDetails().get(0).getPlannedPuDt();
	            ByteArrayOutputStream arrayOutputStream = oBean.convertToXML(dhlResponse);
	            InputStream inFile = new ByteArrayInputStream(arrayOutputStream.toByteArray());
	
	            //Save object to Database.
	            ArrayList<String> arrayList = new ArrayList<>();
	
	            int fileID = UploadUtilBean.UploadFile(db, rma_Line_sys_id, empSysId, arrayList, inFile, 
	            	arrayOutputStream.size(), "text/xml", trackingNo+".xml");
                form.setLabelFileId(fileID);
	            //3. update ups Return Value to RMA. 
	            oBean.upadteTrackingInfoByRMA_NO(db, rma_Line_sys_id, trackingNo,pickupDate, fileID);
	
	            //commit before sending email
	            db.commit();
	        } else {
	            //DHL web service fail.
	            throw new MSSException(carErrorMsg);//will roll back
	        }
        }
        else
        {
        	//UPS CAR
            UPSPickupRESTResponse upsResponse = oBean.applyUPS_Pickup_Service(db, m3347Form, rma_Line_sys_id, tpm_id);
            if ("SUCCESS".equals(upsResponse.status)) {
                trackingNo = upsResponse.trackingNumber;

				byte[] reqArr = upsResponse.request.getBytes();
                InputStream inFile = new ByteArrayInputStream(reqArr);

                //Save object to Database.
                ArrayList<String> arrayList = new ArrayList<>();

                int fileID = UploadUtilBean.UploadFile(db, rma_Line_sys_id, empSysId, arrayList, inFile, reqArr.length, "application/json", trackingNo);
                form.setLabelFileId(fileID);
                //3. update ups Return Value to RMA. 
                oBean.upadteUPS_PRNByRMA_NO(db, rma_Line_sys_id, trackingNo, fileID);

                //commit before sending email
                db.commit();
            } else {
                //ups web service fail.
                throw new MSSException(carErrorMsg);//will roll back
            }
        	
        }
        return trackingNo;
	}
	/**
	 * call carrier shipment via WS 
	 * @param form
	 * @param db
	 * @param empSysId
	 * @return tracking number
	 * @throws SQLException
	 * @throws MSSException
	 * @throws JAXBException 
	 * @throws IOException 
	 */
	private String createShipment( M3340CreateRMAActionForm form, DBBean db, String empSysId, String groId) 
		throws SQLException, MSSException, IOException, JAXBException
	{
		final double KG_LB_RATE = 2.20462;
		final double DEFAULT_WEIGHT=5.0;//5 Kilo
		
		String trackingNo;
		if(new RMAQueryBean().isGUSA(groId)){
			//GUSA label
			String rmaNo = form.getRmaId();
			String shipServiceType= avoidNull(form.getShipService());
			ServiceType serviceType=ServiceType.fromValue(shipServiceType);
			//get shipping address
			RMAQueryBean bean = new RMAQueryBean();
			Map<String, Object> shipperAddr = bean.getRMAShippingAddress(rmaNo, db, AddressType.ORG_SHIPPING_ADDRESS);
			if(null==shipperAddr)
				throw new MSSException("Unable to find customer Address");
			getRMAInfoBean rmaBean = new getRMAInfoBean(rmaNo);
			//get recipient address (tpm address)
			Hashtable<String, Object>[] rmaInfo = rmaBean.getRMAInfo(db);
			if(rmaInfo==null)
				return null;
			Map<String, Object> recipientAddr = bean.getOrgDefaultAddress((String)rmaInfo[0].get("DEPOT_SYS_ID"), "1", db);
			String modelId = (String) rmaInfo[0].get("MODEL_SYS_ID");
			//get weight
			M3347Bean m3347Bean = new M3347Bean(db);
			//if(null!=modelId)
			String weight = m3347Bean.getModelWeight(modelId);
			Double nWeight = JavaLangUtil.parseDouble(weight);
			if(null==nWeight)
				nWeight = DEFAULT_WEIGHT;//default 5 Kilo
			nWeight *= KG_LB_RATE;//convert to POUND

			CreateFedExShip ship = new CreateFedExShip(db,empSysId);
			ProcessShipmentReply reply=ship.createShipment(serviceType, nWeight, rmaNo, shipperAddr, recipientAddr);
			
			//enable RMA
			if(ship.isResponseOk(reply.getHighestSeverity())){
				form.setLabelFileId (ship.getFileId());
			}
			trackingNo =ship.getTrackingNumber();
            form.setLogisticsCom("FedEx");
		}
		else{
			//EMEA collection
			trackingNo=createEMEAShipment(form,   db,   empSysId);
		}

		return trackingNo;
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
	private String rmaPostAction(HttpServletRequest request, M3340CreateRMAActionForm form, DBBean db,String rmaId, String emp_sys_id, String paypalTransactionId, String groId)
            throws SQLException {
		String nextPage = "m3340CreateRMASuccess";
		boolean isRMAEnabled = true;
		USARMAShipPackage shiPackage=null;
		RMACreationBean rmaCreationBean = new RMACreationBean();
		boolean labelFailed = false;
		boolean restCountryCAR = false;
		boolean bNeedLabel = needLabel(form, groId,db,rmaId);
		if(bNeedLabel ){
			//only create labels for EEA or US/CANADA
			String trackingNo=null;
			try {
				trackingNo=createShipment(form,db,emp_sys_id, groId );
			}
			catch(Exception ex) {
				ex.printStackTrace();
			}
			if(null==trackingNo){
				//mark flag to Send auto email to stephen to create label
				labelFailed = true;
			}
			form.setTrackingNumber(trackingNo);
			shiPackage = rmaCreationBean .getShipPackage(
				form.getSelfPackaging(), form.getScheduledPickup());
			if(!new RMAQueryBean().isGUSA(groId)){
				//EMEA CAR
				nextPage = "m3340CreatePACRMASuccess";
			}
		}
		else {
			//other countries PAC
			String shipService = form.getShipService();
			boolean isPAC = EMEARMADeliveryOptions.needLabel(shipService);
			if(isPAC) {
				//send auto email to TPM
				restCountryCAR =true;
				form.setRestCountryCARFlag("Y");
				nextPage = "m3340CreatePACRMASuccess";
			}
		}
		
		//if it's dock Serial number or bank transfer payment, pending for approval, other case, approve it
		String newRmaStatus = "BANK_TRANSFER".equals(form.getPaymentMethod())? RmaStatus.WAITING_FOR_BANK_TRANSFER_CONFIRMATION.toString()
				: (form.getSpecialSerialNumber()?RmaStatus.RMA_REGISTERED.toString(): RmaStatus.RMA_APPROVED.toString());
		// boolean isApproved=!form.getSpecialSerialNumber() && !"BANK_TRANSFER".equals(form.getPaymentMethod());
		rmaCreationBean.toggleRMAStatus(db, rmaId, isRMAEnabled, form.getTrackingNumber(),
			form.getLabelFileId(), form.getShipService(), shiPackage,newRmaStatus, form.getUkIMS());

		if("BANK_TRANSFER".equals(form.getPaymentMethod()))
			nextPage = "m3340CreateBankTransferRMAResult";
		//get recipient address (tpm address)
		Map<String, Object> recipientAddr = getTpmAddress(form.getRmaId(),db);
		form.setTpmAddress(recipientAddr);
		
		//create quote for pay by PO
        HttpSession session = request.getSession(true);
        String com_sys_id = (String) session.getAttribute("com_sys_id");
		String totalFee=form.getTotalFee();
		if(StringUtils.isNotEmpty(totalFee))
		{
			String quoteId=createQuote(db,   form,  paypalTransactionId,  emp_sys_id, groId, com_sys_id);
            form.setQuoteId(quoteId);
		}
		//create post_customization project for upgrade
		
		Map<String, String> pcMap=null;
		if(isRMAEnabled){
			pcMap = rmaCreationBean.createPostCustomizationForUpgrade(db,rmaId, form.getProblemNotes(), emp_sys_id);
		}
        //close quote
        new PreRMAQuoteBean().approvePreRMAQuote(form.getSn(),com_sys_id, emp_sys_id,rmaId, db);

		// upload picture if any
		if(null!=form.getPictureFileId() && StringUtils.isNotEmpty(form.getPictureFileId())){
			M3347Bean oBean = new M3347Bean(db);
			oBean.addRecordRMAPic(db,emp_sys_id,rmaId,form.getPictureFileName(),form.getPictureFileId());
		}
//			rmaCreationBean.uploadProblemPicture(db, form.getProblemPicture(),emp_sys_id,  rmaId );

		//commit db, then send mail
		db.commit();
		//send autoemail
		if(!form.getSpecialSerialNumber()){// Check if it's dock Serial number
			if(restCountryCAR)
				sendRMAMail(db, form,request,"M3347_INDEX_APPROVED_CAR_RMA");
			else if("BANK_TRANSFER".equals(form.getPaymentMethod())) {
				sendRMAMail(db, form, request, "M3340_BANK_TRANSFER_RMA_MAIL");
			}
			else if (bNeedLabel)
				sendRMAMail(db, form,request,"M3347_APPROVED_CAR_RMA");
			else
				sendRMAMail(db, form,request,"M3347_APPROVED_RTB_RMA");
		}
		//then send label failed mail 
		if(labelFailed) {
			sendRMAMail(db, form,request,"M3340_CAR_RMA_WAITING_LABEL");
		}
		
		if(pcMap!=null) {
			String pcId=pcMap.get("PC_ID");
			String isNewPC = pcMap.get("NEW_PC");
			String action = "true".equals(isNewPC)?"Created":"Updated";
			sendPCMail(db, pcId,action,request,"M4910_POST_CUSTOMIZATION");
		}

		//prepare confirmation  page
		prepareConfirmInfo(form, groId,db, com_sys_id, emp_sys_id,true );
		return nextPage;
	}
	/**
	 * check if this RMA need to print label or collection
	 * @return
	 * @throws SQLException 
	 */
	private boolean needLabel(M3340CreateRMAActionForm form,String groId, DBBean db, String rmaId) throws SQLException
	{
		//check by GRO
		if(new RMAQueryBean().isGUSA(groId)){
			//GUSA always need label
			return true;
		}
		else
		{
			RMAQueryBean queryBean = new RMAQueryBean();
			Map<String, Object> pickupAddr = queryBean.getRMAShippingAddress(rmaId,db,AddressType.PICKUP_ADDRESS);
			if(null!=pickupAddr) {
				String country = avoidNull(pickupAddr.get("COUNTRY"));
				boolean isEEA = !new M3347Bean(db).isNotEEACountry(db, country);
				String shipService = form.getShipService();
				return isEEA && EMEARMADeliveryOptions.needLabel(shipService);
			}
			else {
			//EMEA, for collection, need label
				String shipService = form.getShipService();
				return EMEARMADeliveryOptions.needLabel(shipService);
			}
		}
	}
	/**
	 * PayPal direct page when pay request is successful.
	 * GSSWeb will send a confirmation message to complete payment
	 * if confirmed successfully, create logistics and direct to m3340CreateRMASuccess
	 * else direct to m3340CreateRMAFailure
	 * @param request
	 * @param actionForm
	 * @return next page
	 * @throws MSSException 
	 * @throws SQLException 
	 * @throws JAXBException 
	 * @throws IOException 
	 */
	private String  processPaypalSuccess(HttpServletRequest request, M3340CreateRMAActionForm actionForm,
		DBBean db, String empSysId,String groId )
            throws SQLException {
		//http://gsstest.getac.com:8080/m3340CreateRMAAction.do?
		//token=EC-52039933BF222754K&PayerID=4BHY843H2X7B2&method=paySuccess&rmaId=xxx
		//get groId
		//decode
		HttpSession session = request.getSession(true);
		String encode =(String)session.getAttribute("m3340Encode");
		new ActionFormEncoder().decodeActionForm(actionForm, encode, false);
		//reset vat rate by country and vat number
		String comSysId=(String) session.getAttribute("com_sys_id");
		resetVAT( actionForm, groId, empSysId, comSysId, db);			
		
		PaypalSDKHelper paypal = new PaypalSDKHelper(groId);
//		String token = request.getParameter("token");
//		String payerId = request.getParameter("PayerID");
		String orderId = request.getParameter("token");
		RMACreationBean rmaCreationBean = new RMACreationBean();

		Map<String, Object> nvp = paypal.captureOrder(orderId);
		if(!avoidNull(nvp.get("message")).isEmpty()){
            System.out.println("PayPal Error: rma="+actionForm.getRmaId()+", Paypal="+nvp);
			//disable RMA
			rmaCreationBean.toggleRMAStatus(db, actionForm.getRmaId(), false, null,null, null,null);
			//go back to confirmation page
			String msg = avoidNull(nvp.get("message"));
			if(!msg.isEmpty()){
				msg = "PayPal Error: "+msg;
			}
			actionForm.setMessage( msg, GSSActionForm.ERROR_MESSAGE);
			return   "m3340CreateRMAConfirmation";
		}
		//get transaction id
		String paypalTransactionId =  avoidNull( nvp.get("captureId") );
		
		actionForm.setMessage("Thank you for your payment!", GSSActionForm.SUCCESS_MESSAGE);
		return rmaPostAction(request, actionForm,db, actionForm.getRmaId(),empSysId,paypalTransactionId,groId);
		//return "m3340CreateRMASuccess";		
	}
	
	/**
	 * create RMA Quote data if customer has paid
	 * @param db
	 * @param form
	 * @param paypalTransactionId
	 * @param empSysId
     * @return quoteId
	 * @throws SQLException
	 */
	private String createQuote(DBBean db, M3340CreateRMAActionForm form,String paypalTransactionId, String empSysId,
			String groId,String customerOrgid)
		throws SQLException
	{
		String shipMethod= avoidNull(form.getShipService());
		String shipPrice = StringUtils.isEmpty(form.getExpressShipCover())?null:"0";
//		String groId = form.getGroId();//new RMAQueryBean().getGroIdbyCountry(db,form.getCountry());
		String currencyId = form.getCurrency();
		Pair<String,Double> shipServiceInfo 
			= new RMAQueryBean().getShipServiceInfo(db, shipMethod,shipPrice,currencyId,groId, customerOrgid);
		Double shipFee= null!=shipServiceInfo? shipServiceInfo.getRight(): 0.0;
		//get quotefee
		Double oowPrice=0.0;
		String problemPriceId="";
		String secondProblemPriceId="";
		String problemCode = form.getProblemCode();
		String warrantyId = form.getWarrantyId();
		if(StringUtils.isNotBlank(problemCode) && "1".equals(warrantyId))
		{ 
			Map<String, Object> priceItem = new RMAQueryBean().getOOWPriceItem(db, problemCode, form.getPn(),
				groId , form.getCurrency());
			if(null!=priceItem)
			{
				oowPrice =  JavaLangUtil.parseDouble(priceItem.get("PRICE")+"");
				problemPriceId = avoidNull( priceItem.get("PROBLEM_PRICE_ID"));
				if(null==oowPrice)
					oowPrice=0.0;
			}
			problemCode = form.getSecondProblemCode();
			if(StringUtils.isNotEmpty(problemCode)) {
				priceItem = new RMAQueryBean().getOOWPriceItem(db, problemCode, form.getPn(),
						groId, form.getCurrency());
				if (null != priceItem) {
					Double newOowPrice = JavaLangUtil.parseDouble(priceItem.get("PRICE") + "");
					secondProblemPriceId = avoidNull(priceItem.get("PROBLEM_PRICE_ID"));
					if (null != newOowPrice)
						oowPrice += newOowPrice;
				}
			}
		}
		//or get Upgrade fee
		String [] upgradeOption = form.getUpgradeOption();
		if(null!=upgradeOption&&
			StringUtils.isNotEmpty(upgradeOption[0]))
		{
			oowPrice=0.0;
			for(String optionItem: upgradeOption){
				String price = optionItem.split("-")[1];
				oowPrice +=  JavaLangUtil.parseDouble(price);
			}
			double discount = getUpgradeDiscount(db, groId, currencyId);
			if(discount>0 && upgradeOption.length>1) {
				oowPrice-=discount*(upgradeOption.length-1);
			}			
		}
		String customerPo = avoidNull(form.getPo()).trim();
		RMACreationBean creationBean=new RMACreationBean();
		if(form.getPoFile()!=null) {
			creationBean.setPoFile(form.getPoFile());
		}
		Double nVatRate = form.getVatRate();
		double vatRate = null==nVatRate?0.0:nVatRate*100;
//		String currencyId = new SelectTypeUtil(db).getSelectIdByName("currency", PaypalHelper.DEFAULT_CURRENCY_CODE);
		return creationBean.createQuote(db, form.getRmaId(), shipMethod, problemPriceId, shipFee, oowPrice,
			currencyId, vatRate, paypalTransactionId,customerPo, form.getVatNumber(), empSysId
				, "BANK_TRANSFER".equals(form.getPaymentMethod()), secondProblemPriceId);
	}
	/**
	 * send auto email to customer and TPM Admin 
	 * @param db
	 * @param actionForm
	 * @param request
	 * @throws SQLException 
	 */
	private void sendRMAMail(DBBean db, M3340CreateRMAActionForm actionForm, HttpServletRequest request, String funcId) throws SQLException  
	{
        String rma_Line_sys_id=actionForm.getRmaId();
        //String funcId = "M3340_APPROVED_GUSA_RMA";
		Map<String, Object> rmaInfo = new RMAQueryBean().getRmaInfo(db, rma_Line_sys_id);
		String tpmId=(String)rmaInfo.get("DEPOT_SYS_ID");
		String customerRef= avoidNull(rmaInfo.get("CUSTOMER_DEF_RMA"));
		String customerName = avoidNull(rmaInfo.get("RMA_CUSTOMER_NAME"));
//		System.out.println("customerRef"+customerRef);
		try {
			final String DEFAULT_ENCODE = "UTF-8";
			if(!customerRef.isEmpty())
				customerRef = ", Your reference="+customerRef;
			customerRef=URLEncoder.encode(customerRef, DEFAULT_ENCODE);
		} catch (UnsupportedEncodingException e1) {
			e1.printStackTrace();
		}
		//get language
		Map<String, Object> addr = new RMAQueryBean().getRMAShippingAddress(rma_Line_sys_id,db,
				AddressType.ORG_SHIPPING_ADDRESS);
		String lang = null==addr?"en":(String)addr.get("LANG");
		Map<String, Object> params = JavaLangUtil.buildMap("RMA_LINE_SYS_ID",rma_Line_sys_id
				, "SN",actionForm.getSn()
				, "CUSTOMER_NAME",customerName
				, "TPM_ID", tpmId
				, "customerRefNo", customerRef);
		WebUtil.sendMail(funcId,lang, params, request);
	}
	/**
	 * send post customization email
	 * @param db db bean
     * @param pcId post custmozation project id
	 * @param action : action
	 * @param request
	 * @param funcId : mail func id
	 * @created on Jan 25, 2019
	 */
	private void sendPCMail(DBBean db,String pcId, String action,  HttpServletRequest request, String funcId)  
	{
		
		String url = "/MSS/sendMailAction.do?method=sendMail&funcId=" + funcId 
			+ "&lang=en";
		// send auto mail to SAM
		try {
			String moduleURL = WebUtil.getRootUrl(request);
			PostCustomizationBean pcBean = new PostCustomizationBean(db);
			Map<String, Object> pcDetail = pcBean.getPCDetail(pcId);
			//convert map<string,Object> to Map<String,String>
			Map<String, String> params = pcDetail.entrySet().stream().collect(
				Collectors.toMap(Map.Entry::getKey, e-> avoidNull(e.getValue()))
			);
			//add CTX and ACTIONS
			params.put("ACTIONS", action);
			params.put("CTX", WebUtil.getModuleUrl(request));
			WebUtil.postHttpRequest(moduleURL+url, params );
		} catch (Exception e1) {
			e1.printStackTrace();
		}
			
	}
	/**
	 * 
	 * @param rma_Line_sys_id
	 * @param funcId
	 * @param tpm_id
	 * @param request
	 */
	public void sendRMAMail(String rma_Line_sys_id,String funcId,String tpm_id,HttpServletRequest request) {
		
		String url = "/MSS/sendMailAction.do?method=sendMail&funcId=" + funcId 
				+ "&lang=en" 
				+ "&RMA_LINE_SYS_ID="+ rma_Line_sys_id 
				+ "&TPM_ID=" + tpm_id;
		
		String customerSupporter = avoidNull(new ConfigSet().getConfig("customerSupporter"));
		url = url +"&CUSTOMER_SUPPORTERS="+customerSupporter;
			
		String moduleURL = WebUtil.getRootUrl(request);

		// send auto mail to SAM
		DownPage downPage = new DownPage();
		try {
			URL oUrl = new URL(moduleURL + url);
			downPage.setUrl(oUrl);
			// send mail by invoking web url
			downPage.download();
		} catch (MalformedURLException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * find the map item with its value of itemKey == itemVal
	 * @param shipList
	 * @param itemKey
	 * @param itemVal
	 */
	private void filterMapList(List<Map<String, Object>> shipList, String itemKey, String itemVal)
	{
		for(int iPtr=0;iPtr<shipList.size();)
		{
			if(itemVal.equals(shipList.get(iPtr).get(itemKey)))
			{
				iPtr++;
			}
			else
			{
				shipList.remove(iPtr);
			}
		}
	}
	
	/**
	 * get EMEA shipping service list
	 * @param db
	 * @param sn
	 * @param warrantyId
	 * @param currencyId
	 * @param customerOrgId 
	 * @return
	 * @throws SQLException
	 */
	private List<Map<String,Object>> getEMEAShipServiceList(DBBean db, String sn, String warrantyId, String currencyId
		, String shipCountry, String shipPostcode, String customerOrgId) 
		throws SQLException
	{
		//get GUK/EMEA shipping service list
		List<Map<String, Object>> shipList = new RMAQueryBean().getEMEADeliveryPriceList(db, currencyId);
		
		//check if the sn has PAC/CAR
		UnitWarrantyInfoBean warBean = new UnitWarrantyInfoBean();

		//check model weight
        //get Model name and Id
		List<Map<String, Object>> list = warBean.getProductInfoList(sn, db);
		boolean validModel = false;
		if (CollectionUtils.isNotEmpty(list))
		{
			String modelId = (String) list.get(0).get("COM_MODEL_ID");
			String strWeight = new M3347Bean(db).getModelWeight(modelId);
			if (StringUtils.isNotBlank(strWeight))
				validModel = true;
		}
		if(!validModel){
			//remove pack and collect, only RTB left
			filterMapList(shipList, "SELECT_ID", EMEARMADeliveryOptions.RTB.toString());
		}
		//for OOW, just return it
		if(warrantyId.equals("1")) {
			//remove pack and collect, only RTB left
			filterMapList(shipList, "SELECT_ID", EMEARMADeliveryOptions.RTB.toString());
			//check  special shipment fee 
			String strFee = new SelectTypeUtil(db).getSelectNameById("QUOTATION_LOGISTICS_MAP", currencyId+"."+customerOrgId);
			if(null!=JavaLangUtil.parseDouble(strFee) && StringUtils.isNotBlank(strFee)) {
				if(CollectionUtils.isNotEmpty(shipList))
					shipList.get(0).put("SELECT_CODE", strFee);
			}
			return shipList;
		}
		//check France Oversea Territories
		String overseaPCPrefixes = new ConfigSet().getConfig("FRANCE_OVERSEA_POSTCODE_PREFIXES");
		String postcode = avoidNull(shipPostcode).trim();
		String regExp = overseaPCPrefixes.replace(",", "|").replaceAll("\\s+", "").replaceAll("\\w+", "^$0");
		boolean isOversea = JavaLangUtil.containsRegEx(postcode.toUpperCase().trim(), regExp, true);
		if(isOversea && "FRANCE".equals(shipCountry)) {
			//remove pack and collect, only RTB left
			filterMapList(shipList, "SELECT_ID", EMEARMADeliveryOptions.RTB.toString());
		}
			
		//check if this SN has priority care
		Date date=warBean.getPremiumExpiryDate(sn, PSServiceType.PACK_COLLECT.toString(), db, shipCountry);
		if(null!=date && date.after(new Date()))
		{
			//customer has IW PAC option and free
			for(Map<String, Object> shipItem:shipList)
			{
				shipItem.put("SELECT_CODE", "Includes");
			}
		}
		else{
			//then only Free RTB
			filterMapList(shipList, "SELECT_ID", EMEARMADeliveryOptions.RTB.toString());
			if(!shipList.isEmpty())
				shipList.get(0).put("SELECT_CODE", "Includes");
		}
		
		 
		return shipList;
	}
	/**
	 * get GUSA ship service list
	 * if the sn has priority care, its shipping service is Standard overnight with 0 price
	 * if sn has express care, its shipping service two-day shipping with 0 price
	 * otherwise, we will have 3 options  
	 * @param db
	 * @param sn
	 * @return
	 * @throws SQLException
	 */
	private List<Map<String,Object>> getGUSAShipServiceList(DBBean db, String sn, String warrantyId) throws SQLException
	{
		List<Map<String, Object>> 		shipList = InitFormUtilBean.getSelectTypeDetailList(db, "USA_RMA_SHIP_BY");
		if("1".equals(warrantyId))
		{
			String shipId="FEDEX_GROUND";
			filterMapList(shipList, "SELECT_ID", shipId);
			return shipList;
		}
		//check if the sn has standard overnight premium service
		UnitWarrantyInfoBean warBean = new UnitWarrantyInfoBean();
		
		//check if this SN has priority care
		Date date=warBean.getPremiumExpiryDate(sn, PSServiceType.PRIORITY_CARE.toString(), db, null);
		if(null!=date && date.after(new Date()))
		{
			String shipId="STANDARD_OVERNIGHT";
			//remove all other except standard overnight
			filterMapList(shipList, "SELECT_ID", shipId);
			if(!shipList.isEmpty())
				shipList.get(0).put("SELECT_CODE", "Includes");
			return shipList;
		}
		//then check express care
		date=warBean.getPremiumExpiryDate(sn, PSServiceType.EXPRESS_CARE.toString(), db, null);
		if(null!=date && date.after(new Date()))
		{
			String shipId="FEDEX_2_DAY";
			//remove all other except 2 day
			filterMapList(shipList, "SELECT_ID", shipId);
			if(!shipList.isEmpty())
				shipList.get(0).put("SELECT_CODE", "Includes");
		}
		return shipList;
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
	 * use PayPal to charge customer
	 * @param form
	 * @param rmaId
	 * @param db
	 * @param request
	 * @param response
	 * @return next page if failed. null if successfully call the PayPal API
	 * @throws SQLException
	 * @throws MSSException 
	 */
	@SuppressWarnings("unused")
	private String placeOrder( M3340CreateRMAActionForm form, String rmaId, DBBean db,
							  HttpServletRequest request, HttpServletResponse response, String groId ) throws SQLException
	{
		String nextPage;
		
		//get fee
		List<Double> feeList = new ArrayList<>();
		List<String> itemList = new ArrayList<>();
		//get ship item name and fee
		String shipService = form.getShipService();
		String shipPrice = StringUtils.isEmpty(form.getExpressShipCover())?null:"0";
//		String groId = form.getGroId();//new RMAQueryBean().getGroIdbyCountry(db,form.getCountry());
		String currencyId = form.getCurrency();
		//check  special shipment fee for customer
		HttpSession session = request.getSession(true);
		String com_sys_id = (String) session.getAttribute("com_sys_id");
		Pair<String,Double> shipServiceInfo 
			= new RMAQueryBean().getShipServiceInfo(db, shipService,shipPrice,currencyId,groId,com_sys_id);
		double freight=0.0;
		if(null!=shipServiceInfo)
		{
			freight = round(shipServiceInfo.getRight(),2);
			// feeList.add(shipServiceInfo.getRight());
			// itemList.add(NullTranslator.avoidNull(shipServiceInfo.getLeft()));
		}
		 

		//get oow quote name and fee
		Double oowPrice;
		String problemCode = form.getProblemCode();//.getPrimaryFaultArea();
		String warrantyId = form.getWarrantyId();
		if(StringUtils.isNotBlank(problemCode) && "1".equals(warrantyId))
		{
			double repairFee = 0.0;
			Map<String, Object> priceItem = new RMAQueryBean().getOOWPriceItem(db, problemCode, form.getPn(),
				groId , form.getCurrency());
			if(null!=priceItem)
			{
				oowPrice =  JavaLangUtil.parseDouble(priceItem.get("PRICE")+"");
				if(null!=oowPrice)
					repairFee+=oowPrice;
			}


			problemCode = form.getSecondProblemCode();
			if(StringUtils.isNotBlank(problemCode)){
				priceItem = new RMAQueryBean().getOOWPriceItem(db, problemCode, form.getPn(),
						groId , form.getCurrency());
				if(null!=priceItem)
				{
					oowPrice =  JavaLangUtil.parseDouble(priceItem.get("PRICE")+"");
					if(null!=oowPrice)
						repairFee += oowPrice;
				}
			}
			feeList.add(repairFee);
			itemList.add("RMA Repair Fee");
		}
		//or get Upgrade fee
		String [] upgradeOption = form.getUpgradeOption();
		if(null!=upgradeOption&&
			StringUtils.isNotEmpty(upgradeOption[0]))
		{
			for(String optionItem: upgradeOption)
			{
				String upgradeItem = optionItem.split("-")[0];
				String price = optionItem.split("-")[1];
				oowPrice =  JavaLangUtil.parseDouble(price);
				if(null!=oowPrice)
				{
					feeList.add(oowPrice);
					itemList.add(upgradeItem);
				}
			}
			//add discount entry if any
			double discount = getUpgradeDiscount(db, groId, currencyId);
			if(discount>0 && upgradeOption.length>1) {
				itemList.add("Multiple Upgrade Discount");
				feeList.add(-discount*(upgradeOption.length-1));
			}

		}
		
		//add vat/tax for GUK
		Double nVatRate = form.getVatRate();
		double tax = 0.0;
		if(null!=nVatRate && nVatRate>0) {
			// itemList.add("VAT/TAX");
			double [] aFee = ArrayUtils.toPrimitive(feeList.toArray(new Double[0]));
			double nTotal = 0.0;
			for(double nFee:aFee )
				nTotal += nFee;
			tax = round((nTotal+freight)*nVatRate,2);
			// feeList.add(  nTotal*nVatRate);
		}
		
		//String groId =new RMAQueryBean().getRMAGroId(db, rmaId);
		PaypalSDKHelper paypal = new PaypalSDKHelper(groId);
		
		String webRoot = WebUtil.getModuleUrl(request);
//		if(webRoot.contains("localhost:8080"))//debug
//			webRoot = webRoot.replaceAll("localhost:8080", "gsstest.getac.com:8080");
		String returnURL = webRoot+"/m3340CreateRMAAction.do?method=paySuccess&rmaId="+rmaId;
		String cancelURL = webRoot+"/m3340CreateRMAAction.do?method=payFailure&rmaId="+rmaId;
		
		double [] aAmount = ArrayUtils.toPrimitive(feeList.toArray(new Double[0]));
		String [] aItemName = itemList.toArray(new String[0]);
		String currencyName = form.getCurrencyName();
        String countryCode = new RMAQueryBean().getCountryCode(db, form.getCountry());
        Address shipAddress = new Address( form.getContactName(), "", form.getCompanyName(), form.getAddress1(), form.getAddress2(),
            form.getCity(), form.getState(), form.getPostalcode(), form.getCountry(), countryCode);
        List<PayPalItem> paypalItems = new ArrayList<>();
		for(int iPtr=0;iPtr<feeList.size();iPtr++){
			PayPalItem item = new PayPalItem(itemList.get(iPtr),1,JavaLangUtil.round(feeList.get(iPtr),2));
			paypalItems.add(item);
		}
		Map<String,Object> nvp = paypal.callShortcutExpressCheckout (
            rmaId, // RMA ID
            paypalItems, currencyName,  returnURL, cancelURL,
            shipAddress, shipAddress, form.getEmail(), "",
            freight, tax);
		if(nvp !=null && StringUtils.isNotEmpty(avoidNull(nvp.get("approveLink"))) )
		{
			// Redirect to paypal.com
			paypal.redirectURL( avoidNull(nvp.get("approveLink")), response);
			return null;
		}
		else
		{  
			// Display a user-friendly Error on the page using any of the following error information returned by PayPal
//			String ErrorCode = nvp.get("L_ERRORCODE0").toString();
			String errorShortMsg = nvp.get("message").toString();
//			String ErrorSeverityCode = nvp.get("L_SEVERITYCODE0").toString();
			form.setMessage("<br>Paypal Error  :   "+errorShortMsg, GSSActionForm.ERROR_MESSAGE);
			nextPage = "m3340CreateRMAFailure";
		}
		return nextPage;
	}
	
	/**
	 * 
	 * @param sn
	 * @param countryGroup
	 * @param db 
	 * @return
	 * @throws SQLException
	 */
	private boolean isSpecialSerialNumber(String sn,String countryGroup,DBBean db,String funcId) throws SQLException{
		// If it's an EEA customer,If the warrantyList is empty,match it according to the following rules
		if("EEA".equals(countryGroup)&&!M3341_UPGRADE_FUNC_ID.equalsIgnoreCase(funcId)){
			UnitWarrantyInfoBean warrantyBean = new UnitWarrantyInfoBean();
			List<Map<String, Object>> warrantyList = warrantyBean.getWarrantyInfoList(sn,db);
			if(CollectionUtils.isEmpty(warrantyList)){
				String strPattern = new ConfigSet().getConfig("VEHICLE_DOCK_SN_PATTERN");
				Pattern pattern1 = Pattern.compile(strPattern);
                return pattern1.matcher(sn).matches();
			}
		}
		return false;
	}
 
	/**
	 * get country list by customer country and customer itself
	 * @param customrSysId : customer id
	 * @param db : DBBean 
	 * @param lang : language
	 * @param country : ship or pickup country
	 * @param queryBean : rma query bean
	 * @return country list
	 * @throws SQLException
	 * @created on Feb 26, 2019
	 */
	private List<LabelValueBean> getCountryList(String customrSysId, DBBean db, String lang, String country, RMAQueryBean queryBean) 
		throws SQLException{
		String globalCustomers = avoidNull(new ConfigSet().getConfig("GLOBAL_CUSTOMERS"));
		List<LabelValueBean> lvCountryList;
		if(globalCustomers.contains(customrSysId)) {
			//get all countries
			
			List<? extends Map<String, Object>> countryList = new InitFormUtilBean().getCountryList(lang , db, country);
			lvCountryList = ListTool.convert2LabelValueList(countryList, 
				"LABEL", "VALUE", false);
		}
		else {
			List<Map<String, Object>> countryList = queryBean.getGRORMACountry(db,country);
			lvCountryList = ListTool.convert2LabelValueList(countryList, 
				"COUNTRY", "COUNTRY", false);
		}
		return lvCountryList;
	}
}
