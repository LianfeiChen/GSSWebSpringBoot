package MSS.M7000.M7480;

import java.net.MalformedURLException;
import java.net.URL;
import java.sql.SQLException;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.collections4.CollectionUtils;

import com.mitac.db.DBBean;
import com.mitac.mail.DownPage;
import com.mitac.struts.MSSAction;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.NullTranslator;

/**
 * <p>
 * Title:
 * </p>
 *
 * <p>
 * Description:
 * </p>
 *
 * <p>
 * Copyright: Copyright (c) 2009
 * </p>
 *
 * <p>
 * Company:
 * </p>
 *
 * @author not attributable
 * @version 1.0
 */
public class M7476WebBean
{

	M7476WebActionForm m7476Form = null;
	String empSysId = "";
	String price_book = "";
	String comSysId = "";

	public M7476WebBean()
	{
	}

	public M7476WebBean(M7476WebActionForm oForm, String empSysId,String comSysId)
	{
		this.empSysId = empSysId;
		this.comSysId = comSysId;
		m7476Form = oForm;
		price_book = new ConfigSet().getConfig("TSD_IBU_STANDARD");
	}

	public void setEmpSysId(String empSysId)
	{
		this.empSysId = empSysId;
	}

	 
	Vector<Hashtable<String, Object>> getCustomerList(DBBean db) throws SQLException
	{
		String sql = "select distinct o.*  from organization o, org_relation o_r where o.org_id =  o_r.EX_ORG_ID and o_r.RELATION_ID = '7' and o_r.STATUS ='1' and o_r.org_id = '"
			+ m7476Form.getDepot_id() + "' order by ORG_ENG_NAME";
		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
		return v;
	}

	Vector<Hashtable<String, Object>> getDepotList(DBBean db, String customer_id) throws SQLException
	{
		String sql = "select  o.*  from organization o, org_relation o_r  where  o.org_id =  o_r.ORG_ID and o_r.EX_ORG_ID='"
			+ customer_id + "'  and o_r.STATUS ='1' and o_r.RELATION_ID = '7'";
		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
		return v;
	}

	public Vector<Hashtable<String, Object>> getEmpIdByComId(DBBean db, String customer_id) throws SQLException
	{
		String sql = "select distinct o.*,ea.EMP_SYS_ID  from organization o, emp_agent ea where  o.org_id =  '"
			+ customer_id + "'  and o.org_id = ea.org_id ";
		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
		return v;
	}

//	public boolean checkRepeatPnByOrderId(DBBean db) throws SQLException
//	{
//		String sql = "select  * from sp_sale_order_main sm,sp_sale_order_Detail sd  where sm.sp_sale_order_id = sd.sp_sale_order_id and sm.sp_sale_order_id='"
//			+ m7476Form.getSp_sale_order_id() + "' and sd.com_part_sys_id = '" + m7476Form.getCom_part_sys_id() + "'";
//		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
//		return v == null ? false : true;
//	}

	public boolean checkRepeatPnByOrderIdPN(DBBean db) throws SQLException
	{
		String sql = "select  * from sp_sale_order_main sm,sp_sale_order_Detail sd,com_part cp  where sm.sp_sale_order_id = sd.sp_sale_order_id and sm.sp_sale_order_id='"
			+ m7476Form.getSp_sale_order_id() + "' and sd.com_part_sys_id = cp.com_part_sys_id and cp.com_part_id = '"
			+ m7476Form.getPn() + "'";
		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
		return v == null ? false : true;
	}

	public Vector<Hashtable<String, Object>> getSystemPnByPn(DBBean db, String pn, String comId) throws SQLException
	{
		//Crom.lai modify decode(price,'','No Price',price) str_price
		// DECODE ( sp_price_util.GET_SPECIAL_PRICE('com0018700', '791901182060', A.CURRENCY), 0, DECODE (PRICE, '', 'No Price', PRICE),  GET_PRICE ('com0018700', '791901182060', A.CURRENCY))  STR_PRICE
		if (pn == null)
			pn = "";
		String sql = "  select  ROWNUM-1 item, a.*,"
				+ " DECODE (PRICE, '', 'No Price', PRICE) STR_PRICE "
				+ " from (   select nvl2(c.PICTURE_CHOOSE,'Y','N')PICTURE_CHOOSE, c.com_part_sys_id,c.com_part_id,c.com_part_desc,mss_util.code2name(c.pm_part_category_sys_id ,'CATEGORY') CATEGORY_NAME,"
			+ "    o.currency currency_id,std.SELECT_Name currency , ROUND(SP_PRICE_UTIL.GET_SPECIAL_PRICE('"+comId+"','"+pn+"',std.SELECT_Name),2) price"
			+ "    from com_part c , organization o,ep.select_type_detail std"
			+ "    where c.status =1  and std.type_id = 'CL0000911' AND std.status = '1'  "
			+ "     and upper(c.com_part_id) = '" + pn.trim().toUpperCase()
			+ "'  and std.select_id = o.currency and o.org_id = '" + comId + "'  ORDER BY c.com_part_id )a";

		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
		return v;
	}

	public Vector<Hashtable<String, Object>> getSpOrderHisList(DBBean db, String comId) throws SQLException
	{

		String sql = "  Select * from ( select sd_t.actual_price,MSS_UTIL.get_codename('currency',sm_t.CURRENCY) CURRENCY_NAME,s.*  "
			+ "    from sp_sale_order_detail sd_t,sp_sale_order_main sm_t,("
			+ "    SELECT   max(sm.sp_sale_order_id) max_order_id, customer_id, mss_util.code2name(com_part_sys_id,'partname') PN_Desc,"
			+ "    mss_util.code2name(com_part_sys_id,'partnumber') PN,com_part_sys_id,mss_util.code2name(com_part_sys_id,'PART2MODEL') MODEL_NAME,"
			+ "          SUM (nvl(order_qty,0)) order_qty" + "     FROM sp_sale_order_main sm, sp_sale_order_detail sd"
			+ "    WHERE sm.sp_sale_order_id = sd.sp_sale_order_id(+)" + "      AND sm.customer_id = '" + comId
			+ "' and sm.status in (2,3,4,5)" + "    GROUP BY customer_id,com_part_sys_id) s"
			+ "    where s.max_order_id = sd_t.sp_sale_order_id and sd_t.com_part_sys_id = s.com_part_sys_id and sd_t.sp_sale_order_id = sm_t.sp_sale_order_id "
			+ "    order by s.order_qty desc) where rownum <=10";

		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
		return v;
	}

	public Vector<Hashtable<String, Object>> getSystemPnBySn(DBBean db, String sn, String categoryId, String comId)
		throws SQLException
	{
		if (sn == null)
			sn = "";

		String sql = "    select g.*,DECODE(g.site,'GTK',0,'Getac',1) site_t  from gs_dw_warranty_details g "
			+ "    where upper(serial_number) like '" + sn.trim().toUpperCase() + "' order by site_t";
		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
		if (v != null)
		{                                       
			sql = "  select  ROWNUM-1 item, a.*,"
					+ " DECODE (PRICE, '', 'No Price', PRICE)  STR_PRICE  "
					+ " from (    select NVL2 (cp.picture_choose, 'Y', 'N') picture_choose, "
				+ " cp.com_part_sys_id,cp.com_part_id,cp.com_part_desc ,mss_util.code2name(cp.pm_part_category_sys_id ,'CATEGORY') CATEGORY_NAME"
				+ "    ,o.currency currency_id,std.SELECT_Name currency , ROUND(SP_PRICE_UTIL.GET_SPECIAL_PRICE('"+comId+"',cp.com_part_id,std.SELECT_Name),2) price"
				+ "    FROM rspl_detail rd, com_part cp, rspl_main rm" + "    ,organization o,ep.select_type_detail std"
				+ "    WHERE   rm.rspl_main_id = rd.rspl_main_id "
				+ "    and rd.sub_part_pn = cp.com_part_id  and rm.system_pn='"
				+ (v.get(0)).get("ITEM_NUMBER").toString() + "'" + "    and '" + categoryId
				+ "'=cp.pm_part_category_sys_id "
				+ "    and cp.status =1 and std.type_id = 'CL0000911' AND std.status = '1'  "
				+ "    and std.select_id = o.currency and o.org_id = '" + comId + "'"
				+ "    ORDER BY cp.com_part_id ) a";
			v = db.getQuery(sql, null);
		}

		return v;
	}

	public Vector<Hashtable<String, Object>> getSystemPnByUnitPn(DBBean db, String pn, String categoryId, String comId)
		throws SQLException
	{
		if (pn == null)
			pn = "";
		                                           
		String sql = "  select  ROWNUM-1 item, a.*,"
				+ " DECODE (PRICE, '', 'No Price', PRICE)  STR_PRICE  "
				+ " from ("
			+ "    select NVL2 (cp.picture_choose, 'Y', 'N') picture_choose, cp.com_part_sys_id,cp.com_part_id,cp.com_part_desc ,mss_util.code2name(cp.pm_part_category_sys_id ,'CATEGORY') CATEGORY_NAME"
			+ "    ,o.currency currency_id,std.SELECT_Name currency , ROUND(SP_PRICE_UTIL.GET_SPECIAL_PRICE('"+comId+"',cp.com_part_id,std.SELECT_Name),2) price"
			+ "    FROM rspl_detail rd, com_part cp, rspl_main rm" + "    ,organization o,ep.select_type_detail std"
			+ "    WHERE   rm.rspl_main_id = rd.rspl_main_id "
			+ "    and rd.sub_part_pn = cp.com_part_id  and rm.system_pn='" + pn + "'" + "    and '" + categoryId
			+ "'=cp.pm_part_category_sys_id "
			+ "    and cp.status =1 and std.type_id = 'CL0000911' AND std.status = '1'  "
			+ "    and std.select_id = o.currency and o.org_id = '" + comId + "'" + "    ORDER BY cp.com_part_id ) a";
		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
		return v;
	}

//	public Vector<Hashtable<String, Object>> getSystemPnByDesc(DBBean db, String pnDesc, String modelId, String comId)
//		throws SQLException
//	{
//		if (pnDesc == null)
//			pnDesc = "";
// 
//		String sql = "select SELECT_CODE,SELECT_Name,DISCOUNT_RATE,CURRENCY from  organization o,ep.select_type st, ep.select_type_detail std"
//			+ "  where st.type_id = 'CL0000911' and std.type_id = st.type_id   AND std.status = '1'  "
//			+ "  AND st.status = '1' and std.select_id = o.currency and o.org_id = '" + comId + "'";
//		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
//		if (v != null)
//		{
//			String exchangeRate = (v.get(0)).get("SELECT_CODE").toString();
//			String currency = (v.get(0)).get("CURRENCY").toString();
//			String currency_name = (v.get(0)).get("SELECT_NAME").toString();
//			String discountRate = (v.get(0)).get("DISCOUNT_RATE").toString();
//
//			sql = "   select  ROWNUM-1 item, a.* from (    select distinct rd.sub_part_pn PN ,cp.com_part_sys_id,cp.com_part_id,"
//				+ "     cp.com_part_desc,mss_util.code2name(cp.pm_part_category_sys_id ,'CATEGORY') CATEGORY_NAME,"
//				+ "     mss_util.code2name(cps.com_model_id ,'model')model_name,cps.com_model_id model,'" + currency
//				+ "' currency_id," + "     '" + currency_name + "'   currency,"
//				+ "     ROUND( SP_PRICE_UTIL.get_part_cost(cp.com_part_sys_id,'" + price_book + "') *" + exchangeRate
//				+ " * " + discountRate + ",2) price"
//				+ "      FROM rspl_detail rd, com_part cp, rspl_main rm,com_part cps "
//				+ "      WHERE   rm.rspl_main_id = rd.rspl_main_id "
//				+ "      and rm.system_pn = cps.com_part_id and cps.com_model_id='" + modelId + "'"
//				+ "      and rd.sub_part_pn = cp.com_part_id  " + "      and upper(cp.com_part_desc) like '%"
//				+ pnDesc.trim().toUpperCase() + "%' order by  pn)a";
//
//			v = db.getQuery(sql, null);
//		}
//		return v;
//	}

//	public String getSpOrderMainId(DBBean db) throws SQLException
//	{
//		String sql = "   select *  from sp_sale_order_main sm  where customer_id = '" + m7476Form.getCustomer_id()
//			+ "' and depot_id = '" + m7476Form.getDepot_id() + "' and CONFIRM_DATE is null and STATUS = '1'";
//
//		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
//		return v != null ? (v.get(0)).get("SP_SALE_ORDER_ID").toString() : "";
//	}

	 
	public Vector<Hashtable<String, Object>> getSpOrderInfoByCustomerId(DBBean db, String comId) throws SQLException
	{
		String sql = "   select sp_sale_order_id,customer_id,nvl(ROUND(sum(price),2),0) price,sum(order_qty) order_qty,count(COM_PART_SYS_ID) item_Qty from"
			+ "   (SELECT   sm.sp_sale_order_id, customer_id, sd.com_part_sys_id,"
			+ "   MSS_UTIL.get_codename('currency',sm.CURRENCY) CURRENCY ,sd.ACTUAL_PRICE*SUM (NVL (order_qty, 0)) price, SUM (NVL (order_qty, 0)) order_qty"
			+ "     FROM sp_sale_order_main sm, sp_sale_order_detail sd"
			+ "    WHERE sm.sp_sale_order_id = sd.sp_sale_order_id(+)  AND status = 1 AND sm.customer_id = '" + comId
			+ "'" + "   GROUP BY customer_id, sm.sp_sale_order_id,sd.com_part_sys_id,sd.ACTUAL_PRICE,sm.CURRENCY)s"
			+ "   group by customer_id,  sp_sale_order_id";
		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
		return v;
	}
	
 
	/**
	 * get delivery options (option name, option id, and price with the dedicated currency) for the specified customer
	 * @param db
	 * @return
	 * @throws SQLException 
	 */
	public List<Map<String,Object>> getDeliveryOptions(DBBean db, String customerOrgId, String deliveryDepotId, String currencyId) 
		throws SQLException
	{
		String sql = "select country from org_address oa where org_id=:ORG_ID "
			+ " and addr_type='7' and primary_flag='Y' order by addr_sys_id desc";
		Map<String,Object> params = JavaLangUtil.buildMap("ORG_ID",customerOrgId);
		List<Map<String, Object>> countryList = db.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isEmpty(countryList))
			return null;
		String country = (String)countryList.get(0).get("COUNTRY");
		
		//1. search by country
		sql = "SELECT dc.delivery_type_id,    "
			+ "sp_price_util.convert_cost_by_currency_id(dc.charge_price, dc.currency_id, :CURRENCY_ID) charge_price, "
			+ "       mss_util.get_codename ('SP_SALE_DELIVERY', dc.delivery_type_id) delivery_type_name  "
			+ "  FROM DELIVERY_CHARGE dc, area a  "
			+ " WHERE dc.area_group_name = a.AREA_ABBR_NAME  "
			+ "   AND a.AREA_EN_NAME = :COUNTRY  "
			//+ "   AND dc.currency_id = :CURRENCY_ID  "
			+ "   AND dc.tpm_sys_id = :DEPOT_ID ";
		params = JavaLangUtil.buildMap("COUNTRY",country,
			"CURRENCY_ID", currencyId,
			"DEPOT_ID", deliveryDepotId);
		List<Map<String, Object>> optionList = db.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isNotEmpty(optionList)){
			return  optionList;
		}

		//2. then search by group (EU)
		sql = "SELECT dc.delivery_type_id, "
			+ "	sp_price_util.convert_cost_by_currency_id(dc.charge_price, dc.currency_id, :CURRENCY_ID) charge_price,"
			+ "       mss_util.get_codename ('SP_SALE_DELIVERY', dc.delivery_type_id) delivery_type_name  "
			+ "  FROM DELIVERY_CHARGE dc, ep.area_group ag, area a  "
			+ " WHERE dc.area_group_name = ag.AREA_group_NAME  "
			+ "   AND a.AREA_EN_NAME = :COUNTRY  "
			+ "   AND ag.AREA_ABBR_NAME = a.AREA_ABBR_NAME  "
//			+ "   AND dc.currency_id = :CURRENCY_ID  "
			+ "   AND dc.tpm_sys_id = :DEPOT_ID ";
		params = JavaLangUtil.buildMap("COUNTRY",country,
			"CURRENCY_ID", currencyId,
			"DEPOT_ID", deliveryDepotId);
		optionList = db.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isNotEmpty(optionList)){
			return  optionList;
		}
		
		//3. at last try to search by global group (group name is empty)
		sql = "SELECT dc.delivery_type_id, "
			+ " sp_price_util.convert_cost_by_currency_id(dc.charge_price, dc.currency_id, :CURRENCY_ID) charge_price, "
			+ "       mss_util.get_codename ('SP_SALE_DELIVERY', dc.delivery_type_id) delivery_type_name  "
			+ "  FROM DELIVERY_CHARGE dc  "
			+ " WHERE TRIM (dc.area_group_name) IS NULL "
//			+ "		AND dc.currency_id = :CURRENCY_ID "
			+ "AND dc.tpm_sys_id = :DEPOT_ID ";
		params = JavaLangUtil.buildMap("CURRENCY_ID", currencyId,
			"DEPOT_ID", deliveryDepotId);
		optionList = db.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isNotEmpty(optionList)){
			return  optionList;
		}
		
		return null;
	}
//	public Vector<Hashtable<String, Object>> getSpOrderInfoByOrderId(DBBean db) throws SQLException
//	{
//		String sql = "        select CUSTOMER_ID,count(COM_PART_SYS_ID) item_Qty, sum(ORDER_QTY) order_qty from sp_sale_order_main sm, sp_sale_order_detail sd"
//			+ "        where sm.sp_sale_order_id = sd.sp_sale_order_id(+) AND sm.sp_sale_order_id = '"
//			+ m7476Form.getSp_sale_order_id() + "'  group by CUSTOMER_ID,sm.SP_SALE_ORDER_ID";
//		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
//		return v;
//	}

	public Vector<Hashtable<String, Object>> getNoPricePnList(DBBean db) throws SQLException
	{
		String sql = "   select mss_util.code2name(COM_PART_SYS_ID,'partnumber') pn ,"
			+ "   decode(ROUND( SP_PRICE_UTIL.get_part_cost(sd.com_part_sys_id,'TSD(MOBO)-PMS') *o.DISCOUNT_RATE*std.SELECT_CODE,2),'','No Price',ROUND( SP_PRICE_UTIL.get_part_cost(sd.com_part_sys_id,'TSD(MOBO)-PMS') *o.DISCOUNT_RATE*std.SELECT_CODE,2)) as MOBO_PRICE,"
			+ "   mss_util.code2name(COM_PART_SYS_ID,'partname') PN_DESC"
			+ "   from sp_sale_order_main sm,sp_sale_order_Detail sd,organization o,ep.select_type_detail std"
			+ "   where sm.sp_sale_order_id = sd.sp_sale_order_id and  sd.REF_PRICE is null and sm.sp_sale_order_id= '"
			+ m7476Form.getSp_sale_order_id() + "'"
			+ "   and std.type_id = 'CL0000911' AND std.status = '1' and std.select_id = o.currency and o.org_id = '"
			+ m7476Form.getDepot_id() + "'";

		// " and stock.com_part_sys_id(+) = sd.com_part_sys_id ";
		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
		return v;
	}

	public Vector<Hashtable<String, Object>> getAllSpOrderListByOrderId(DBBean db) throws SQLException
	{
		String sql ="SELECT   sd.sp_sale_order_line_id, sm.sp_sale_order_id,   sd.order_qty,  "
		+ "       mss_util.code2name (sd.com_part_sys_id, 'partnumber') pn,  "
		+ "       DECODE (sd.REF_PRICE, '', 'No Price', ROUND (NVL (sd.REF_PRICE, 0), 2)) UNIT_PRICE, "
		+ "		  decode( sd.actual_price,'','No Price',ROUND(sd.actual_price ,2)) ACTUAL_PRICE, "
		+ "       mss_util.get_codename('currency', sm.currency) currency,  "
		+ "      NVL (sd.Part_Desc, mss_util.code2name (sd.com_part_sys_id, 'partname')) PN_DESC,"
		+ "		sm.DELIVERY_FEE , mss_util.get_codename('SP_SALE_DELIVERY',sm.delivery_option) delivery_option  "
		+ "  FROM sp_sale_order_main sm, sp_sale_order_Detail sd   "
		+ " WHERE sm.sp_sale_order_id = sd.sp_sale_order_id(+)  "
		+ "   AND sm.sp_sale_order_id = '"+ m7476Form.getSp_sale_order_id() + "'  "
		+ "   AND sm.depot_id = '" + m7476Form.getDepot_id() + "' ";
		// " and stock.com_part_sys_id(+) = sd.com_part_sys_id ";
		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
		return v;
	}

	//get Sp Order line list
	public Vector<Hashtable<String, Object>> getSpOrderListByOrderId(DBBean db) throws SQLException
	{
		String sql = "   select ROWNUM-1 item,nvl2(c.PICTURE_CHOOSE,'Y','N')PICTURE_CHOOSE, sm.REMARKS,sd.sp_sale_order_line_id,"
			+ " sm.sp_sale_order_id,sd.com_part_sys_id,sd.order_qty,mss_util.code2name(sd.com_part_sys_id,'partnumber') pn,"
			+ "  decode(sd.REF_PRICE,'','No Price',ROUND(sd.REF_PRICE ,2))  UNIT_PRICE,std.SELECT_Name currency,"
			+ "  decode(sd.actual_price ,'','No Price',ROUND(sd.actual_price ,2)) ACTUAL_PRICE,"
			+ "  decode(sd.actual_price,'','No Price',ROUND(sd.actual_price*sd.order_qty ,2))  SUBTOTAL,"
			+ "   NVL (mss_util.get_pn_stock_qty (sd.com_part_sys_id, '" + m7476Form.getDepot_id()+ "', 'GOOD' ),0) qty,"
			+ "    nvl(mss_util.code2name(sd.part_mordel_id ,'model'),mss_util.code2name (sd.com_part_sys_id, 'PART2MODEL')) model_name,"
			+ " sd.part_mordel_ID model,nvl(sd.Part_Desc,mss_util.code2name(sd.com_part_sys_id,'partname')) PN_DESC"
			+ "    from sp_sale_order_main sm,sp_sale_order_Detail sd,com_part c," + "    ep.select_type_detail std"
			+ "    where sm.sp_sale_order_id = sd.sp_sale_order_id(+) "
			+ "     AND sd.COM_PART_SYS_ID = c.COM_PART_SYS_ID and sm.sp_sale_order_id = '"
			+ m7476Form.getSp_sale_order_id() + "' and std.type_id = 'CL0000911' AND std.status = '1'  "
			+ "      and std.select_id = sm.currency and sm.depot_id = '" + m7476Form.getDepot_id() + "'"
			+ "      AND sm.status in ('1')";

		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
		if (v != null)
		{
			
			double totalPrice = 0.00;
//			String currency = "";
			for (int i = 0; i < v.size(); i++)
			{
				/*String querySpSalePrice = "select sp_price_util.GET_SPECIAL_PRICE ('"+comSysId+"', '"+NullTranslator.avoidNull(v.get(i).get("PN"))+"', '"+NullTranslator.avoidNull(v.get(i).get("CURRENCY"))+"') SP_SALE_PRICE from dual";
				List <Map<String,Object>> list = db.getQueryByNamedParam(querySpSalePrice, null);
				double salePrice = JavaLangUtil.parseDouble(NullTranslator.avoidNull(list.get(0).get("SP_SALE_PRICE")));
				if(salePrice!=0){
					v.get(i).put("ACTUAL_PRICE", salePrice);
					v.get(i).put("UNIT_PRICE", salePrice);
				}*/
				String price = (v.get(i)).get("UNIT_PRICE").toString();

				String qty = (v.get(i)).get("ORDER_QTY").toString();
//				currency = (v.get(i)).get("CURRENCY").toString();
				if (!price.equals("No Price"))
					totalPrice += Double.parseDouble(price) * Double.parseDouble(qty);

				//v.get(i).put("SUBTOTAL", Double.parseDouble(price) * Double.parseDouble(qty));

			}
			totalPrice = (double) Math.round(totalPrice * 100) / 100;
			m7476Form.setTotalPrice(""+totalPrice);
		}
		return v;
	}

//	public Vector<Hashtable<String, Object>> getSpTotalOrderList(DBBean db) throws Exception
//	{// status 1 : created;5 :rejected
//		String sql = "    select sm.REMARKS,sm.sp_sale_order_id,mss_util.get_forwarder(sm.depot_id) depot_name,sm.depot_id,mss_util.get_forwarder(sm.customer_id) customer_name"
//			+ "    ,to_char(sm.create_date,'DD-Mon-YYYY') create_date,nvl(sum(sd.order_qty),0) qty, mss_util.get_codename ('SP_SALE_ORDER_STATUS', sm.status) order_status"
//			+ "    from sp_sale_order_detail sd,sp_sale_order_main sm "
//			+ "    where sd.sp_sale_order_id(+) = sm.sp_sale_order_id and sm.status in ('1') and VALID_STATUS = '1' and sm.depot_id = '"
//			+ m7476Form.getDepot_id() + "'"
//			+ "    group by sm.sp_sale_order_id,sm.depot_id,sm.customer_id,sm.create_date, sm.status,sm.REMARKS";
//		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
//		return v;
//	}

//	public Vector<Hashtable<String, Object>> getSpTotalOrderListWeb(DBBean db, String customer_id) throws Exception
//	{// status 1 : created;5 :rejected
//		String sql = "    select sm.REMARKS,sm.sp_sale_order_id,mss_util.get_forwarder(sm.depot_id) depot_name,sm.depot_id,mss_util.get_forwarder(sm.customer_id) customer_name"
//			+ "    ,to_char(sm.create_date,'DD-Mon-YYYY') create_date,nvl(sum(sd.order_qty),0) qty, mss_util.get_codename ('SP_SALE_ORDER_STATUS', sm.status) order_status"
//			+ "    from sp_sale_order_detail sd,sp_sale_order_main sm "
//			+ "    where sd.sp_sale_order_id(+) = sm.sp_sale_order_id and sm.status in ('1') and VALID_STATUS = '1' and sm.customer_id = '"
//			+ customer_id + "'"
//			+ "    group by sm.sp_sale_order_id,sm.depot_id,sm.customer_id,sm.create_date, sm.status,sm.REMARKS";
//		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
//		return v;
//	}

	public Vector<Hashtable<String, Object>> getSpOrderDetail(DBBean db, String vatRate) throws SQLException
	{
		String sql = "   select sm.sp_sale_order_id,o.DISCOUNT_RATE,std.SELECT_Name currency, ROUND(sum(sd.actual_price*sd.order_qty) ,2) Items_Subtotal,"
			+ "   ROUND(sum(sd.actual_price*sd.order_qty) *" + vatRate
			+ ",2) VAT, ROUND(sum(sd.actual_price*sd.order_qty) *(1+" + vatRate + "),2) Total_Amount, "
			+ "   mss_util.get_forwarder(sm.depot_id) depot_name from sp_sale_order_main sm,sp_sale_order_Detail sd ,com_part c "
			+ "    ,organization o,ep.select_type_detail std"
			+ "   where sm.sp_sale_order_id = sd.sp_sale_order_id and sd.com_part_sys_id = c.com_part_sys_id "
			+ "   and sm.SP_SALE_ORDER_ID = '" + m7476Form.getSp_sale_order_id() + "' and c.status =1 "
			+ "     and sm.customer_id = o.org_id and sm.customer_id = o.org_id and std.type_id = 'CL0000911' AND std.status = '1'  "
			+ "     and std.select_id = o.currency and sm.depot_id = '" + m7476Form.getDepot_id() + "'"
			+ "   group by sm.sp_sale_order_id,sm.depot_id,std.select_name,std.select_code,o.discount_rate ";
		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
		return v;
	}

	/**
	 * get Sp sale order main info by its id (VAT_RATE, delivery depot Country, Currency ID and Currency Name 
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	private Vector<Hashtable<String, Object>> getSpOrderMainInfo(DBBean db) throws SQLException
	{
		String sql = "     select o.VAT_RATE ,a.AREA_EN_NAME , sm.CURRENCY"
			+ "		, mss_util.get_codename('currency',sm.currency) currency_name"
			+ "	from sp_sale_order_main sm,   AREA a, organization o"
			+ "     where   o.org_id = sm.depot_id and SP_SALE_ORDER_ID = '" + m7476Form.getSp_sale_order_id()
			+ "' and o.area_sys_id = a.area_sys_id";
		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
		return v;
	}

	public Vector<Hashtable<String, Object>> getSpOrderAddrInfo(DBBean db, String addr_type) throws SQLException
	{
		String sql = "  select * from org_address " + "  where org_id = '" + m7476Form.getCustomer_id()
			+ "' and addr_type = '" + addr_type + "' and PRIMARY_FLAG = 'Y'";
		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
		return v;
	}

//	public Vector<Hashtable<String, Object>> getSpOpenOrderList(DBBean db, String tpm_id, String orderStatus)
//		throws SQLException
//	{
//		String sql = "    SELECT * FROM (SELECT   sd.sp_sale_order_id, sm.po_number,"
//			+ "                  mss_util.get_forwarder(sm.customer_id) CUSTOMERNAME,sm.customer_id, to_char(sm.po_date,'DD-Mon-YYYY') po_date, SUM (sd.order_qty) t_order_qty,"
//			+ "                  std.SELECT_Name ||' '|| ROUND(SUM (ACTUAL_PRICE)*sum(sd.order_qty),2) price, nvl(ss.ship_qty,0) t_ship_qty,(sum(sd.order_qty) - nvl(ss.ship_qty,0)) availabelqty "
//			+ // std.SELECT_Name ||' '|| ROUND(SUM
//			  // (gop.price)*std.SELECT_CODE,2) price
//			"             FROM sp_sale_order_main sm,sp_sale_order_detail sd,(select sp_sale_order_id, sum(ssd.ship_qty) ship_qty FROM sp_sale_ship_detail ssd ,sp_sale_order_detail sod "
//			+ "     where ssd.sp_sale_order_line_id = sod.sp_sale_order_line_id group by sod.sp_sale_order_id) ss,"
//			+ "                  org_address oa,ep.select_type_detail std," + // organization
//																			  // o,gtk_oow_price
//																			  // gop,
//			"                  com_part c"
//			+ "            WHERE sm.sp_sale_order_id = sd.sp_sale_order_id AND sm.sp_sale_order_id = ss.sp_sale_order_id(+)"
//			+ "             and oa.addr_sys_id(+) = sm.sp_sale_ship_addr_id" + // and
//																			   // sm.customer_id
//																			   // =
//																			   // o.org_id
//																			   // AND
//																			   // gop.item_number
//																			   // =
//																			   // c.com_part_id
//			"              and std.type_id = 'CL0000911' AND std.status = '1'  "
//			+ "              and std.select_id = sm.currency and sm.depot_id = '" + tpm_id + "'" + // and
//																								   // std.select_id
//																								   // =
//																								   // o.currency
//			"              AND c.com_part_sys_id = sd.com_part_sys_id  and c.status =1" + // and
//																						  // PRICE_BOOK
//																						  // =
//																						  // 'TSD-IBU
//																						  // (Standard)'
//
//		"      and sm.STATUS in (" + orderStatus + ")   GROUP BY sd.sp_sale_order_id,sm.currency,   "
//			+ "                  sm.po_number," + "                  sm.customer_id,"
//			+ "                  sm.po_date,std.SELECT_Name,ss.ship_qty order by CUSTOMERNAME,sm.po_number) t"
//			+ "         WHERE t.t_order_qty > t.t_ship_qty";
//
//		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
//		return v;
//	}

	public void setSpOrderAddr(Vector<Hashtable<String, Object>> shipAddrInfo,
		Vector<Hashtable<String, Object>> billAddrInfo) throws Exception
	{

		m7476Form.setBillAddress1((billAddrInfo.get(0)).get("ADDRL1").toString());
		m7476Form.setBillAddress2((billAddrInfo.get(0)).get("ADDRL2").toString());
		m7476Form.setBillTown((billAddrInfo.get(0)).get("CITY").toString());
		m7476Form.setBillCompany((billAddrInfo.get(0)).get("COMPANY_NAME").toString());
		m7476Form.setBillContactName((billAddrInfo.get(0)).get("CONTACT_FIRNAME").toString());
		m7476Form.setBillCounty((billAddrInfo.get(0)).get("COUNTY").toString());
		m7476Form.setBillCountry((billAddrInfo.get(0)).get("COUNTRY").toString());
		m7476Form.setBillPostcode((billAddrInfo.get(0)).get("POSTCODE").toString());
		m7476Form.setBillContactTel((billAddrInfo.get(0)).get("TELEPHONE").toString());
		m7476Form.setBillEmail((billAddrInfo.get(0)).get("E_MAIL").toString());

		m7476Form.setShipEmail((shipAddrInfo.get(0)).get("E_MAIL").toString());
		m7476Form.setShipAddrId((shipAddrInfo.get(0)).get("ADDR_SYS_ID").toString());
		m7476Form.setShipAddress1((shipAddrInfo.get(0)).get("ADDRL1").toString());
		m7476Form.setShipAddress2((shipAddrInfo.get(0)).get("ADDRL2").toString());
		m7476Form.setShipTown((shipAddrInfo.get(0)).get("CITY").toString());
		m7476Form.setShipCompany((shipAddrInfo.get(0)).get("COMPANY_NAME").toString());
		m7476Form.setShipContactName((shipAddrInfo.get(0)).get("CONTACT_FIRNAME").toString());
		m7476Form.setShipCounty((shipAddrInfo.get(0)).get("COUNTY").toString());
		m7476Form.setShipCountry((shipAddrInfo.get(0)).get("COUNTRY").toString());
		m7476Form.setShipPostcode((shipAddrInfo.get(0)).get("POSTCODE").toString());
		m7476Form.setShipContactTel((shipAddrInfo.get(0)).get("TELEPHONE").toString());

	}

//	public void setCustomerList(DBBean db) throws Exception
//	{
//		Vector<Hashtable<String, Object>> selectTypeList = getCustomerList(db);
//		ArrayList<String> selectTypeLabel = new ArrayList<String>();
//		ArrayList<String> selectTypeVal = new ArrayList<String>();
//		selectTypeLabel.add("Please Select");
//		selectTypeVal.add("");
//		if (selectTypeList != null)
//		{
//			for (int i = 0; i < selectTypeList.size(); i++)
//			{
//				selectTypeVal.add((String) (selectTypeList.get(i)).get("ORG_ID"));
//				selectTypeLabel.add((String) (selectTypeList.get(i)).get("ORG_ENG_NAME"));
//			}
//		}
//		m7476Form.setCustomerLabels(selectTypeLabel);
//		m7476Form.setCustomerValues(selectTypeVal);
//	}

//	public void setDepotList(DBBean db) throws Exception
//	{
//		Vector<Hashtable<String, Object>> selectTypeList = getDepotList(db, m7476Form.getCustomer_id());
//		ArrayList<String> selectTypeLabel = new ArrayList<String>();
//		ArrayList<String> selectTypeVal = new ArrayList<String>();
//		selectTypeLabel.add("Please Select");
//		selectTypeVal.add("");
//		if (selectTypeList != null)
//		{
//			for (int i = 0; i < selectTypeList.size(); i++)
//			{
//				selectTypeVal.add((String) (selectTypeList.get(i)).get("ORG_ID"));
//				selectTypeLabel.add((String) (selectTypeList.get(i)).get("ORG_ENG_NAME"));
//			}
//		}
//		m7476Form.setDepotLabels(selectTypeLabel);
//		m7476Form.setDepotValues(selectTypeVal);
//	}

	/**
	 * addSPOrderMain
	 *
	 * @param db
	 *            DBBean
	 * @throws SQLException
	 * @return String
	 */
	private String addSPOrderMain(DBBean db) throws SQLException
	{
		String sql = "";
		sql = "  select * from org_address " + "  where org_id = '" + m7476Form.getCustomer_id()
			+ "' and addr_type = '7' and PRIMARY_FLAG = 'Y'";
		Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
		String sp_ship_addr_id = "";
		if (v != null)
			sp_ship_addr_id = (v.get(0)).get("ADDR_SYS_ID").toString();

		sql = "  select * from ORGANIZATION " + "  where org_id = '" + m7476Form.getCustomer_id() + "' ";
		v = db.getQuery(sql, null);
		String currency_id = (v.get(0)).get("CURRENCY").toString();

		String sp_sale_order_id = db.getSequence("SP", "SP_SALE_SEQ", 7) + "a";
		sql = "insert into sp_sale_order_main (SP_SALE_ORDER_ID,CUSTOMER_ID,DEPOT_ID,currency,CREATE_BY,SP_SALE_SHIP_ADDR_ID,Status,VALID_STATUS,CREATE_DATE) "
			+ " values (?, ?, ?,?,?,?,1,1,  current_date)";
		String[] aParam = { sp_sale_order_id, m7476Form.getCustomer_id(), m7476Form.getDepot_id(), currency_id,
			empSysId, sp_ship_addr_id };
		db.executeDML(sql, aParam);

		return sp_sale_order_id;
	}

	/**
	 * addSPOrder
	 *
	 * @param db
	 *            DBBean
	 * @throws SQLException
	 * @return String
	 */
	public String addSPOrder(DBBean db) throws SQLException
	{
		String sp_sale_order_id = m7476Form.getSp_sale_order_id();
		String sql;
 
		String sp_sale_order_line_id = db.getSequence("SPD", "SP_SALE_SEQ", 7);
		if (m7476Form.getCom_part_sys_id().equals(""))
		{
			sql = "insert into sp_sale_order_Detail (SP_SALE_ORDER_LINE_ID,SP_SALE_ORDER_ID,COM_PART_SYS_ID,Part_Desc,part_mordel_ID,ORDER_QTY,CREATE_BY,CREATE_DATE) "
				+ " values (?, ?, ?,?,?,?,?,  current_date)";
			String[] aParam = { sp_sale_order_line_id, sp_sale_order_id, sp_sale_order_line_id, m7476Form.getPartDesc(),
				m7476Form.getModelSysId(), "" + m7476Form.getOrder_qty(), empSysId };
			db.executeDML(sql, aParam);
		}
		else
		{
			sql = "insert into sp_sale_order_Detail (SP_SALE_ORDER_LINE_ID,SP_SALE_ORDER_ID,COM_PART_SYS_ID,ORDER_QTY,REF_PRICE,ACTUAL_PRICE,CREATE_BY,CREATE_DATE) "
				+ " values (?, ?, ?,?,?,?,?,  current_date)";
			String[] aParam = { sp_sale_order_line_id, sp_sale_order_id, m7476Form.getCom_part_sys_id(),
				"" + m7476Form.getOrder_qty(), m7476Form.getPartPrice(), m7476Form.getPartPrice(), empSysId };
			db.executeDML(sql, aParam);
		}
		return sp_sale_order_id;
	}

	/**
	 * removeSPOrder
	 *
	 * @param db
	 *            DBBean
	 * @throws SQLException
	 * @return String
	 
	public void removeSPOrder(DBBean db) throws SQLException
	{
		String sp_sale_order_line_id = m7476Form.getSp_sale_order_line_id();
		String sql;
		sql = "delete from sp_sale_order_Detail where sp_sale_order_line_id = ?";
		String[] aParam = { sp_sale_order_line_id };
		db.executeDML(sql, aParam);
	}*/

	/**
	 * confirmOrder
	 *
	 * @param db
	 *            DBBean
	 * @throws SQLException
	 * @return String sp Sale Order Status (2 = Pending for Approve,3 = Approved
	 *         )
	 */
	public String confirmOrder(DBBean db) throws SQLException
	{
		String sql;
		String addr_sys_id = m7476Form.getShipAddrId();
		String poNumber = m7476Form.getPo_number(), poDate = m7476Form.getPoDate();
		if (addr_sys_id.equals(""))
		{
			addr_sys_id = db.getSequence("ADDR", "ADDR_SYS_ID", 10);
			sql = "insert into org_address (ADDR_SYS_ID,ORG_ID,ADDRL1,ADDRL2,CITY,COUNTRY,POSTCODE,CONTACT_FIRNAME,COMPANY_NAME,E_MAIL,ADDR_TYPE) "
				+ " values(?,?,?,?,?,?,?,?,?,?,7)";

			Object[] aParam = { addr_sys_id, m7476Form.getCustomer_id(), m7476Form.getShipAddress1(),
				m7476Form.getShipAddress2(), m7476Form.getShipTown(), m7476Form.getShipCountry(),
				m7476Form.getShipPostcode(), m7476Form.getShipContactName(), m7476Form.getShipCompany(),
				m7476Form.getShipEmail() };
			db.executeDML(sql, aParam);
		}
		String sp_sale_order_id = m7476Form.getSp_sale_order_id();
		String spSaleOrderStatus = changeSPOrderStatus(db);
		sql = "update sp_sale_order_main set DISCOUNT_RATE=?, REMARKS=?, Status =?, Vat_rate = ?,"
			+ "  SP_SALE_SHIP_ADDR_ID=?,PO_NUMBER =?,PO_DATE = to_date(?,'DD-MM-YYYY') ,Confirm_DATE = current_date"
			+ "	, DELIVERY_OPTION=?, DELIVERY_FEE=? "
			+ " where SP_SALE_ORDER_ID =?";
		if (poNumber == null)
			poNumber = "";
		if (poDate == null)
			poDate = "";
		String[] aParam_m = { m7476Form.getDiscountRate(), m7476Form.getStrRemark(), spSaleOrderStatus,
			m7476Form.getVatRate(), addr_sys_id, poNumber, poDate,
			m7476Form.getRadDeliveryOption(), m7476Form.getDeliveryFee(), sp_sale_order_id};

		db.executeDML(sql, aParam_m);

		return spSaleOrderStatus;
	}

	//calculate order status: Pending PN (11), Pending Price(12), Approved(3)
	private String changeSPOrderStatus(DBBean db) throws SQLException
	{
		String sp_sale_order_id = m7476Form.getSp_sale_order_id();
		String sql;
		String order_status = "11";
		sql = " select count(cp.COM_PART_SYS_ID) pn,count(SP_SALE_ORDER_LINE_ID) ORDER_Qty,count(decode(ACTUAL_PRICE,0,'',ACTUAL_PRICE)) a_price "
			+ "   from sp_sale_order_Detail  ssod, com_part cp where sp_sale_order_id = ? and ssod.com_part_sys_id = cp.com_part_sys_id(+)";
		String[] aParam = { sp_sale_order_id };
		Vector<Hashtable<String, Object>> v = db.getQuery(sql, aParam);
		if (v != null)
		{
			String pnCount = (v.get(0)).get("PN").toString();
			String orderCount = (v.get(0)).get("ORDER_QTY").toString();
			String priceCount = (v.get(0)).get("A_PRICE").toString();
			if (Integer.parseInt(orderCount) > Integer.parseInt(pnCount))
				order_status = "11";
			else if ((Integer.parseInt(orderCount) > Integer.parseInt(priceCount)))
				order_status = "12";
			else
				order_status = "3";
		}

		return order_status;

	}

	/**
	 * doModifySPOrder
	 *
	 * @param db
	 *            DBBean
	 * @throws SQLException
	 */
	public void modifySPOrderLine(DBBean db) throws SQLException
	{
		String sp_sale_order_line_id = m7476Form.getSp_sale_order_line_id();
		int aOrderQty = m7476Form.getOrder_qty_m();
		// String actualPrice = m7476Form.getActual_price_m();

		if (aOrderQty == 0)
		{
			removeSPOrderLine(db);
		}
		else
		{
			String sql = "update sp_sale_order_Detail set  ORDER_QTY = ? " + " where sp_sale_order_line_id = ?";
			String[] aParam = { "" + aOrderQty, sp_sale_order_line_id };
			db.executeDML(sql, aParam);
		}

	}

	/**
	 * removeSPOrderLine
	 *
	 * @param db
	 *            DBBean
	 * @throws SQLException
	 */
	public void removeSPOrderLine(DBBean db) throws SQLException
	{
		String sp_sale_order_line_id = m7476Form.getSp_sale_order_line_id();
		String sql;
		sql = "delete from sp_sale_order_Detail where sp_sale_order_line_id = ?";
		String[] aParam = { sp_sale_order_line_id };
		db.executeDML(sql, aParam);
	}
	
	public String sendSpOrderApplyEmail(DBBean db, HttpServletRequest request, HttpSession session, String spOrderId, String depotId, String orderStatus)  
		throws MalformedURLException
	{
        //this TAG_LANG is for  Registration auto-email
        String lang = MSSAction.getLang(request, session);
        String funcId = "M7476_CREATED";
		
		String url = "/MSS/sendMailAction.do?method=sendMail&funcId=" + funcId 
			+ "&lang=" + lang 
			+ "&SP_SALE_ORDER_ID="+ spOrderId 
			+ "&DEPOT_ID=" + depotId
			+ "&SP_SALE_ORDER_STATUS=" + orderStatus;

		String moduleURL = JavaLangUtil.getRequestUrl(request);

		// send auto mail to the related person
		DownPage downPage = new DownPage();
		URL oUrl = new URL(moduleURL + url);
		downPage.setUrl(oUrl);
		// send mail by invoking web url
		downPage.download();
		
		
        if (!orderStatus.equals("3"))
        {
        	//send no price email 
        	funcId = "M7476_NO_PRICE";
        	url = "/MSS/sendMailAction.do?method=sendMail&funcId=" + funcId 
    			+ "&lang=" + lang 
    			+ "&SP_SALE_ORDER_ID="+ spOrderId 
    			+ "&DEPOT_ID=" + depotId;
        	oUrl = new URL(moduleURL + url);
    		downPage.setUrl(oUrl);
    		// send mail by invoking web url
    		downPage.download();
        }
        
        return null;
		
	}
	
	 
	public void initWeb(DBBean db, String com_id) throws Exception
	{
		Vector<Hashtable<String, Object>> depotList = getDepotList(db, com_id);

		if (depotList != null)
		{
			m7476Form.setDepot_id((String) (depotList.get(0)).get("ORG_ID"));
			m7476Form.setDepotName((String) (depotList.get(0)).get("ORG_ENG_NAME"));
			m7476Form.setVatRate((depotList.get(0)).get("VAT_RATE").toString());
			m7476Form.setCustomer_id(com_id);
			Vector<Hashtable<String, Object>> spOrderList = getSpOrderInfoByCustomerId(db, com_id);
			if (spOrderList != null)
			{
				m7476Form.setSp_sale_order_id((spOrderList.get(0)).get("SP_SALE_ORDER_ID").toString());
				m7476Form.setItemQty((spOrderList.get(0)).get("ITEM_QTY").toString());
				m7476Form.setQty((spOrderList.get(0)).get("ORDER_QTY").toString());
				m7476Form.setTotalPrice((spOrderList.get(0)).get("PRICE").toString());
			}
			else
			{

				m7476Form.setSp_sale_order_id(addSPOrderMain(db));
				m7476Form.setItemQty("0");
				m7476Form.setQty("0");
				m7476Form.setTotalPrice("0");
			}
			
			//init currency name
			List<Hashtable<String, Object>> orderMainInfo = getSpOrderMainInfo(db);
			m7476Form.setCurrencyName(NullTranslator.avoidNull(orderMainInfo.get(0).get("CURRENCY_NAME")));
			
			//init delivery fee
			String currencyId = (String)orderMainInfo.get(0).get("CURRENCY");
			List<Map<String, Object>> optionList=getDeliveryOptions(db, com_id, m7476Form.getDepot_id(), currencyId);
			m7476Form.setDeliveryOptionList(optionList);
		}

	}

	public void setShipAddrInfo(DBBean db) throws Exception
	{

		// m7476Form.setDepotName(request.getParameter("depotName"));
		// m7476Form.setSp_sale_order_id(request.getParameter("sp_sale_order_id"));
		// m7476Form.setDepot_id(request.getParameter("depot_id"));
		// m7476Form.setCustomer_id(request.getParameter("customer_id"));
		Vector<Hashtable<String, Object>> spOrderList = getSpOrderListByOrderId(db);
		String spLineId = "";
		if (null != spOrderList)
			spLineId = (spOrderList.get(0)).get("SP_SALE_ORDER_LINE_ID").toString();
		if (spLineId.equals(""))
		{
			m7476Form.setSpOrderList(null);
		}
		else
		{
			m7476Form.setSpOrderList(spOrderList);
		}
		// get address info
		Vector<Hashtable<String, Object>> shipAddrInfo = getSpOrderAddrInfo(db, "7");
		Vector<Hashtable<String, Object>> billAddrInfo = getSpOrderAddrInfo(db, "8");
		if (shipAddrInfo != null && billAddrInfo != null)
		{
			setSpOrderAddr(shipAddrInfo, billAddrInfo);
		}

		Vector<Hashtable<String, Object>> spOrderVat = getSpOrderMainInfo(db);
		String vat_rate = "";
		String tpmCountry = "";
		if (spOrderVat != null)
		{
			vat_rate = (spOrderVat.get(0)).get("VAT_RATE").toString();
			tpmCountry = (spOrderVat.get(0)).get("AREA_EN_NAME").toString();
			if (!tpmCountry.equals(m7476Form.getShipCountry()))
				vat_rate = "0";
		}
		m7476Form.setVatRate(vat_rate);
		Vector<Hashtable<String, Object>> spOrderDetail = getSpOrderDetail(db, vat_rate);
		if (spOrderDetail != null)
		{
			m7476Form.setSubtotal((spOrderDetail.get(0)).get("CURRENCY").toString() + " "
				+ (spOrderDetail.get(0)).get("ITEMS_SUBTOTAL").toString());
			m7476Form.setDepotName((spOrderDetail.get(0)).get("DEPOT_NAME").toString());
			m7476Form.setTotalAmount((spOrderDetail.get(0)).get("CURRENCY").toString() + " "
				+ (spOrderDetail.get(0)).get("TOTAL_AMOUNT").toString());
			m7476Form.setVat((spOrderDetail.get(0)).get("VAT").toString());
			m7476Form.setDiscountRate((spOrderDetail.get(0)).get("DISCOUNT_RATE").toString());
		}
	}
	
	/**
	 * check Sp Pn validity :
	 * 1. does it already exists in current sp order lines? M7476DWRBean.checkRepeatPnByOrderIdPN(spOrderID, pn
	 * 
	 * then insert sp into order lines   insertPartToDB
	 * @param db
	 * @param pn
	 * @param spSaleOrderID
	 * @return null if successful, else return error message
	 * @throws SQLException 
	 */
	public String addSpPn(DBBean db, String pn, String spSaleOrderID, 
		String comPartSysId, int order_qty,String partPrice, String empSysId) 
		throws SQLException
	{
		//check pn duplication in the lines
		String sql = "select  * from sp_sale_order_main sm,sp_sale_order_Detail sd,com_part cp  "
			+ " where sm.sp_sale_order_id = sd.sp_sale_order_id and sm.sp_sale_order_id='" + spSaleOrderID
			+ "' and sd.com_part_sys_id = cp.com_part_sys_id and cp.com_part_id = '" + pn + "'";
		List<Map<String, Object>> v = db.getQueryByNamedParam(sql, null);
		if (null != v)
			return "Duplicated PN :" + pn + "! Please just update its Qty in the existed line.";
		
		 
		
		//insert line into db
        String sp_sale_order_line_id = db.getSequence("SPD", "SP_SALE_SEQ", 7);
        sql = "insert into sp_sale_order_Detail (SP_SALE_ORDER_LINE_ID,SP_SALE_ORDER_ID,COM_PART_SYS_ID,ORDER_QTY,"
        	+ "	REF_PRICE,ACTUAL_PRICE,CREATE_BY,CREATE_DATE) "
            + " values (?, ?, ?,?,?,?,?,  current_date)";
        String[] aParam =
        {
            sp_sale_order_line_id, spSaleOrderID, comPartSysId,
            "" + order_qty, partPrice, partPrice, empSysId
        };
        db.executeDML(sql, aParam);
        
        return null;
		
	}
	/**
	 * 
	 * @param db
	 * @param sp_sale_order_line_id
	 * @param comPartSysId
	 * @param order_qty
	 * @return
	 * @throws SQLException
	 */
	public String updateSpQty(DBBean db, String sp_sale_order_line_id, 
		String comPartSysId, int order_qty) throws SQLException
	{
		String sql = "update sp_sale_order_Detail set  ORDER_QTY = ? " + " where sp_sale_order_line_id = ?";
		Object[] aParam =        {
              order_qty, sp_sale_order_line_id
        };
        db.executeDML(sql, aParam);
        return null;
		
	}

	/**
	 * get all category
	 * @param com_id
	 * @param db
	 * @throws SQLException 
	 */
	public List<Map<String,Object>> getAllCategory(String com_id,  DBBean db) throws SQLException {
		String sql = "SELECT PM_PART_CATEGORY_SYS_ID, PM_PART_CATEGORY_NAME "
				+ "     FROM PM_PART_CATEGORY "
				+ "    WHERE STATUS = '1' AND eshop_part_flag = 'Y' "
				+ "    UNION "
				+ "   SELECT pm_part_category_id, "
				+ "          mss_util.code2name (pm_part_category_id, 'category') "
				+ "     FROM SP_SALE_CUSTOMERS_EX_CATEGORY "
				+ "    WHERE org_id = '"+com_id+"' AND disable_date IS NULL "
				+ " ORDER BY PM_PART_CATEGORY_NAME ";
		List<Map<String,Object>>list = db.getQueryByNamedParam(sql, null);
		return list;
	}
	
}
