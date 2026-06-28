package com.getac.gss.service.eshop;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;


import com.getac.gss.constants.AddressType;
import com.getac.gss.constants.RmaStatus;
import com.mitac.db.DBBean;
import com.mitac.utils.JavaLangUtil;
import org.apache.commons.lang3.StringUtils;

public class SOPaymentBean
{
	private final DBBean db;
	public SOPaymentBean(  DBBean db)
	{
		this.db = db;
	}
	
	//get order shipping address
//	public Map<String, Object> getOrderShipAddress(String orderNumber) throws SQLException
//	{
//		String sql = "SELECT  ooha.order_number gro_so,  "
//			+ "       ra.address1, ra.address2, ra.address3, ra.address4,  ra.city,"
//			+ "		  ra.county, ra.state, ra.province,ra.postal_code,  "
//			+ "       ra.country country_code, ft.territory_short_name country ,  "
//			+ "       UPPER (acv.first_name || ' ' || acv.last_name) ship_contact_name   "
//			+ "  FROM ont.oe_order_headers_all@mtc_new_erp ooha,  "
//			+ "       apps.ra_site_uses_morg@mtc_new_erp rsu,  "
//			+ "       apps.ra_addresses_morg@mtc_new_erp ra,  "
//			+ "       apps.fnd_territories_vl@mtc_new_erp ft,  "
//			+ "       apps.ar_contacts_v@mtc_new_erp acv         "
//			+ " WHERE ooha.ship_to_org_id = rsu.site_use_id  "
//			+ "   AND rsu.address_id = ra.address_id  "
//			+ "   AND ft.territory_code = ra.country  "
//			+ "   and  NVL (ooha.ship_to_contact_id, ooha.sold_to_contact_id)  = acv.contact_id(+)  "
//			+ "   AND ooha.order_number = :ORDER_NUMBER";
//		Map<String, Object> params = new HashMap<String, Object>();
//		params.put("ORDER_NUMBER", Integer.parseInt(orderNumber));
//		return db.queryFirstRecord(sql, params);
//	}

	/**
	 * get submitted order detail by GG Number
	 * @param ggNumber
	 * @return order detail list
	 * @throws SQLException
	 */
	public List<Map<String, Object>> getOrderDetail(String ggNumber) throws SQLException
	{
		// search it in SO_PAYMENT_REQUESTS first
		String sql="SELECT/*+no_merge(sku)*/spr.pn, spr.pn_description description, spr.ordered_quantity,   "
		+ "    spr.currency, spr.unit_price, spr.tax_value,sku.sku_id , "
		+ "		spr.ordered_quantity*spr.unit_price  EXTENDED_PRICE, spr.paid_date, spr.PAYMENT_TRANSACTION_ID, "
		+ "		spr.order_number, spr.gg_number, spr.cust_po_number , spr.line_id "
		+ " FROM SO_PAYMENT_REQUESTS spr,    "
		+ "        (  SELECT s.part_no, MAX (s.sku_id) sku_id  "
		+ "                FROM ont.getac_skuid_pn_mapping@mtc_new_erp s  "
		+ "            GROUP BY s.part_no) sku  "
		+ "   WHERE   spr.pn = sku.part_no(+) AND spr.gg_number = :GG_NUMBER  "
		+ "ORDER BY spr.pn ";
		Map<String, Object> params = JavaLangUtil.buildMap("GG_NUMBER",ggNumber);
		return db.getQueryByNamedParam(sql, params);
	}

	/**
	 * update Paid_date and PAYMENT_TRANSACTION_ID
	 * @param paymentRefId :: ggNumber or orderNumber
	 * @param paypalTransactionId
	 * @throws SQLException
	 */
	public void updatePayment(String paymentRefId, String paypalTransactionId ) throws SQLException
	{
		String sql = "update SO_PAYMENT_REQUESTS set PAID_DATE=sysdate , PAYMENT_TRANSACTION_ID=:TRANS_ID "
			+ " where gg_number=:GG_NUM";
		Map<String, Object> params = JavaLangUtil.buildMap("TRANS_ID",paypalTransactionId, "GG_NUM", paymentRefId);
		if(paymentRefId.startsWith("SO-")) {
			// this video order
			sql = "update VIDEO_SO_PAYMENT_REQUESTS set PAID_DATE=sysdate , PAYMENT_TRANSACTION_ID=:TRANS_ID "
					+ " where order_number=:orderNumber";
			params = JavaLangUtil.buildMap("TRANS_ID",paypalTransactionId, "orderNumber", paymentRefId);

		}
		db.executeDMLByNamedParam(sql, params);
		
	}
	/**
	 * update quote 
	 * @param quote
	 * @param paypalTransactionId
	 * @throws SQLException
	 */
	public void updateQuotePayment(String quoteId, String paypalTransactionId ) throws SQLException
	{
		String sql = "update PRERMA_QUOTE_MAIN set PAID_DATE=sysdate , PAYMENT_TRANSACTION_ID=:TRANS_ID,"
			+ "	  QUOTE_STATUS='12' "
			+ " where quote_sys_id=:QUOTE_ID";
		Map<String, Object> params = JavaLangUtil.buildMap("TRANS_ID",paypalTransactionId, "QUOTE_ID", quoteId );
		db.executeDMLByNamedParam(sql, params);
		
	}
	
	/**
	 * get service quote detail
	 * @param quoteId : quote id
	 * @return quote detail
	 * @throws SQLException
	 */
	public List<Map<String, Object>> getQuoteDetail(String quoteId) throws SQLException
	{
		String sql= "SELECT pqm.quote_sys_id, mss_util.get_codename ('currency', pqm.currency) currency, pqm.create_date, pqm.sn,  "
			+ "     pqm.customer_name, pqm.customer_org_id, pqd.cost_type_id,  "
			+ "     nvl( mss_util.code2name(pqd.com_part_sys_id, 'partnumber'),mss_util.get_codename('COST_TYPE',pqd.cost_type_id)) pn,  "
			+ "      nvl(pqd.PART_DESCRIPTION,mss_util.code2name(pqd.com_part_sys_id, 'partname')) pn_desc,  "
			+ "     mss_util.get_codename('COST_TYPE',pqd.cost_type_id) cost_type ,  "
			+ "     pqm.quote_remark, pqm.shipto_address_id, pqm.billto_address_id , pqd.real_price, pqd.quantity,"
			+ "		sp_price_util.get_service_quote_line_tax(pqd.QUOTE_LINE_SYS_ID)  tax_value,  pqd.real_price*pqd.quantity EXTENDED_PRICE,"
			+ "		 mss_util.get_codename('SERVICE_QUOTE_TYPE',pqm.quote_type) quote_type, pqm.paid_date, pqm.tpm_sys_id," +
                "    pqm.QUOTE_STATUS  "
			+ " FROM PRERMA_QUOTE_MAIN pqm, PRERMA_QUOTE_DETAIL pqd  "
			+ "   WHERE pqm.quote_sys_id=:QUOTE_ID "
			+ "    and pqm.quote_sys_id=pqd.quote_sys_id(+)  "
			+ " ORDER BY pn ";
		Map<String, Object> params = JavaLangUtil.buildMap("QUOTE_ID",quoteId);
		return db.getQueryByNamedParam(sql, params);
	}
	
	//crom add 2017/09/12
	/**
	 * Obtain the latest submitted quotation_detail information according to quotationId
	 * @param quoteId
	 * @return quote detail
	 */
	public List<Map<String, Object>> getQuotaionDetailByQuotationId(String quotationId) throws SQLException{
		String sql = "SELECT Decode (cost_type_id, :PART_COST_TYPE, mss_util.code2name (mitac_pn, 'partname'),"
				+ "	 mss_util.get_codename ('COST_TYPE', cost_type_id)) item_name, qd.* " + 
				"  FROM quotation_detail qd " + 
				" WHERE QUOTATION_SYS_ID = :QUOTE_ID" + 
				" ORDER BY ITEM_NAME";
		final String PART_COST_TYPE="3";
		Map<String, Object> params = JavaLangUtil.buildMap("QUOTE_ID",quotationId,"PART_COST_TYPE",PART_COST_TYPE);
		return db.getQueryByNamedParam(sql, params);
	}
	
	//crom add 2017/09/12
	/**
	 * Obtain the latest submitted quotation_oow information according to quotationId
	 * @param quoteId
	 * @return quote detail
	 */
	public Map<String, Object> getQuotaionOowByQuotationId(String quotationId) throws SQLException{
		String sql = "select * from quotation_oow"
				+ " where QUOTATION_SYS_ID= :QUOTE_ID";
		Map<String, Object> params = JavaLangUtil.buildMap("QUOTE_ID",quotationId);
		return db.queryFirstRecord(sql, params);
	}

	
//crom add 2017/09/12
//	public void updateRequotePayment(String quoteId,String paypalTransactionId) throws SQLException{
//		 updateRequotePayment(  quoteId,  paypalTransactionId, null);
//	}
	/**
	 * Payment successfully modified quotation_oow information
	 * @param pn : 12digits part no
	 * @return :map of part info, including: COM_PART_SYS_ID, CATEGORY, MODEL, COM_PART_DESC, 
	 * 	and its mobo/standard prices
	 */
	public void updateRequotePayment(String quoteId,String paypalTransactionId, String po) throws SQLException{
		String sql = "update quotation_oow qo"
				   +" set qo.quot_status = '12', qo.quote_paid_date = sysdate, qo.customer_cc = :TRANS_ID"
				   +" where quotation_sys_id = :QUOTE_ID";
		Map<String, Object> params = JavaLangUtil.buildMap("TRANS_ID",paypalTransactionId, "QUOTE_ID", quoteId );
		if(StringUtils.isNotEmpty(po) && StringUtils.isEmpty(paypalTransactionId)){
			// pay by po
			sql = "update quotation_oow qo"
					+" set qo.quot_status = '12', qo.quote_paid_date = sysdate" +
					"	, qo.CUSTOMER_PO = :PO, qo.customer_appr_date=sysdate, qo.QUOTE_AUTH_DATE=sysdate "
					+" where quotation_sys_id = :QUOTE_ID";
			params = JavaLangUtil.buildMap("PO",po, "QUOTE_ID", quoteId );
		}
		db.executeDMLByNamedParam(sql, params);
	}
	
	//crom add 2017/09/12
	/**
	 * Payment successfully modified rma_detail information
	 * @param pn : 12digits part no
	 * @return :map of part info, including: COM_PART_SYS_ID, CATEGORY, MODEL, COM_PART_DESC, 
	 * 	and its mobo/standard prices
	 */
	public void updateRmaDetailPayment(String quoteId) throws SQLException{
		String sql = " update rma_detail"
				    +" set rma_status = :APPROVED_STATUS "
                    +" where rma_line_sys_id ="
                    +" (SELECT rma_no"
                    +" FROM quotation_oow"
                    +" where quotation_sys_id = :QUOTE_ID) AND rma_status=:WAITING_STATUS";
			Map<String, Object> params = JavaLangUtil.buildMap("QUOTE_ID", quoteId ,
					"WAITING_STATUS", RmaStatus.QUOTATION_WAITING_FOR_CUSTOMER_APPROVAL.toString(),
					"APPROVED_STATUS", RmaStatus.QUOTATION_APPROVED_BY_CUSTOMER.toString());
		db.executeDMLByNamedParam(sql, params);
	}
	
	//crom add 2017/09/12
	/**
	 * get bill to address by rmano
	 * @param rmaNo
	 * @return List<Map<String,Object>>
	 */
	public List<Map<String,Object>> getBillToByRmaNo(String rmaNo) throws SQLException{
		String sql = " select * from org_address "
					+" where addr_sys_id in "
					+" (select billto_sys_id "
					+" from rma_detail "
					+" where rma_line_sys_id = :RMA_NO) ";
		Map<String, Object> params = JavaLangUtil.buildMap("RMA_NO",rmaNo);
		return db.getQueryByNamedParam(sql, params);
	}
	
	/**
	 * ref gss
	 * get quotation admin site by tpm id from view v_quotation_site_map
	 * @param tpmId
	 * @return if tpm has its admin site, return this site, else return itsself.
	 */
	public String getQuoteAdminSiteId(String tpmId) throws SQLException
	{
		String sql = "select ADMIN_SITE from v_quotation_site_map where tpm_id=:TPMID and is_ar_release='Y'";
		Map<String, Object> params = JavaLangUtil.buildMap("TPMID",tpmId);
		List<Map<String, Object>> partList = db.getQueryByNamedParam(sql, params);
		return (String)partList.get(0).get("ADMIN_SITE");
	}
	
	/**
	 * ref gss
     * get address list by org_id and address type (optional)
     * @param orgId : org_id
     * @param addrType: address type, if it is null, fetch all addresses
     * @return address list (primary address will be at the top)
     */
	public List<Map<String,Object>> getAddressByOrgId(String orgId, AddressType addrType) throws SQLException
    {
		String sql ="SELECT   oa.company_name, oa.addrl1, oa.addrl2, oa.city, oa.county, oa.province, oa.state, oa.postcode, oa.country, "
			+ " oa.telephone, oa.e_mail,  oa.contact_firname || ' ' || oa.contact_surname contact_name, oa.location_name ,"
			+ "	 oa.ADDR_TYPE, oa.ADDR_SYS_ID, oa.PRIMARY_FLAG, area.area_abbr_name ,  oa.contact_firname, oa.contact_surname "
			+ "    FROM org_address  oa, area "
			+ "   WHERE oa.ORG_ID = :ORG_ID and oa.country = area.area_en_name " 
		    + "   AND addr_type=:ADDR_TYPE "
		    + "		ORDER BY nvl(primary_flag,'N') DESC ";
		Map<String, Object> params = JavaLangUtil.buildMap("ORG_ID",orgId,"ADDR_TYPE",addrType.toString());
		return db.getQueryByNamedParam(sql, params);
    }

	public List<Map<String, Object>> getVideoOrderDetail(String soNumber) throws SQLException {
		String sql = "select PN, LINE_ID, nvl(PN_DESCRIPTION, pn) ITEM_DESCRIPTION, nvl(PN_DESCRIPTION, pn) DESCRIPTION, \n" +
				"    ORDERED_QUANTITY  ,  UNIT_PRICE  , UNIT_PRICE*ORDERED_QUANTITY EXTENDED_PRICE\n" +
				"    , oa.e_mail email, null tax_value, 'USD' CURRENCY, PAID_DATE,PAYMENT_TRANSACTION_ID  \n" +
				" from  VIDEO_SO_PAYMENT_REQUESTS   v  \n" +
				"    INNER JOIN org_address oa ON oa.addr_sys_id = v.shipto_address_id  \n" +
				" where order_number=:orderNumber  \n" +
				" order by PN";
		Map<String, Object> params = JavaLangUtil.buildMap("orderNumber", soNumber);
		return  db.getQueryByNamedParam(sql, params);
	}
}
