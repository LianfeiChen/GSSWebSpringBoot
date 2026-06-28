package MSS.M8000.M8130;
 
 
import java.util.Hashtable; 

import com.mitac.db.DBBean; 
import com.mitac.utils.ConfigSet;
import com.mitac.utils.JavaLangUtil;

import java.sql.SQLException;
import java.util.*; 

public class M8135Bean {
	
    String strShortDateFormat = new ConfigSet().getConfig("shortdateformat");
//    String strBmwBufferStockSicProperty = new ConfigSet().getConfig("BMW_BUFFER_STOCK_SIC_PROPERTY"); 

    String strBMWStartRMA = new ConfigSet().getConfig("BMW_START_RMA");
    
	public M8135Bean() {
	}

	/**
	 * get getRepairedRMAList RMA List
     * @param m7020Form:  
	 * @return List<Map<String,Object>>: RMA Warranty approval list
	 * @throws Exception
	 */	  
	public  Vector<Hashtable<String,Object>> getBMWOSRMAList( DBBean oDB,String comSysId,String sLang)
			throws Exception {
		String sql = "  select rd.RMA_LINE_SYS_ID,mss_util.get_forwarder (rm.customer_sys_id) customer,rd.SERIAL_NUMBER,rm.customer_sys_id,mss_util.get_forwarder (rm.depot_sys_id) tpm_Name,  "
				+ "  TO_CHAR (rd.APPROVE_DATE , 'dd-MON-yyyy') apply_date, TO_CHAR (rd.LEG_ONE_BEGIN_TIME , 'dd-MON-yyyy') good_ship_date,"
				+ " nvl2(rd.LEG_ONE_END_TIME,'Y','N') Good_Received,TO_CHAR (rcd.CONFIRM_DATE , 'dd-MON-yyyy') faulty_received_date,"
				+ "  mss_util.get_codename('Warranty', rd.APPROVE_IOW) warranty,  rd.CUSTOMER_DEF_RMA customer_ref,  mss_util.TRANSLATE_SELECTTYPE('status',rd.rma_status,'"+sLang+"')  rma_status,"
				+ "  mss_util.get_codename ('BMW_CATEGORY', rd.category_sys_id) BMW_CATEGORY, rd.ASSET_TAG, rd.leg_one_num" 
				+ "  from rma_main rm, rma_detail rd,RECEIVE_CONFIRM_DETAIL rcd where   "
				+ "  rm.RMA_BATCH_SYS_ID = rd.RMA_BATCH_SYS_ID  and rd.RMA_LINE_SYS_ID = rcd.RMA_LINE_SYS_ID(+) "
				+ "  and rd.RMA_LIVE = '1' and RMA_CLOSE_DATE is null  and rd.RMA_LINE_SYS_ID >= ?"
				+ "  and rm.customer_sys_id in (select org_id from organization where ? in (ORG_PARENT_ID, org_id)) order by rd.APPROVE_DATE" ;

 
        Object[] params = {strBMWStartRMA,comSysId};
        
		return oDB.getQuery(sql, params);
	}

	/**
	 * get  BMW All SN List from Oracle ERP
	 * @param oDB
	 * @return all BMW SN
	 * @throws SQLException 
	 */
	public List<Map<String,Object>> getBMWOSSNList(DBBean oDB) throws SQLException
	{
		final String ESP_BMW_ID= new ConfigSet().getConfig("BMW_HQ_ORG_ID");
		final String  RUGGED_NB_ID = new ConfigSet().getConfig("CATEGORY_SYS_ID_RUGGED_NB");//'R00035'
		String sql="select serial_number, warranty_expiry_date, "
			+ "	decode(instr(customer_name,'CHG'),0,'Purchase','Lease') PURCHASE_LEASE ,COUNTRY "
			+ " from (  "
			+ " SELECT   g.serial_number,   TRUNC (g.WARRANTY_EXPIRED_DATE) warranty_expiry_date, h.customer_name, h.COUNTRY,  "
			+ "  rank() over(partition by g.serial_number order by g.ship_date desc) rnk     "
			+ "    FROM GS_DW_SHIPPING_HEADERS h,   GS_DW_WARRANTY_DETAILS g, com_part cp,    "
			+ "    (TABLE(SELECT  distinct so_numbers FROM ENTERPRISE_CUSTOMERS_INFO WHERE org_id = :ESP_BMW_ID)) so "
			+ "   WHERE h.order_number = g.order_number     "
			+ "     AND h.ORDER_NUMBER =so.column_value    "
			+ "     AND g.item_number = cp.com_part_id            "
			+ "     AND cp.PM_PART_CATEGORY_SYS_ID = :LAPTOP_CATEGORY "
			+ ")         "
			+ "where rnk=1          " //-- exclude duplicated sn 
			+ "ORDER BY serial_number    ";
		Map<String,Object> params = JavaLangUtil.buildMap("ESP_BMW_ID",ESP_BMW_ID,
			"LAPTOP_CATEGORY",RUGGED_NB_ID);
		return oDB.getQueryByNamedParam(sql, params);

	}

	
}
