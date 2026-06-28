package MSS.Query;

import java.sql.SQLException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections4.CollectionUtils;

import com.mitac.db.DBBean;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.JavaLangUtil;
import static com.mitac.utils.NullTranslator.avoidNull;

public class UnitWarrantyInfoBean
{
	private boolean isVideo = false;
	
	public void setIsVideo(boolean isVideo) {
		this.isVideo = isVideo;
	}
	//check if the part is a system (Rugged NB or Video Solution)
	private boolean isSystem(List<Map<String, Object>> warrantyList) {
		final String systemPNPrefixes = new ConfigSet().getConfig("System_PN_Prefix");//'LT', 'NB', 'HH'
		final String VIDEO_PN_PREFIX=new ConfigSet().getConfig("VIDEO_PN_PREFIX");
		boolean isValidSystemPn = false;
		//check valid system pn by description
		for(Map<String, Object> item: warrantyList) {
			String itemPrefix  = avoidNull(item.get("DESCRIPTION")).toUpperCase();
			if(itemPrefix.length()>=2)
				itemPrefix = itemPrefix.substring(0, 2);
			String pn = avoidNull(item.get("PN"));
			if(systemPNPrefixes.contains(itemPrefix) || pn.startsWith(VIDEO_PN_PREFIX))//add video solution
				isValidSystemPn= true;
		}
		return isValidSystemPn;
	}
	
	
	//check if an serial number is Video serial number
	public boolean isVideoSN(String sn, DBBean db) throws SQLException
	{
		//check from MV_SFCS_VIDEO_SN
		String sql = "select system_sn from MV_SFCS_VIDEO_SN "
			+ " where :SN in ( system_sn, component_sn)";
		Map<String, Object> params = JavaLangUtil.buildMap("SN",sn);
		Map<String, Object> rec = db.queryFirstRecord(sql, params);
		if(null!=rec)
			return true;
		//then search from GS_DW_WARRANTY_DETAILS
		sql="SELECT item_number  "
			+ "  FROM (SELECT d.item_number, veretos_util.calcVRItemName (d.item_number, d.item_description) item  "
			+ "    FROM gs_dw_warranty_details d  "
			+ "   WHERE d.serial_number = :SN) s  "
			+ " WHERE s.item.left_value IS NOT NULL ";
		rec = db.queryFirstRecord(sql, params);
		
		return rec!=null;
	}
	
	/**
	 * get shipped sn from gs_dw_warranty_details
	 * @param sn : component or system sn
	 * @param db : DB Bean
	 * @return
	 * @throws SQLException
	 * @created on Jan 2, 2019
	 */
	public String getVideoShippedSN(String sn, DBBean db) throws SQLException {
		//then search from GS_DW_WARRANTY_DETAILS
		String sql="SELECT d.serial_number    "
			+ "FROM gs_dw_warranty_details d    "
			+ "WHERE d.serial_number in   "
			+ "    (select system_sn from MV_SFCS_VIDEO_SN   "
			+ "         where :SN in ( system_sn, component_sn) union select :SN from dual)   "
			+ "order by decode(d.serial_number,:SN,1,2), ship_date desc ";
		Map<String, Object> params = JavaLangUtil.buildMap("SN",sn);
		Map<String, Object> rec = db.queryFirstRecord(sql, params);
		if(null==rec)
			return null;
		return avoidNull(rec.get("SERIAL_NUMBER"));
	}
	/**
	 * get warranty info from Oracle Shipping record by SN
	 * @param sn
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	public List<Map<String, Object>> getWarrantyInfoList(String sn, DBBean db) throws SQLException
	{
		//check isVideo 
		if(!isVideo)
			isVideo = isVideoSN(sn,db);
		
		String sql = "select SHIPPING_NUMBER GG_NUMBER, SERIAL_NUMBER SN, ITEM_NUMBER PN,stock_plan_util.removePhaseOut(d.item_description)  DESCRIPTION "
			+ ",	nvl(stock_plan_util.calcPartSimpleName(ITEM_DESCRIPTION, ITEM_NUMBER), d.model) MODEL "
			+ ",  SHIP_DATE, WARRANTY_EXPIRED_DATE, WARRANTY_MONTH warranty_duration, h.country "
			+ ", case when WARRANTY_EXPIRED_DATE>=trunc(sysdate) then '0' else '1' end as iow,"
			+	"	mss_util.code2name(ITEM_NUMBER,'pn2modelid') model_id  "
			+ "	from GS_DW_WARRANTY_DETAILS d,  GS_DW_SHIPPING_HEADERS h"
			+ " where  h.order_number(+)=d.order_number and d.serial_number  = :SN "
			+ (isVideo?"":"	and substr(d.item_number,1,1) in ('5','7') ") //ignore wrong data
			+ " order by  decode(d.site,'GTK',0,'Getac',1,2) desc, ship_date DESC ";
		Map<String, Object> params = JavaLangUtil.buildMap("SN",sn);
		List<Map<String, Object>> warrantyList = db.getQueryByNamedParam(sql, params);
		

		
		if(CollectionUtils.isNotEmpty(warrantyList))
		{
			String itemDesc = avoidNull(warrantyList.get(0).get("DESCRIPTION")).toUpperCase();
			String pn = avoidNull(warrantyList.get(0).get("PN"));
			//check video or rugged items
			if(isVideo) {
				Date expiryDate = this.getExpiryDate(sn, db,"VIDEO");
				Date batteryExpiryDate= this.getExpiryDate(sn, db, "VIDEO_BATTERY");
				if(null!=expiryDate)
				{
					warrantyList.get(0).put("WARRANTY_EXPIRED_DATE", expiryDate);
					//update warranty iow
					String iow = expiryDate.after(new Date())?"0":"1";
					warrantyList.get(0).put("IOW", iow);
					warrantyList.get(0).put("BATTERY_WARRANTY_EXPIRED_DATE", batteryExpiryDate);
				}
				else
					warrantyList=null;
			}
			else {
				String productType =null;
				if(pn.startsWith("526") || pn.startsWith("54")){
					// check non-system product type
					//check accessory and dock
					//get product type regular expression list
					List<Map<String, Object>> prodTypeList =
							InitFormUtilBean.getSelectTypeDetailList(db, "WARRANTY_CHECK_PRODUCT_TYPE");
					if(null!=prodTypeList) {
						for(Map<String, Object> item:prodTypeList) {
							//SELECT_NAME is regexp, SELECT_CODE is product type
							String regExp = avoidNull(item.get("SELECT_NAME"));
							if(!regExp.isEmpty() && JavaLangUtil.containsRegEx(itemDesc, regExp, false)) {
								//SELECT_CODE is product type
								productType = avoidNull(item.get("SELECT_CODE"));
								break;
							}
						}
					}
				}
				if(null!=productType) {
					Date expiryDate = this.getExpiryDate(sn, db,productType);
					warrantyList.get(0).put("WARRANTY_EXPIRED_DATE", expiryDate);
					//update warranty iow
					if(expiryDate !=null ){
						String iow = expiryDate.after(new Date())?"0":"1";
						warrantyList.get(0).put("IOW", iow);
					}
				}
				else if(!pn.startsWith("526") && !pn.startsWith("7919") ){
					//pn not starts with 526 or 7919
					//check if it is system
					boolean isValidSystemPn = isSystem(warrantyList);
					if(!isValidSystemPn)
						warrantyList=null;
				}
				else
				{
					//526 or 7919 system
					Date expiryDate = this.getExpiryDate(sn, db);
					Date batteryExpiryDate= this.getBatteryExpiryDate(sn, db);
					if(null!=expiryDate)
					{
						warrantyList.get(0).put("WARRANTY_EXPIRED_DATE", expiryDate);
						//update warranty iow
						String iow = expiryDate.after(new Date())?"0":"1";
						warrantyList.get(0).put("IOW", iow);
						//check if hiding battery expiry date
						String hiddenPnPrefixes = new ConfigSet().getConfig("HIDE_BATTERY_WARRANTY_PNS");//52628821V,526214011"
						String[] aPnPrefixes = hiddenPnPrefixes.split(",");
						boolean isHiddenPn = false;
						for(String pnPrefix : aPnPrefixes) {
							if(!pnPrefix.trim().isEmpty() && pn.startsWith(pnPrefix)) {
								isHiddenPn = true;
								break;
							}
						}
						if(!isHiddenPn) {
							warrantyList.get(0).put("BATTERY_WARRANTY_EXPIRED_DATE", batteryExpiryDate);
						}
					}
					//check if it is system 
					boolean isValidSystemPn = isSystem(warrantyList);
					if(!isValidSystemPn) 
						warrantyList=null;
				}
			}
 
		}
		return warrantyList;
	}
	/**
	 * get product part, model by sn
	 * @param sn
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	public List<Map<String, Object>> getProductInfoList(String sn, DBBean db) throws SQLException
	{
		String sql = "  SELECT gs.ITEM_NUMBER, nvl(mss_util.code2name(cp.com_model_id,'model'),gs.model) MODEL,"
			+ "	 gs.ITEM_DESCRIPTION, gs.SHIP_DATE,"
			+ "	 decode(product_util.is_atex_pn(gs.item_number),'1','EX','')  ATEX, "  
			+ "    cp.com_model_id, cp.com_part_sys_id , cp.pm_part_category_sys_id "
			+ " FROM GS_DW_WARRANTY_DETAILS gs, com_part cp  "
			+ "   WHERE gs.item_number = cp.com_part_id AND gs.serial_number = :SN  "
			+ " ORDER BY gs.ship_date DESC ";
		Map<String, Object> params = new HashMap<>();
		params.put("SN", sn);
		return db.getQueryByNamedParam(sql, params);
	}


	
	/**
	 * get unit, vehicle dock or battery warranty expiry date
	 * @param sn : unit sn (for unit and battery warranty expiry date) or dock sn
	 * @param db : DBBean
	 * @param productType : 'BATTERY', 'SYSTEM','VEHICLE DOCK'
	 * @return expiry date if found, else null
	 * @throws SQLException
	 */
	public Date getExpiryDate(String sn, DBBean db, String productType) throws SQLException
	{
		if(null==sn) return null;
		sn = sn.toUpperCase();//make it uppercase
		//get expiry date
		String sql="select update_warranty.getExpiryDate(:SN,:PRODUCT_TYPE) expiry_date from dual";
		Map<String,Object> params = JavaLangUtil.buildMap("SN",sn,"PRODUCT_TYPE",productType);
		Object expiryDate=db.queryFirstRecord(sql, params).get("EXPIRY_DATE");
		return (expiryDate instanceof Date)?(Date)expiryDate:null;	
	}
	/**
	 * query battery expiry date by unit sn
	 * @param sn : unit sn
	 * @param db
	 * @return battery expiry date
	 * @throws SQLException 
	 */
	public Date getBatteryExpiryDate(String sn, DBBean db) throws SQLException
	{
		return getExpiryDate(sn,db,"BATTERY");
	}
	/**
	 * get  system SN expiry date
	 * @param sn
	 * @return expiry date if found, else null
	 */
	public Date getExpiryDate(String sn, DBBean db) throws SQLException
	{
		return getExpiryDate(sn,db,"SYSTEM");
	}
	

	/**
	 * check fromoPSS or MOE_WARRANTY_DETAIL_V if an SN has specified premium service 
	 * @param sn : sn
	 * @param serviceType :service type, 16 = Protection Plus, 19 = pack & collect. Ref to PSServiceType
	 * @param country: used only for Pack & Collect service
	 * @return warranty expiry date if this SN has the service. otherwise, it returns null.
	 * @throws SQLException 
	 */
	public Date getPremiumExpiryDate(String sn, String serviceType, DBBean  db, String country) throws SQLException
	{
		//validate SN
		sn = sn.toUpperCase();//make it uppercase
		String sql="select update_warranty.getPSSExpiryDate(:SN,:SERVICE_TYPE,:COUNTRY) expiry_date from dual";
		Map<String,Object> params = JavaLangUtil.buildMap("SN",sn,"SERVICE_TYPE",serviceType,"COUNTRY",country);
		Object expiryDate=db.queryColumnOfFirstRecord(sql, params, "EXPIRY_DATE"); 
		return (expiryDate instanceof Date)?(Date)expiryDate:null;	
	}
	/**
	 * get premium warranty info by SN from Oracle ERP
	 * @param db
	 * @param serial_number : SN
	 * @return
	 * @throws SQLException
	 */
	public List<Map<String, Object>> getPsWarrantyFromOracleList(DBBean db, String serial_number) throws SQLException
	{
		String sql = "select warranty_item, warranty_type, warranty_description, warranty_ship_date  , "
			+ " expire_date from MOE_WARRANTY_DETAIL_V  " 
			+ "   where serial_number=:SN ";
		Map<String, Object> params = JavaLangUtil.buildMap("SN", serial_number);
        return db.getQueryByNamedParam(sql, params);
	}
	/**
	 * check if the given sn is a pilot run serial number
	 * @param db : DBBean 
	 * @param sn : sn to be checked
	 * @return "1" means pilot run sn, else "0"
	 * @throws SQLException
	 */
//	public String isPilotRunSN(DBBean db,String sn) throws SQLException
//	{
//		String sql = "select UPDATE_WARRANTY.IsPilotRunSN(:SN) IS_PILOT_SN from dual";
//		Map<String, ?> params = JavaLangUtil.buildMap("SN",sn);
//		return avoidNull(db.queryColumnOfFirstRecord(sql, params , "IS_PILOT_SN"));
//	}
	/**
	 *  get original serial number via swap history for the serial number provided.
	 * @param db
	 * @param sn : current sn
	 * @return the original serial number. If no swap history, return sn
	 * @throws SQLException
	 */
	public String getOriginSn(DBBean db,String sn) throws SQLException
	{
		String sql = "select UPDATE_WARRANTY.getSwapOriginSN(:SN) ORIGIN_SN from dual";
		Map<String, ?> params = JavaLangUtil.buildMap("SN",sn);
		return avoidNull(db.queryColumnOfFirstRecord(sql, params , "ORIGIN_SN"));
	}

	/**
	 * get the system SN by its KC SN
	 * @param db : DBBean 
	 * @param kcSn : KC SN
	 * @return system sn if found, else null
	 * @throws SQLException 
	 */
	public Map<String, Object> getSystemSNByKCSN(DBBean db, String kcSn) throws SQLException {
		String sql = "SELECT s.sn, k.part_no, cp.com_part_sys_id  "
				+ "FROM  MV_SFCS_KEY_PART_SN k, sfcs_sn s, com_part cp  "
				+ "WHERE  s.sn_key = k.sn_key AND k.key_sn = :KC_SN AND k.part_no = cp.com_part_id(+)  "
				+ "ORDER BY SHIP_TIME DESC  ";
		Map<String, ?> params = JavaLangUtil.buildMap("KC_SN",kcSn);
		return db.queryFirstRecord(sql, params);
	}

	/**
	 * check if an SN is detable key component
	 * @param sn SN
	 * @param db
	 * @return true if it is, else false
	 * @throws SQLException
	 */
    public boolean isDetachableKC(String sn, DBBean db) throws SQLException {
	    String sql = "select update_warranty.is_detachable_kc_sn(:SN) is_det from dual";
	    Map<String, ?> params = JavaLangUtil.buildMap("SN",sn);
	    return avoidNull(db.queryColumnOfFirstRecord(sql, params , "IS_DET")).equals("1");
    }


    /**
     * get the product type by its SN
     * @param db
     * @param sn
     * @return product type (category name) if exists, else empty string
     */
    public String getProductType(DBBean db,String sn) throws SQLException {
        String sql = "SELECT    mss_util.code2name(cp.pm_part_category_sys_id,'category') category " +
                " FROM GS_DW_WARRANTY_DETAILS gs, com_part cp  " +
                "   WHERE gs.item_number = cp.com_part_id" +
                "    AND gs.serial_number = :SN   " +
                "    ORDER BY DECODE (site, 'GTK', 0,  'Getac', 1,  2) DESC, ship_date DESC";
        Map<String, ?> params = JavaLangUtil.buildMap("SN",sn);
		Map<String, Object> rec = db.queryFirstRecord(sql, params);
		if(null!=rec)
			return avoidNull(rec.get("CATEGORY"));
		sql =  "select  mss_util.code2name (cp.pm_part_category_sys_id, 'category')     category" +
				" from  mv_sfcs_key_part_sn k, com_part cp" +
				" where  k.part_no = cp.com_part_id" +
				" and k.key_sn=:SN";
		return avoidNull(db.queryColumnOfFirstRecord(sql, params,"CATEGORY"));
    }
}
