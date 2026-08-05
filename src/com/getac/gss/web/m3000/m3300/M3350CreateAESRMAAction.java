package com.getac.gss.web.m3000.m3300;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.xml.bind.JAXBException;

import com.getac.gss.constants.RmaStatus;
import com.getac.gss.web.GSSBaseController;
import com.mitac.utils.*;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.util.LabelValueBean;

import com.getac.gss.service.rma.RMACreationBean;
import com.getac.gss.service.rma.RMAQueryBean;
import com.mitac.db.DBBean;
import com.mitac.mail.DownPage;
import com.mitac.struts.ActionFormEncoder;
import com.mitac.struts.GSSActionForm;
import com.mitac.struts.MSSAction;

import MSS.M3000.M3300.M3347Bean;
import MSS.Query.InitFormUtilBean;
import MSS.Query.UnitWarrantyInfoBean;
import MSS.Query.M3300.getRMAInfoBean;
import barcode.html.DragBarcode;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

/**
 * Create GSS 2.0 AES (Advanced Exchange) RMA action
 * @author LianFei
 *
 */
@Controller
public class M3350CreateAESRMAAction extends GSSBaseController
{
	private final Map<String, Object>  m3350Map = JavaLangUtil.buildMap(
			"m3350CreateAESRMAProduct" ,"/GUSAWeb/web/pages/m3350/M3350CreateAESRMAProduct",
			"m3350CreateAESRMAAddress" ,"/GUSAWeb/web/pages/m3350/M3350CreateAESRMAAddress",
			"m3350CreateAESRMAProblem" ,"/GUSAWeb/web/pages/m3350/M3350CreateAESRMAProblem",
			"m3350CreateAESRMAShipment" ,"/GUSAWeb/web/pages/m3350/M3350CreateAESRMAShipment",
			"m3350CreateAESRMAConfirmation" ,"/GUSAWeb/web/pages/m3350/M3350CreateAESRMAConfirmation",
			"m3350CreateAESRMASuccess" ,"/GUSAWeb/web/pages/m3350/M3350CreateAESRMASuccess",
			"aesLusApproved" ,"/M3000/M3300/M3347AES_LUS_success"
	);
	/**
	 *action process, main entrance of the Action
	 * @throws Exception
	 */
	@RequestMapping(value = {"/m3350CreateAESRMAAction", "/m3350CreateAESRMAAction.do"}, method = { RequestMethod.POST, RequestMethod.GET })
	public String execute(@ModelAttribute("m3340CreateRMAForm") M3340CreateRMAActionForm form, HttpServletRequest request,
	                      HttpServletResponse response, Model model) {
		String fw =  super.execute(form,request, response);
		model.addAttribute("m3340CreateRMAForm", form);
		Object mapFw =  m3350Map.get(fw);
		return null!=mapFw?mapFw.toString():fw;
	}
	/**
	 * for send Email, we don't need to check login
	 */
	@Override
	public boolean checkLogin(ActionForm form)
	{
		M3340CreateRMAActionForm m3340Form = (M3340CreateRMAActionForm)form;
		String method = m3340Form.getMethod();
        return !"getEmailContent".equalsIgnoreCase(method);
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
			+ "<span>Please contact Getac Help Desk at "+session.getAttribute("gro_service_contact")+" to submit the RMA.</span>";
		}
		form.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
		return  nextPage;
	}
	 
	 
	
	/**
	 * prepare confirmation page information 
	 * @param form
	 * @param db
	 * @throws SQLException
	 */
	private void prepareConfirmInfo(M3340CreateRMAActionForm form, String ignoredGroId, DBBean db, String ignoredCustomerOrgId, String ignoredEmpSysId, boolean ignoredIsFinished) throws SQLException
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
		String problem = form.getProblemCode();
		selectMap = InitFormUtilBean.getSelectTypeItem(db, "RMA_SYMPTOM", problem, null);
		if(null!=selectMap)
			problem = (String) selectMap.get("SELECT_NAME");
		form.setProblemDescription(problem);
		 
	}
	 
	/**
	 *action process, main entrance of the Action 
	 * @throws Exception 
	 */
	@Override
	public String processAction(@ModelAttribute ActionForm form, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws Exception 
	{
		M3340CreateRMAActionForm actionForm = (M3340CreateRMAActionForm) form;
		String method = actionForm.getMethod();
		String nextPage = "m3350CreateAESRMAProduct";
		RMAQueryBean queryBean = new RMAQueryBean();
		RMACreationBean rmaCreationBean = new RMACreationBean();
		HttpSession session = request.getSession(true);
		String emp_sys_id = (String) session.getAttribute("emp_sys_id");
		String com_sys_id = (String) session.getAttribute("com_sys_id");
		String groId = (String) session.getAttribute("gro_id");
		//decode action form, don't overwrite not empty fields
		new ActionFormEncoder().decodeActionForm(actionForm, actionForm.getFormEncode(), false);
		
		if ("layoutProduct".equals(method))
		{
			//Layout Product page
			//get SN
			String sn = NullTranslator.avoidNull(actionForm.getSn()).toUpperCase().trim();
			if(!sn.isEmpty())
			{
				//clear quote
				actionForm.setModel(null);
				actionForm.setPn(null);
				actionForm.setModelId(null);
				
				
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
	            	
	            	//check if the sn is VR components
					UnitWarrantyInfoBean warrantyBean = new UnitWarrantyInfoBean();
	            	boolean isVR = warrantyBean.isVideoSN(sn, db);
	            	if(isVR){
	            		String msg=" Error: <br> Can NOT create Video Solution RMA here, please "
		                        + " use menu item <b>Video</b> to create its RMA. ";
	            		return throwError(  actionForm,   nextPage,   msg,session );
	            	}
	            	
	            	
					List<Map<String, Object>> warrantyList = warrantyBean.getWarrantyInfoList(sn,db);
					
					//Date expiryDate = warrantyBean.getExpiryDate(sn, db);
					//check expiry date or warranty info
					if(CollectionUtils.isEmpty(warrantyList))
					{
						return throwError(  actionForm,   nextPage,null,session );
					}
					Object oDate = warrantyList.get(0).get("WARRANTY_EXPIRED_DATE") ;
					Date expiryDate = (oDate instanceof Date)?(Date)oDate:null;
					if(null==expiryDate)
					{
						return throwError(  actionForm,   nextPage,null,session );
					}
					
					if( expiryDate.before(new Date())){
						//out of warranty
						String msg="Error: <br> SERIAL NUMBER [" + sn + "] is out of warranty.";
							msg =  msg+" <br>\r\n Getac can't provide AES service for it.\r\n"  ;
		                return throwError(  actionForm,   nextPage,   msg,session );
					}
					
					//check if covered by AES
					String originSn= warrantyBean.getOriginSn(db,sn);
					String aesInfo = NullTranslator.avoidNull(new M3347Bean(db).checkAESLUSWarranty(originSn, db));
					if(aesInfo.isEmpty()) {
						//not confirmed by AES
						String msg="Error: <br>Advance Exchange Service is NOT confirmed for    SERIAL NUMBER [" + sn + "]."
							+  "<span>Please contact Getac Help Desk at "+session.getAttribute("gro_service_contact")+" to submit the RMA.</span>";
		                return throwError(  actionForm,   nextPage,   msg,session );
					}
					actionForm.setWarrantyExpiryDate(expiryDate);
					
					//search validated pn
					String pn =warrantyList.get(0).get("PN")+"";
					for(Map<String, Object> warItem : warrantyList)
					{
						pn =warItem.get("PN")+"";
						if(pn.length()==12)
							break;
					}
					actionForm.setPn(pn);
					 
					//get Model name and Id
					List<Map<String, Object>> productList = warrantyBean.getProductInfoList(sn, db);
					String modelName=productList.get(0).get("MODEL")+"";
					actionForm.setModel(modelName);
					actionForm.setModelId((String)productList.get(0).get("COM_MODEL_ID"));

					//to normal rma, show warranty and primary fault area
					actionForm.setWarranty("In Warranty");
					actionForm.setWarrantyId("0");
	            }
			}
		}
		
		else if ("layoutProblem".equals(method))
		{
			nextPage = "m3350CreateAESRMAProblem";
			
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
				//in warranty without problem list, add OTHER option
				LabelValueBean otherItem=new LabelValueBean("OTHER","other");
				faultAreaList.clear();
				faultAreaList.add(otherItem);
				lvProblemList.add(otherItem);
			}
			// new ActionFormEncoder().decodeActionForm(oForm, actionEncode, false);
			actionForm.setFaultAreaList(faultAreaList);
			actionForm.setProblemList(lvProblemList);
			
			//init currency List
			String country=(String) session.getAttribute("org_country");
			List<LabelValueBean>  currencyList=new RMAQueryBean().getCurrencyListByCountry(db,country,com_sys_id);
			actionForm.setCurrencyList(currencyList);
		}
		else if ("layoutAddress".equals(method))
		{
			//show default ship address of the customer
			if(StringUtils.isBlank(actionForm.getCountry())){
				Map<String, Object> shipAddr = queryBean.getDefaultAddress(emp_sys_id, com_sys_id, "1", db);
				//queryBean.getOrgDefaultAddress(com_sys_id, "1", db);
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
			}
			//init country and state list
			List<Map<String, Object>> countryList = queryBean.getGRORMACountry(db,actionForm.getCountry());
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
			nextPage = "m3350CreateAESRMAAddress";
		}
		else if ("layoutShipment".equals(method))
		{
			//init shipServiceList 
	        //set leg 1 delivery time slot
			M3347Bean oBean = new M3347Bean(db);
	        List<LabelValueBean> timeSlotList = oBean.getLeg1DeliveryTimeSlotList();
	        actionForm.setAppointedDeliveryTimeList(timeSlotList);
            String deliveryDate = Calendar.getNextBusinessDay('-');//get next work date
            actionForm.setAppointedLeg1DeliveryDate(deliveryDate);
			nextPage = "m3350CreateAESRMAShipment";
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
				String groCountry = NullTranslator.avoidNull(groInfo.get("COUNTRY_SYS_ID"));
				actionForm.setGroCountry(groCountry);
			}

			
			prepareConfirmInfo(actionForm,groId,db,com_sys_id, emp_sys_id, false);
			//set if it is PO Customer
			boolean isPOCustomer = queryBean.isPOCustomer(com_sys_id, db);
			String strIsPOCust = isPOCustomer?"1":"0";
			actionForm.setIsPOCustomer(strIsPOCust);
			nextPage = "m3350CreateAESRMAConfirmation";
		}
		else if("finishRMA".equals(method))
		{
			//create an RMA if not created yet
			String rmaId = actionForm.getRmaId();
			if(StringUtils.isEmpty(rmaId))
				rmaId = rmaCreationBean.createRMA(db, actionForm, com_sys_id, emp_sys_id, request);
			actionForm.setRmaId(rmaId);
			String encode=new ActionFormEncoder().encodeActionForm(actionForm,"formEncode");
			System.out.println("start m3350Encode="+encode);
			//udpate rma status
			nextPage=rmaPostAction(request, actionForm,db, rmaId,emp_sys_id,  groId);
		 
		}
 
		//encode
		String msg = actionForm.getMessage();
		actionForm.setMessage(null);//not encode message
		String encode=new ActionFormEncoder().encodeActionForm(actionForm,"formEncode");
		actionForm.setFormEncode(encode);
		actionForm.setMessage(msg);
		
		return nextPage;
	}
	 
	 
	
	/**
	 * process rma creation post action, return the next page
	 * @param request
	 * @param form
	 * @param db
	 * @param rmaId
	 * @param emp_sys_id
	 * @return next page
	 * @throws SQLException
	 * @throws MSSException
	 * @throws IOException
	 * @throws JAXBException
	 */
	private String rmaPostAction(HttpServletRequest request, M3340CreateRMAActionForm form, DBBean db,String rmaId, String emp_sys_id, String groId) 
		throws SQLException, IOException
	{
		String nextPage = "m3350CreateAESRMASuccess";//"aesLusApproved";
		
		boolean isRMAEnabled = true;
		RMACreationBean rmaCreationBean = new RMACreationBean();
		 
		//Update RMA Status according to  Status
		rmaCreationBean.toggleRMAStatus(db, rmaId, isRMAEnabled, "", null, "", null, RmaStatus.RMA_APPROVED.toString(), form.getUkIMS());
	 
		
		//get recipient address (tpm address)
//		Map<String, Object> recipientAddr = getTpmAddress(rmaId,db);
//		form.setTpmAddress(recipientAddr);
		 
		 
		//commit db, then send mail
		db.commit();
		//send autoemail
		sendAESRMAMail(db, request,form.getRmaId());

		//prepare confirmation  page
		HttpSession session = request.getSession(true);
		String com_sys_id = (String) session.getAttribute("com_sys_id");
		prepareConfirmInfo(form, groId,db, com_sys_id, emp_sys_id,true );
		
    	//prepare barcode
        DragBarcode dragBarcode = new DragBarcode();
        dragBarcode.setHeight(20);
        dragBarcode.setWidth(1);
        String barcodeHtml = dragBarcode.getHtmlCode(rmaId);
        //convert height:20;width:1; =>height:20px;width:1px;
        barcodeHtml=barcodeHtml.replaceAll("style='height:20[^#]*#FFFFFF'","class='light_bar'");
        barcodeHtml=barcodeHtml.replaceAll("style='height:20[^#]*#000000'","class='dark_bar'");
        //StringUtils.replace(barcodeHtml,"style='height:20;width:1;background:#000000'","class=\"dark_bar\"");
        
        String lang = MSSAction.getLang(request, session);
    	//check whether lang is cn or tw or en, if not, default is en.
    	String sLang = MSSAction.getSelectBoxLang(lang);
    	getRMAInfoBean gri = new getRMAInfoBean();
    	gri.setRmaBatchSysId(form.getRmaId());
    	Hashtable<String, Object>[] rmaInfo = gri.getRMAInfoUtil(db, "dd-MON-yyyy", sLang);
    	rmaInfo[0].put("barcodeHtml", barcodeHtml);
    	request.setAttribute("rmaInfo", rmaInfo[0]);
    	String tpmId= NullTranslator.avoidNull(rmaInfo[0].get("DEPOT_SYS_ID"));
    	Hashtable<String, Object> org_info = gri.getTPMInfo(db, tpmId, sLang);
   		request.setAttribute("orgInfo", org_info);//set it into request so it can be used by EL
   		
   		Hashtable<String, Object>[] itemList = gri.getItemHash(rmaId, db, sLang);
   		if(itemList!=null)
   			request.setAttribute("accList", itemList);
    	
		
		return nextPage;
	}
	  
	/**
	 * send auto email to customer and TPM Admin 
	 * @param oDB
	 * @param request
	 * @throws MalformedURLException 
	 */
	private void sendAESRMAMail(   DBBean oDB,  
		HttpServletRequest request, String rma_Line_sys_id) throws MalformedURLException, SQLException {
		HttpSession session = request.getSession(true);
//		String com_sys_id = (String) session.getAttribute("com_sys_id");
		Map<String, Object> rmaInfo = new RMAQueryBean().getRmaInfo(oDB, rma_Line_sys_id);
		String tpmId=(String)rmaInfo.get("DEPOT_SYS_ID");
        //this TAG_LANG is for WEB RMA Registration auto-email
        String lang = MSSAction.getLang(request, session);
        
        request.setAttribute("rma_batch_sys_id", rma_Line_sys_id);
        request.setAttribute("account_name", "Customer");
        request.setAttribute("tpm_id", tpmId);
        //AES or LUS RMA 
        String funcId =  "M3347_APPROVED_AESLUS_RMA";
		
		String url = "/MSS/sendMailAction.do?method=sendMail&funcId=" + funcId 
			+ "&lang=" + lang 
			+ "&RMA_LINE_SYS_ID="+ rma_Line_sys_id 
			+ "&TPM_ID=" + tpmId;
//		String customerSupporter = NullTranslator.avoidNull(new ConfigSet().getConfig("customerSupporter"));
//		if("M3347_REGISTERED_RTB_RMA".equals(funcId))
//			url = url +"&CUSTOMER_SUPPORTERS="+customerSupporter;
		
		String moduleURL = WebUtil.getRootUrl(request);

		// send auto mail to SAM
		DownPage downPage = new DownPage();

		URL oUrl = new URL(moduleURL + url);
		downPage.setUrl(oUrl);
		// send mail by invoking web url
		downPage.download();		
	}
}
