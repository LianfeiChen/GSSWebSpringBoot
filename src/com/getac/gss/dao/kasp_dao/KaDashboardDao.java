package com.getac.gss.dao.kasp_dao;

import java.sql.SQLException;
import java.util.*;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import com.getac.gss.constants.ServiceType;
import com.mitac.db.DBBean;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.JavaLangUtil; 

public class KaDashboardDao {

	private String m_modelId;
	private String m_countryCode;
	private String m_kaProjectPattern;
	
	public KaDashboardDao(String  modelId, String  countryCode, String kaProjectPattern)
	{
		super();
		this.m_modelId = modelId;
		this.m_countryCode = countryCode;
		this.m_kaProjectPattern =  kaProjectPattern ;
	}
	/**
	 * get purchased model list by Premium Customer name
	 * @param customerId
	 * @param db
	 * @return model lsit
	 * @throws SQLException
	 */
	public List<Map<String, Object>> getModelList(String customerId, DBBean db) throws SQLException {
		String SYS_PN_PREFIX = new ConfigSet().getConfig("System_PN_Prefix");
		
		//add ka project pattern restrict
		String extCondition="";
		Map<String,Object> params=new HashMap<String,Object>();
		params.put("customerId", customerId);
		if(StringUtils.isNotEmpty(m_kaProjectPattern)){
			extCondition +=" AND regexp_like(dwsl.item_number , :KA_PROJECT_PATT) ";
			params.put("KA_PROJECT_PATT", this.m_kaProjectPattern);
		}		
		String sql="SELECT DISTINCT mss_util.code2name (cp.com_model_id, 'model') model, cp.com_model_id  "
			+ " FROM GS_DW_SHIPPING_LINES dwsl, com_part cp  "
			+ "   WHERE  cp.com_part_id = dwsl.item_number  "
			+ "     AND dwsl.so_header_id IN (SELECT link_id FROM mv_ka_orders WHERE customer_id = :customerId)  "
			+ "     AND SUBSTR (item_description, 1, 2) IN ("+SYS_PN_PREFIX+")  "
			+ extCondition
			+ " ORDER BY model  ";
		List<Map<String,Object>> modelList=db.getQueryByNamedParam(sql, params);
		return modelList;
	}
	/**
	 * get purchased country list by premium customer
	 * @param customerId : customer Id
	 * @param db
	 * @return country list
	 * @throws SQLException 
	 */
	public List<Map<String, Object>> getCountryList(String customerId, DBBean db) throws SQLException
	{
		
		Map<String, Object> params = JavaLangUtil.buildMap("customerId", customerId);
		//add ka project pattern restrict
		String extCondition="";
		if(StringUtils.isNotEmpty(m_kaProjectPattern)){
			extCondition +=" AND regexp_like(l.item_number , :KA_PROJECT_PATT) ";
			params.put("KA_PROJECT_PATT", this.m_kaProjectPattern);
		}
		String sql= "SELECT DISTINCT h.country, area.area_abbr_name  "
			+ " FROM GS_DW_SHIPPING_HEADERS h, mv_ka_orders so, ep.area area,  GS_DW_SHIPPING_LINES l  "
			+ "   WHERE h.so_header_id = so.link_id "
			+ "			 AND h.so_header_id=l.so_header_id "
			+ "		AND area.area_oracle_name = h.country "
			+ "		AND so.customer_id = :customerId  "
			+ extCondition
			+ "ORDER BY h.country  ";
		return db.getQueryByNamedParam(sql, params);
	}
	
	/**
	 * get IW/OOW chart data
	 * @param customerId
	 * @param modelId
	 * @param isIW : true mean IW Chart, else OOW Chart
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	/*
	public List<Map<String, Object>> getChartList(String customerId,String modelId, boolean isIW, DBBean db) 
		throws SQLException 
	{
		String iowCond = isIW?"'0','4'":"'1','2'";
		String sql="SELECT DECODE (rd.rma_status, '8','Shipped', '0','Applied', '1','Applied', 'In Repair') rma_type,COUNT (*) rma_qty "
				+ " FROM rma_detail rd, org_address oa, receive_confirm_detail rcd WHERE rd.shipto_sys_id = oa.addr_sys_id and"
				+ " rd.rma_line_sys_id=rcd.rma_line_sys_id(+) AND rd.serial_number IN (SELECT gdwd.serial_number FROM  mv_ka_orders so,  "
				+ "GS_DW_WARRANTY_DETAILS gdwd WHERE so.link_id = gdwd.so_header_id and so.customer_id= :customerId ) AND COALESCE"
				+ " (rd.engineer_iow, rd.approve_iow) IN ("+iowCond+") AND rd.rma_line_sys_id >= 'R14'  AND rd.rma_live = '1'";
		Map<String,Object> params=new HashMap<String,Object>();
		params.put("customerId", customerId);
		if(modelId!=null&&modelId.length()!=0){
			sql+= "   AND nvl2(rcd.rma_line_sys_id,rcd.MODEL_SYS_ID, rd.MODEL_SYS_ID) =:MODEL_ID ";
			params.put("MODEL_ID", modelId);
		}
		sql+=" GROUP BY DECODE (rd.rma_status, '8', 'Shipped', '0', 'Applied', '1', 'Applied', 'In Repair') ORDER BY rma_type";
		List<Map<String,Object>> chartList=db.getQueryByNamedParam(sql, params);
		return chartList;
	}*/
	 
	/**
	 * get In House SR List
	 * @param customerId
	 * @param modelId
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	/*
	public List<Map<String,Object>> getInHouseSrList(String customerId,String modelId,DBBean db)throws SQLException{
		String sql="SELECT rd.rma_line_sys_id, rd.leg_thr_begin_time, rd.approve_date,mss_util.code2name (NVL (rcd.model_sys_id,"
				+ " rd.model_sys_id), 'model') MODEL_NAME,NVL (rcd.sn, rd.serial_number) SN, oa.country,mss_util.get_codename ('status', rd.rma_status) rma_status ,"
				+ "mss_util.get_rma_warranty(rd.rma_line_sys_id) warranty_status FROM rma_detail rd, receive_confirm_detail rcd, org_address oa "
				+ "WHERE   rd.shipto_sys_id = oa.addr_sys_id  AND rcd.rma_line_sys_id(+) = rd.rma_line_sys_id  AND rd.serial_number IN (SELECT gdwd.serial_number  "
				+ "FROM  mv_ka_orders so,  GS_DW_WARRANTY_DETAILS gdwd WHERE so.link_id = gdwd.so_header_id and so.customer_id= :customerId ) AND rd.rma_line_sys_id >= 'R14'  "
				+ "AND rd.leg_thr_begin_time is null and rd.leg_two_end_time is not null AND rd.rma_live = '1'"; 
		Map<String,Object> params=new HashMap<String,Object>();
		params.put("customerId", customerId);
        if(modelId!=null&&modelId!=""){
            sql+= "   AND nvl(rcd.MODEL_SYS_ID,rd.model_sys_id) =:MODEL_ID ";
            params.put("MODEL_ID", modelId);
        }
        sql+=" ORDER by rd.rma_line_sys_id ";
        List<Map<String,Object>> inHouseSrList=db.getQueryByNamedParam(sql, params);
		return inHouseSrList;
	}
	*/
	/**
	 * get SR/RMA History
	 * @param customerId
	 * @param modelId
	 * @param startTime
	 * @param endTime
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	/*
	public List<Map<String,Object>> getHistorySrList(String customerId,String modelId,String startTime,String endTime,DBBean db)throws SQLException{
		String sql="SELECT rd.rma_line_sys_id, rd.leg_thr_begin_time, rd.approve_date,mss_util.code2name (NVL (rcd.model_sys_id, rd.model_sys_id), 'model') MODEL_NAME,"
				+ "NVL (rcd.sn, rd.serial_number) SN, oa.country,mss_util.get_codename ('status', rd.rma_status) rma_status ,mss_util.get_rma_warranty(rd.rma_line_sys_id)"
				+ " warranty_status	FROM rma_detail rd, receive_confirm_detail rcd, org_address oa WHERE   rd.shipto_sys_id = oa.addr_sys_id AND "
				+ "rcd.rma_line_sys_id(+) = rd.rma_line_sys_id AND rd.serial_number IN (SELECT gdwd.serial_number FROM  mv_ka_orders so,  GS_DW_WARRANTY_DETAILS gdwd"
				+ " WHERE so.link_id = gdwd.so_header_id and so.customer_id= :customerId ) AND rd.rma_line_sys_id >= 'R14' AND rd.rma_live = '1'";
		Map<String,Object> params=new HashMap<String,Object>();
		params.put("customerId", customerId);
        if(modelId!=null&&modelId!=""){
        	 sql+= "   AND nvl(rcd.MODEL_SYS_ID,rd.model_sys_id) =:MODEL_ID ";
             params.put("MODEL_ID", modelId);
        }
        if(startTime!=null&&startTime!=""&&endTime!=null&&endTime!=""){
        	sql+=" and "
        			+ "( (rd.leg_thr_begin_time >=to_date('"+startTime+"'|| '00:00:00','mm/dd/yyyy hh24:mi:ss')"
        			+ " and rd.leg_thr_begin_time <=to_date('"+endTime+"'|| '23:59:59','mm/dd/yyyy hh24:mi:ss'))"
        					+ " or ( rd.leg_thr_begin_time is null))";
        }
        sql+=" ORDER by rd.rma_line_sys_id";
        List<Map<String,Object>> historySrList=db.getQueryByNamedParam(sql, params);
		return historySrList;
	}
	*/
	/**
	 * get purchased devices of KA customer and by model
	 * @param customerId
	 * @param modelId
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	/*
	public List<Map<String,Object>> getPurchasedDevice(String customerId,String modelId,DBBean db)throws SQLException{
		String sql="SELECT   l.ITEM_NUMBER, mss_util.code2name(cp.com_model_id,'model') model, h.country, "
			+ "	SUM (shipped_quantity) shipped_quantity "
			+ " FROM GS_DW_SHIPPING_HEADERS h, GS_DW_SHIPPING_LINES l ,  com_part cp,"
			+ "	(select link_id from   mv_ka_orders    where customer_id= :customerId ) so "
			+ "	WHERE h.ORDER_NUMBER = l.ORDER_NUMBER AND h.so_header_id =so.link_id "
			+ "	AND l.item_number = cp.com_part_id AND substr(cp.com_part_desc,1,2) in ('LT','NB','HH','VR') ";
		Map<String,Object> params=new HashMap<String,Object>();
		params.put("customerId", customerId);
		if(modelId!=null&&modelId!=""){
       	 	sql+=" and cp.com_model_id= :modelId";
       	 	params.put("modelId", modelId);
		}
		sql+=" GROUP BY l.ITEM_NUMBER, cp.com_model_id, h.country ORDER BY model,item_number";
		List<Map<String,Object>> purchasedDevice=db.getQueryByNamedParam(sql, params);
		return purchasedDevice;
	}
	*/
	/**
	 * get device shipping detail (inc SN) by KA Customer, Item number, country 
	 * @param customerId
	 * @param itemNumber
	 * @param country
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	/*
	public List<Map<String,Object>> getShippingDetail(String customerId,String itemNumber,String country,DBBean db)throws SQLException{
//		String sql="select d.serial_number, item_number, mss_util.code2name(d.item_number,'PN2MODEL') model,ship_date, warranty_expired_date, h.country"
//				+ " from GS_DW_WARRANTY_DETAILS d,GS_DW_SHIPPING_HEADERS h where d.item_number= :itemNumber and d.so_header_id=h.so_header_id and "
//				+ "h.country= :country and d.so_header_id in ( select link_id from   mv_ka_orders    where customer_name= :customerId )";
		String sql = "SELECT d.serial_number, item_number, mss_util.code2name (d.item_number, 'PN2MODEL') model,  "
			+ "    ship_date,warranty_expired_date, h.country, ss.revision_no, ss.lancode, ss.imei, ss.meid, uuid.uuid,"
			+ "	   REGEXP_SUBSTR (ss.revision_no, 'R([^-R]+)') bios,REGEXP_SUBSTR (ss.revision_no, 'R([^-R]+)',2) EC_FW"
			+ "  FROM GS_DW_WARRANTY_DETAILS d, GS_DW_SHIPPING_HEADERS h, sfcs_sn ss,   "
			+ "    (select sn, max(item_value) uuid from mv_sfcs_uuid group by sn) uuid  "
			+ " WHERE       d.item_number = :itemNumber  "
			+ "       AND d.so_header_id = h.so_header_id  "
			+ "       and d.serial_number = ss.sn  "
			+ "       and d.serial_number = uuid.sn(+)  "
			+ "       AND h.country = :country  "
			+ "       AND d.so_header_id IN (SELECT link_id  FROM mv_ka_orders  WHERE customer_id = :customerId )";
		Map<String,Object> params=new HashMap<String,Object>();
		params.put("itemNumber", itemNumber);
		params.put("country", country);
		params.put("customerId", customerId);
		List<Map<String,Object>> shippingDetailList=db.getQueryByNamedParam(sql, params);
		return shippingDetailList;
	}
	*/
	/**
	 * get total shipped quantity
	 * @param customerId
	 * @param modelId
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	/*
	public List<Map<String,Object>> getShippedQuantityTotal(String customerId,String modelId,DBBean db)throws SQLException{
		String sql="SELECT SUM (shipped_quantity) shipped_quantity FROM GS_DW_SHIPPING_HEADERS h, GS_DW_SHIPPING_LINES l ,"
				+ "  com_part cp,(select link_id from   mv_ka_orders    where customer_id= :customerId )"
				+ " so WHERE h.ORDER_NUMBER = l.ORDER_NUMBER AND h.so_header_id =so.link_id AND l.item_number = cp.com_part_id"
				+ " AND substr(cp.com_part_desc,1,2) in ('LT','NB','HH','VR') ";
		Map<String,Object> params=new HashMap<String,Object>();
		params.put("customerId", customerId);
		if(modelId!=null&&modelId!=""){
       	 	sql+=" and cp.com_model_id= :modelId";
       	 	params.put("modelId", modelId);
		}
		List<Map<String,Object>> shippedQuantityTotal=db.getQueryByNamedParam(sql, params);
		return shippedQuantityTotal;
	}
	*/
	
	public Map<String,Object> getUnitDetail(String customerId,   String serialNumber, DBBean db) throws SQLException
	{
		//get Device Shipping data
		String sql = "SELECT d.serial_number, item_number, gss_model model, ship_date, warranty_expired_date, country  "
			+ "  FROM BI.MV_PA_SHIPPED_SN_DETAIL d  "
			+ " WHERE customer_id = :customerId AND serial_number = :SN ";
		Map<String, Object> params = JavaLangUtil.buildMap("customerId",customerId,
			"SN",serialNumber);
		List<Map<String, Object>> recs = db.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isEmpty(recs))
			return null;
		//get factory building data
		sql="SELECT m.sn, w.part_no, coa, m.revision_no, m.lancode ,m.imei, m.meid "
			+ " FROM cob.mic_runcard@gtk_sfcs m,"
			+ " cob.mic_wo@gtk_sfcs w  WHERE m.wo_key = w.wo_key AND m.sn = :serialNumber";
		params=JavaLangUtil.buildMap("serialNumber",serialNumber);
		List<Map<String,Object>> factRecs=db.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isNotEmpty(factRecs)){
			//add SFCS data
			recs.get(0).putAll(factRecs.get(0));
		}
		//get UUID data
		sql="SELECT   d.item_value UUID "
			+ "FROM cob.MIC_FT_HEADERS@gtk_sfcs h, cob.MIC_FT_DETAILS@gtk_sfcs d WHERE h.header_id = d.header_id"
			+ " AND ITEM = 'UUID' and h.sn =  :serialNumber";
		List<Map<String, Object>> uuidRecs = db.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isNotEmpty(uuidRecs)){
			//add SFCS data
			recs.get(0).putAll(uuidRecs.get(0));
		}
		return recs.get(0);
	}
	/**
	 * get unit detail by SN
	 * @param customerId
	 * @param itemNumber
	 * @param serialNumber
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	/*
	public List<Map<String,Object>> getUnitDetailOne(String customerId,String itemNumber,String serialNumber,DBBean db)throws SQLException{
		String sql="select d.serial_number, item_number, mss_util.code2name(d.item_number,'PN2MODEL') model,ship_date,"
				+ " warranty_expired_date, h.country from GS_DW_WARRANTY_DETAILS d,GS_DW_SHIPPING_HEADERS h"
				+ " where d.so_header_id=h.so_header_id and d.so_header_id in "
				+ "( select link_id from   mv_ka_orders    where customer_id= :customerId ) and serial_number= :serialNumber";
		Map<String,Object> params=new HashMap<String,Object>();
		params.put("customerId",customerId );
		params.put("serialNumber",serialNumber );
		if(StringUtils.isNotEmpty(itemNumber)){
			sql+=" and  d.item_number= :itemNumber ";
			params.put("itemNumber", itemNumber);
		}
		List<Map<String,Object>> unitDetailOne=db.getQueryByNamedParam(sql, params);
		return unitDetailOne;
	}
	*/
	/** 
	 * get unit SFCS detail (bios, LAN, IME/MEID) by SN
	 * @param serialNumber
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	/*
	public List<Map<String,Object>> getUnitDetailTwo(String serialNumber,DBBean db)throws SQLException{
		String sql="SELECT m.sn, w.part_no, coa, m.revision_no, m.lancode ,m.imei, m.meid FROM cob.mic_runcard@gtk_sfcs m,"
				+ " cob.mic_wo@gtk_sfcs w  WHERE m.wo_key = w.wo_key AND m.sn = :serialNumber";
		Map<String,Object> params=new HashMap<String,Object>();
		params.put("serialNumber", serialNumber);
		List<Map<String,Object>> unitDetailTwo=db.getQueryByNamedParam(sql, params);
		return unitDetailTwo;
	}
	*/
	/**
	 * get UUID by sn
	 * @param serialNumber
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	/*
	public List<Map<String,Object>> getUnitDetailThree(String serialNumber,DBBean db)throws SQLException{
		String sql="SELECT  h.sn,     d.item, d.item_value,d.status, d.error_message, h.create_date ProcessTime "
				+ "FROM cob.MIC_FT_HEADERS@gtk_sfcs h, cob.MIC_FT_DETAILS@gtk_sfcs d WHERE h.header_id = d.header_id"
				+ " AND ITEM = 'UUID' and h.sn = '"+serialNumber+"'";
		List<Map<String,Object>> unitDetailThree=db.getQueryByNamedParam(sql, null);
		return unitDetailThree;
	}
	*/
	/**
	 * get PS List by customer
	 * @param customerId
	 * @param modelId
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	/*
	public List<Map<String,Object>> getPssList(String customerId,String modelId,DBBean db)throws SQLException{
		String sql="";
		List<Map<String,Object>> pssList=new ArrayList<Map<String,Object>>();
		if(modelId==null||modelId==""){
			sql="SELECT     item_number, item_description, SUM (shipped_quantity) qty FROM GS_DW_SHIPPING_LINES "
					+ "WHERE so_header_id IN ( select link_id from   mv_ka_orders    where customer_id = :customerId ) "
					+ "AND (item_number LIKE 'GE-%') GROUP BY item_number, item_description ORDER BY item_number";
			Map<String,Object> params=new HashMap<String,Object>();
			params.put("customerId", customerId);
			pssList=db.getQueryByNamedParam(sql, params);
		}else{
			sql="SELECT  v.warranty_item item_number, v.warranty_description item_description, count(v.serial_number) qty FROM MOE_WARRANTY_DETAIL_V v,"
					+ " gs_dw_warranty_details d, com_part cp WHERE	  d.serial_number = v.serial_number and d.item_number=cp.com_part_id"
					+ " AND d.so_header_id IN (SELECT link_id FROM mv_ka_orders WHERE customer_id = :customerId)  AND v.warranty_item IN"
					+ " (SELECT item_number FROM GS_DW_SHIPPING_LINES WHERE so_header_id IN (SELECT link_id FROM mv_ka_orders "
					+ "WHERE customer_id = :customerId) AND (item_number LIKE 'GE-%'))and cp.com_model_id= :modelId "
					+ "GROUP BY v.warranty_item, v.warranty_description ORDER BY v.warranty_item";
			Map<String,Object> params=new HashMap<String,Object>();
			params.put("customerId", customerId);
			params.put("modelId", modelId);
			pssList=db.getQueryByNamedParam(sql, params);
		}
		return pssList;
	}*/
	
	/**
	 * get pss detail by customer ans PS PN
	 * @param customerId
	 * @param itemNumber: PS PN
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	/*
	public List<Map<String,Object>> getPssDetailList(String customerId,String itemNumber,DBBean db)throws SQLException{
		String sql="select v.serial_number,  mss_util.code2name(d.item_number,'PN2MODEL') model , d.item_number "
				+ "from MOE_WARRANTY_DETAIL_V v, gs_dw_warranty_details d where v.warranty_item= :itemNumber and"
				+ " d.serial_number=v.serial_number and d.so_header_id IN ( select link_id from  mv_ka_orders"
				+ " where    customer_id= :customerId ) order by model, item_number, serial_number ";
		Map<String,Object> params=new HashMap<String,Object>();
		params.put("itemNumber", itemNumber);
		params.put("customerId", customerId);
		List<Map<String,Object>> pssDetailList=db.getQueryByNamedParam(sql, params);
		return pssDetailList;
	}
	*/

	/**
	 * get SR Pie chart data of a Key Custgomer
	 * @param customerId customer id
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	public List<Map<String, Object>> getSRChartList(String customerId, DBBean db) throws SQLException
	{
		Map<String, Object> params = JavaLangUtil.buildMap("customerId", customerId);
		String extCondition="";
		if(StringUtils.isNotEmpty(this.m_modelId)){
			extCondition += " AND model_id=:MODEL_ID ";
			params.put("MODEL_ID", this.m_modelId);
		}
		if(StringUtils.isNotEmpty(this.m_countryCode)){
			extCondition += " AND country=(select area_en_name from area where area_abbr_name=:COUNTRY_CODE) ";
			params.put("COUNTRY_CODE", this.m_countryCode);
		}
		//add ka project pattern restrict
		if(StringUtils.isNotEmpty(m_kaProjectPattern)){
			extCondition +=" AND regexp_like(device_pn , :KA_PROJECT_PATT) ";
			params.put("KA_PROJECT_PATT", this.m_kaProjectPattern);
		}
		String sql = "SELECT DECODE (rd.rma_status,  '8', 'Closed','72','Closed',  '0', 'Applied',  '1', 'Applied',  'In Repair') sr_type,  "
			+ "   COUNT (DISTINCT rd.rma_line_sys_id) sr_qty  "
			+ " FROM bi.MV_RMA_STATUS_DETAIL rd  "
			+ "   WHERE customer_id = :customerId AND rd.RMA_WARRANTY_ID IN ('0', '4')  "
			+ extCondition
			+ " GROUP BY DECODE (rd.rma_status,  '8', 'Closed','72','Closed',  '0', 'Applied',  '1', 'Applied',  'In Repair')  "
			+ " ORDER BY sr_type  ";
		
		return db.getQueryByNamedParam(sql, params);
	}
	/**
	 * get customer purchased devices pie chart data
	 * @param customerId
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	public List<Map<String, Object>> getDeviceChartList(String customerId, DBBean db) throws SQLException
	{
		//prepare extended condition for modelId, country or Ka_project_pattern
		String extCondition="";
		Map<String, Object> params = JavaLangUtil.buildMap("customerId", customerId);
		if(StringUtils.isNotEmpty(this.m_modelId)){
			extCondition += " AND com_model_id=:MODEL_ID ";
			params.put("MODEL_ID", this.m_modelId);
		}
		if(StringUtils.isNotEmpty(this.m_countryCode)){
			extCondition += " AND country=(select AREA_ORACLE_NAME from area where area_abbr_name=:COUNTRY_CODE) ";
			params.put("COUNTRY_CODE", this.m_countryCode);
		}
		//add ka project pattern restrict
		if(StringUtils.isNotEmpty(m_kaProjectPattern)){
			extCondition +=" AND regexp_like(item_number , :KA_PROJECT_PATT) ";
			params.put("KA_PROJECT_PATT", this.m_kaProjectPattern);
		}
		
		String SYS_PN_PREFIX = new ConfigSet().getConfig("System_PN_Prefix");
		String sql = "SELECT gss_model model, count (*) shipped_quantity,  com_model_id  "
			+ " FROM BI.MV_PA_SHIPPED_SN_DETAIL  "
			+ "   WHERE customer_id = :customerId  "
			+ "   AND SUBSTR (item_description, 1, 2) IN ("+SYS_PN_PREFIX+")  "
			+ extCondition
			+ "GROUP BY com_model_id, gss_model  "
			+ "ORDER BY model  ";
		
		return db.getQueryByNamedParam(sql, params);
	}
	
	/**
	 * get device detail by customer id and model id (optional)
	 * @param customerId
	 * @param modelId optional
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	public List<Map<String, Object>> getDeviceList(String customerId, String modelId,DBBean db) throws SQLException
	{
		String SYS_PN_PREFIX = new ConfigSet().getConfig("System_PN_Prefix");
		//prepare extended condition for modelId, country or Ka_project_pattern
		String extCondition="";
		Map<String, Object> params = JavaLangUtil.buildMap("customerId", customerId);
		if(StringUtils.isNotEmpty(this.m_modelId)){
			extCondition += " AND com_model_id=:MODEL_ID ";
			params.put("MODEL_ID", this.m_modelId);
		}
		if(StringUtils.isNotEmpty(this.m_countryCode)){
			extCondition += " AND country=(select AREA_ORACLE_NAME from area where area_abbr_name=:COUNTRY_CODE) ";
			params.put("COUNTRY_CODE", this.m_countryCode);
		}
		//add ka project pattern restrict
		if(StringUtils.isNotEmpty(m_kaProjectPattern)){
			extCondition +=" AND regexp_like(d.item_number , :KA_PROJECT_PATT) ";
			params.put("KA_PROJECT_PATT", this.m_kaProjectPattern);
		}		

		
		String sql = "SELECT d.serial_number, d.item_number, d.gss_model model, d.ship_date, d.warranty_expired_date, d.country  "
			+ " FROM BI.MV_PA_SHIPPED_SN_DETAIL d  "
			+ "   WHERE  customer_id = :customerId  "
			+ extCondition
			+ "   AND SUBSTR (item_description, 1, 2) IN ("+SYS_PN_PREFIX+")  "
			+ " ORDER BY serial_number ";
		return db.getQueryByNamedParam(sql, params);
	}
	/**
	 * get sr data list by sr type
	 * @param customerId
	 * @param srType
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	public List<Map<String, Object>> getSRList(String customerId,String srType, DBBean db) throws SQLException
	{
		//prepare extended condition for modelId, country or Ka_project_pattern
		Map<String, Object> params = JavaLangUtil.buildMap("customerId", customerId);
		String extCondition="";
		if(StringUtils.isNotEmpty(this.m_modelId)){
			extCondition += " AND model_id=:MODEL_ID ";
			params.put("MODEL_ID", this.m_modelId);
		}
		if(StringUtils.isNotEmpty(this.m_countryCode)){
			extCondition += " AND country=(select area_en_name from area where area_abbr_name=:COUNTRY_CODE) ";
			params.put("COUNTRY_CODE", this.m_countryCode);
		}
		//add ka project pattern restrict
		if(StringUtils.isNotEmpty(m_kaProjectPattern)){
			extCondition +=" AND regexp_like(rd.device_pn , :KA_PROJECT_PATT) ";
			params.put("KA_PROJECT_PATT", this.m_kaProjectPattern);
		}		
		
		
		String sql = "SELECT  distinct rd.rma_line_sys_id, rd.SN  serial_number, RD.MODEL_NAME  model,  "
			+ "    RD.RMA_WARRANTY warranty_status,  "
			+ "    RD.RMA_STATUS_NAME sr_status,rd.rma_status, rd.country  "
			+ "  FROM  bi.mv_rma_status_detail rd  "
			+ " WHERE  rd.customer_id = :customerId  "
			+ "   AND RD.RMA_WARRANTY_ID IN ('0', '4')  "
			+ "   AND rd.rma_line_sys_id >= 'R14'  "
			+ extCondition;
		if("Applied".equals(srType))
			sql+= "   AND rd.rma_status in ('1','0')  ";
		else if("Shipped".equals(srType)||"Closed".equals(srType))
			sql+= "   AND rd.rma_status in ('8','72')  ";
		else
			sql+= "   AND rd.rma_status not in ('1','0','8','72')  ";
			
		sql+= " ORDER BY rd.rma_line_sys_id ";
		return db.getQueryByNamedParam(sql, params);
	}
	/**
	 * get SR performance chart data
	 * @param customerId : Key customer id
	 * @param fromMonth : from month, format yyyymm
	 * @param toMonth: to month, format yyyymm, inclusive
	 * @param db
	 * @return chart data
	 * @throws SQLException 
	 */
	public List<Map<String, Object>> getSRPerfChartList(String customerId, String fromMonth, int ttlMonth, DBBean db) throws SQLException
	{
		String monthFormat = new ConfigSet().getConfig("ORACLE_DB_MONTH_FORMAT");//yyyymm
		String dashMonthFmt = new ConfigSet().getConfig("DASHBOARD_MONTH_FORMAT");//yyyy-MON
		//get repair service type list 1,4,7
		String []aRepairTypes = {ServiceType.REPAIR.toString(), ServiceType.ADVANCE_EXCHANGE_REPAIR.toString(),
			ServiceType.LOAN_UNIT_SWAP_REPAIR.toString()
		};
		 
		Map<String, Object> params = JavaLangUtil.buildMap("CUSTOMER_ID", customerId,
			"FROM_MONTH", fromMonth,
			"TTL_MONTH", ttlMonth,
			"MONTH_FMT", monthFormat,
			"DASHBOARD_MONTH_FMT",dashMonthFmt);
		//prepare extended condition for modelId, country or Ka_project_pattern		
		String extCondition="";
		if(StringUtils.isNotEmpty(this.m_modelId)){
			extCondition += " AND model_id=:MODEL_ID ";
			params.put("MODEL_ID", this.m_modelId);
		}
		if(StringUtils.isNotEmpty(this.m_countryCode)){
			extCondition += " AND country=(select area_en_name from area where area_abbr_name=:COUNTRY_CODE) ";
			params.put("COUNTRY_CODE", this.m_countryCode);
		}
		//add ka project pattern restrict
		if(StringUtils.isNotEmpty(m_kaProjectPattern)){
			extCondition +=" AND regexp_like(rd.device_pn , :KA_PROJECT_PATT) ";
			params.put("KA_PROJECT_PATT", this.m_kaProjectPattern);
		}		
				
		String sql="SELECT mth.month, nvl(sr.rma_qty,0) sr_qty, nvl(sr.tat,0) tat, nvl(sr.pending_tat,0) as holding_tat"
			+ " FROM (SELECT TO_CHAR (ADD_MONTHS (TRUNC (SYSDATE), -LEVEL), :DASHBOARD_MONTH_FMT) month,"
			+ "		TO_CHAR (ADD_MONTHS (TRUNC (SYSDATE), -LEVEL), :MONTH_FMT) month_order  "
			+ "    FROM DUAL CONNECT BY LEVEL <= :TTL_MONTH) mth,  "
			+ "   (SELECT TO_CHAR (leg_thr_begin_time, '"+monthFormat+"') month, COUNT (*) rma_qty,  "
			+ "       ROUND (AVG (tat), 2) tat, ROUND (AVG (pending_tat), 2) pending_tat  "
			+ "     FROM BI.MV_RMA_STATUS_DETAIL rd "
			+ "    WHERE    leg_thr_begin_time >= to_date(:FROM_MONTH,:MONTH_FMT)  "
			+ "       AND leg_thr_begin_time < ADD_MONTHS (to_date(:FROM_MONTH,:MONTH_FMT), :TTL_MONTH)  "
			+ "       AND customer_id = :CUSTOMER_ID  "
			+ extCondition
			+ "       AND req_type IN ('"+ StringUtils.join(aRepairTypes, "','")+"')  "
			+ "    GROUP BY TO_CHAR (leg_thr_begin_time, '"+monthFormat+"')) sr  "
			+ "   WHERE mth.month_order = sr.month(+)  "
			+ " ORDER BY mth.month_order  ";

		return db.getQueryByNamedParam(sql, params);

	}
	/**
	 * get customer symptom pie chart
	 * @param customerId
	 * @param db
	 * @return
	 * @throws SQLException 
	 */
	public List<Map<String, Object>> getSymptomChartList(String customerId, DBBean db) throws SQLException
	{
		//get repair service type list 1,4,7
		String[] aRepairTypes = { ServiceType.REPAIR.toString(), ServiceType.ADVANCE_EXCHANGE_REPAIR.toString(),
			ServiceType.LOAN_UNIT_SWAP_REPAIR.toString()
		};
		//prepare extended condition for modelId, country or Ka_project_pattern		
		Map<String, Object> params = JavaLangUtil.buildMap("CUSTOMER_ID", customerId);
		String extCondition="";
		if(StringUtils.isNotEmpty(this.m_modelId)){
			extCondition += " AND model_id=:MODEL_ID ";
			params.put("MODEL_ID", this.m_modelId);
		}
		if(StringUtils.isNotEmpty(this.m_countryCode)){
			extCondition += " AND country=(select area_en_name from area where area_abbr_name=:COUNTRY_CODE) ";
			params.put("COUNTRY_CODE", this.m_countryCode);
		}
		//add ka project pattern restrict
		if(StringUtils.isNotEmpty(m_kaProjectPattern)){
			extCondition +=" AND regexp_like(rd.device_pn , :KA_PROJECT_PATT) ";
			params.put("KA_PROJECT_PATT", this.m_kaProjectPattern);
		}		
				
		
		String sql = "SELECT regexp_substr( mss_util.get_codename ('RMA_SYMPTOM', "
			+ "		DECODE (symptom_code, 'B20', 'SM100', '0', 'SM100',symptom_code)),'[^-]+') SYMPTOM,  "
			+ "   COUNT (*) SR_QUANTITY  "
			+ " FROM BI.MV_RMA_STATUS_DETAIL  rd "
			+ "   WHERE customer_id = :CUSTOMER_ID  "
			+ extCondition
			+ "		AND req_type IN ('"+ StringUtils.join(aRepairTypes, "','")+"')  "
			+ " GROUP BY DECODE (symptom_code, 'B20', 'SM100', '0', 'SM100',symptom_code) "
			+ " ORDER BY symptom ";
		return db.getQueryByNamedParam(sql, params);
	}


}
