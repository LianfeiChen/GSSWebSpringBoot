package MSS.M3000.M3300;

import com.ups.service.pickup.UPSPickupRESTResponse;
import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.*;
import org.apache.struts.util.LabelValueBean;

import javax.servlet.http.*;
import javax.xml.bind.JAXBException;

import com.mitac.utils.Calendar;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.ListTool;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;
import com.mitac.utils.WebUtil;
import com.mitac.struts.MSSAction;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.Hashtable;


import com.dhl.da.elpprocess.TypeElpProcessResponse;
import com.getac.gss.service.utils.LogisticsUtil;
import com.mitac.db.DBBean;
import com.mitac.mail.DownPage;

import MSS.Query.HashCategory;
import MSS.Query.MsgTagBean;
import MSS.Query.RMAApplyBean;
import MSS.Query.UploadUtilBean;
import MSS.Query.selListBean;
import MSS.Query.M3300.getRMAInfoBean;
import org.json.JSONObject;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;

/**
 * <p>Title:M3347 Register RMA </p>
 * <p>Description: M3347 Web RMA Apply</p>
 * <p>Copyright: Copyright (c) 2015-12-1</p>
 * <p>Company: </p>
 *
 * @author Lianfei
 * @version 2.0
 *
 */
public class M3347Action extends MSSAction {
	final String RENAULT_PROJECT_PN_PREFIX="52628821R";
	private void initPage(String nextPage,M3347ActionForm form, M3347Bean oBean, DBBean oDB,HttpSession session) 
		throws SQLException
	{
		if(nextPage.equals("index") || nextPage.equals("carServiceIndex")||nextPage.equals("doaUpgradeIndex"))
		{
	        String emp_sys_id = (String) session.getAttribute("emp_sys_id");
	        String comid = (String) session.getAttribute("com_sys_id");
			
	        //acquire shipping address list
	        List<LabelValueBean> addrList = oBean.getShipAddress(comid);
	        form.setShipaddressList(addrList);
	
	        //set default ship address from login user default ship address
	        String shipping_address_id = "";
	        if (emp_sys_id != null && !emp_sys_id.isEmpty()) {
	            Map<String, Object> hash =   new RMAApplyBean().getDefaultAddress(oDB,emp_sys_id);
	            if (hash != null) {
	                shipping_address_id = hash .get("DEFAULT_SHIP_ADDRESS_ID").toString();
	            }
	        }
	        if (shipping_address_id.isEmpty()) {
	            shipping_address_id = NullTranslator.avoidNull(form.getShipping_address_id());//from page
	        }
	        form.setShipping_address(shipping_address_id);
	
	        //set default pickup address
	        String pickupAddressId = shipping_address_id;
	        if(pickupAddressId.isEmpty())
	        {
	        	pickupAddressId = NullTranslator.avoidNull(form.getPickup_address_sys_id());//from page
	        }
	        form.setPickup_address(pickupAddressId);
	        
	        //acquire product type (Rugged Notebook or Commercial Notebook)
	        final String DEFAULT_PRODUCT_CATEGORY="R00035";
	        selListBean selBean = new selListBean();
	        selBean.setListcode("Product_Type");
	        Vector<Hashtable<String, Object>> vBu = selBean.selectList(oDB);
	        ArrayList<LabelValueBean> lstBu = ListTool.convert2LabelValueList(vBu, "SELECT_NAME", "SELECT_ID", false);
	        form.setBuList(lstBu);
	        form.setUserCategory(DEFAULT_PRODUCT_CATEGORY);//default is rugged
	
	        //acquire Model List
	        String tagLang = (String) session.getAttribute("TAG_LANG");
	        
	        form.setModelList(oBean.getModelList(DEFAULT_PRODUCT_CATEGORY,tagLang));
	
	        //acquire country list
	        Vector<Hashtable<String, Object>> vCountry = oBean.getCountryList(oDB);
	        ArrayList<LabelValueBean> lstCountry = ListTool.convert2LabelValueList(vCountry, "AREA_EN_NAME", "AREA_EN_NAME", false);
	        form.setCountryList(lstCountry);
	        form.setCountry("USA");//set default as USA
	
	
	
	        //acquire usa state list
	        List<LabelValueBean> lstState = oBean.getSelectType("USA State");
	        form.setStateList(lstState);
	
	        //acquire Symptom list
	        List<LabelValueBean> lstSymptom = oBean.getSelectType("RMA_SYMPTOM");
	        form.setSymptomList(lstSymptom);
	
	
	
	        //acquire rmagroup
	        List<LabelValueBean> lstRMAGroup = oBean.getSelectType("GENERAL_CATEGORY");
	        form.setRmaGroupList(lstRMAGroup);
	
	
	        //acquire category
	        HashCategory hc = new HashCategory();
	        Vector<Hashtable<String, Object>> vCate = hc.getCategoryList(oDB, "IBU", "1");
	        ArrayList<LabelValueBean> lstCate = ListTool.convert2LabelValueList(vCate, "PM_PART_CATEGORY_NAME", "PM_PART_CATEGORY_SYS_ID", false);
	        form.setCategoryList(lstCate);
	
	        //acquire accessory list
	        MsgTagBean msgTagBean = new MsgTagBean(oDB);
	        Vector<Hashtable<String, Object>> vResult = oBean.getAccessoryList();
	        msgTagBean.changeVectorMsgTagByLang(vResult, tagLang, "ACCESSORY", "SELECT_NAME");
	        form.setListAccessory(vResult);
	        
	        //set leg 1 delivery time slot
	        List<LabelValueBean> timeSlotList = oBean.getLeg1DeliveryTimeSlotList();
	        form.setAppointedDeliveryTimeList(timeSlotList);
            String deliveryDate = Calendar.getNextBusinessDay('-');//get next work date
            form.setAppointedLeg1DeliveryDate(deliveryDate);
		}
	}
	
	/**
	 * apply CAR RMA:
	 * 1. create RMA in GSS DB
	 * 2. Apply UPS Pickup Service
	 * 3. if both successful, commit db, else prompt exception
	 * @param oBean
	 * @param oDB
	 * @param form
	 * @param tpm_id
	 * @param request
	 * @param session
	 * @return new rma no if successful
	 * @throws SQLException
	 * @throws FileNotFoundException
	 * @throws IOException
	 * @throws JAXBException
	 * @throws MSSException
	 */
	private String applyCARRMA(M3347Bean oBean, DBBean oDB,M3347ActionForm form,String tpm_id,
		HttpServletRequest request,HttpSession session ) throws SQLException, FileNotFoundException, IOException, JAXBException, MSSException
	{
		String emp_sys_id = (String) session.getAttribute("emp_sys_id");
        String comid = (String) session.getAttribute("com_sys_id");
		 //1. Apply RMA first. 
        String rma_Line_sys_id = oBean.applyRMA(form, comid, emp_sys_id, request, tpm_id);
        String logisticsCom = oBean.getCARLogistics(oDB, rma_Line_sys_id);

        //2. Apply DHL/UPS collection
        if("DHL".equals(logisticsCom))
        {
        	//DHL CAR
	        TypeElpProcessResponse dhlResponse = oBean.applyDHL_ELP_Pickup_Service(oDB, form, rma_Line_sys_id, tpm_id);
//	        String responseCode=dhlResponse.getData().get(0).getResponseData().get(0).getNotification().get(0).getCode();
	        String responseCode =LogisticsUtil.getDHLResponseCode(dhlResponse);
	        if ("0".equals(responseCode)) {
	            //upsReturnValue = upsResponse.RETURN_VALUE;
	        	String trackingNo =dhlResponse.getData().get(0).getResponseData().get(0).getShipmentDetails().get(0).getShpId();
	        	String pickupDate=dhlResponse.getData().get(0).getResponseData().get(0).getShipmentDetails().get(0).getPlannedPuDt();
	            ByteArrayOutputStream arrayOutputStream = oBean.convertToXML(dhlResponse);
	            InputStream inFile = new ByteArrayInputStream(arrayOutputStream.toByteArray());
	
	            //Save object to Database.
	            ArrayList<String> arrayList = new ArrayList<>();
	
	            int fileID = UploadUtilBean.UploadFile(oDB, rma_Line_sys_id, emp_sys_id, arrayList, inFile, 
	            	arrayOutputStream.size(), "text/xml", trackingNo+".xml");
	            //3. update ups Return Value to RMA. 
	            oBean.upadteTrackingInfoByRMA_NO(oDB, rma_Line_sys_id, trackingNo,pickupDate, fileID);
	
	            //commit before sending email
	            oDB.commit();
	        } else {
	            //ups web service fail.
	            String msg=
	                    "<center><font color=red size=+1> Fail to Apply RMA with CAR Service, Please Contact Account Manager.<br>"
	                    + "Stephen Shi<br>"
	                    + "Tel:+44 01952 207223<br/>"
	                    + "Email:stephen.shi@getac.com</font></center>";
	            throw new MSSException(msg);//will rollback
	        }
        }
        else if ("UPS".equals(logisticsCom))
        {
        	//UPS CAR
            UPSPickupRESTResponse upsResponse = oBean.applyUPS_Pickup_Service(oDB, form, rma_Line_sys_id, tpm_id);
            String upsReturnValue;
            if ("SUCCESS".equals(upsResponse.status)) {
                upsReturnValue = upsResponse.trackingNumber;

				byte[] reqArr = upsResponse.request.getBytes();
				InputStream inFile = new ByteArrayInputStream(reqArr);

                //Save object to Database.
                ArrayList<String> arrayList = new ArrayList<>();

                int fileID = UploadUtilBean.UploadFile(oDB, rma_Line_sys_id, emp_sys_id, arrayList, inFile, reqArr.length, "text/xml", upsReturnValue);
                //3. update ups Return Value to RMA. 
                oBean.upadteUPS_PRNByRMA_NO(oDB, rma_Line_sys_id, upsReturnValue, fileID);
				// Only GUK can use UPS.
				oBean.updateDepotIdByRMANo(oDB, rma_Line_sys_id, new ConfigSet().getConfig("depot_com_id"));
                //cover object to xml(InputSteam)

                //commit before sending email
                oDB.commit();
            } else {
                //ups web service fail.
                String msg=
                        "<center><font color=red size=+1> Fail to Apply RMA with CAR Service, Please Contact Account Manager.<br>"
                        + "Stephen Shi<br>"
                        + "Tel:+44 01952 207223<br/>"
                        + "Email:stephen.shi@getac.com</font></center>";
                throw new MSSException(msg);//will rollback
            }
        	
        }
        //Crom.lai add 2018/1/25 11:01
        else{
        	//if logisticsCom is null then
        	form.setLogisticsComFlag("Y");
        }
        
        return rma_Line_sys_id;
	}
	
	//send rma apply email
	private void sendApplyEmail(String nextPage, M3347Bean ignoredOBean, DBBean ignoredODB, M3347ActionForm ignoredForm, String tpm_id,
								HttpServletRequest request, HttpSession session, String rma_Line_sys_id) throws MalformedURLException
	{
        //this TAG_LANG is for WEB RMA Registration auto-email
        String lang = MSSAction.getLang(request, session);
        
        request.setAttribute("rma_batch_sys_id", rma_Line_sys_id);
        request.setAttribute("account_name", "Customer");
        request.setAttribute("tpm_id", tpm_id);
         
        String funcId = "";
		if(nextPage.equals("carServiceSuccessed"))
		{
			// add service manager emails
			funcId="M3347_APPROVED_CAR_RMA";
		}
		else if(nextPage.equals("carServiceNeedApprove"))
		{
			// add service manager emails
			funcId="M3347_CAR_RMA_WAITING_APPROVAL";
		}
		else if(nextPage.equals("approved"))
		{
            if (tpm_id.isEmpty()) {
            	funcId="M3347_REGISTERED_RTB_RMA";//not approved yet
                request.setAttribute("approval_status", "0");
            } else {
            	funcId="M3347_APPROVED_RTB_RMA";//approved
                request.setAttribute("approval_status", "1");
            }
		}
		else if(nextPage.equals("aesLusApproved"))
		{
			//AES or LUS RMA
			funcId="M3347_APPROVED_AESLUS_RMA";
		}
		//Crom.lai add 2018/1/25 11:41
		else if(nextPage.equals("indexCarServiceSuccessed")){
			funcId="M3347_INDEX_APPROVED_CAR_RMA";
		}
		
		String url = "/MSS/sendMailAction.do?method=sendMail&funcId=" + funcId 
			+ "&lang=" + lang 
			+ "&RMA_LINE_SYS_ID="+ rma_Line_sys_id 
			+ "&TPM_ID=" + tpm_id;
		String customerSupporter = NullTranslator.avoidNull(new ConfigSet().getConfig("customerSupporter"));
		if("M3347_REGISTERED_RTB_RMA".equals(funcId))
			url = url +"&CUSTOMER_SUPPORTERS="+customerSupporter;
		
		String moduleURL = WebUtil.getRootUrl(request);

		// send auto mail to SAM
		DownPage downPage = new DownPage();

		URL oUrl = new URL(moduleURL + url);
		downPage.setUrl(oUrl);
		// send mail by invoking web url
		downPage.download();		
	}
	
	/**
	 * send collection email to TPM (for Renault project)
	 * @param ignoredODB
	 * @param rma_Line_sys_id
	 * @param tpm_id
	 * @param request 
	 * @throws MalformedURLException 
	 * @created on May 29, 2018
	 */
	private void sendTPMCAREmail(DBBean ignoredODB, M3347ActionForm form, String rma_Line_sys_id, String tpm_id
		, HttpServletRequest request, HttpSession session) throws MalformedURLException {
		String pn = form.getPartnumber();
		if(!pn.startsWith(RENAULT_PROJECT_PN_PREFIX)) //renault project PN
			return;
		//this TAG_LANG is for WEB RMA Registration auto-email
        String lang = MSSAction.getLang(request, session);
        String funcId="M3347_APPROVED_CAR_TPM_MAIL";
		String url = "/MSS/sendMailAction.do?method=sendMail&funcId=" + funcId 
			+ "&lang=" + lang 
			+ "&RMA_LINE_SYS_ID="+ rma_Line_sys_id 
			+ "&TPM_ID=" + tpm_id;
		
		String moduleURL = WebUtil.getRootUrl(request);

		// send auto mail to SAM
		DownPage downPage = new DownPage();

		URL oUrl = new URL(moduleURL + url);
		downPage.setUrl(oUrl);
		// send mail by invoking web url
		downPage.download();
	}
	
    /*
     * Action Process procedure
     */
	@Override
    public ActionForward processAction(ActionMapping actionMapping,
            ActionForm actionForm,HttpServletRequest request,
            HttpServletResponse response, DBBean oDB) 
            	throws SQLException, MSSException, IOException, JAXBException
	{
        M3347ActionForm form = (M3347ActionForm) actionForm;
        String sub = form.getSub();
        HttpSession session = request.getSession(false);
        String emp_sys_id = (String) session.getAttribute("emp_sys_id");
        String comid = (String) session.getAttribute("com_sys_id");
        String nextPage = "index";


        M3347Bean oBean = new M3347Bean(oDB, form);
        
        //set RMA type by sub
        if(sub.equals("INIT"))
        	form.setRmaType("RTB");
        else if(sub.equals("INIT_AES"))
        	form.setRmaType("AES");
        else if(sub.equals("INITCARRMA"))
        	form.setRmaType("CAR");
        else if(sub.equals("INIT_DOA_UPGRADE"))
        	form.setRmaType("DOA");
        
        
        if (sub.equals("INIT")||sub.equals("INIT_AES")) {
            nextPage = "index";//go to RMA Normal Apply Page (for RTB and AES)
        } else if ("INITCARRMA".equals(sub)) {
            nextPage = "carServiceIndex"; //goto CAR RMA Apply Page
        }
        else if ("INIT_DOA_UPGRADE".equals(sub))
        {
        	nextPage = "doaUpgradeIndex";
        }
  
        else if (sub.endsWith("APPLY")) {
			Object oNextPage = applyRMA(form, oDB, oBean, comid, request, session, actionMapping, emp_sys_id);
			if(oNextPage instanceof ActionForward)
				return (ActionForward)oNextPage;
			else
				nextPage = (String)oNextPage;
        }
        else if(sub.equals("getTPMList")) {
        	//get TPM list if multiple
        	String rmaCategory = oBean.getRmaCategory(form.getUserCategory(), form.getRma_group());
        	List<Map<String, Object>> tpmList = new RMAApplyBean().getTPMList(oDB,form.getCountry(), comid, 
        			rmaCategory,form.getSerialnumber(), form.getRmaType(), form.getpCountry());
        	JSONObject root=new JSONObject();
        	root.put("success", true);
        	root.put("tpmList", tpmList);
        	this.outputJson(root, response);
    		return null;
        }
        //Crom add 2018/1/24 09:42
        else if (sub.equals("checkCAR")){
        	M3343MBDWRBean m3343MBDWRBean = new M3343MBDWRBean();
        	String result = m3343MBDWRBean.checkCarSevice(form.getSerialnumber(), form.getCountry());
        	JSONObject root=new JSONObject();
        	boolean bool = oBean.isNotEEACountry(oDB, form.getCountry());
        	if(bool){
        		if(!StringUtils.isEmpty(result)){
        			root.put("success", true);
        			root.put("result", "YES");
                	
                } else{
                	root.put("success", false);
        			root.put("result", "NO");
        		}
        	}else{
        		root.put("success", false);
    			root.put("result", "NO");
        	}
            
    		this.outputJson(root, response);
    		return null;
        }
        else if(sub.equals("checkIsAlreadyCarRMA")){
        	JSONObject root=new JSONObject();
        	//check if RMA is duplicated by its SN
            String sn = NullTranslator.avoidNull(form.getSerialnumber()).toUpperCase();
        	
        	// Check if Car Service RMA already exists
        	List <Map<String,Object>> alreadyCarServiceRMA = oBean.checkIsAlreadyCarRMA(oDB,sn);
        	if(alreadyCarServiceRMA != null){
        		root.put("success", false);
        		root.put("msg", "RMA ("+alreadyCarServiceRMA.get(0).get("RMA_LINE_SYS_ID")+") ("+alreadyCarServiceRMA.get(0).get("CUSTOMER_DEF_RMA")+") "
        				+ "was already created for this SN ("+sn+") , System can't create another RMA for it, please contact Getac for Help.");
        	}else{
        		root.put("success", true);
        	}
    		this.outputJson(root, response);
    		return null;
        }
        //init page form specified nextPage
        initPage(nextPage, form, oBean,oDB, session);

        if(nextPage.equals("index")) {
        	if(NullTranslator.avoidNull(session.getAttribute("isGSS2")).equals("true")) {
        		return new ActionForward("/GUSAWeb/web/pages/M3347RTBRMA.jsp");
        	}
        }
        return actionMapping.findForward(nextPage);
    }
	


	//Crom 2017/10/25 11:40
	/**
	 * When the user uploads the image, stores the image to DB
	 * @param oDB
	 * @param form
	 * @param emp_sys_id
	 * @throws MSSException 
	 * if The MSSException is triggered when the file upload fails
	 * If you add a record failure to RMA_PIC_DETAIL
	 */
	private void uploadPicture(DBBean oDB,M3347ActionForm form,String emp_sys_id,String rma_Line_sys_id,M3347Bean OBean)
			throws SQLException, IOException, MSSException{
		String fileName;
		//selection model (EX80) and symptom (damage(scratch)/cracked(damage))
		if(form.getSymptomPic()!=null){
			//get file name
			fileName = form.getSymptomPic().getFileName();
			int fileId = UploadUtilBean.UploadFile(form.getSymptomPic(), oDB, fileName, emp_sys_id, null);
			if(fileId>0){
				if(!OBean.addRecordRMAPic(oDB,emp_sys_id,rma_Line_sys_id,fileName,fileId+""))
					//If you add a record failure to RMA_PIC_DETAIL
					throw new MSSException("add a record in RMA_PIC_DETAIL error");
			}else{
				//if The MSSException is triggered when the file upload fails
				throw new MSSException("picture upload error");
			}
		}else{
			//No selection model (EX80) and symptom (damage(scratch)/cracked(damage))
			return ;
		}
	}
	
	private Object applyRMA(M3347ActionForm form, DBBean oDB, M3347Bean oBean, String comid, 
			HttpServletRequest request,HttpSession session,ActionMapping actionMapping, String emp_sys_id) 
					throws SQLException, MSSException, IOException, JAXBException {
		String nextPage;
      	//check AES (Advance Exchange Service) validity
    	if("AES".equals(form.getRmaType()))
    	{
    		if(null==oBean.checkAESLUSWarranty(form.getSerialnumber(),oDB))
    		{
    			String msg="<center><font color=red size=+1> " + form.getSerialnumber() 
    				+ " is not confirmed as Advance Exchange or Loan Unit Swap RMA</font></center>";
                throw new MSSException(msg);
    		}
    	}
    	
        String tpm_id = form.getTpmId();
        if(StringUtils.isEmpty(tpm_id)) {
	        String rmaCategory = oBean.getRmaCategory(form.getUserCategory(), form.getRma_group());
	        tpm_id = new RMAApplyBean().calcTPM(oDB,form.getCountry(), comid, 
	        	rmaCategory,form.getSerialnumber(), form.getRmaType(), form.getpCountry());
        }

        //check PN
        if (!form.getPartnumber().isEmpty() && oBean.checkPN(oDB, form.getPartnumber()) == null) {
            request.setAttribute("message",
                    "<font color=red size=+1> The PN can not found, please check it.</font>");
            nextPage = "errormsg";
            return actionMapping.findForward(nextPage);
        }
        //check if RMA is duplicated by its SN
        String sn = NullTranslator.avoidNull(form.getSerialnumber()).toUpperCase();
    	
    	// Check if Car Service RMA already exists
    	List <Map<String,Object>> alreadyCarServiceRMA = oBean.checkIsAlreadyCarRMA(oDB,sn);
    	if(alreadyCarServiceRMA != null){
    		String msg="<font color=red size=+1> RMA ("+alreadyCarServiceRMA.get(0).get("RMA_LINE_SYS_ID")+") ("+alreadyCarServiceRMA.get(0).get("CUSTOMER_DEF_RMA")+") "
    				+ "was already created for this SN ("+sn+") , System can't create another RMA for it, please contact Getac for Help.</font>";
            throw new MSSException(msg);
    	}
    	
        Vector<Hashtable<String, Object>> duplicatedRMA = oBean.isDuplicatedRMAApply(oDB, comid, sn,false);
        if (null != duplicatedRMA) {
            String rmaNo = (String) ( duplicatedRMA.get(0)).get("RMA_LINE_SYS_ID");

            String msg="<font color=red size=+1> Your RMA Application is not successful. <br>"
                    + "Because the SERIAL NUMBER[" + sn + "] has been applied on RMA[" + rmaNo + "]</font>";
            throw new MSSException(msg);
        }

        //check car service whether is clicked or not.
        String rma_Line_sys_id;
    	getRMAInfoBean getRMAInfoBean = new getRMAInfoBean();
    	String lang = MSSAction.getLang(request, session);
        //Crom.lai add 2018/1/25 09:20
        if("YES".equals(form.getIsSelectedCarService()) && "RTB".equals(form.getRmaType())){
        	nextPage = "carServiceSuccessed";

            //check pick up address format
            /*String checkResult = oBean.checkPickUpAddress();
            if (!"".equals(checkResult)) {
                //Pick up Address is not correct
            	String msg="<center><font color=red size=+1> " + checkResult + "</font></center>";
                throw new MSSException(msg);
            }*/
        	boolean boolCountry = oBean.isNotEEACountry(oDB, form.getCountry());
        	if(!boolCountry){
        		String msg="<center><font color=red size=+1> CAR Service is not confirmed for this SN. </font></center>";
                throw new MSSException(msg);
        	}
        	boolean boolPcountry = oBean.isNotEEACountry(oDB, form.getpCountry());
        	if(!boolPcountry){
        		String msg="<center><font color=red size=+1> CAR Service is not confirmed for this SN. </font></center>";
                throw new MSSException(msg);
        	}
            M3343MBDWRBean carServiceCheck = new M3343MBDWRBean();
            //check current sn whether has car service or not?
            String isHasCarService = carServiceCheck.checkCarSevice(NullTranslator.avoidNull(form.getSerialnumber()),
            	form.getpCountry());
            if ("YES".equals(isHasCarService)) {
                //apply CAR RMA, below applyCARRMA will commit if successfully applied UPS and RMA 
                rma_Line_sys_id=applyCARRMA(oBean, oDB,form,tpm_id,request,session);
				getRMAInfoBean.updateReturnToAddress(oDB, tpm_id, lang, rma_Line_sys_id);
                if(!StringUtils.isEmpty(form.getLogisticsComFlag())){
                	nextPage = "indexCarServiceSuccessed";
                }
                oDB.commit();
                //send email for CAR RMA
				sendApplyEmail(nextPage, oBean, oDB, form, tpm_id, request, session, rma_Line_sys_id);
                //send TPM email
                sendTPMCAREmail( oDB,form, rma_Line_sys_id, tpm_id,request, session);
            } else {
            	String msg="<center><font color=red size=+1> CAR Service is not confirmed for this SN. </font></center>";
                throw new MSSException(msg);
            }
        }
        else if ("YES".equals(form.getIsSelectedCarService())) {
            nextPage = "carServiceSuccessed";

            //check pick up address format
            String checkResult = oBean.checkPickUpAddress();
            if (!"".equals(checkResult)) {
                //Pick up Address is not correct
            	String msg="<center><font color=red size=+1> " + checkResult + "</font></center>";
                throw new MSSException(msg);
            }

            M3343MBDWRBean carServiceCheck = new M3343MBDWRBean();
            //check current sn whether has car service or not?
            String isHasCarService = carServiceCheck.checkCarSevice(NullTranslator.avoidNull(form.getSerialnumber()),
            	form.getpCountry());
            if ("YES".equals(isHasCarService)) {
                //apply CAR RMA, below applyCARRMA will commit if successfully applied UPS and RMA 
                rma_Line_sys_id=applyCARRMA(oBean, oDB,form,tpm_id,request,session);
				getRMAInfoBean.updateReturnToAddress(oDB, tpm_id, lang, rma_Line_sys_id);
                //crom update upload pic
                uploadPicture(oDB,form,emp_sys_id,rma_Line_sys_id,oBean);
                oDB.commit();
                //send email for CAR RMA
                sendApplyEmail(nextPage,oBean, oDB,form,tpm_id,request,session, rma_Line_sys_id);
            } else {
                String WAITING_FOR_CAR_CONFIRMATION = "82";
                //if it dose not have, then normal RMA application. RMA Status will set "Waiting for Car Confirmation"
                rma_Line_sys_id = oBean.applyRMA(form, comid, emp_sys_id, request, tpm_id, "", WAITING_FOR_CAR_CONFIRMATION);
				getRMAInfoBean.updateReturnToAddress(oDB, tpm_id, lang, rma_Line_sys_id);
                //crom update upload pic
                uploadPicture(oDB,form,emp_sys_id,rma_Line_sys_id,oBean);
                oDB.commit();

                // after rma apply successfully, send email to Account Manager for approve rma whether is has car service. 
                //forward to rma apply success  page and show car service need to be confirmed. 
                nextPage = "carServiceNeedApprove";
                //send email for CAR RMA need approval
                sendApplyEmail(nextPage,oBean, oDB,form,tpm_id,request,session, rma_Line_sys_id);

            }
        }
        else {
            //normal RMA Apply, Because customer did not select car service. 
            rma_Line_sys_id = oBean.applyRMA(form, comid, emp_sys_id, request, tpm_id);
			getRMAInfoBean.updateReturnToAddress(oDB, tpm_id, lang, rma_Line_sys_id);
            //crom update upload pic
            uploadPicture(oDB,form,emp_sys_id,rma_Line_sys_id,oBean);
            oDB.commit();
            
            if("AES".equals(form.getRmaType()))
            	nextPage = "aesLusApproved";
            else
            	nextPage = "approved";
            //send email for Normal RMA
            sendApplyEmail(nextPage,oBean, oDB,form,tpm_id,request,session, rma_Line_sys_id);
            
        }
        //check if SN is in STOLEN_LIST
    	oBean.sendLostUnitEmail(request, rma_Line_sys_id);
    	return nextPage;	
	}
}
