package com.getac.gss.service.rma;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.struts.util.LabelValueBean;

import com.getac.gss.constants.AddressType;
import com.getac.gss.service.utils.SelectTypeUtil;
import com.mitac.db.DBBean;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.ListTool;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;
import com.mitac.utils.Pair;

import MSS.Query.InitFormUtilBean;
import MSS.Query.UnitWarrantyInfoBean;
import oracle.sql.STRUCT;
public class RMAQueryBean
{
	final String BATTERY_CATEGORY_ID="R00003";
	final String PEN_STYLUS_CATEGORY_ID="R00040";
	final String FILM_CATEGORY_ID="pc00000086";	
	//define RSPL Categories: MEMORY, BATTERY, KEYBOARD,   HDD/SSD
	final String RSPL_CATEGORY_IDS = new ConfigSet().getConfig("SM_RSPL_CATEGORY_IDS");//"'R00013','R00003','R00001','R00017','R00021'";
	final int SELF_MAINTAIN_CUSTOMER_DEVICE_QTY=150;
	final String MIC_KIT_ITEM_ID="VI0000006";
	final String MIC_TX_ITEM_ID="VI0000008";
	final String MIC_RX_ITEM_ID="VI0000010";
	final String ROW_COUNTRIES_WITH_SM_BATTERY = new ConfigSet().getConfig("ROW_COUNTRIES_WITH_SM_BATTERY");//AUSTRALIA
	/**
	 * get RMA info by Received SN
	 * @param db
	 * @param serial_number
	 * @return
	 * @throws SQLException
	 */
	@SuppressWarnings("unused")
	public List<Map<String,Object>> getRmaInfoList(DBBean db, String serial_number) throws SQLException
	{
		String sql = "SELECT /*+rule*/"
			+ "  mss_util.get_codename('Warranty',nvl(nvl(rd.engineer_iow,rcd.receive_iow),rd.approve_iow)) IOW_NAME,"
			+ "	rd.rma_batch_sys_id, rd.rma_line_sys_id,mss_util.get_forwarder (rm.depot_sys_id) tpm_name,"
			+ "  rcd.confirm_date rma_receive_date, rd.leg_thr_begin_time rma_ship_date,rm.customer_sys_id,"
			+ "  mss_util.get_forwarder (rm.customer_sys_id) rma_customer_name,"
			+ "  mss_util.get_codename ('tuixiu_type', rd.return_by) rma_system_type,"
			+ "  mss_util.code2name (rcd.com_part_sys_id, 'partnumber') receive_pn,rcd.sn receive_sn,"
			+ "  mss_util.code2name (rcd.model_sys_id, 'model') receive_model,"
			+ "  rsi.symptom_desc symtpom, rr.comments cause,uer.symptom_code rma_error_code,"
			+ "  mss_util.get_codename ('status', rd.rma_status) rma_status, rm.apply_date"
			+ "  FROM rma_detail rd,  rma_main rm, receive_confirm_detail rcd,rma_sym_info rsi,repair_rec rr,unit_error_rec uer"
			+ "  WHERE rm.rma_batch_sys_id = rd.rma_batch_sys_id AND rd.rma_line_sys_id = rsi.rma_line_sys_id(+)"
			+ "  AND rd.rma_line_sys_id = rcd.rma_line_sys_id AND rd.rma_line_sys_id = rr.rma_line_sys_id(+)"
			+ "  AND rr.repair_rec_sys_id = uer.repair_rec_sys_id(+) AND upper(rcd.sn) = '" 
			+ NullTranslator.avoidNull(serial_number).toUpperCase() + "'"
			+ " ORDER BY rd.rma_line_sys_id ";
		return db.getQueryByNamedParam(sql, null);
	}
	
	/**
	 * get RMA information by RMA ID
	 * @param db
	 * @param rmaId
	 * @return
	 * @throws SQLException
	 */
	public Map<String,Object> getRmaInfo(DBBean db, String rmaId) throws SQLException
	{
		String sql="SELECT  rd.CAR_LOG_ID, rm.depot_sys_id, rd.customer_def_rma, "
			+ "  rd.rma_line_sys_id,mss_util.get_forwarder (rm.depot_sys_id) tpm_name,  "
			+ "  rd.leg_thr_begin_time rma_ship_date,rm.customer_sys_id,  "
			+ "  mss_util.get_forwarder (rm.customer_sys_id) rma_customer_name,  "
			+ "  mss_util.get_codename ('tuixiu_type', rd.return_by) rma_system_type,  "
			+ "  rsi.symptom_desc symtpom,rd.req_type,   "
			+ "  mss_util.get_codename ('status', rd.rma_status) rma_status, rm.apply_date,"
			+ "	 rd.leg_two_num, rd.pickup_address_id, rd.nec_service_type, rd.serial_number  "
			+ "  FROM rma_detail rd,  rma_main rm,  rma_sym_info rsi  "
			+ "  WHERE rm.rma_batch_sys_id = rd.rma_batch_sys_id"
			+ "  AND rd.rma_line_sys_id = rsi.rma_line_sys_id(+)  "
			+ " 	AND rd.rma_line_sys_id=:RMA_ID";
		Map<String, Object> parmas = JavaLangUtil.buildMap("RMA_ID",rmaId);
		List<Map<String, Object>> rmaList = db.getQueryByNamedParam(sql, parmas);
		if(CollectionUtils.isNotEmpty(rmaList))
			return rmaList.get(0);
		else
			return null;
	}

	/**
	 * get GUSA OOW Price List by device PN
	 * @param db : DB Bean
	 * @param pn : device part number
	 * @return  price list. null means failed to get price list
	 * @throws SQLException
	 */
//	public List<Map<String,Object>> getGUSAOOWPriceList(DBBean db, String pn) throws SQLException
//	{
//		String sql = "SELECT fop.*, fop.price_book_id||'-'||fop.price price_id  "
//			+ " FROM fedex_oow_price fop, com_model cm, com_part cp  "
//			+ "   WHERE FOP.PRICE_TYPE = cm.price_type AND cp.com_model_id = cm.com_model_id "
//			+ "		AND cp.com_part_id = :PN "
//			+ " ORDER BY fop.price_book_id  ";
//		Map<String, Object> param = JavaLangUtil.buildMap("PN",pn);
//		return db.getQueryByNamedParam(sql, param);
//	}
	
	/**
	 * get EMEA Delivery Price List by specified currency
	 * @param db
	 * @param currencyId
	 * @return delivery name and price list
	 * @throws SQLException
	 */
	public List<Map<String,Object>> getEMEADeliveryPriceList(DBBean db, String currencyId) throws SQLException
	{
		String sql = "SELECT std.select_id, std.select_name, stp.price select_code  "
			+ "  FROM SELECT_TYPE_PRICE_LIST stp, select_type st, select_type_detail std  "
			+ " WHERE    st.type_name = stp.type_name  "
			+ "    AND st.type_id = std.type_id  "
			+ "    AND std.select_id = stp.select_id  "
			+ "    AND stp.currency_id = :CURRENCY  "
			+ "    AND st.type_name = :TYPE_NAME  "
			+ "order by select_name  ";
		Map<String, ?> params = JavaLangUtil.buildMap("TYPE_NAME", "EMEA_RMA_DELIVERY_OPTIONS",
			"CURRENCY",currencyId);
		return db.getQueryByNamedParam(sql, params );
	}

	/**
	 * get GUSA RMA covered country list
	 * @param db
	 * @return country list
	 * @throws SQLException
	 */
	public List<Map<String,Object>> getGUSARMACountry(DBBean db) throws SQLException
	{
		return getGUSARMACountry(db, false);
	}

	public List<Map<String,Object>> getGUSARMACountry(DBBean db, boolean isVideo) throws SQLException
	{
		String whereClause = " rma_service_type_id IS NULL ";
		if(isVideo) whereClause = " (rma_service_type_id like 'VIDEO%' OR rma_service_type_id like 'AES%') ";
		String sql = 	" SELECT distinct country  "
				+ " FROM TPM_RMA_SETUP_EXTRA trse, v_tpm_list tl  "
				+ "   WHERE  " + whereClause +
				"		AND trse.com_sys_id = tl.tpm_org_id "
				+ "	AND tl.gro_org_id =:GRO_ID "
				+ "	ORDER BY country desc  ";
		String gusaOrgId = new ConfigSet().getConfig("gusa_sys_id");
		Map<String, Object> param = JavaLangUtil.buildMap("GRO_ID",gusaOrgId);
		return db.getQueryByNamedParam(sql, param);
	}
	/**
	 * get GUSA RMA covered country list
	 * @param db
	 * @return country list
	 * @throws SQLException
	 */
	public List<Map<String,Object>> getGRORMACountry(DBBean db, String defaultCountry) throws SQLException
	{
//		String sql = 	" SELECT country  "
//			+ " FROM TPM_RMA_SETUP_EXTRA trse, v_tpm_list tl  "
//			+ "   WHERE rma_service_type_id IS NULL AND trse.com_sys_id = tl.tpm_org_id "
//			+ "	AND tl.gro_org_id =:GRO_ID "
//			+ "	ORDER BY trse.sysid  ";
		String sql = "SELECT DISTINCT country  "
			+ " FROM TPM_RMA_SETUP_EXTRA trse, v_tpm_list tl  "
			+ "   WHERE rma_service_type_id IS NULL AND trse.com_sys_id = tl.tpm_org_id  "
			+ "   AND tl.gro_org_id IN  "
			+ "     ( SELECT tl.gro_org_id  "
			+ "       FROM TPM_RMA_SETUP_EXTRA trse, v_tpm_list tl  "
			+ "      WHERE rma_service_type_id IS NULL AND trse.com_sys_id = tl.tpm_org_id AND trse.country = :COUNTRY"
			+ "      )  "
			+ " ORDER BY country ";
		Map<String, Object> param = JavaLangUtil.buildMap("COUNTRY",defaultCountry);
		return db.getQueryByNamedParam(sql, param);
	}
	
	 

	/**
	 * get customer default address (shipping or bill)
	 * @param comid
	 * @param addrType: address type, =1 means shipping, =2 means bill 
	 * @param db : DBBean
	 * @return Map of address if not null
	 * @throws SQLException
	 */
	public Map<String, Object> getOrgDefaultAddress(String comid, String addrType, DBBean db) throws SQLException
	{
		String sql = "SELECT oa.*, area.area_abbr_name FROM org_address oa, area"
			+ " WHERE  area.area_en_name=oa.country AND oa.org_id=:ORG_ID "
			+ " AND oa.addr_type =:ADDRESS_TYPE ORDER BY NVL(oa.primary_flag,'N')  DESC";
		Map<String, Object> params = JavaLangUtil.buildMap("ORG_ID",comid,"ADDRESS_TYPE",addrType);
		List<Map<String, Object>> addrList = db.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isNotEmpty(addrList))
			return addrList.get(0);
		else return null;
	}
	
	/**
	 * get default ship/bill address by login user.
	 * if not found, search default org ship/bill address
	 * @param empSysId : login user id
	 * @param comid : customer org id
	 * @param addrType : '1'=means ship to, '2'= bill to
	 * @param db
	 * @return address
	 * @throws SQLException
	 */
	public  Map<String, Object> getDefaultAddress(String empSysId,String comid, String addrType, DBBean db) throws SQLException
	{
		
		if(StringUtils.isNotEmpty(empSysId))
		{
			String sql = "SELECT oa.*, area.area_abbr_name  "
				+ "  FROM org_address oa, area, ep.employee e  "
				+ " WHERE    area.area_en_name = oa.country  "
				+ "    AND E.COM_ID = oa.org_id  "
				+ "    AND oa.addr_type = :ADDRESS_TYPE "
				+ "    AND e.emp_sys_Id = :EMP_SYS_ID ";
			if("1".equals(addrType))
				sql+= "    AND E.DEFAULT_SHIP_ADDRESS_ID = oa.addr_sys_id  ";
			else
				sql+= "    AND E.DEFAULT_BILL_ADDRESS_ID = oa.addr_sys_id  ";
			Map<String, Object> params= JavaLangUtil.buildMap("EMP_SYS_ID",empSysId,"ADDRESS_TYPE",addrType);
			List<Map<String, Object>> addrList = db.getQueryByNamedParam(sql, params);
			if(CollectionUtils.isNotEmpty(addrList))
				return addrList.get(0);

		}
		return getOrgDefaultAddress(comid,addrType,db);
	}

	/**
	 * get  address of last rma created by the designated person
	 * @param empSysId
	 * @param comid
	 * @param addrType
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	public  Map<String, Object> getLastRMAAddress(String empSysId,  DBBean db) throws SQLException
	{

		if(StringUtils.isNotEmpty(empSysId))
		{
			String sql = "SELECT * FROM  \n" +
				"     (SELECT oa.*, area.area_abbr_name , rm.apply_date \n" +
				"      FROM org_address oa, area, RMA_DETAIL rd , rma_main rm  \n" +
				"     WHERE    area.area_en_name = oa.country  \n" +
				"        AND rd.rma_batch_sys_id=rm.rma_batch_sys_id\n" +
				"        AND rm.RMA_APPLY_BY =:EMP_SYS_ID  \n" +
				"        AND rd.shipto_sys_id = oa.addr_sys_id\n" +
				"        order by rm.apply_date desc)\n" +
				"WHERE rownum<=1";
			Map<String, Object> params= JavaLangUtil.buildMap("EMP_SYS_ID",empSysId);
			List<Map<String, Object>> addrList = db.getQueryByNamedParam(sql, params);
			if(CollectionUtils.isNotEmpty(addrList))
				return addrList.get(0);

		}
		return null;
	}
	/**
	 * get RMA ship to address
	 * @param rmaId : rma id
	 * @param db : db bean
	 * @param addrType:  ship address,  pickup_address or bill address
	 * @return : ship to address map
	 * @throws SQLException
	 */
	public Map<String, Object> getRMAShippingAddress(String rmaId, DBBean db, AddressType addrType) throws SQLException
	{
		String addrField =  "rd.shipto_sys_id";//:"rd.pickup_address_id";
		if(AddressType.ORG_BILL_ADDRESS==addrType) {
			addrField = "rd.billto_sys_id";
		}
		else if(AddressType.PICKUP_ADDRESS==addrType) {
			addrField = "rd.pickup_address_id";
		}
		String sql = "select oa.*, area.area_abbr_name, nvl(area.DEFAULT_LANGUAGE,'en') lang "
				+ " from RMA_DETAIL rd, org_address oa, area  "
			+ " where rd.rma_line_sys_id=:RMA_ID and oa.addr_sys_id=   "+addrField
			+ " and area.area_en_name=oa.country ";
		Map<String, Object> params = JavaLangUtil.buildMap("RMA_ID",rmaId);
		List<Map<String, Object>> addrList = db.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isNotEmpty(addrList))
			return addrList.get(0);
		else return null;
	}

	/**
	 * get RMA List for a customer.
	 * for recent 10 days RMA, let rmaId=null, sn=null, applyToDate=null, applyFromDate = null, and recentDays =10
	 * for another case, set recentDays=null
	 * @param db
	 * @param customerOrgId : customer Id
	 * @param rmaId : optional RMA ID
	 * @param sn : optional device SN
	 * @param applyFromDate : optional apply from date
	 * @param applyToDate : optional apply to date
	 * @param showClosedRMA : Whether to display closed RMA
	 * @return RMA List
	 * @throws SQLException
	 */
	public List<Map<String,Object>> getCustomerRMAList(DBBean db, String customerOrgId, 
		String rmaId, String sn, String applyFromDate, String applyToDate, Integer recentDays,boolean showClosedRMA) throws SQLException {
		Map<String, Object> params = JavaLangUtil.buildMap("CUSTOMER_ID", customerOrgId);
        assert params != null;
		String sql = "SELECT rd.rma_batch_sys_id, rd.rma_line_sys_id, rd.serial_number, rd.leg_two_num, rm.apply_date, rd.admin_remark,"
			+ "        mss_util.get_emp_name(rm.rma_apply_by) apply_by, " +
            "       (select PICFILE_NAME from rma_pic_detail where RMA_LINE_SYS_ID = rd.RMA_LINE_SYS_ID AND ROWNUM < 2) PICFILE_NAME , "
			+ "		 mss_util.get_codename ('status', rd.rma_status) rma_status,common_util.get_map_value('VW_RMA_STATUS',rd.rma_status) VW_RMA_STATUS,  "
			+ "    mss_util.get_codename ('RMA_SYMPTOM', RSI.SYMPTOM_CODE) SYMPTOM, "
			+ "		mss_util.get_codename('Service Type', rd.req_type) rma_type,rd.customer_def_rma  "
			+ "  FROM rma_detail rd, rma_main rm, rma_sym_info rsi  "
			+ " WHERE    rm.rma_batch_sys_id = rd.rma_batch_sys_id  "
			+ "    AND rd.rma_line_sys_id = rsi.rma_line_sys_id(+)  " 
			+ "    AND rm.customer_sys_id  IN (  select org_id from  organization where :CUSTOMER_ID IN (org_parent_id, org_id)  ) ";
		if(!showClosedRMA){
			sql+= " AND rd.rma_live='1'   ";//and rd.rma_status!='0' ";
		}
		if(StringUtils.isNotBlank(rmaId))
		{
			sql+= " AND rm.rma_batch_sys_id =:RMA_ID  ";
            params.put("RMA_ID", rmaId.trim());
		}
		if(StringUtils.isNotBlank(sn))
		{
			sql+= " AND	UPPER(rd.serial_number) = :SN  ";
			params.put("SN", sn.trim());
		}
		if(StringUtils.isNotBlank(applyFromDate))
		{
			sql+= " AND rm.apply_date>=TO_DATE(:FROM_DATE,'dd-mm-yyyy')  ";
			params.put("FROM_DATE", applyFromDate);
		}
		if(StringUtils.isNotBlank(applyToDate))
		{
			sql+=  " AND TRUNC(rm.apply_date)<=TO_DATE(:TO_DATE,'dd-mm-yyyy')  " ;
			params.put("TO_DATE", applyToDate);
		}
		if(null!=recentDays)
		{
			sql+=  " AND TRUNC(rm.apply_date)>=sysdate-"+recentDays ;
		}
		sql +=" ORDER BY rd.rma_line_sys_id ";
		return db.getQueryByNamedParam(sql, params); 
	}
	
	public List<Map<String,Object>> getCustomerRMAList(DBBean db, String customerOrgId, 
		String rmaId, String sn, String applyFromDate, String applyToDate, Integer recentDays) throws SQLException
	{
		return getCustomerRMAList(db, customerOrgId, rmaId, sn, applyFromDate, applyToDate, recentDays,false); 
	}
	/**
	 * get gusa customer Open Quotes
	 * @param db
	 * @param customerOrgId
	 * @return
	 * @throws SQLException
	 */
	@SuppressWarnings("unused")
	public List<Map<String,Object>> getGUSACustomerWIPQuotes(DBBean db, String customerOrgId) throws SQLException
	{
		String sql = 
		"SELECT rcd.SN, mss_util.code2name (rcd.model_sys_id, 'model') model, rd.rma_line_sys_id,  "
		+ "   mss_util.get_codename ('currency', qo.currency) currency, qo.total_cost, qo.quotation_sys_id,qo.quot_date"
		+ " FROM rma_main rm, rma_detail rd, receive_confirm_detail rcd, QUOTATION_OOW qo  "
		+ "   WHERE  rm.rma_batch_sys_id = rd.rma_batch_sys_id  "
		+ "   AND rd.rma_line_sys_id = rcd.rma_line_sys_id  "
		+ "   AND RD.RMA_LINE_SYS_ID = QO.RMA_NO  "
		+ "   AND QO.VALID_STATUS = '1'  " //valid quote
		+ "   AND qo.quot_status = '1'  " // waiting customer confirm
		+ "   AND rd.rma_line_sys_id >= 'R16'  "//speed up query
		+ "   AND rm.customer_sys_id = :CUSTOMER_ID  "
		+ " ORDER BY qo.rma_no ";

		Map<String, ?> params = JavaLangUtil.buildMap("CUSTOMER_ID",customerOrgId);
		return db.getQueryByNamedParam(sql, params );
	}
	//check if it is GUSA by its id
	public boolean isGUSA(String groId)
	{
		String gusaOrgId = new ConfigSet().getConfig("gusa_sys_id");
		return gusaOrgId.equals(groId);
	}
	/**
	 * get ship service name and  USD price by service id
	 * @param db : DBBean
	 * @param shipService: ship service, ex: 	FEDEX_2_DAY
	 * @return null if shipService is invalid, other it returns price by USD
	 * @throws SQLException
	 */
	public Pair<String,Double> getShipServiceInfo(DBBean db, String shipService, String price,String currencyId, 
		String groId, String customerOrgId) throws SQLException
	{
		Double shipFee;
		Pair<String,Double> servicePair = null;
		
		Map<String, Object> selectMap;
		String currencyName = "USD";
		if(isGUSA(groId)){
			//get GUSA shipping option
			selectMap = InitFormUtilBean.getSelectTypeItem(db, "USA_RMA_SHIP_BY", shipService, null);
		}
		else{
			//get EMEA shipping option
			String sql = "SELECT std.select_id, std.select_name, stp.price select_code"
				+ "		, mss_util.get_codename('currency',stp.currency_id) currency_name  "
				+ "  FROM SELECT_TYPE_PRICE_LIST stp, select_type st, select_type_detail std  "
				+ " WHERE    st.type_name = stp.type_name  "
				+ "    AND st.type_id = std.type_id  "
				+ "    AND std.select_id = stp.select_id  "
				+ "    AND stp.currency_id = :CURRENCY  "
				+ "    AND st.type_name = :TYPE_NAME  "
				+ "		AND std.select_id = :SELECT_ID "
				+ "order by select_name  ";
			Map<String, ?> params = JavaLangUtil.buildMap("TYPE_NAME", "EMEA_RMA_DELIVERY_OPTIONS",
				"CURRENCY",currencyId, "SELECT_ID",shipService);
			selectMap = db.queryFirstRecord(sql, params);
			if(null!=selectMap)
				currencyName = (String) selectMap.get("CURRENCY_NAME");
			//check  special shipment fee for customer
			String strShipFee = new SelectTypeUtil(db).getSelectNameById("QUOTATION_LOGISTICS_MAP", currencyId+"."+customerOrgId);
			if(null==price && null!=JavaLangUtil.parseDouble(strShipFee) && StringUtils.isNotBlank(strShipFee)) {
				price = strShipFee;
			}				
			//db.getQueryByNamedParam(sql, params );
		}
		if(null!=selectMap)
		{
			String code = NullTranslator.avoidNull(selectMap.get("SELECT_CODE"));
			if(null!=price)
				code = price;
			shipService = selectMap.get("SELECT_NAME") +" - "+currencyName+" "+ code;
			shipFee = JavaLangUtil.parseDouble(code);
			if(null==shipFee)
				shipFee=0.0;
			servicePair = new Pair<>(shipService, shipFee);
		}
		return servicePair;
	}
	
	/**
	 * convert country to country code (2 letters code, like GB,US,CN etc)
	 * @param db
	 * @param country : country name
	 * @return
	 * @throws SQLException
	 */
    public String getCountryCode(DBBean db,String country) throws SQLException
    {
    	String sql = "select area_abbr_name country_code from area where area_en_name=:COUNTRY_NAME";
    	Map<String,Object> params = JavaLangUtil.buildMap("COUNTRY_NAME", country);
    	
    	List<Map<String, Object>> vCountry = db.getQueryByNamedParam(sql, params);
    	if(null==vCountry)return null;
    	return vCountry.get(0).get("COUNTRY_CODE").toString();
    }
    
    
    /**
     * get accessory list from select type
     *
     * @return: accessory list except "Other"
     * @throws SQLException
     */
    public List<Map<String, Object>>getGUSAAccessoryList(DBBean db) throws SQLException {
        String strSQL = " select SELECT_ID,SELECT_NAME,SELECT_CODE from select_type_detail where status='1' and type_id in "
                + " (select type_id from select_type where type_code='accessory') and   ischecked='1'  "
                + " order by decode(select_code,'8',9999,to_number(select_code)) ";
        return db.getQueryByNamedParam(strSQL, null);
    }

	private boolean isROWNonBatterySMCustomer(String groName, String country) {
		return "GTK".equals(groName) && !ROW_COUNTRIES_WITH_SM_BATTERY.contains(country);
	}

	private String getCustomerCountry(DBBean db, String customerId) throws SQLException {
		Map<String, Object> addr = this.getOrgDefaultAddress(customerId, "1", db);
		if(null==addr) return null;
		return NullTranslator.avoidNull(addr.get("COUNTRY"));
	}
    /**
     * get self maintain parts list by model
     * @param db
     * @param modelId : model id
     * @return parts list
     * @throws SQLException
     */
	@SuppressWarnings("unused")
    public List<Map<String, Object>> getSelfMaintainPartsList(DBBean db, String modelId, String sn,
		String customerSysId, String categoryId,String orgEngName, List<LabelValueBean> lvCategoryList)
    	throws SQLException
    {
      	//check categoryId first
    	String sql;
    	Map<String, Object> params = JavaLangUtil.buildMap("COM_MODEL_ID", modelId,
    		"ENTITLED_GROS",orgEngName);
    	if(StringUtils.isNotEmpty(categoryId))
    		params.put("CATEGORY_ID",categoryId);
    	String country = this.getCustomerCountry(db, customerSysId);


    	List<Map<String, Object>> vResult ;

    	if(StringUtils.isNotEmpty(categoryId) && RSPL_CATEGORY_IDS.contains(categoryId)){
			// is ROW country, but not allowed battery
			String nonBattClause =  isROWNonBatterySMCustomer(orgEngName, country) ?
					"  AND cp.PM_PART_CATEGORY_SYS_ID != '"+BATTERY_CATEGORY_ID+"' ":"";
    		//search by RSPL
    		sql = "SELECT  sm.*, rspl.sm_part.right_value part_spec, rspl.CATEGORY, rspl.PM_PART_CATEGORY_SYS_ID, " +
                "   rspl.com_part_sys_id,mss_util.code2name(rspl.com_part_sys_id, 'partnumber') pn  "
    			+ " FROM (SELECT  self_maintain_part_id, r.img_url, r.category_id  "
    			+ "   FROM SELF_MAINTAIN_PARTS r  "
    			+ "     WHERE r.com_Model_id = :COM_MODEL_ID { AND r.category_id = :CATEGORY_ID } and r.status='1' and instr(r.ENTITLED_GROS,:ENTITLED_GROS) > 0  ) sm,  "
    			+ "   (SELECT mss_util.get_codename ('SELF_MAINTAIN_PART_CATEGORY', cp.PM_PART_CATEGORY_SYS_ID) CATEGORY,  "
    			+ "     cp.PM_PART_CATEGORY_SYS_ID, cp.com_part_sys_id ,  "
    			+ "   stock_plan_util.calc_sm_part(cp.com_part_desc, rm.com_model_id,cp.pm_part_category_sys_id) sm_part"
    			+ "   FROM rspl_main rm, rspl_detail rd,   com_part cp  "
    			+ "     WHERE  rm.system_pn = INSTALLBASE_UTIL.getFactoryPN ( :SN )     "
    			+ "     AND rm.rspl_main_id = rd.rspl_main_id  "
    			+ "     AND cp.com_part_id = rd.sub_part_pn  "
					+ nonBattClause
    			+ "    { AND cp.PM_PART_CATEGORY_SYS_ID = :CATEGORY_ID } ) rspl  "
    			+ "   WHERE sm.category_id = rspl.pm_part_category_sys_id "
    			+ "		and sm.self_maintain_part_id=rspl.sm_part.left_value  "
    			+ " ORDER BY sm.self_maintain_part_id desc ";
    		params.put("SN", sn);
    	}
    	else{
			// get category list
			List<String> categoryList = lvCategoryList.stream().map(LabelValueBean::getValue).collect(Collectors.toList());
			// if customer is ROW country, but not allowed battery
			String nonBattClause =  isROWNonBatterySMCustomer(orgEngName, country) ?
					"  AND r.category_id  != '"+BATTERY_CATEGORY_ID+"' ":"";
    		//search by SELF_MAINTAIN_PARTS table only
    		sql = "SELECT mss_util.get_codename ('SELF_MAINTAIN_PART_CATEGORY', r.category_id) category, part_spec,   "
    			+ "   self_maintain_part_id, r.category_id, r.img_url, r.com_part_sys_id,mss_util.code2name(r.com_part_sys_id, 'partnumber') pn  "
    			+ " FROM SELF_MAINTAIN_PARTS r  "
    			+ "   WHERE r.com_Model_id = :COM_MODEL_ID { AND r.category_id = :CATEGORY_ID } AND r.status='1' "
    			+ "			and instr(r.ENTITLED_GROS,:ENTITLED_GROS) > 0 "
				+ nonBattClause
				+ " 		and r.category_id IN ('"+ StringUtils.join(categoryList, "','") +"') " ;
    	}
		sql = JavaLangUtil.convertParams(sql, params);
		vResult = db.getQueryByNamedParam(sql, params);
		return vResult;
    }

    //check if battery is OOW for a unit SN
    public boolean isOOWBattery(DBBean db, String unitSn) throws SQLException
    {
		UnitWarrantyInfoBean warBean = new UnitWarrantyInfoBean();
		Date batWarDate=warBean.getBatteryExpiryDate(unitSn, db);
        //battery is out of warranty, so remove it from the list
        return null == batWarDate || batWarDate.before(new Date());
    }
    //check if a PEN or STYLUS OOW
    public boolean isOOWConsumable(DBBean db, String unitSn) throws SQLException {
    	final int CONSUMABLE_WARRANTY_MONTH=12;
    	UnitWarrantyInfoBean warBean = new UnitWarrantyInfoBean();
		List<Map<String, Object>> prodInfo = warBean.getProductInfoList(unitSn, db);
		boolean isOOW=false;
		if(CollectionUtils.isEmpty(prodInfo))//no product found
			return true;
		Object oShipDate = prodInfo.get(0).get("SHIP_DATE");
		//noinspection ConditionCoveredByFurtherCondition
		if(null==oShipDate || !(oShipDate instanceof Date))
			return true;
		Date shipDate = (Date)oShipDate;
		Date warDate = DateUtils.addMonths(shipDate, CONSUMABLE_WARRANTY_MONTH);
		if(warDate.before(new Date()))
		{
			//battery is out of warranty, so remove it from the list
			isOOW=true; 
		}
		return isOOW;
    }
    /**
     * get self maintain part category list by model and sn
     * @param db
     * @param modelId
     * @param sn
     * @param customerSysId
     * @param hasHDDPriorityCare
     * @return
     * @throws SQLException
     */
    public List<Map<String, Object>> getSelfMaintainCategoryList(DBBean db, String modelId, String sn,String customerSysId,boolean hasHDDPriorityCare,boolean EEACustomer,String orgEngName)
    	throws SQLException
    {
    	//check battery warranty 
		boolean isBatOOW=isOOWBattery(db,sn);
		// if customer is ROW country, but not allowed battery
		String country = this.getCustomerCountry(db, customerSysId);
		boolean nonBatteryCustomer =  isROWNonBatterySMCustomer(orgEngName, country);

		//check consumable warranty
		boolean isConsumableOOW = isOOWConsumable(db,sn);
		 
		//check customer type, if its IW registered SN qty >150 then it is self maintain customer, 
		// else normal end customer
		String sql = "SELECT  count(distinct s.sn) iw_sn_qty  "
			+ "  FROM CUSTOMER_SN_REGISTRATION s, GS_DW_WARRANTY_DETAILS g  "
			+ " WHERE   g.serial_number = s.sn "
			+ "		and s.customer_sys_id = :CUSTOMER_SYS_ID AND s.status = '1'  "
			+ "    and G.WARRANTY_EXPIRED_DATE>trunc(sysdate) ";
		Map<String,Object> params = JavaLangUtil.buildMap("CUSTOMER_SYS_ID", customerSysId);
		List<Map<String, Object>> vResult = db.getQueryByNamedParam(sql, params);
		int nIWSNQty = ((Number)vResult.get(0).get("IW_SN_QTY")).intValue();
		boolean isSMC= (nIWSNQty>SELF_MAINTAIN_CUSTOMER_DEVICE_QTY);

//    	sql = "SELECT distinct mss_util.get_codename ('SELF_MAINTAIN_PART_CATEGORY', r.category_id) category, "
//    		+ "		r.category_id "
//    		+ " FROM SELF_MAINTAIN_PARTS r ,(SELECT std.*  "
//    		+ "   FROM select_type_detail std, select_type st  "
//    		+ "  WHERE st.type_id = std.type_id AND st.type_name = 'SELF_MAINTAIN_PART_CATEGORY') c  "
//    		+ "    where r.com_Model_id=:COM_MODEL_ID and c.select_id=r.category_id"
//    		+ "		AND r.status='1'   ";
//    	if(isBatOOW)
//    		sql+=" AND r.category_id<>'"+BATTERY_CATEGORY_ID+"'";
//    	if(!isSMC)
//    		sql+= "    and nvl(c.ISCHECKED,'0')<>'1'  ";
//    	sql+= " ORDER BY category";
//    	params = JavaLangUtil.buildMap("COM_MODEL_ID", modelId);

		//create combined sql for category
    	String smCateSql = "SELECT  mss_util.get_codename ('SELF_MAINTAIN_PART_CATEGORY', r.category_id) category,   "
    		+ "        r.category_id   "
    		+ " FROM SELF_MAINTAIN_PARTS r   "
    		+ "    where r.com_Model_id=:COM_MODEL_ID  "
    		+ "    and r.category_id not in ("+RSPL_CATEGORY_IDS+")  AND r.status='1' and instr(r.ENTITLED_GROS,:ENTITLED_GROS) > 0  ";
    	// For EMEA customers only,If the device is IW, customer can still order film or other consumable parts.
    	if(isConsumableOOW && !EEACustomer) {
    		smCateSql +=" AND  r.category_id  not in ('"+PEN_STYLUS_CATEGORY_ID+"','"+FILM_CATEGORY_ID+"') " ;
    	}
    	String rsplCateSql = "SELECT /*+rule*/ mss_util.get_codename ('SELF_MAINTAIN_PART_CATEGORY', cp.PM_PART_CATEGORY_SYS_ID) CATEGORY,   "
	    	+ "       cp.PM_PART_CATEGORY_SYS_ID  "
	    	+ "  FROM rspl_main rm, rspl_detail rd, com_part cp   "
	    	+ " WHERE rm.system_pn = INSTALLBASE_UTIL.getFactoryPN(:SN)  "
	    	+ "   AND rm.rspl_main_id = rd.rspl_main_id  "
	    	+ "   AND cp.com_part_id = rd.sub_part_pn  "
	    	+ "   and cp.PM_PART_CATEGORY_SYS_ID in ("+RSPL_CATEGORY_IDS+") "
    		+ "	  and cp.PM_PART_CATEGORY_SYS_ID in "
    		+ " (select SMP.CATEGORY_ID from SELF_MAINTAIN_PARTS smp where SMP.COM_MODEL_ID=:COM_MODEL_ID and status='1' and instr(smp.ENTITLED_GROS,:ENTITLED_GROS) > 0) ";

    	if(isBatOOW || nonBatteryCustomer) {
			rsplCateSql += " AND cp.PM_PART_CATEGORY_SYS_ID <> '" + BATTERY_CATEGORY_ID + "'";
			smCateSql += " AND  r.category_id <>  '" + BATTERY_CATEGORY_ID + "'";
		}
    	// Neither SM customer nor has hard priority
    	if(!isSMC){
    		rsplCateSql +=" AND cp.PM_PART_CATEGORY_SYS_ID NOT IN ("
    			+ "	 SELECT std.select_id  "
    			+ "   FROM select_type_detail std, select_type st    "
    			+ "  WHERE st.type_id = std.type_id AND st.type_name = 'SELF_MAINTAIN_PART_CATEGORY'  "
    			+ " 	and nvl(std.ISCHECKED,'0')='1' " ;
    		if(hasHDDPriorityCare){
    			String pssHDDItems = new ConfigSet().getConfig("M3210_HDD_PREMIUM_SERVICE_ITEM");
        		rsplCateSql	+= " and std.select_id not in ('"+StringUtils.join(pssHDDItems.split(","), "','")+"') ";
    		}
    		rsplCateSql	+= ")";
    	}
    	
    	sql= smCateSql+" UNION "+rsplCateSql+" ORDER BY category";
    	params = JavaLangUtil.buildMap("COM_MODEL_ID", modelId,
    		"SN", sn,"ENTITLED_GROS", orgEngName);
		vResult = db.getQueryByNamedParam(sql, params);
		return vResult;
    }

    public List<Map<String, Object>> getAccSelfMaintainPartsList(DBBean db, String productType, String sn,String pn, String modelId, String orgEngName)
            throws SQLException
    {
        //check battery warranty
        boolean isBatOOW=isOOWBattery(db,sn);
		if(isBatOOW && "BATTERY".equals(productType))
			return null;
		Map<String, Object> params;
		List<Map<String, Object>> vResult;
		String sql;
		if(StringUtils.isNotEmpty(modelId)) {
            //create  sql for parts
			sql = "SELECT mss_util.get_codename ('SELF_MAINTAIN_PART_CATEGORY', r.category_id) category, part_spec,   "
					+ "   self_maintain_part_id, r.category_id, r.img_url, r.com_part_sys_id,mss_util.code2name(r.com_part_sys_id, 'partnumber') pn  "
					+ " FROM SELF_MAINTAIN_PARTS r   "
					+ "    where r.com_Model_id=:COM_MODEL_ID  "
					+ "    AND r.status='1' and instr(r.ENTITLED_GROS,:ENTITLED_GROS) > 0 " +
					"       AND  r.category_id in (" +
					"       select pm_part_category_sys_id from  pm_part_category where pm_part_category_name=:PRODCT_TYPE" +
					"       )";
            params = JavaLangUtil.buildMap("COM_MODEL_ID", modelId,
                    "ENTITLED_GROS", orgEngName,
					"PRODCT_TYPE", productType);
		}
        else{
            // no model, use product type only
			sql = "select cp.pm_part_category_sys_id category_id,ppc.pm_part_category_name category ,\n" +
					" ppc.pm_part_category_name  part_spec, null self_maintain_part_id, null img_url,cp.com_part_sys_id, cp.com_part_id pn\n" +
					"  from  pm_part_category ppc, com_part cp\n" +
					"  where ppc.pm_part_category_sys_id=cp.pm_part_category_sys_id\n" +
					"  and cp.com_part_id=:PN";
			params = JavaLangUtil.buildMap( "PN", pn);
		}
		vResult= db.getQueryByNamedParam(sql, params);


		return vResult;
    }

    /**
     * fill the category, part_spec, com_part_sys_id info into the maps
     * @param db
     * @param lstOrderedParts : IN/OUT
     * @throws SQLException 
     */
    public void fillSelfMaintainPartsData(DBBean db, List<Map<String, Object>> lstOrderedParts) throws SQLException
    {
//    	List<String> smPartIdList = ListTool.getList(lstOrderedParts, "SELF_MAINTAIN_PART_ID");
//    	String inClause="('"+StringUtils.join(smPartIdList, "','")+"')";
    	//create pairStr as 'SMP000001812,pt000000805285;SMP000001062,pt000000774362'
    	List<String> pairList = new ArrayList<>();
    	for( Map<String, Object> item : lstOrderedParts) {
    		String pair = item.get("SELF_MAINTAIN_PART_ID")+","+item.get("PART_SYS_ID");
    		pairList.add(pair);
    	}
    	String pairStr = StringUtils.join(pairList,";");
//    	String sql = "SELECT c.select_name category, c.ischecked need_return_flag, part_spec, com_part_sys_id,   "
//				+ "   self_maintain_part_id, mss_util.code2name (r.com_model_id, 'model') model, "
//				+ "		r.category_id, r.com_model_id , r.img_url "
//				+ "  FROM SELF_MAINTAIN_PARTS r,   "
//				+ "    (SELECT std.*   FROM select_type_detail std, select_type st  "
//				+ "            WHERE st.type_id = std.type_id AND st.type_name = 'SELF_MAINTAIN_PART_CATEGORY') c  "
//				+ " WHERE c.select_id = r.category_id AND self_maintain_part_id IN   "+inClause
//				+ " ORDER BY category, part_spec ";
    	String sql = "WITH sp AS " + 
    			"     (SELECT DISTINCT Regexp_substr (pair,'(\\w*),(\\w+)',1,1,'',1) sm_id, " +
    			"                      Regexp_substr (pair,'(\\w*),(\\w+)',1,1,'',2) part_sys_id " +
    			"        FROM (	SELECT Trim (Regexp_substr ( :STR,'[^;]+',1,Level)) pair " + 
    			"                    FROM Dual " + 
    			"              CONNECT BY Level <= Regexp_count ( :STR, ';') + 1)) " + 
    			"  SELECT c.select_name category, c.ischecked need_return_flag, sp.part_sys_id com_part_sys_id, self_maintain_part_id, " + 
    			"		 mss_util.code2name (r.com_model_id, 'model') model, r.category_id, r.com_model_id, r.img_url, " + 
    			"		 sm_util.calc_sm_part_desc (mss_util.code2name (sp.part_sys_id, 'partname') ,r.self_maintain_part_id)  part_spec,"
    			+ "		self_maintain_part_id||sp.part_sys_id  SM_PART_IDS " + 
    			"	FROM SELF_MAINTAIN_PARTS r, " + 
    			"		 (SELECT std.* " + 
    			"			FROM select_type_detail std, select_type st " + 
    			"		   WHERE st.type_id = std.type_id AND st.type_name = 'SELF_MAINTAIN_PART_CATEGORY') c, " + 
    			"		 sp " + 
    			"   WHERE c.select_id = r.category_id AND r.self_maintain_part_id = sp.sm_id " +
				" UNION ALL " +
				" select mss_util.code2name(cp.pm_part_category_sys_id,'category') category, " +
				"    '0' need_return_flag, cp.com_part_sys_id, null SELF_MAINTAIN_PART_ID, null model, cp.pm_part_category_sys_id category_id, " +
				"    cp.com_model_id, null img_url,  mss_util.code2name(cp.pm_part_category_sys_id,'category')  part_spec, part_sys_id SM_PART_IDS " +
				" from  com_part cp, sp " +
				" where cp.com_part_sys_id=sp.part_sys_id " +
				"    and sp.sm_id is null   " +
    			" ORDER BY category, part_spec " ;
    	Map<String, Object> params = JavaLangUtil.buildMap("STR", pairStr);
    	List<Map<String, Object>> partsInfoList = db.getQueryByNamedParam(sql, params);
//    	if(null!=partsInfoList){
//    		List<String> partSysIdList = ListTool.getList(lstOrderedParts, "PART_SYS_ID");
//    		//change com_part_sys_id for each item in the list of partsInfoList
//    		for(Map<String, Object> partsInfo: partsInfoList){
//    			//find the index of smPartId in smPartIdList, then change COM_PART_SYS_ID
//    			String smPartId = (String) partsInfo.get("SELF_MAINTAIN_PART_ID");
//    			for(int item=0;item<smPartIdList.size();item++)
//    			{
//    				 if(smPartIdList.get(item).equals(smPartId)){
//    					 partsInfo.put("COM_PART_SYS_ID", partSysIdList.get(item));
//    					 break;	
//    				 }
//    			}
//    		}
//    	}
    	
    	for(Map<String, Object> orderedPart: lstOrderedParts)
    	{
    		Map<String, Object> partInfo = ListTool.findMapItem(partsInfoList, 
    			"SM_PART_IDS", orderedPart.get("SELF_MAINTAIN_PART_ID")+""+orderedPart.get("PART_SYS_ID"));
    		if(null!=partInfo){
    			orderedPart.putAll(partInfo);
    		}
    	}
    }
    /**
     * get self maintain order list (part_spec should consider RSPL info)
     * @param db : db handle
     * @param rmaBatchId : order number
     * @return
     * @throws SQLException
     */
    public List<Map<String, Object>> getSelfMaintainOrderList(DBBean db, String rmaBatchId) throws SQLException
    {
    	String sql="SELECT   rd.rma_line_sys_id,\n" +
				"    mss_util.code2name (rd.model_sys_id, 'model') model,part_sys_id com_part_sys_id,\n" +
				"    nvl2(smp.category_id, \n" +
				"        mss_util.get_codename ('SELF_MAINTAIN_PART_CATEGORY', smp.category_id),\n" +
				"        mss_util.code2name(rd.part_sys_id,'part2cate')) category,\n" +
				"    rd.serial_number,\n" +
				"    nvl2(smp.self_maintain_part_id,\n" +
				"        sm_util.calc_sm_part_desc (mss_util.code2name (rd.part_sys_id, 'partname'), smp.self_maintain_part_id),\n" +
				"        mss_util.code2name(rd.part_sys_id,'part2cate') )    part_spec\n" +
				" FROM     RMA_MAIN rm, rma_detail rd, SELF_MAINTAIN_PARTS smp\n" +
				" WHERE        rm.rma_batch_sys_id = rd.rma_batch_sys_id\n" +
				"         AND rd.self_maintain_part_id = smp.self_maintain_part_id(+)\n" +
				"         AND rm.rma_batch_sys_id = :RMA_BATCH_SYS_ID\n" +
				"         AND rd.rma_live = '1'\n" +
				" ORDER BY rd.rma_line_sys_id";
    	Map<String,Object> params = JavaLangUtil.buildMap("RMA_BATCH_SYS_ID", rmaBatchId);
        return db.getQueryByNamedParam(sql, params);
    }

    /**
     * get Video Solution DVR SN and the component type by the component sn
     * @param db
     * @param sn  component sn. For TX.. or RX.., just search rear part
     * @return
     * @throws SQLException
     */
    public Map<String,Object> getVRItemInfo(DBBean db, String sn) throws SQLException
    {
    	String sql ="select veretos_util.getVideoItemInfo(:p_sn , :p_sn ) VIDEO_INFO from dual";
    	Map<String, Object> params = JavaLangUtil.buildMap("p_sn",sn);
    	Object struc = db.queryColumnOfFirstRecord(sql, params, "VIDEO_INFO");
    	Map<String, Object> itemInfo = db.getStructInfo((STRUCT) struc);
    	if(null!=itemInfo) {
    		if(NullTranslator.avoidNull(itemInfo.get("ITEM_NUMBER")).isEmpty())
    			return null;
    		itemInfo.put("MODEL", itemInfo.get("MODEL_NAME"));
    	}
    	return itemInfo;
    	
		/*
		 String copySn = new String(sn);
		 
    	//check from shipping records
    	List<Map<String, Object>> list = getSoldVRItems(db,sn);
    	if(CollectionUtils.isNotEmpty(list)) {
    		list.get(0).put("SYSTEM_SN", sn);
    		return list.get(0);
    	}
    	//for TX or RX, check opposite SN shipping records
    	if(sn.startsWith("TX")||sn.startsWith("RX")) {
    		String otherSn = sn.startsWith("TX")? sn.replace("TX", "RX"):sn.replace("RX", "TX");
    		list = getSoldVRItems(db, otherSn);
        	if(CollectionUtils.isNotEmpty(list)) {
        		String veretosId = sn.startsWith("TX")?MIC_TX_ITEM_ID:MIC_RX_ITEM_ID;
        		String sql = "select default_item_pn com_part_id, ITEM_NAME, VERETOS_ITEM_ID, img_url,ITEM_NAME MODEL, :SN system_sn "
        			+ "from VERETOS_ITEM_CATEGORIES where VERETOS_ITEM_ID=:VERETOS_ID";
        		Map<String, Object> params = JavaLangUtil.buildMap("VERETOS_ID",veretosId,"SN",otherSn);
        		return db.queryFirstRecord(sql, params);
        	}
    	}
    	
		//then check by components from Factory for Video Solution
    	String whereClause = " where component_sn=:SN";
    	if(sn.startsWith("TX")||sn.startsWith("RX")) {
    		sn = sn.substring(1);//take off the first letter
    		whereClause=" where component_sn='T'||:SN or component_sn='R'||:SN ";
    	}
    	
		String sql ="SELECT s.system_sn, s.product_type,"
			+ "	 NVL (veretos_util.convertModelName (product_type), product_type) model,s.component_sn  "
			+ "FROM (SELECT system_sn, veretos_util.calcProductType (product_type, component_sn) product_type,"
			+ "			 component_sn, create_time  "
			+ "        FROM MV_SFCS_VIDEO_SN  "+whereClause
			+ "       ) s  "
			+ "WHERE product_type IS NOT NULL  "
			+ "ORDER BY create_time DESC ";
		Map<String, Object> params = JavaLangUtil.buildMap("SN",sn);
		Map<String, Object> snInfo = db.queryFirstRecord(sql, params);
		if(null!=snInfo) {
			//get GG  by System SN
			String systemSn = NullTranslator.avoidNull(snInfo.get("SYSTEM_SN"));
			String productType = NullTranslator.avoidNull(snInfo.get("PRODUCT_TYPE"));
			sql ="select order_number,  shipping_number "
	    		+ "	 from gs_dw_warranty_details "
	    		+ " where  serial_number =:SN "
	    		+ " order by decode(site,'GTK',0,'Getac',1,2) desc";
	    	params = JavaLangUtil.buildMap("SN",systemSn);
	    	list= db.getQueryByNamedParam(sql, params);
	    	if(CollectionUtils.isEmpty(list))
	    		return null;
	    	String ggNums = "'"+StringUtils.join(ListTool.getList(list, "SHIPPING_NUMBER"),"','")+"'";
	    	
	    	//query item info by GG and product type
	    	sql =   "SELECT   max(item_number) com_part_id, s.item.left_value ITEM_NAME, "
	    		+ "			s.item.right_value VERETOS_ITEM_ID, vic.img_url  "
		    	+ " FROM (SELECT l.item_number, l.item_description, "
		    	+ "		veretos_util.calcVRItemName (l.item_number, l.item_description) item  "
		    	+ "   FROM GS_DW_SHIPPING_LINES l  "
		    	+ "     WHERE SHIPPING_NUMBER in ("+ggNums+") ) s, VERETOS_ITEM_CATEGORIES vic  "
		    	+ "   WHERE s.item.left_value IS NOT NULL AND s.item.right_value = vic.veretos_item_id  ";
	    	if(StringUtils.isNotEmpty(productType))
				sql+=" AND vic.SFCS_PRODUCT_TYPE='"+productType+"'";
    		sql	+= " GROUP BY s.item.left_value,s.item.right_value,vic.img_url   "
    			+ " ORDER BY item_name   ";
    		list = db.getQueryByNamedParam(sql, null);
    		if(CollectionUtils.isEmpty(list))
    			return null;
    		snInfo.put("COM_PART_ID", list.get(0).get("COM_PART_ID"));
    		snInfo.put("ITEM_NAME", list.get(0).get("ITEM_NAME"));
    		snInfo.put("VERETOS_ITEM_ID", list.get(0).get("VERETOS_ITEM_ID"));
    		snInfo.put("IMG_URL", list.get(0).get("IMG_URL"));
		}else{
			//check from WARRANTY_SPECIAL_INFO records
	    	List<Map<String, Object>> specialVRItemList = getSpecialVRItems(db,copySn);
	    	if(CollectionUtils.isNotEmpty(specialVRItemList)) {
	    		specialVRItemList.get(0).put("SYSTEM_SN", copySn);
	    		return specialVRItemList.get(0);
	    	}
		}
		return snInfo;
		*/
    }
    
 
    /**
     * split MIC item into RX/TX or change to 
     * @param componentSn
     * @param itemList
     * @throws SQLException 
     * @created on Oct 17, 2018
     */
    private  List<Map<String,Object>> splitMICItem(DBBean db, String componentSn, List<Map<String,Object>> itemList) throws SQLException {

    	if(null==itemList)
    		return null;
    	String sqlCondition  ;
    	for(Map<String, Object> item:itemList) {
    		if(MIC_KIT_ITEM_ID.equals(item.get("VERETOS_ITEM_ID"))) {
    			//split it or change to Transmitter or Charger
    			if(componentSn.startsWith("TX")) {
    				//change to Transmitter
    				sqlCondition = "('"+MIC_TX_ITEM_ID+"')";
    			}
    			else if(componentSn.startsWith("RX")) {
    				//change to Charger
    				sqlCondition = "('"+MIC_RX_ITEM_ID+"')";
    			}
    			else {
    				//split into 2 lines 
    				sqlCondition = "('"+MIC_TX_ITEM_ID+"','"+MIC_RX_ITEM_ID+"')";
    			}
    			String sql = "select default_item_pn ITEM_NUMBER, ITEM_NAME,  VERETOS_ITEM_ID,  img_url" + 
    				" from     VERETOS_ITEM_CATEGORIES " + 
    				" where    VERETOS_ITEM_ID IN "+sqlCondition+" ORDER BY VERETOS_ITEM_ID";
    			List<Map<String, Object>> newList = db.getQueryByNamedParam(sql, null);
    			itemList.remove(item);
    			itemList.addAll(newList);
    			break;
    		}
    	}
    	return itemList;
    }
    
    //calc normal sold VR items for (Europe VR)
    public  Map<String,Object>  getSoldVRItems(DBBean db, String sn) throws SQLException
    {
    	//get order number and dvr pn by SN
    	String sql ="select veretos_util.getSoldVideoItem(:p_sn ) VIDEO_INFO from dual";
    	Map<String, Object> params = JavaLangUtil.buildMap("p_sn",sn);
    	Object struc = db.queryColumnOfFirstRecord(sql, params, "VIDEO_INFO");
    	Map<String, Object> itemInfo = db.getStructInfo((STRUCT) struc);
    	if(NullTranslator.avoidNull(itemInfo.get("ITEM_NUMBER")).isEmpty())
    		return null;
    	else
    		return itemInfo;
    	/*
    	String sql = "SELECT item_number com_part_id, s.item.left_value ITEM_NAME, s.item.right_value VERETOS_ITEM_ID, vic.img_url,s.item.left_value model  "
    		+ " FROM (SELECT d.item_number, d.item_description, veretos_util.calcVRItemName (d.item_number, d.item_description) item, site  "
    		+ "   FROM gs_dw_warranty_details d  "
    		+ "     WHERE d.serial_number = :SN) s, VERETOS_ITEM_CATEGORIES vic  "
    		+ "   WHERE s.item.left_value IS NOT NULL  "
    		+ "   AND s.item.right_value = vic.veretos_item_id  "
    		+ "ORDER BY item_name, DECODE (site,  'GTK', 0,  'Getac', 1,  2) DESC ";
    	Map<String, Object> params = JavaLangUtil.buildMap("SN",sn);
    	List<Map<String, Object>> list = db.getQueryByNamedParam(sql, params);
    	return list;
    	*/
    }
    
    
    /**
     * get sold veretos item list by the dvr serial number
     * @param db : db bean
     * @param sn : DVR serial number o
     * @param productType: acc/component name: ACAM,BCAM, MIC, CD-D50
     * @return item list if productType is empty, or only the designated accessory
     * @throws SQLException
     */
	public List<Map<String,Object>> getSoldVRItems(DBBean db, String sn, String productType, String componentSn) throws SQLException
	{
		final String DVR_ID="VI0000001";
    	//get order number and dvr pn by SN
    	String sql ="select order_number, item_number, shipping_number,veretos_util.calcVRItemName (item_number, item_description).right_value video_item_id"
    		+ "	 from gs_dw_warranty_details "
    		+ " where  serial_number =:SN "
    		+ " order by decode(site,'GTK',0,'Getac',1,2) desc";
    	Map<String, Object> params = JavaLangUtil.buildMap("SN",sn);
    	List<Map<String, Object>> list = db.getQueryByNamedParam(sql, params);
    	if(CollectionUtils.isEmpty(list))
    		return null;
    	//get all order numbers
    	StringBuilder sbGGs=new StringBuilder();
    	for(Map<String, Object> map:list)
    	{
			//noinspection StringConcatenationInsideStringBufferAppend
			sbGGs.append((sbGGs.length()>0?",'":"'")+map.get("SHIPPING_NUMBER")+"'");
    	}
    	//check if it is a GUSA Video Kit
		final String VIDEO_PN_PREFIX=new ConfigSet().getConfig("VIDEO_PN_PREFIX");
		String pattern = "^"+VIDEO_PN_PREFIX+"\\w{4}G";
    	for(Map<String, Object> map:list){
	    	String orderNumber = map.get("ORDER_NUMBER").toString();
	    	String pn  = NullTranslator.avoidNull(map.get("ITEM_NUMBER"));
	    	String videoItemId= NullTranslator.avoidNull(map.get("VIDEO_ITEM_ID"));
	    	if(JavaLangUtil.containsRegEx(pn, pattern, true)) //  pn.startsWith("52658688G"))
	    	{
	    		//veretos kit, it is creatd by gusa, so we  use gusa work order to get kit list
	    		sql="SELECT component_pn ITEM_NUMBER, s.item.left_value ITEM_NAME, s.item.right_value VERETOS_ITEM_ID, vic.img_url  "
					+ " FROM (SELECT veretos_util.calcVRItemName (wo.component_pn, wo.comp_desc) item, wo.*  "
					+ "   FROM   "
					+ "    (SELECT DISTINCT e.segment1 component_pn, e.description comp_desc  "
					+ "     	FROM wip.msa_wip_header@mtc_new_erp a, wip.msa_wip_fg_lines@mtc_new_erp b,  "
					+ "       mtl_system_items@mtc_new_erp c, wip.msa_wip_pn_lines@mtc_new_erp d,  "
					+ "       mtl_system_items@mtc_new_erp e  "
					+ "       WHERE  a.wip_entity_id = b.wip_entity_id  "
					+ "       AND b.primary_item_id = c.inventory_item_id  "
					+ "       AND b.organization_id = c.organization_id  "
					+ "       AND a.wip_entity_id = d.wip_entity_id  "
					+ "       AND d.inventory_item_id = e.inventory_item_id  "
					+ "       AND d.organization_id = e.organization_id  "
					+ "       AND b.attribute2 = 'Assembly'  "
					+ "       AND c.organization_id = 1061  " //gusa only
					+ "       AND c.segment1 = :KIT_PN  "
					+ "       AND :ORDER_NUMBER = a.attribute1) wo  "
					+ "    ) s,   VERETOS_ITEM_CATEGORIES vic  "
					+ "	where s.item.right_value = vic.VERETOS_ITEM_ID "
					+ (StringUtils.isEmpty(productType)?"":" AND vic.SFCS_PRODUCT_TYPE='"+productType+"'")
					+ "	ORDER BY item_name ";
	    		params = JavaLangUtil.buildMap("KIT_PN",pn,"ORDER_NUMBER",orderNumber);
	    		list= db.getQueryByNamedParam(sql, params);
	    		if(CollectionUtils.isNotEmpty(list))
	        		return splitMICItem(db, componentSn, list);
	    	}
	    	
	    	//get shipped lines by order number
	    	sql =   "SELECT   max(item_number) ITEM_NUMBER, s.item.left_value ITEM_NAME, "
	    		+ "			s.item.right_value VERETOS_ITEM_ID, vic.img_url  "
		    	+ " FROM (SELECT l.item_number, l.item_description, "
		    	+ "		veretos_util.calcVRItemName (l.item_number, l.item_description) item  "
		    	+ "   FROM GS_DW_SHIPPING_LINES l  "
		    	+ "     WHERE SHIPPING_NUMBER in ("+ sbGGs +") ) s, VERETOS_ITEM_CATEGORIES vic  "
		    	+ "   WHERE s.item.left_value IS NOT NULL AND s.item.right_value = vic.veretos_item_id  ";
	    	params = null;
	    	if(StringUtils.isNotEmpty(productType))
				sql+=" AND vic.SFCS_PRODUCT_TYPE='"+productType+"'";
	    	else if(!DVR_ID.equals(videoItemId)) {
	    		//we only show all items when search by DVR SN
	    		sql = "SELECT item_number, s.item.left_value ITEM_NAME, s.item.right_value VERETOS_ITEM_ID, vic.img_url  "
	    			+ " FROM (SELECT d.item_number, d.item_description, veretos_util.calcVRItemName (d.item_number,d.item_description) item  "
	    			+ "   FROM gs_dw_warranty_details d  "
	    			+ "     WHERE d.serial_number =:SN AND ORDER_NUMBER=:ORDER_NUMBER) s, VERETOS_ITEM_CATEGORIES vic  "
	    			+ "   WHERE s.item.left_value IS NOT NULL AND s.item.right_value = vic.veretos_item_id  "
	    			+ " ORDER BY item_name ";
	    		params = JavaLangUtil.buildMap("SN",sn,"ORDER_NUMBER",orderNumber);
	    	}
	    	if(null==params)
	    		sql	+= " GROUP BY s.item.left_value,s.item.right_value,vic.img_url   "
	    			+ " ORDER BY item_name   ";
	    	list= db.getQueryByNamedParam(sql, params);
	    	if(!CollectionUtils.isEmpty(list)){
	    		return splitMICItem(db, componentSn, list);
	    	}
		}
    	return null;
	}
	
	
	/**
	 * get upgrade option list by model name
	 * @param db
	 * @param modelName : model name
	 * @return null if no upgrade option available
	 * @throws SQLException
	 */
	public List<Map<String,Object>> getUpgradeOptionList(DBBean db, String modelName, String groId, String currencyId) 
		throws SQLException
	{
		String sql ="SELECT upgrade_item, price, upgrade_item||'-'||price||'-'||UPGRADE_ID price_id, UPGRADE_ID  "
			+ " FROM GUSA_UPGRADE_PRICE  "
			+ "   WHERE model =   :MODEL_NAME AND status='1' AND gro_id=:GRO_ID and currency_id=:CURRENCY_ID "
			+ "ORDER BY upgrade_item ";
		Map<String, Object> params = JavaLangUtil.buildMap("MODEL_NAME",modelName.toUpperCase(),
			"GRO_ID",groId,"CURRENCY_ID",currencyId);
		List<Map<String, Object>> list = db.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isNotEmpty(list))
			return list;
		
		sql ="SELECT upgrade_item, price, upgrade_item||'-'||price||'-'||UPGRADE_ID price_id, UPGRADE_ID  "
			+ " FROM GUSA_UPGRADE_PRICE  "
			+ "  WHERE model=SUBSTR(:MODEL_NAME, 1, 4) AND status='1'  AND gro_id=:GRO_ID and currency_id=:CURRENCY_ID"
			+ " ORDER BY upgrade_item ";
		return db.getQueryByNamedParam(sql, params);
	}
	
	/**
	 * get GRO ID by customer ship to country
	 * @param db
	 * @param country
	 * @return gro id if found
	 * @throws SQLException
	 */
	public String getGroIdbyCountry(DBBean db, String country) throws SQLException
	{
		String sql = "SELECT tl.gro_org_id  "
			+ "  FROM TPM_RMA_SETUP_EXTRA trse, v_tpm_list tl  "
			+ " WHERE trse.com_sys_id = tl.tpm_org_id AND rma_service_type_id IS NULL   "
			+ " AND trse.country = :COUNTRY  "
			+ " order by nvl(rma_service_type_id,'0') ";
		Map<String, Object> params = JavaLangUtil.buildMap("COUNTRY",country);
		Object groId = db.queryColumnOfFirstRecord(sql, params, "GRO_ORG_ID");
		if(null==groId)
			return null;
		return groId.toString();
	}
	/**
	 *  get problem list with price by primary faulty and product pn
	 * @param db
	 * @param primaryFault: can be null, if null it get all the problme list
	 * @param pn
	 * @return
	 * @throws SQLException
	 */
	public List<Map<String,Object>> getProblemList(DBBean db, String primaryFault, String pn, String groId) throws SQLException
	{
		//get price_type by PN
		String sql = "select rma_util.get_oow_price_type(:PN, :GRO_ID) price_type from dual";
		Map<String, Object> params = JavaLangUtil.buildMap(  "PN",pn, "GRO_ID",groId );
		String priceType = NullTranslator.avoidNull(db.queryColumnOfFirstRecord(sql, params, "PRICE_TYPE"));
		if(priceType.isEmpty())
			return null;
		

		//query problem list
		String sqlCondition = "";
		params = JavaLangUtil.buildMap("PN",pn, "GRO_ID",groId,"PRICE_TYPE",priceType);
		if(StringUtils.isNotEmpty(primaryFault)) {
			sqlCondition=" AND rp.primary_fault_category_id = :PRIMARY_FAULT_CATEGORY_ID ";
			params.put("PRIMARY_FAULT_CATEGORY_ID",primaryFault);
		}

		if(!"Dock".equalsIgnoreCase(priceType) && StringUtils.isEmpty(primaryFault)){
			// it is laptop or tablet, don't show dock
			sqlCondition = sqlCondition + " AND rp.primary_fault_category_id !='dock' ";
		}

		sql = "SELECT mss_util.get_codename ('RMA_SYMPTOM', rp.symptom_code) symptom,   rpp.price, rp.symptom_code,    "
			+ "    rpp.problem_price_id   , rpp.currency_id, mss_util.get_codename('currency', rpp.currency_id) currency_name  "
			+ " FROM  RMA_PROBLEM_PRICE_LIST rpp,RMA_PROBLEM_LIST rp,  com_part cp    "
			+ "   WHERE  rp.product_type =  :PRICE_TYPE "
			+ "    AND rpp.problem_id = rp.problem_id     "
			+ "        AND cp.com_part_id = :PN    "
			+ "        AND rpp.gro_id=:GRO_ID  "
			+ sqlCondition
			+ " ORDER BY symptom , currency_name ";
		return db.getQueryByNamedParam(sql, params);
	}
	
	/**
	 * get gusa oow quote price by price_book_id
	 * @param db
	 * @param symptomCode : symptom code (SM001)
	 * @return price
	 * @throws SQLException
	 */
	public Map<String,Object> getOOWPriceItem(DBBean db, String symptomCode, String pn, String groId, String currencyId) throws SQLException
	{
		//get price_type by PN
		String sql = "select rma_util.get_oow_price_type(:PN, :GRO_ID) price_type from dual";
		Map<String, Object> params = JavaLangUtil.buildMap(  "PN",pn, "GRO_ID",groId );
		String priceType = NullTranslator.avoidNull(db.queryColumnOfFirstRecord(sql, params, "PRICE_TYPE"));
		if(priceType.isEmpty())
			return null;
		
		//get price item
		sql = "SELECT   rpp.price,   rpp.problem_price_id,  "
			+ "     rpp.currency_id, mss_util.get_codename ('currency', rpp.currency_id) currency_name  "
			+ " FROM RMA_PROBLEM_PRICE_LIST rpp, RMA_PROBLEM_LIST rp,  com_part cp  "
			+ " WHERE   rp.product_type = :PRICE_TYPE    "
			+ "     AND rpp.problem_id = rp.problem_id  "
			+ "     AND cp.com_part_id = :PN  "
			+ "     AND rpp.gro_id = :GRO_ID  "
			+ "     AND rp.symptom_code = :SYMPTOM_CODE  "
			+ "     AND rpp.currency_id=:CURRENCY_ID ";		 
		params = JavaLangUtil.buildMap("SYMPTOM_CODE",symptomCode,
			"PN",pn, "GRO_ID",groId, "CURRENCY_ID", currencyId,"PRICE_TYPE",priceType);
		return db.queryFirstRecord(sql, params);
	}

	/**
	 * check if the customer is PO customer or not
	 * @param com_sys_id: customer id
	 * @return true means PO Customer, else false
	 * @throws SQLException 
	 */
	public boolean isPOCustomer(String com_sys_id, DBBean db) throws SQLException
	{
//		String sql = "select org_type, nvl(is_major_account,'N') is_major_account"
//			+ "  from organization where org_id=:ORG_ID";
		String sql = "select org_util.isPoCustomer(:ORG_ID) is_major_account from dual";
		Map<String, Object> param = JavaLangUtil.buildMap("ORG_ID",com_sys_id);
		List<Map<String, Object>> list = db.getQueryByNamedParam(sql, param);
		return "Y".equalsIgnoreCase(NullTranslator.avoidNull(list.get(0).get("IS_MAJOR_ACCOUNT")));
//		Map<String, Object> itemMap = 
//			InitFormUtilBean.getSelectTypeItem(db, "GUSA_ENTERPIRSE_CUSTOMERS", com_sys_id, null);
//		return itemMap!=null;
	}

	/**
	 * get customer self maintain parts stock list (with Receive Qty and Use qty)
	 * @param db
	 * @param modelId
	 * @param sn
	 * @param com_sys_id
	 * @return
	 * @throws SQLException 
	 */
	public List<Map<String, Object>> getSelfMaintainStockList(DBBean db, String modelId, boolean isBatOOW, String com_sys_id)
		throws SQLException
	{
		//boolean isBatOOW=isOOWBattery(db,sn);

		String sql = "SELECT mss_util.code2name (p.com_model_id, 'model') model,  "
			+ "   mss_util.get_codename ('SELF_MAINTAIN_PART_CATEGORY', p.category_id) category,  "
			+ "		sm_util.calc_sm_part_desc (mss_util.code2name (t.com_part_sys_id, 'partname') ,p.self_maintain_part_id) part_spec, "
			+ "     p.img_url,p.self_maintain_part_id,   "
			+ "         SUM (GREATEST (t.delta_qty, 0)) TOTAL_RECEIVED_QTY,  "
			+ "   SUM (LEAST (t.delta_qty, 0)) total_use_qty, SUM (t.delta_qty) stock_qty   "
			+ " FROM sm_stock_transactions t, SELF_MAINTAIN_PARTS p  "
			+ "   WHERE p.self_maintain_part_id = t.self_maintain_part_id AND t.customer_org_id = :CUSTOMER_ID  ";
		if(modelId!=null)
			sql +=" AND p.com_model_id='"+modelId+"' ";
		if(isBatOOW)
    		sql+=" AND p.category_id<>'"+BATTERY_CATEGORY_ID+"'";	
		sql+= " GROUP BY p.com_model_id, p.category_id, p.part_spec, p.img_url, p.self_maintain_part_id, t.com_part_sys_id  "
			+ " ORDER BY model, category, part_spec ";
		
		Map<String, ?> params=JavaLangUtil.buildMap("CUSTOMER_ID",com_sys_id);
		return db.getQueryByNamedParam(sql, params);
	}
	
	/**
	 * check if the parts is high value part
	 * @param db
	 * @param smPartId
	 * @return
	 * @throws SQLException
	 */
	public boolean isHighValuePart(DBBean db, String smPartId) throws SQLException
	{
		String sql = "SELECT std.ischecked  "
			+ "  FROM SELF_MAINTAIN_PARTS smp,   "
			+ "  (SELECT std.ischecked ,std.select_id  "
			+ "       FROM select_type_detail std, select_type st  "
			+ "      WHERE st.type_id = std.type_id AND type_name = 'SELF_MAINTAIN_PART_CATEGORY') std  "
			+ " WHERE smp.category_id = std.select_id  "
			+ "    AND smp.SELF_MAINTAIN_PART_ID=:SM_PART_ID  ";
		Map<String, ?> params = JavaLangUtil.buildMap("SM_PART_ID", smPartId);
		List<Map<String, Object>> list = db.getQueryByNamedParam(sql, params);
		if(list==null)
			return true;
		return "1".equals(list.get(0).get("ISCHECKED"));
	}
	
	/**
	 * check if a part can be used against a SN.
	 *  case 1: no parts used, then always allowed
	 *  case 2: one high part used, and this part is low value part, it is allowed
	 *  case 3: one low value part used , then this part is always allowed
	 *  all other cases are not allowed
	 * @param db
	 * @param sn : unit sn
	 * @param comSysId
	 * @param smPartId : part id
	 * @return error message if this part can't be used. else return null
	 * @throws SQLException 
	 */
	public String canUsePart(DBBean db, String sn, String customerSysId, String smPartId) throws SQLException
	{
		final String SELF_MAINTAIN_REPLENISH_DAYS = new ConfigSet().getConfig("SELF_MAINTAIN_REPLENISH_DAYS");
		String sql ="SELECT nvl(SUM (DECODE (std.ischecked, '1', 1, 0)),0) ttl_high_usage, COUNT (*) ttl_usage  "
			+ "  FROM sm_stock_transactions sst, SELF_MAINTAIN_PARTS smp,  "
			+ "    (SELECT std.*  "
			+ "    FROM select_type_detail std, select_type st  "
			+ "   WHERE st.type_id = std.type_id AND type_name = 'SELF_MAINTAIN_PART_CATEGORY') std  "
			+ " WHERE    smp.category_id = std.select_id  "
			+ "    AND smp.SELF_MAINTAIN_PART_ID = sst.SELF_MAINTAIN_PART_ID  "
			+ "    AND CAST (sst.create_date AS DATE) > SYSDATE -   "+SELF_MAINTAIN_REPLENISH_DAYS
			+ "		AND sst.customer_org_id=:CUSTOMER_ID "
			+ "    AND sst.SN =:SN";
		Map<String, ?> params = JavaLangUtil.buildMap("CUSTOMER_ID", customerSysId,
			"SN",sn);
		List<Map<String, Object>> list = db.getQueryByNamedParam(sql, params );
		int ttlHighUsage= ((Number)list.get(0).get("TTL_HIGH_USAGE")).intValue();
		int ttlUsage= ((Number)list.get(0).get("TTL_USAGE")).intValue();
		if(ttlUsage>=2)
			return "Cannot use more part  since "+ttlUsage+" parts were used against this SN:"+sn;
		if(ttlHighUsage>=1 ){
			if(isHighValuePart(db, smPartId))
				return "Cannot use more than 2 high value parts against this SN:"+sn;
		}
		return null;
	}

	/**
	 * get currency List by customer country
	 * @param country : country
	 * @return currency List if available
	 * @throws SQLException 
	 */
	public List<LabelValueBean> getCurrencyListByCountry(DBBean db,String country, String customerOrgId) throws SQLException
	{
		String sql = "select country from GRO_COUNTRY_CURRENCY_MAP gccm where country=:COUNTRY and currency_id is null";
		Map<String, ?> params = JavaLangUtil.buildMap("COUNTRY",country);
		Map<String, Object> rec = db.queryFirstRecord(sql, params);
		if(rec!=null) {
			// normal country covers all currencies (USA,CANADA)
			sql = "SELECT DISTINCT currency_id, mss_util.get_codename ('currency', rpp.currency_id) currency_name  "
				+ " FROM RMA_PROBLEM_PRICE_LIST rpp  "
				+ "   WHERE gro_id IN (SELECT tl.gro_org_id  "
				+ "       FROM TPM_RMA_SETUP_EXTRA trse, v_tpm_list tl  "
				+ "      WHERE trse.com_sys_id = tl.tpm_org_id AND rma_service_type_id IS NULL   "
				+ "                     AND trse.country = :COUNTRY)  "
				+ "ORDER BY currency_name ";			
		}
		else {
			String spcialCustCur = NullTranslator.avoidNull(new ConfigSet().getConfig("SPECIAL_CUSTOMER_CURRENCY"));
			if(StringUtils.isNotEmpty(customerOrgId) && spcialCustCur.contains(customerOrgId)) {
				//check special customers currency 
				sql = "SELECT   regexp_substr(cc,'\\w+\\-(\\w+)',1,1,'',1)  currency_id,\r\n" + 
						" mss_util.get_codename ('currency', regexp_substr(cc,'\\w+\\-(\\w+)',1,1,'',1) ) currency_name\r\n" + 
						" FROM  (\r\n" + 
						"      SELECT trim(regexp_substr(:SCC, '[^,]+', 1, LEVEL)) cc \r\n" + 
						"            FROM dual\r\n" + 
						"            CONNECT BY LEVEL <=  LENGTH(:SCC)- LENGTH(REPLACE(:SCC, ',', ''))+ 1\r\n" + 
						") where cc like :CUSTOMER_ID ||'%'";
				params = JavaLangUtil.buildMap("SCC",spcialCustCur,
						"CUSTOMER_ID",customerOrgId);
			}
			else {
				//restricted country (EMEA countries)
				sql= "select currency_id, mss_util.get_codename ('currency', currency_id) currency_name    "
					+ " from (  "
					+ "SELECT DISTINCT currency_id    "
					+ " FROM RMA_PROBLEM_PRICE_LIST rpp    "
					+ "   WHERE gro_id IN (SELECT tl.gro_org_id    "
					+ "       FROM TPM_RMA_SETUP_EXTRA trse, v_tpm_list tl    "
					+ "      WHERE trse.com_sys_id = tl.tpm_org_id AND rma_service_type_id IS NULL     "
					+ "                     AND trse.country = :COUNTRY)    "
					+ "intersect  "
					+ "select currency_id from GRO_COUNTRY_CURRENCY_MAP gccm where country=:COUNTRY  "
					+ ")  "
					+ "ORDER BY currency_name ";
			}
		}
		List<Map<String, Object>> listData = db.getQueryByNamedParam(sql, params );
		return ListTool.convert2LabelValueList(listData, "CURRENCY_NAME","CURRENCY_ID",  false);
	}

	/**
	 * get RMA GRO
	 * @param db
	 * @param rmaId : rma id
	 * @return gro id if found
	 * @throws SQLException
	 * @throws MSSException
	 */
	public String getRMAGroId(DBBean db, String rmaId) throws SQLException, MSSException
	{
		Map<String, Object> addr = getRMAShippingAddress(rmaId,db, AddressType.ORG_SHIPPING_ADDRESS);
		if(null==addr)
			throw new MSSException("Unable to find RMA Shipping Address");
        return new RMAQueryBean().getGroIdbyCountry(db,(String)addr.get("COUNTRY"));
	}
	
	/**
	 * Crom.lai add 2018/06/15 14:01
	 * Check if the user returns the bad device to the Getac service team team
	 * @param oDB
	 * @param sn : User input SERIAL NUMBER
	 * @return
	 * @throws SQLException
	 */
	public List<Map<String,Object>> checkIsReturnBadDevice(DBBean oDB,String sn) throws SQLException{
		String sql = "SELECT RD.RMA_LINE_SYS_ID, RD.SERIAL_NUMBER, DD.SHIPPED_SN "
				+ "     FROM RMA_DETAIL RD, RECEIVE_CONFIRM_DETAIL RCD, DELIVERY_DETAIL DD "
				+ "    WHERE RD.RMA_LINE_SYS_ID = DD.RMA_LINE_SYS_ID "
				+ "      AND RD.RMA_LINE_SYS_ID = RCD.RMA_LINE_SYS_ID(+) "
				+ "      AND RCD.RMA_LINE_SYS_ID IS NULL "
				+ "      AND (RD.SERIAL_NUMBER = :SERIAL_NUMBER OR DD.SHIPPED_SN = :SHIPPED_SN) "
				+ "      AND RD.RMA_LIVE = '1'";
		//SERIAL_NUMBER => The serial number used by the user to apply for RMA.
		//SHIPPED_SN    => The Getac service team sends good device to customer.
		Map<String, Object> params = JavaLangUtil.buildMap("SERIAL_NUMBER",sn,"SHIPPED_SN",sn);
		//If the set is not empty,This indicates that the customer has a bad device that was not sent to the getac service center.
		//Otherwise the user can continue to apply for RMA 
        return oDB.getQueryByNamedParam(sql, params);
	}
	
    //calc special sold VR items for (Europe VR)
//    private List<Map<String,Object>> getSpecialVRItems(DBBean oDB,String sn) throws SQLException 
//    {
//    	String sql = "SELECT item_number        com_part_id, "
//    			+ "          s.item.left_value  ITEM_NAME, s.item.right_value VERETOS_ITEM_ID, "
//    			+ "          vic.img_url, s.item.left_value  model "
//    			+ "    FROM  (SELECT wsi.pn item_number, "
//    			+ "                  cp.com_part_desc item_description, veretos_util.calcVRItemName(wsi.pn, cp.com_part_desc) item, 'GTK' as site "
//    			+ "             FROM WARRANTY_SPECIAL_INFO wsi, com_part cp"
//    			+ "            WHERE wsi.pn = cp.com_part_id "
//    			+ "              and wsi.sn = :SN "
//    			+ "              and ENABLED_STATUS = 1) s, "
//    			+ "          VERETOS_ITEM_CATEGORIES vic "
//    			+ "    WHERE s.item.left_value IS NOT NULL "
//    			+ "      AND s.item.right_value = vic.veretos_item_id "
//    			+ " ORDER BY item_name, DECODE(site, 'GTK', 0, 'Getac', 1, 2) DESC ";
//    	Map<String, Object> params = JavaLangUtil.buildMap("SN",sn);
//    	List<Map<String, Object>> list = oDB.getQueryByNamedParam(sql, params);
//    	return list;
//    }
	
    /**
     * get GroId By DepotSysId
     * @param depotSysId
     * @return
     * @throws SQLException 
     */
	@SuppressWarnings("unused")
    public String getGroIdByDepotSysId(DBBean oDB,String depotSysId) throws SQLException{
    	String sql = " SELECT GRO_ORG_ID FROM V_TPM_LIST WHERE TPM_ORG_ID = :TPM_ORG_ID ";
    	Map<String, Object> params = JavaLangUtil.buildMap("TPM_ORG_ID",depotSysId);
    	List<Map<String, Object>> list = oDB.getQueryByNamedParam(sql, params);
    	if(CollectionUtils.isEmpty(list)){
    		return null;
    	}
    	return NullTranslator.avoidNull(list.get(0).get("GRO_ORG_ID"));
    }
    
    /**
     * Get models that EMEA and GUSA customers can display
     * @param oDB
     * @param groId
     * @return
     * @throws SQLException 
     */
	@SuppressWarnings("unused")
	public List<String> getSMCategoryByGroId(DBBean oDB, String groId) throws SQLException {
		List<String> categoryList = new ArrayList<>();
		String sql = " SELECT CATEGORY_ID FROM  GRO_SM_CATEGORIES where GRO_ID= :GRO_ID and status='1' ";
		Map<String, Object> params = JavaLangUtil.buildMap("GRO_ID", groId);
		List<Map<String, Object>> list = oDB.getQueryByNamedParam(sql, params);
		if (CollectionUtils.isEmpty(list)) {
			return null;
		} else {
			for (Map<String, Object> map : list) {
				categoryList.add(NullTranslator.avoidNull(map.get("CATEGORY_ID")));
			}
		}
		return categoryList;
	}
	
	/**
	 * query rma detail by rma line 
	 * @param db
	 * @param rmaLineId
	 * @return map of rma detail
	 * @throws SQLException
	 */
	public Map<String,Object> getRMADetail(DBBean db, String rmaLineId) throws SQLException{
		final  String RMA_DETAIL_SQL_BASE = "SELECT rd.rma_line_sys_id, mss_util.get_forwarder (rm.customer_sys_id) customer_name, "
			+ "	rm.customer_sys_id, tat.cal_pending_date(rd.rma_line_sys_id,rd.rma_status) rma_pending_date, "
			+ "		mss_util.get_forwarder (rm.depot_sys_id) tpm_name, rm.depot_sys_id,  "
			+ "		mss_util.GET_RMA_WARRANTY(rd.rma_line_sys_id) rma_warranty,"
			+ "		mss_util.GET_RMA_WARRANTY_ID(rd.rma_line_sys_id) rma_warranty_id,"
			+ "		rd.serial_number apply_sn, rd.part_sys_id apply_part_sys_id,  "
			+ "     mss_util.code2name (rd.model_sys_id, 'MODEL') apply_model_name, rd.model_sys_id apply_model_id, "
			+ "     mss_util.code2name (rd.part_sys_id, 'PARTNUMBER') apply_pn, rm.apply_date,"
			+ "		rcd.sn receive_sn,  rcd.com_part_sys_id receive_part_sys_id, "
			+ "		mss_util.code2name (rcd.model_sys_id, 'MODEL') receive_model_name,  "
			+ "     mss_util.code2name (rcd.com_part_sys_id, 'PARTNUMBER') receive_pn, rcd.confirm_date receive_date,  "
			+ "     rd.leg_thr_begin_time ship_date, rd.approve_date, MSS_UTIL.get_codename('rma life',rd.rma_live) rma_live,"
			+ "     mss_util.get_codename ('status', rd.rma_status) rma_status, tat.calc_rma_tat (rd.rma_line_sys_id) tat,"
			+ "		rd.rma_status rma_status_id,rd.rma_live rma_live_id,common_util.get_map_value('VW_RMA_STATUS',rd.rma_status) VW_RMA_STATUS, "
			+ "		 mss_util.GET_SYM_FULL_INFO(rd.rma_line_sys_id) rma_symptom, rr.COMMENTS, rr.INTERNAL_REM,"
			+ "		mss_util.get_emp_name(rr.engineer) engineer_name, rd.ship_by,nvl(rcd.req_type, rd.req_type) req_type, "
			+ "		rd.APPLY_QTY, rcd.ACTUAL_QTY receive_qty, oas.*, "
			+ "		oab.ADDRL1 bill_ADDRL1,oab.ADDRL2 bill_ADDRL2,oab.CITY bill_CITY,oab.COUNTY bill_COUNTY,"
			+ "		oab.PROVINCE bill_PROVINCE,oab.STATE bill_STATE,oab.COUNTRY bill_COUNTRY,oab.POSTCODE bill_POSTCODE,"
			+ "		oab.FAX bill_FAX,oab.TELEPHONE bill_TELEPHONE,oab.CONTACT_FIRNAME bill_CONTACT_FIRNAME,"
			+ "		oab.CONTACT_SURNAME bill_CONTACT_SURNAME,"
			+ "		oab.CELL_PHONE bill_CELL_PHONE,oab.E_MAIL bill_E_MAIL,oab.OE_ADDR_ID bill_OE_ADDR_ID,"
			+ "		oab.PAYMENT_TERM bill_PAYMENT_TERM,oab.COMPANY_NAME bill_COMPANY_NAME,"
			+ "		uer.SYMPTOM_CODE error_code, mss_util.get_multi_error_code_desc(uer.symptom_code) error_code_desc,"
			+ "		rr.REPAIR_REC_SYS_ID, rr.REPAIR_ACTION,rd.leg_two_num, rd.leg_thr_num, rd.leg_one_num,"
			+ "		rd.LEG_TWO_BEGIN_TIME, rd.LEG_TWO_END_TIME, rd.LEG_THR_BEGIN_TIME, rd.LEG_THR_END_TIME,"
			+ "		rd.LEG_ONE_BEGIN_TIME, rd.LEG_ONE_END_TIME,"
			+ "		mss_util.get_forwarder(rd.LEG_ONE_COM) LEG_ONE_COM,mss_util.get_forwarder(rd.LEG_TWO_COM) LEG_TWO_COM,"
			+ "		mss_util.get_forwarder(rd.LEG_THR_COM) LEG_THR_COM," 
			+ "     mss_util.get_codename ('GENERAL_CATEGORY', nvl(rcd.receiving_type, rd.return_by)) rma_group,  "
			+ "     mss_util.get_codename ('Service Type', nvl(rcd.req_type, rd.req_type)) rma_type, rcd.receiving_remark,"
			+ "     mss_util.translate_category (rr.root_cause, 'ROOT_CAUSE', 'en') root_cause, rr.system_bios_received,"
			+ "     rr.system_bios_repaired, rr.kb_bios_received, rr.kb_bios_repaired, rd.CUSTOMER_PN, "
			+ "		rd.CUSTOMER_SN, rd.category_sys_id apply_category_sys_id, mss_util.code2name(rd.category_sys_id,'category') apply_category,"
			+ "		MSS_UTIL.code2name(rcd.com_part_sys_id,'PART2CATE') RECEIVE_CATEGORY, rd.admin_remark,"
			+ "		rd.date_code, nvl(rcd.receiving_type, rd.return_by) return_by, rd.BU, rd.REMARK CUSTOMER_REMARK,"
			+ "		rd.CUSTOMER_DEF_RMA, rd.nec_service_type, mss_util.get_emp_name(rcd.EMP_SYS_ID) receive_by "
			+ "		, rr.REPAIR_BEGIN_DATE, rr.REPAIR_END_DATE,pl.ISSUE_DATE packing_date, pl.PACKING_LIST_DATE "
			+ "		, mss_util.GET_EMP_NAME(pl.ISSUE_BY) packing_by, mss_util.GET_EMP_NAME(pl.SHIPPING_OP ) shipping_by"
			+ "     ,pl.SHIPPING_REMARK,pl.DELIVERY_REMARK, rd.CLOSE_REMARK, rd.WINDOWS_LOGIN_ID, rd.WINDOWS_LOGIN_PW"
			+ "		,rd.RE_IMAGE,rd.shipto_sys_id,rd.billto_sys_id,rd.PICKUP_ADDRESS_ID"
			+ "		, mss_util.code2name(rd.part_sys_id, 'partname') apply_pn_description "
			+ "		, mss_util.code2name(rcd.com_part_sys_id, 'partname') receive_pn_description"
			+ "		, mss_util.get_codename('Warranty',rd.APPLY_IOW) apply_iow "
			+ "		, mss_util.get_codename('Warranty',rd.APPROVE_IOW) APPROVE_iow "
			+ "		, mss_util.get_codename('Warranty',rcd.RECEIVE_IOW) RECEIVE_iow "
			+ "		, mss_util.get_codename('Warranty',rd.ENGINEER_IOW) ENGINEER_iow"
			+ "		, MSS_UTIL.get_codename ('repair status',rr.REPAIR_STATUS) REPAIR_STATUS_NAME "
			+ "		,rd.LOAN_UNIT_OUTBOUND_LEG, rd.LOAN_UNIT_OUTBOUND_BEGIN_DATE, rd.LOAN_UNIT_OUTBOUND_END_DATE "
			+ "		,rd.LOAN_UNIT_INBOUND_LEG, rd.LOAN_UNIT_INBOUND_BEGIN_DATE, rd.LOAN_UNIT_INBOUND_END_DATE"
			+ "		,rd.SERVICE_ZONE, rd.LOAN_UNIT_PN_ID,rd.LOAN_UNIT_SN, rd.ACCEPT_LOAN_UNIT_FLAG"
			+ "		, mss_util.get_emp_name(rm.rma_apply_by) rma_apply_by,RMA_UTIL.get_key_account_by_sn(rd.serial_number) KEY_ACCOUNT "
			+ "     ,RMA_UTIL.get_end_customer_by_sn(rd.serial_number) END_CUSTOMER_NAME, rm.rma_batch_sys_id, rr.AP_4KHH_FILE_ID "
			+ "  FROM rma_main rm, rma_detail rd, org_address oas, org_address oab, "
			+ "		receive_confirm_detail rcd, repair_rec rr, UNIT_ERROR_REC uer,"
			+ "		delivery_detail dd ,PACKING_LIST pl  "
			+ " WHERE rm.rma_batch_sys_id = rd.rma_batch_sys_id  "
			+ "   AND rd.rma_line_sys_id = rcd.rma_line_sys_id(+)  "
			+ "   AND rd.rma_line_sys_id = rr.rma_line_sys_id(+) "
			+ "	  and rd.RMA_LINE_SYS_ID = dd.RMA_LINE_SYS_ID(+)"
			+ "	  and dd.PACK_LIST_SYS_ID = pl.PACK_LIST_SYS_ID(+) "
			+ "	  AND rr.REPAIR_REC_SYS_ID=uer.REPAIR_REC_SYS_ID(+)"
			+ "   AND rd.shipto_sys_id = oas.addr_sys_id "
			+ "   AND rd.billto_sys_id = oab.addr_sys_id ";
		String sql = RMA_DETAIL_SQL_BASE
			+ " and rd.rma_line_sys_id =:rmaNo  "
			+ "	order by rr.REPAIR_REC_SYS_ID desc";

		Map<String, Object> params = JavaLangUtil.buildMap("rmaNo", rmaLineId);
        return db.queryFirstRecord(sql, params);
	}

	/**
	 * get Video Problem/price list by VR item Id or the whole problem/price list
	 * @param db : db bean
	 * @param chosenVRItemId :selected VR Item ID, if it is null, retrieve all problem/price list
	 * @return problem /price list
	 * @throws SQLException
	 */
	public List<Map<String, Object>> getVideoProblemList(DBBean db, String chosenVRItemId) throws SQLException {
		Map<String, Object> params=null;
		String sql = "SELECT	vrpl.symptom_code, vrpl.price,vrpl.symptom_code||'-'||vrpl.price  code_price"
			+ "	, mss_util.get_codename ('VIDEO_RMA_SYMPTOM', vrpl.symptom_code) symtom_name "
			+ " FROM	 VIDEO_RMA_PROBLEM_LIST vrpl WHERE vrpl.status='1' ";
		if(null!=chosenVRItemId) {
			sql+= " AND	 vrpl.product_type = :productTypeId ";
			params = JavaLangUtil.buildMap("productTypeId", chosenVRItemId);
		}
		sql+= " ORDER BY vrpl.symptom_code";
		return db.getQueryByNamedParam(sql, params); 
	}
	public List<Map<String, Object>> getVideoProblemList(DBBean db, String chosenVRItemId, String lang) throws SQLException {
		Map<String, Object> params=JavaLangUtil.buildMap("lang", lang);
		String sql = "SELECT	vrpl.symptom_code, vrpl.price,vrpl.symptom_code||'-'||vrpl.price  code_price"
				+ "	, mss_util. translate_category (vrpl.symptom_code, 'SELECT.VIDEO_RMA_SYMPTOM', :lang) symptom_name "
				+ " FROM	 VIDEO_RMA_PROBLEM_LIST vrpl WHERE vrpl.status='1' ";
		if(null!=chosenVRItemId) {
			sql+= " AND	 vrpl.product_type = :productTypeId ";
			params.put("productTypeId", chosenVRItemId);
		}
		sql+= " ORDER BY vrpl.symptom_code";
		return db.getQueryByNamedParam(sql, params);
	}
	//get video oow price item
	public Map<String,Object> getVideoOOWPriceItem(DBBean db, String symptomCode, String vrItemId) throws SQLException
	{
		//get price item
		String sql = "SELECT	vrpl.symptom_code,  vrpl.price,PROBLEM_ID"
				+ ",mss_util.get_codename ('VIDEO_RMA_SYMPTOM', vrpl.symptom_code) SYMTOM_NAME " + 
				" FROM	 VIDEO_RMA_PROBLEM_LIST vrpl " + 
				" WHERE	 vrpl.product_type = :productTypeId " + 
				" AND vrpl.symptom_code=:SYMPTOM_CODE";		 
		Map<String, Object> params = JavaLangUtil.buildMap("SYMPTOM_CODE",symptomCode,
			"productTypeId",vrItemId );
		return db.queryFirstRecord(sql, params);
	}
	//check if the product is repairable by if it has error code list
	public boolean isRepairableVideoProduct(DBBean db,String vrItemId) throws SQLException {
		String sql = "SELECT product_type " + 
				" FROM   defect_code_class dcc, VERETOS_ITEM_CATEGORIES vic " + 
				" WHERE  dcc.product_type = vic.item_name  " + 
				"    AND vic.veretos_item_id = :VIDEO_ITEM_ID";
		Map<String, ?> params= JavaLangUtil.buildMap("VIDEO_ITEM_ID",vrItemId);
		Map<String, Object> rec = db.queryFirstRecord(sql, params);
		return rec!=null;
	}
}
