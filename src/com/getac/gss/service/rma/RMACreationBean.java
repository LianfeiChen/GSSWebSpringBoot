package com.getac.gss.service.rma;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import MSS.Query.UploadUtilBean;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.getac.gss.constants.EMEARMADeliveryOptions;
import com.getac.gss.constants.RmaStatus;
import com.getac.gss.constants.USARMAShipPackage;
import com.getac.gss.web.m3000.m3200.M3210CreatePartsOrderActionForm;
import com.getac.gss.web.m3000.m3300.M3340CreateRMAActionForm;
import com.getac.gss.web.m3000.m3300.M3344CreateAESRMAActionForm;
import com.mitac.db.DBBean;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;
import com.mitac.utils.Pair;

import MSS.M3000.M3300.M3347ActionForm;
import MSS.M3000.M3300.M3347Bean;
import MSS.Query.InitFormUtilBean;
import MSS.Query.RMAApplyBean;

public class RMACreationBean
{
    // final String RMA_APPROVED = "1";
    final String RMA_REGISTERED = "0";
    final String DEFAULT_PRODUCT_CATEGORY="R00035";
    final String DEFAULT_RMA_GROUP="1";//system
    //self maintain parts order service type
    final String SELF_MAINTAIN_PARTS_ORDER_ID="9";  
    final String DEFAULT_AES_PROBLEM_CODE="SM100";

	
	private MultipartFile poFile = null;

//    private Map<String,Object> findVeretosItem(DBBean db, String sn, String itemId) throws SQLException
//    {
//    	//get order by SN
//    	String sql ="select order_number from gs_dw_warranty_details where  serial_number =:SN order by ship_date desc";
//    	Map<String, Object> params = JavaLangUtil.buildMap("SN",sn);
//    	List<Map<String, Object>> list = db.getQueryByNamedParam(sql, params);
//    	if(CollectionUtils.isEmpty(list))
//    		return null;
//    	String orderNumber = list.get(0).get("ORDER_NUMBER").toString();
//    	//get shipped lines by order number
//    	sql ="select * from GS_DW_SHIPPING_LINES where order_number =  "+orderNumber;
//    	list = db.getQueryByNamedParam(sql, null);
//    	if(CollectionUtils.isEmpty(list))
//    		return null;
//
//    	//get part number and part description pattern
//    	sql="select r.item_pn_pattern, item_pn_desc_pattern from "
//    		+ " VERETOS_ITEM_CATEGORIES r where veretos_item_id=:V_ITEM_ID";
//    	params = JavaLangUtil.buildMap("V_ITEM_ID",itemId);
//    	list = db.getQueryByNamedParam(sql, params);
//    	if(CollectionUtils.isEmpty(list))
//    		return null;
//    	Map<String,Object> partPattern = list.get(0);
//    	
//    	return list.get(0);    	
//    }
//	public String createAESRMA(DBBean db, M3344CreateAESRMAActionForm m3344Form,
//		String customerSysId, String empSysId, HttpServletRequest request)
//		throws SQLException, MSSException
//	{
//		return createVideoRMA(db,m3344Form, customerSysId, empSysId, request, "AES_SWAP");
//	}

	public String createVideoRMA(DBBean db, M3344CreateAESRMAActionForm m3344Form, String customerSysId,
			String empSysId, HttpServletRequest request, String rmaType) throws SQLException, MSSException {
		return createVideoRMA(db, m3344Form, customerSysId, empSysId, request, rmaType, "0");
	}

    /**
     * create veretos advance exchange RMA
     * @param db
     * @param m3344Form
     * @param customerSysId
     * @param empSysId
     * @param request
     * @return
     * @throws SQLException
     * @throws MSSException
     */
	public String createVideoRMA(DBBean db, M3344CreateAESRMAActionForm m3344Form,
		String customerSysId, String empSysId, HttpServletRequest request, String rmaType, String iow) 
		throws SQLException, MSSException
	{
		//get model id and category id by pn
    	M3347Bean oBean = new M3347Bean(db);
    	String pn=m3344Form.getChosenItem();
    	String vrItemId = m3344Form.getChosenVRItemId();
    	String sn = m3344Form.getSn();
    	
    	Vector<Hashtable<String, Object>> pnList = oBean.checkPN(db, pn);
    	String modelId = null;
    	String category = DEFAULT_PRODUCT_CATEGORY;
    	if(CollectionUtils.isNotEmpty(pnList))
    	{
    		modelId = (String)pnList.get(0).get("COM_MODEL_ID");
    		category = (String)pnList.get(0).get("PM_PART_CATEGORY_SYS_ID");
    	}
    	
    	//convert M3340CreateRMAActionForm to M3347ActionForm
    	M3347ActionForm form = new M3347ActionForm();
		form.setPhone(m3344Form.getPhone());
		form.setAttention1(m3344Form.getContactName());
		form.setFax(null);
		form.setAddress(m3344Form.getAddress1());
		form.setAddress2(m3344Form.getAddress2());
		form.setCity(m3344Form.getCity());
		form.setState(m3344Form.getState());
		form.setZip(m3344Form.getPostalcode());
		form.setCompanyName(m3344Form.getCompanyName());
		form.setEmail(m3344Form.getEmail());
		form.setCountry(m3344Form.getCountry());
		form.setTracking_number("");
		form.setRma_group(DEFAULT_RMA_GROUP);
		
		form.setModel(modelId);
		form.setCategory(category);
		form.setReImage(0);
		form.setPartnumber(pn);
		form.setSerialnumber(sn);
		form.setWholeSystemSn(m3344Form.getSystemSn());
		form.setDescription(m3344Form.getProblemNotes());
		String problemCode = m3344Form.getProblemCode();
		if(null==problemCode)
			problemCode = DEFAULT_AES_PROBLEM_CODE;
		form.setSymptom(problemCode);		
		form.setCustomerPN(vrItemId);
		form.setItem(null);
		form.setItemOther(null);
 		form.setWarranty(iow);//iw
		form.setUserCategory(DEFAULT_PRODUCT_CATEGORY);
		form.setShipto_sys_id(m3344Form.getShipAddressId());
		form.setRmaType(rmaType);
		
		
		return createRMA(  db, form  ,   customerSysId,   empSysId ,   request) ;
	}    
    /**
     * create GUSA RMA
     * @param db
     * @param m3340Form
     * @param customerSysId
     * @param empSysId
     * @param request
     * @return
     * @throws SQLException
     * @throws MSSException
     */
    public String createRMA(DBBean db, M3340CreateRMAActionForm m3340Form, String customerSysId, String empSysId , 
		HttpServletRequest request) throws SQLException, MSSException
    {
    	//get model id and category id by pn
    	M3347Bean oBean = new M3347Bean(db);
    	String pn = m3340Form.getPn();
    	Vector<Hashtable<String, Object>> pnList = oBean.checkPN(db, pn);
    	String modelId = null;
    	String category = DEFAULT_PRODUCT_CATEGORY;
    	if(CollectionUtils.isNotEmpty(pnList))
    	{
    		modelId = (String)pnList.get(0).get("COM_MODEL_ID");
    		category = (String)pnList.get(0).get("PM_PART_CATEGORY_SYS_ID");
    	}
    	//convert M3340CreateRMAActionForm to M3347ActionForm
    	M3347ActionForm form = new M3347ActionForm();
		form.setPhone(m3340Form.getPhone());
		form.setAttention1(m3340Form.getContactName());
		form.setFax(null);
		form.setAddress(m3340Form.getAddress1());
		form.setAddress2(m3340Form.getAddress2());
		form.setCity(m3340Form.getCity());
		form.setState(m3340Form.getState());
		form.setZip(m3340Form.getPostalcode());
		form.setCompanyName(m3340Form.getCompanyName());
		form.setEmail(m3340Form.getEmail());
		form.setCountry(m3340Form.getCountry());
		form.setTracking_number(m3340Form.getCustomerRefNo());
		form.setRma_group(DEFAULT_RMA_GROUP);
		
		String shipAddressId=m3340Form.getShipAddressId();
		if(!"1".equals(m3340Form.getDifferentAddress())) {
			//same address as ship address
			form.setPickup_address_sys_id(shipAddressId);
		}
		//set pickup adress
		form.setpAttention1(m3340Form.getPickupContactName());
		form.setpPhone(m3340Form.getPickupPhone());
		form.setpEmail(m3340Form.getPickupEmail());
		form.setpCompanyName(m3340Form.getPickupCompanyName());
		form.setpAddress(m3340Form.getPickupAddress1());
		form.setpAddress2(m3340Form.getPickupAddress2());
		form.setpCity(m3340Form.getPickupCity());
		form.setpState(m3340Form.getPickupState());
		form.setpZip(m3340Form.getPickupPostalcode());
		form.setpCountry(m3340Form.getPickupCountry());
		
		form.setTpmId(m3340Form.getTpmId());
		form.setModel(modelId);
		form.setCategory(category);
		form.setWindowsLoginId(m3340Form.getWindowsUsername());
		form.setWindowsLoginPw(m3340Form.getWindowsPassword());
		Integer reImage = JavaLangUtil.parseInt(m3340Form.getReImage());
        Integer reBios = JavaLangUtil.parseInt(m3340Form.getReBios());
		form.setReImage(reImage==null?1:reImage);//gusa always allow reimage
        form.setReBios(reBios==null?1:reBios);
		form.setPartnumber(m3340Form.getPn());
		form.setSerialnumber(m3340Form.getSn());
		form.setDescription(m3340Form.getProblemNotes());
		form.setSymptom(m3340Form.getProblemCode());
		form.setSecondSymptom(m3340Form.getSecondProblemCode());
		form.setItem(m3340Form.getAccItem());
		form.setItemOther("");
 		form.setWarranty(m3340Form.getWarrantyId());
		form.setUserCategory(DEFAULT_PRODUCT_CATEGORY);
		form.setShipto_sys_id(m3340Form.getShipAddressId());
		form.setCustomerCategory(m3340Form.getCustomerCategory());
		if(null!=m3340Form.getUpgradeOption() &&
			StringUtils.isNotEmpty(m3340Form.getUpgradeOption()[0])){
			form.setRmaType("DOA");//upgrade
			String [] upgradeOption = m3340Form.getUpgradeOption();
			StringBuilder upgradeId=new StringBuilder();
			if(null!=upgradeOption){
				for(String optionItem:upgradeOption)
				{
					if(upgradeId.length()>0)
						upgradeId.append(",");
					upgradeId.append(optionItem.split("-")[2]);
				}
				form.setUpgradeIds(upgradeId.toString());
				String comment = StringUtils.join(upgradeOption,",");
				form.setComment(comment);
			}
		}
		else if(StringUtils.isNotEmpty(m3340Form.getAppointedLeg1DeliveryDate())) {
			//AES RMA
			form.setRmaType("AES");
			form.setAppointedLeg1DeliveryDate(m3340Form.getAppointedLeg1DeliveryDate());
			form.setAppointedLeg1DeliveryTime(m3340Form.getAppointedLeg1DeliveryTime());
		}
		else if(EMEARMADeliveryOptions.needLabel(m3340Form.getShipService())) {
//			form.setIsCarService("Y");
			form.setIsSelectedCarService("YES");
			form.setRmaType("CAR");
		}
		else if("AES_SWAP".equals(m3340Form.getShipService()))
			form.setRmaType("AES_SWAP");
		else
			form.setRmaType("RTB");
		
		return createRMA(  db, form  ,   customerSysId,   empSysId ,   request) ;
    }
    /**
     * create GUSA RMA using M3347ActionForm
     * @param db
     * @param form
     * @param customerSysId
     * @param empSysId
     * @param request
     * @return
     * @throws SQLException
     * @throws MSSException
     */
	public String createRMA(DBBean db, M3347ActionForm form, String customerSysId, String empSysId , 
		HttpServletRequest request) throws SQLException, MSSException
	{
		M3347Bean oBean = new M3347Bean(db,form);
        //calculate TPM
        String rmaCategory = oBean.getRmaCategory(DEFAULT_PRODUCT_CATEGORY, form.getRma_group());
        String tpm_id = form.getTpmId();
        if(StringUtils.isEmpty(tpm_id)) {
            tpm_id = new RMAApplyBean().calcTPM(db, form.getCountry(), customerSysId,
                rmaCategory, form.getSerialnumber(), form.getRmaType(), form.getpCountry());
        }

		//check duplication
        String sn = NullTranslator.avoidNull(form.getSerialnumber()).toUpperCase();
        
        List<Hashtable<String, Object>> duplicatedRMA = oBean.isDuplicatedRMAApply(db, customerSysId, sn,false);
        if (null != duplicatedRMA) {
            String rmaNo = (String) ( duplicatedRMA.get(0)).get("RMA_LINE_SYS_ID");

            String msg="<font color=red size=+1> Your RMA Application is not successful. <br>"
                    + "Because the SERIAL NUMBER[" + sn + "] has been applied on RMA[" + rmaNo + "]</font>";
            throw new MSSException(msg);
        }

		//db.commit();
        return oBean.applyRMA(form, customerSysId, empSysId, request, tpm_id, "", RMA_REGISTERED);
	}
	
	 
	/**
	 * Toggle RMA Status (Enable or Disable RMA)
	 * @param db
	 * @param rmaId
	 * @param enabled
	 * @param leg2Num
	 * @param shipFileID : FedEx Tracking Label file
	 * @throws SQLException
	 */
	public void toggleRMAStatus(DBBean db,String rmaId,boolean enabled, 
		String leg2Num, Integer shipFileID, String shipService, USARMAShipPackage shipPackage) throws SQLException {
		toggleRMAStatus( db,  rmaId,  enabled, 
			  leg2Num,   shipFileID,   shipService,   shipPackage,true);
	}
	/**
	 * Toggle RMA Status (Enable or Disable RMA)
	 * @param db
	 * @param rmaId
	 * @param enabled
	 * @param leg2Num
	 * @param shipFileID : FedEx Tracking Label file
	 * @param isApprove : true:approve,false:registered
	 * @throws SQLException
	 */
	public void toggleRMAStatus(DBBean db,String rmaId,boolean enabled, 
			String leg2Num, Integer shipFileID, String shipService, USARMAShipPackage shipPackage,boolean isApprove) throws SQLException{
		toggleRMAStatus(db,rmaId, enabled,leg2Num, shipFileID, shipService, shipPackage,
				isApprove?RmaStatus.RMA_APPROVED.toString():RmaStatus.RMA_REGISTERED.toString(), null);
	}

	/**
	 * toggle rma status
	 * @param db
	 * @param rmaId
	 * @param enabled
	 * @param leg2Num
	 * @param shipFileID : FedEx Tracking Label file
	 * @param shipService
	 * @param shipPackage
	 * @param newRmaStatus new rma status
	 * @throws SQLException
	 */
	public void toggleRMAStatus(DBBean db,String rmaId,boolean enabled,
		String leg2Num, Integer shipFileID, String shipService, USARMAShipPackage shipPackage,
		String newRmaStatus, String ukIMS) throws SQLException

	{
		String sql;
		Map<String, Object> params;
		if(enabled)
		{
			sql = "UPDATE RMA_DETAIL SET rma_status=:NEW_RMA_STATUS, rma_live=:ENABLED_FLAG, "
				+ "	SHIP_SERVICE=:SHIP_SERVICE, SHIP_PACKAGE=:SHIP_PACKAGE, UK_IMS=:UK_IMS ";
			if(RmaStatus.RMA_APPROVED.equals(newRmaStatus)){
				sql += ", APPROVE_DATE = sysdate, APPR_STATUS = '1' ";
			}else{
				sql += ", APPROVE_DATE = null, APPR_STATUS = '' , approve_iow = '' ";
			}
			// String rmaStatus = isApprove?RmaStatus.RMA_APPROVED.toString():RmaStatus.RMA_REGISTERED.toString();
			params = JavaLangUtil.buildMap("NEW_RMA_STATUS", newRmaStatus,
				"ENABLED_FLAG","1",
				"SHIP_SERVICE", shipService,
				"SHIP_PACKAGE",NullTranslator.avoidNull(shipPackage),
				"UK_IMS", NullTranslator.avoidNull(ukIMS),
				"RMA_ID",rmaId);
			if(StringUtils.isNotEmpty(leg2Num))
			{
				sql +=", LEG_TWO_NUM=:LEG_2_NUM, CAR_LOG_ID=:FILE_ID, NEC_SERVICE_TYPE='CAR', pickup_address_id = nvl(pickup_address_id,shipto_sys_id)  ";
				params.put("LEG_2_NUM", leg2Num);
				params.put("FILE_ID", shipFileID);
				
			}
			sql+= " WHERE RMA_LINE_SYS_ID=:RMA_ID";
		}
		else
		{
			sql = "UPDATE RMA_DETAIL SET  rma_live=:ENABLED_FLAG "
				+ " WHERE RMA_LINE_SYS_ID=:RMA_ID";
			params = JavaLangUtil.buildMap( "ENABLED_FLAG","0",
				"RMA_ID",rmaId);
		}
		db.executeDMLByNamedParam(sql, params);
		
	}
	
	/**
	 * get ship package, used in Normal RMA creation 
	 * @param selfPackage
	 * @param scheduledPickup
	 * @return
	 */
	public USARMAShipPackage getShipPackage(String selfPackage, String scheduledPickup)
	{
		USARMAShipPackage shipPackage;
		if("Y".equals(selfPackage))
		{
			if("Y".equals(scheduledPickup))
				shipPackage=USARMAShipPackage.OWN_PACKAGE_WITH_SHIPPING_LABEL;
			else
				shipPackage=USARMAShipPackage.OWN_PACKAGE_WITHOUT_SHIPPING_LABEL;
		}
		else
		{
			shipPackage=USARMAShipPackage.NO_OWN_PACKAGE;
		}
		return shipPackage;
	}
	/**
	 * get next RMA Quote ID 
	 * @param strRMANo : RMA ID
	 * @param oDB : DBBean
	 * @return
	 * @throws SQLException 
	 */
	public String getQuotSysId(String strRMANo, DBBean oDB) throws SQLException  {
        String v_quot_sys_id = "Q" + strRMANo + "a";
        String sql="select max(QUOTATION_SYS_ID) QUOTATION_SYS_ID "
        	+ " from quotation_oow where RMA_NO = '" + strRMANo + "'";
        List<Map<String, Object>> vQuot = oDB.getQueryByNamedParam(sql, null);
        if (CollectionUtils.isNotEmpty(vQuot)) {
            String oldQuoteSysId =  NullTranslator.avoidNull(vQuot.get(0).get("QUOTATION_SYS_ID"));
            if(!oldQuoteSysId.isEmpty())
            {
	            char idTail = oldQuoteSysId.charAt(oldQuoteSysId.length() - 1);
	            if (idTail >= 'a') {
	                idTail += 1;
	                v_quot_sys_id = "Q" + strRMANo + idTail;
	            }
            }
        }
        return v_quot_sys_id;
    }
	
	/**
	 * create an rma quote
	 * @param db
	 * @param rmaId
	 * @param shipMethod
	 * @param priceType
	 * @param shipFee
	 * @param quoteFee
	 * @param currencyId
	 * @param vat : vat percentage ( like 7 means 7%, 8.75 means 8.75%)
	 * @param ccTransactionId: Credit card transaction id
	 * @param empSysId
     * @return quoteId
	 * @throws SQLException
	 */
    public String createQuote(DBBean db,String rmaId, String shipMethod, String priceType, Double shipFee, Double quoteFee,
                              String currencyId, double vat, String ccTransactionId, String customerPo, String vatNum, String empSysId
            , boolean isBankTransfer) throws SQLException {
        return  createQuote(  db,  rmaId,   shipMethod,   priceType,   shipFee,   quoteFee,
                  currencyId,   vat,   ccTransactionId,   customerPo,   vatNum,   empSysId
            ,   isBankTransfer, "");
    }
	public String createQuote(DBBean db,String rmaId, String shipMethod, String priceType, Double shipFee, Double quoteFee,
		String currencyId, double vat, String ccTransactionId, String customerPo, String vatNum, String empSysId
            , boolean isBankTransfer, String secondProblemPriceId) throws SQLException
	{
		//PPDCC -- prepaid credit, NET30
		//create main record
		//SHIP_PACKAGE
		
		//upload PO file if exists
		String fileId="";
		if(null!=poFile) {
			String fileSeq = db.getSequence("PAYPO", "picfile_seq", 10);
			try {
				ArrayList<String> errors = new ArrayList<>();
				int uploadedId = UploadUtilBean.UploadFile(db, fileSeq, empSysId, errors,
					poFile.getInputStream(), (int) poFile.getSize(), poFile.getContentType(), poFile.getOriginalFilename());
				fileId = String.valueOf(uploadedId);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		//create quote
		String paymentTerm = StringUtils.isNotEmpty(ccTransactionId)?"PPDCC":
				(isBankTransfer?"T/T":"NET30");
		String quoteId = getQuotSysId(rmaId, db);
		String sql = " INSERT INTO quotation_oow"
			+ "             (quotation_sys_id, rma_no, total_cost, currency, rate, VAT_NUMBER,"
			+ "              quot_remark, quot_status, quot_date, vat,issue_by, carrier, file_id,"
			+ "  delivery_term, delivery_date, payment_term, ftc_price_type,QUOTE_PAID_DATE, CUSTOMER_CC, CUSTOMER_PO "
			+ "            ,SECOND_PRICE_TYPE )"
			+ "      VALUES (:QUOTE_ID, :RMA_ID, :TOTAL_FEE, :CURRENCY_ID, '1', :VAT_NUM, "
			+ "              '', :QUOTE_STATUS, sysdate, :VAT,  :EMP_SYS_ID, :SHIP_METHOD, :FILE_ID,"
			+ "		'FOB', null, :PAYMENT_TERM, :PRICE_TYPE, sysdate , :CC_TRANSACTION_ID, :CUSTOMER_PO,:SECOND_PRICE_TYPE )";
		double totalFee = (shipFee==null?0:shipFee)+(quoteFee==null?0:quoteFee);
		totalFee *= (1+vat/100);
		String quoteStatus = isBankTransfer?"1":"12";//for bank transfer, status is waiting for customer confirm/payment, else approved
		Map<String, Object> params = JavaLangUtil.buildMap("QUOTE_ID", quoteId,
			"RMA_ID", rmaId,
			"TOTAL_FEE", totalFee,
			"CURRENCY_ID", currencyId,
            "QUOTE_STATUS", quoteStatus,
			"VAT", vat,
			"VAT_NUM", NullTranslator.avoidNull(vatNum),
			"EMP_SYS_ID", empSysId,
			"SHIP_METHOD", shipMethod,
			"FILE_ID", fileId,
			"PRICE_TYPE", priceType,
			"CC_TRANSACTION_ID", ccTransactionId,
			"CUSTOMER_PO", customerPo,
			"PAYMENT_TERM", paymentTerm,
            "SECOND_PRICE_TYPE", secondProblemPriceId);
		db.executeDMLByNamedParam(sql, params);

		//create detail records
		sql = " INSERT INTO quotation_detail"
			+ "             (quot_line_sys_id, quotation_sys_id, cost_type_id, quantity,"
			+ "              unit_price, currency, issue_by, rate, real_price, markup,"
			+ "              sub_total, process_flag )"
			+ "      VALUES ('OOW'||lpad(QUO_LINE_SEQ.nextval,'10','0'), :QUOTE_ID,:COST_TYPE, 1," 
			+ "             :PRICE, :CURRENCY_ID, :EMP_SYS_ID, 1, :PRICE, 0,"
			+ "              :PRICE, '1')";		
		if(null!=quoteFee)
		{
			params = JavaLangUtil.buildMap("QUOTE_ID", quoteId,
				"COST_TYPE","1", //Labor fee
				"PRICE", quoteFee,
				"CURRENCY_ID", currencyId,
				"EMP_SYS_ID", empSysId);
			db.executeDMLByNamedParam(sql, params);	
		}
		if(null!=shipFee)
		{
			params = JavaLangUtil.buildMap("QUOTE_ID", quoteId,
				"COST_TYPE","2", //freight fee
				"PRICE", shipFee,
				"CURRENCY_ID", currencyId,
				"EMP_SYS_ID", empSysId);
			db.executeDMLByNamedParam(sql, params);	
		}
        return quoteId;
	}
	
	/**
	 * create self maintain parts order
	 * @param db
	 * @param form
	 * @param com_sys_id
	 * @param emp_sys_id
	 * @param request
	 * @return
	 * @throws MSSException 
	 * @throws SQLException 
	 */
	@SuppressWarnings("unused")
	public String createPartsOrder(DBBean db, M3210CreatePartsOrderActionForm form,
								   String com_sys_id, String emp_sys_id, HttpServletRequest request, String rmaStatus) throws MSSException, SQLException
	{
		//check validity of form
		if(CollectionUtils.isEmpty(form.getOrderedItemList())){
			throw new MSSException("No item ordered!");
		}

        String sql;
        RMAApplyBean applyBean = new RMAApplyBean();
        // get customer org name
        String comname = new InitFormUtilBean().getTpmNameByCustomerId(db, com_sys_id);
        
        // get bill to sys id
        String billing_address = null;
        if (StringUtils.isNotEmpty(emp_sys_id)) {
            Map<String, Object> hash = applyBean.getDefaultAddress(db,emp_sys_id);
            if (hash != null) {
                billing_address = hash.get("DEFAULT_BILL_ADDRESS_ID").toString();
            }
        }
        if (StringUtils.isEmpty(billing_address)) {
        	billing_address = NullTranslator.avoidNull(applyBean.getDefaultAddressByCustomerId(db, com_sys_id, "2"));
        }
        String shipping_address_id = NullTranslator.avoidNull(form.getShipAddressId());
        // create address
        if (shipping_address_id.isEmpty()) {
        	//create shipping address
            shipping_address_id = db.getSequence("ADDR", "addr_sys_id", 10);
            sql = "insert into ORG_address(addr_sys_id,org_id,addr_type,addrl1,ADDRL2,telephone,"
                    + "cell_phone,fax,e_mail,contact_firname,contact_surname,"
                    + "	city,state,country,location_name,POSTCODE,COMPANY_NAME) "
                    + "values(:ADDR_SYS_ID,:CUSTOMER_SYS_ID,'3',:ADDRESS1,:ADDRESS2,:TEL,'',:CELL_PHONE,"
                    + " :EMAIL,:CONTACT_NAME,null,:CITY,:STATE,:COUNTRY,substr(:CITY,1,50),:POSTCODE,:COMPANY_NAME)";

            String phone = NullTranslator.avoidNull(form.getPhone());
            String contactName = NullTranslator.avoidNull(form.getContactName() );
            String address1 = NullTranslator.avoidNull(form.getAddress1());
            String address2 = NullTranslator.avoidNull(form.getAddress2());
            String city = NullTranslator.avoidNull(form.getCity());
            String state = NullTranslator.avoidNull(form.getState());
            String zip = NullTranslator.avoidNull(form.getPostalcode());
            String companyName = NullTranslator.avoidNull(form.getCompanyName());
            String email = NullTranslator.avoidNull(form.getEmail());
            String country = NullTranslator.avoidNull(form.getCountry());
            
            Map<String, Object> params = JavaLangUtil.buildMap("ADDR_SYS_ID",shipping_address_id,
            	"CUSTOMER_SYS_ID",com_sys_id,
            	"ADDRESS1",address1,
            	"ADDRESS2",address2,
            	"TEL",phone,
            	"CELL_PHONE",phone,
            	"EMAIL",email,
            	"CONTACT_NAME",contactName,
            	"CITY",city,
            	"STATE",state,
            	"COUNTRY",country,
            	"POSTCODE",zip,
            	"COMPANY_NAME",companyName
            	);
            db.executeDMLByNamedParam(sql, params);
        }

        String SERVICE_TYPE = "RTB";
        String strReturnBy = "C";
        String rmaNoPrefix="P";//parts order
		String rma_batch_sys_id = new RMAApplyBean().getRmaSeq(db, strReturnBy,rmaNoPrefix);
		String tpmId="";
        String approveDateClause="null";
		if(RmaStatus.RMA_APPROVED.equals(rmaStatus)){
			tpmId =  new RMAApplyBean().calcTPM(db, form.getCountry(), null,
					null, null, "SM_ORDER", null);
            approveDateClause="sysdate";
		}

        // create rma_main record
        sql = "INSERT INTO rma_main (rma_batch_sys_id,customer_sys_id, "
                + "apply_date,APP_STATUS,TOTAL_QTY,DEPOT_SYS_ID,info_source,bat_id_non, RMA_APPLY_BY "
                + ") VALUES (:RMA_BATCH_SYS_ID,:CUSTOMER_SYS_ID, sysdate,'1',1,:DEPOT_ID,'2','1',:APPLY_BY)";
		Map<String, Object> params = JavaLangUtil.buildMap("RMA_BATCH_SYS_ID",rma_batch_sys_id,
				"CUSTOMER_SYS_ID",com_sys_id,
				"APPLY_BY",NullTranslator.avoidNull(emp_sys_id),
				"DEPOT_ID", tpmId
        	);
        db.executeDMLByNamedParam(sql, params);

        // add in rma_detail
        String apprStatus = "0"; 
        // String rmaStatus = RMA_REGISTERED;
        String rmagroup = "2";// KC
		String warranty ="0";// in warranty for self maintain order
		String bu = "IBU";        
        List<Map<String, Object>> orderItemList = form.getOrderedItemList();
        for(int item=0;item<orderItemList.size();item++)
        {
			
			String model = NullTranslator.avoidNull(orderItemList.get(item).get("COM_MODEL_ID"));
			String category = NullTranslator.avoidNull(orderItemList.get(item).get("CATEGORY_ID"));
			// get part number
			String pnSysId =NullTranslator.avoidNull(orderItemList.get(item).get("COM_PART_SYS_ID"));
            if(StringUtils.isEmpty(pnSysId))
                pnSysId = NullTranslator.avoidNull(orderItemList.get(item).get("PART_SYS_ID"));
			// get sn
			String sn = NullTranslator.avoidNull(orderItemList.get(item).get("SN")).toUpperCase();
			String sfPartId =NullTranslator.avoidNull(orderItemList.get(item).get("SELF_MAINTAIN_PART_ID"));
			String needReturnFlag =NullTranslator.avoidNull(orderItemList.get(item).get("NEED_RETURN_FLAG"));
			
        	sql  = "INSERT INTO RMA_DETAIL ( APPR_REQ_TYPE,RMA_LINE_SYS_ID,RMA_BATCH_SYS_ID,CATEGORY_SYS_ID,"
	            + "MODEL_SYS_ID, PART_SYS_ID, SERIAL_NUMBER,  REMARK,DEALER_NAME, RMA_STATUS, "
	            + "APPR_STATUS,req_type,billto_sys_id,shipto_sys_id,RMA_LIVE, CUSTOMER_DEF_RMA,"
	            + " CUSTOMER_PN,CUSTOMER_SN,APPLY_IOW, APPROVE_IOW,CUSTOMER_CATEGORY,CUSTOMER_MODEL,RETURN_BY,BU,"
	            + " system_sn,WINDOWS_LOGIN_ID,WINDOWS_LOGIN_PW,APPROVE_DATE,isUrgent, "
	            + " PICKUP_ADDRESS_ID, NEC_SERVICE_TYPE,RE_IMAGE , SELF_MAINTAIN_PART_ID, NEED_RETURN_FLAG, UK_IMS)"
	            + " VALUES (:REQ_TYPE,:RMA_LINE_ID,:RMA_BATCH_ID,:CATEGORY_ID,"
	            + " :MODEL_ID,:PN_SYS_ID,:SN, '',:CUSTOMER_NAME, :RMA_STATUS,"
	            + " :APPR_STATUS,:REQ_TYPE,:BILL_ADDR_ID,:SHIP_ADDR_ID, '1',null,"
	            + "	null,null,:IOW,:IOW, null,null,:RMA_GROUP,:BU,"
	            + "	:SN,null,null, "+approveDateClause+", '',"
	            + "	null, :SERVICE_TYPE,null,:SELF_MAINTAIN_PART_ID,:NEED_RETURN_FLAG, :UK_IMS)";
	        
			params = JavaLangUtil.buildMap(
	        	"APPR_STATUS",apprStatus,
	        	"BILL_ADDR_ID",billing_address,
	        	"BU",bu,
	        	"CATEGORY_ID",category,
	        	"CUSTOMER_NAME",comname,
	        	"IOW",warranty,
	        	"MODEL_ID",model,
	        	"PN_SYS_ID",pnSysId,
	        	"REQ_TYPE", SELF_MAINTAIN_PARTS_ORDER_ID,
	        	"RMA_GROUP",rmagroup,
	        	"RMA_BATCH_ID",rma_batch_sys_id,
	        	"RMA_LINE_ID", rma_batch_sys_id+"-"+(item+1),
	        	"RMA_STATUS",rmaStatus,
	        	"SERVICE_TYPE",SERVICE_TYPE,
	        	"SHIP_ADDR_ID",shipping_address_id,
	        	"SN",sn ,
	        	"SELF_MAINTAIN_PART_ID", sfPartId,
	        	"NEED_RETURN_FLAG", needReturnFlag,
				"UK_IMS", NullTranslator.avoidNull(form.getUkIMS())
			);
	        
	        db.executeDMLByNamedParam(sql, params);
	        // add in rma_sym_info, no symptom
	         
	        // add KC config info, no kc
	         
        }
        return rma_batch_sys_id;
	}
	/**
	 * deduct part stock.
	 * @param db
	 * @param sn
	 * @param smPartId
	 * @param customerOrgId
	 * @param empSysId
	 * @return error message if not enough stock to use.
	 * @throws SQLException
	 */
	public String usePart(DBBean db, String sn, String smPartId, String customerOrgId, String empSysId) 
		throws SQLException
	{
		String sql = "SELECT com_part_sys_id, SUM (delta_qty)  stk_qty "
			+ " FROM SM_STOCK_TRANSACTIONS t  "
			+ "   WHERE self_maintain_part_id = :SM_PART_ID AND customer_org_id = :CUSTOMER_ID "
			+ "GROUP BY com_part_sys_id  "
			+ "  HAVING COUNT (*) > 0 ";
		
		Map<String, Object> params = JavaLangUtil.buildMap("CUSTOMER_ID",customerOrgId, "SM_PART_ID", smPartId);
		List<Map<String, Object>> list = db.getQueryByNamedParam(sql, params );
		if(CollectionUtils.isEmpty(list)){
			return "Not enough stock to be used!";
		}
		sql = "INSERT INTO MSS.SM_STOCK_TRANSACTIONS (TRANSACTION_ID, CUSTOMER_ORG_ID, SELF_MAINTAIN_PART_ID, "
			+ "	COM_PART_SYS_ID, DELTA_QTY, SN, CREATE_BY, CREATE_DATE) "
			+ " VALUES(  STOCK_TRANSACTIONS_SEQ.NEXTVAL, :CUSTOMER_ID, :SM_PART_ID, "
			+ "	:PART_SYS_ID, -1,:SN, :EMP_SYS_ID, CURRENT_DATE)";
		params = JavaLangUtil.buildMap("CUSTOMER_ID",customerOrgId, "SM_PART_ID", smPartId,
			"PART_SYS_ID", list.get(0).get("COM_PART_SYS_ID"),"SN",sn,
			"EMP_SYS_ID", empSysId);
		db.executeDMLByNamedParam(sql, params);
		return null;
		
	}
	
	/**
	 * create post customization project for upgrade
	 * if rma doesn't exist, or it is not upgrade, do nothing
	 * @param db : dbbean 
	 * @param rmaId : upgrade rma id
	 * @param upgradeNotes : upgrade notes
	 * @param empSysId : create by
	 * @return the new or existed pcId (Post customization id)
	 * @throws SQLException
	 */
	public Map<String,String> createPostCustomizationForUpgrade(DBBean db, String rmaId, String upgradeNotes, String empSysId) throws SQLException
	{
		//check if the RMA is upgrade
		String sql = "select rd.req_type,rd.UPGRADE_ITEMS, rd.PART_SYS_ID, rd.model_sys_id, rd.serial_number "
			+ "	, mss_util.get_forwarder(rm.customer_sys_id) customer_name ,rm.customer_sys_id  "
			+ " from rma_detail rd, rma_main rm  "
			+ "  where rd.rma_batch_sys_id=rm.rma_batch_sys_id   "
			+ "  and rd.rma_line_sys_id=:RMA_ID and rd.rma_live='1' ";
		Map<String, Object> params=JavaLangUtil.buildMap("RMA_ID",rmaId);
		Map<String, Object> rmaRec = db.queryFirstRecord(sql, params);//db.queryColumnOfFirstRecord(sql, params, "REQ_TYPE");
		if(null==rmaRec)
			return null;
		
		Object reqType=rmaRec.get("REQ_TYPE");
		if(!M3347Bean.DOA_UPGRADE.equals(reqType))
			return null;
		String upgradeItems = NullTranslator.avoidNull(rmaRec.get("UPGRADE_ITEMS"));
		if(upgradeItems.isEmpty())
			return null;
		String partSysId = NullTranslator.avoidNull(rmaRec.get("PART_SYS_ID"));
		String modelId = NullTranslator.avoidNull(rmaRec.get("MODEL_SYS_ID"));
		String customerName = NullTranslator.avoidNull(rmaRec.get("CUSTOMER_NAME"));
		String sn = NullTranslator.avoidNull(rmaRec.get("SERIAL_NUMBER"));
		String customerId = NullTranslator.avoidNull(rmaRec.get("CUSTOMER_SYS_ID"));
		//check if an old project exists match: same customer, same old pn, same upgrade request
		sql= "SELECT rd.pc_project_id  "
			+ " FROM rma_detail rd, rma_main rm  "
			+ "   WHERE  rd.rma_batch_sys_id = rm.rma_batch_sys_id  "
			+ "   AND rd.rma_line_sys_id != :RMA_ID  "
			+ "   AND rd.rma_live = '1'  "
			+ "   AND rd.upgrade_items = :UPGRADE_ITEMS  "
			+ "   AND rd.part_sys_id = :PN_SYS_ID  "
			+ "   AND rm.customer_sys_id = :CUSTOMER_ID  "
			+ "   AND rd.pc_project_id IS NOT NULL  "
			+ "ORDER BY rd.pc_project_id DESC ";
		params = JavaLangUtil.buildMap("RMA_ID",rmaId,
			"UPGRADE_ITEMS",upgradeItems,
			"PN_SYS_ID", partSysId,
			"CUSTOMER_ID",customerId);
		String pcId = NullTranslator.avoidNull(db.queryColumnOfFirstRecord(sql, params, "PC_PROJECT_ID"));
		
		//update post customization
		PostCustomizationBean pcBean = new PostCustomizationBean(db);
		if(pcId.isEmpty()) {
			//create new pc_project_id
			pcId=pcBean.createPC(upgradeItems,   customerName,   upgradeNotes,
				  partSysId,   modelId,   empSysId);
		}
		Map<String,String> mapRet = JavaLangUtil.buildGenericMap(new Pair<>("NEW_PC", String.valueOf(pcId.isEmpty())),
			new Pair<>("PC_ID", pcId));
		
		pcBean.addSN(pcId, empSysId, sn,rmaId);
		//set pc_project_id in rma_detail
		sql = "update rma_detail set PC_PROJECT_ID = :PROJECT_ID WHERE RMA_LINE_SYS_ID = :RMA_ID";
		params = JavaLangUtil.buildMap("PROJECT_ID",pcId, "RMA_ID", rmaId);
		db.executeDMLByNamedParam(sql, params);
		
		return mapRet;
	}
	public void setPoFile(MultipartFile poFile) {
		this.poFile = poFile;
	}

	public Integer uploadProblemPicture(DBBean oDB,MultipartFile problemPic,String empSysId,String rmaId)
			throws SQLException, IOException, MSSException{
		if(problemPic!=null){
			M3347Bean oBean = new M3347Bean(oDB);
			//get file name
			String fileName = problemPic.getOriginalFilename();
			int fileId = UploadUtilBean.UploadFile(oDB, fileName, empSysId, null,
				problemPic.getInputStream(), (int) problemPic.getSize(), problemPic.getContentType(), fileName);
			if(fileId>0 ){
				if( null!=rmaId && !oBean.addRecordRMAPic(oDB,empSysId,rmaId,fileName,fileId+""))
					//If you add a record failure to RMA_PIC_DETAIL
					throw new MSSException("add a record in RMA_PIC_DETAIL error");
			}else{
				//if The MSSException is triggered when the file upload fails
				throw new MSSException("picture upload error");
			}
			return fileId;
		}
		return null;
	}
}
