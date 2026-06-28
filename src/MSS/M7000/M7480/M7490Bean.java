package MSS.M7000.M7480;

import java.sql.*;
import java.util.*;

import com.mitac.db.*;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

/**
 * <p>Title: </p>
 *
 * <p>Description: </p>
 *
 * <p>Copyright: Copyright (c) 2009</p>
 *
 * <p>Company: </p>
 *
 * @author not attributable
 * @version 1.0
 */
public class M7490Bean
{

	M7490ActionForm m7490Form=null;
	String empSysId = "";

	public M7490Bean(M7490ActionForm oForm ,String empSysId)
	{
		this.empSysId = empSysId;
		m7490Form = oForm;
	}


	public Vector<Hashtable<String,Object>> getSpSaleOrderDetail(DBBean db) throws SQLException
	{
		String sql = "    select MSS_UTIL.get_codename('currency',sm.CURRENCY) CURRENCY ,DECODE (sd.ref_price,'', 'No Price', ROUND (nvl(sd.ref_price,0), 2) )  REF_PRICE,DECODE (sd.actual_price,'', 'No Price',ROUND (nvl(sd.actual_price,0), 2) ) ACTUAL_PRICE,sd.sp_sale_order_line_id,sd.com_part_sys_id,mss_util.code2name(sd.com_part_sys_id,'partname') PN_DESC,mss_util.code2name(sd.com_part_sys_id,'partnumber') pn ,"+
			"    sd.order_qty,nvl(sum(ss.ship_qty),0) ship_qty ,(sd.order_qty - nvl(sum(ss.ship_qty),0)) available_qty  from sp_sale_order_main sm,sp_sale_order_Detail sd ,sp_sale_ship_detail ss" +
			"   where sd.sp_sale_order_line_id = ss.sp_sale_order_line_id(+) and sd.sp_sale_order_id ='"+m7490Form.getSp_sale_order_id()+"' and sd.sp_sale_order_id = sm.sp_sale_order_id "+
			"   group by sd.sp_sale_order_line_id,sd.com_part_sys_id,sd.order_qty,sd.REF_PRICE,ACTUAL_PRICE,sm.CURRENCY" ;
		Vector<Hashtable<String,Object>> v = db.getQuery(sql,null);
		return v;
	}

	/**
	 * getSpSaleOrderDetail
	 *
	 * @param db DBBean
	 * @throws SQLException
	 */
	public Hashtable<String,Object> getSpSaleOrderInfo(DBBean db) throws SQLException
	{
		String sql = " SELECT sm.sp_sale_order_id,mss_util.get_codename ('SP_SALE_ORDER_STATUS', sm.status) status," +
			"        oa_s.company_name company_name_s,oa_b.company_name company_name_b,"
			+ "		oa_s.contact_firname contact_firname_s,  oa_s.telephone telephone_s," +
			"        DECODE (oa_s.addrl1, '', '', '<br>'||oa_s.addrl1 ) addrl1_s," +
			"        DECODE (oa_s.addrl2, '', '', '<br>'||oa_s.addrl2 ) addrl2_s," +
			"        DECODE (oa_s.city, '', '', '<br>'||oa_s.city ) city_s," +
			"        DECODE (oa_s.country, '', '', '<br>'||oa_s.country ) country_s," +
			"        DECODE (oa_s.postcode, '', '', '<br>'|| oa_s.postcode ) postcode_s," +
			"        oa_b.contact_firname contact_firname_b,  oa_b.telephone telephone_b," +
			"        DECODE (oa_b.addrl1, '', '', '<br>'||oa_b.addrl1 ) addrl1_b," +
			"        DECODE (oa_b.addrl2, '', '', '<br>'||oa_b.addrl2 ) addrl2_b," +
			"        DECODE (oa_b.city, '', '', '<br>'||oa_b.city ) city_b," +
			"        DECODE (oa_b.country, '', '', '<br>'||oa_b.country ) country_b," +
			"        DECODE (oa_b.postcode, '', '', '<br>'|| oa_b.postcode ) postcode_b," +
			"        TO_CHAR (sm.create_date, 'dd-Mon-yyyy') create_date," +
			"        mss_util.get_emp_name (sm.create_by) create_by," +
			"        TO_CHAR (sm.approve_date, 'dd-Mon-yyyy') approve_date," +
			"        mss_util.get_emp_name (sm.approve_by) approve_by,"
			+ "		sm.DELIVERY_FEE , mss_util.get_codename('SP_SALE_DELIVERY',sm.delivery_option) delivery_option,"
			+ "		mss_util.get_codename('currency',sm.CURRENCY) currency "
			+ "   FROM sp_sale_order_main sm, org_address oa_s, org_address oa_b" +
			"  WHERE sm.sp_sale_order_id = '" + m7490Form.getSp_sale_order_id() + "' " +
			"    AND oa_s.addr_sys_id = sm.sp_sale_ship_addr_id and oa_b.org_id = sm.customer_id and oa_b.addr_type=8";

		Vector<Hashtable<String,Object>> v = db.getQuery(sql,null);
		Hashtable<String,Object> spSaleOrderInfo = null;
		if(v!=null) {
			spSaleOrderInfo =  v.get(0);
		
			sql = "    select MSS_UTIL.get_codename('currency',sm.CURRENCY) CURRENCY ,"
				+ "       Sum(ROUND (nvl(sd.actual_price,0) * nvl(sd.order_qty,0), 2) )+nvl(sm.DELIVERY_FEE,0)   total_price"
				+ "      from sp_sale_order_main sm,sp_sale_order_Detail sd "
				+ "   where sd.sp_sale_order_id ='" + m7490Form.getSp_sale_order_id()
				+ "' and sd.sp_sale_order_id = sm.sp_sale_order_id "
				+ "   group by sm.sp_sale_order_id,sm.CURRENCY,sm.DELIVERY_FEE";
			Vector<Hashtable<String, Object>> totalPiece = db.getQuery(sql, null);
			String totalPrice = "";
	        if (totalPiece != null)
	        	totalPrice=  totalPiece.get(0).get("TOTAL_PRICE").toString();
	        else
	            totalPrice = "0";
	        v.get(0).put("TOTAL_PRICE", totalPrice);
		}
		return spSaleOrderInfo;
	}


	/**
	 * getSpSaleOrderDetail
	 *
	 * @param db DBBean
	 * @throws SQLException
	 */
	public Vector<Hashtable<String,Object>> getSpSaleOrderShipment(DBBean db) throws SQLException
	{
		String sql ="    SELECT DISTINCT SS.SP_SALE_SHIP_ID,to_char(SS.create_date,'dd-Mon-yyyy') create_date FROM sp_sale_order_detail sd,sp_sale_ship_detail ss" +
			"    WHERE sd.sp_sale_order_line_id = ss.sp_sale_order_line_id  AND sd.sp_sale_order_id = '"+m7490Form.getSp_sale_order_id()+"'" ;
			Vector<Hashtable<String,Object>> v = db.getQuery(sql,null);
		return v;
	}

	/**
	 * getSpSaleOrderDeliveryNote
	 *
	 * @param db DBBean
	 * @throws SQLException
	 */
	public Vector<Hashtable<String,Object>> getSpSaleOrderDeliveryNote(DBBean db) throws SQLException
	{
		String sql = "   select distinct sod.sp_sale_order_id,ssm.shiping_id ship_id, to_char(ssm.SHIP_DATE,'dd-Mon-yyyy') SHIP_DATE from sp_sale_order_detail sod,   sp_sale_ship_detail ssd, sp_sale_ship_main ssm" +
			"   where sod.sp_sale_order_line_id =ssd.sp_sale_order_line_id  AND ssd.sp_sale_ship_id = ssm.sp_sale_ship_id" +
			"   AND sod.sp_sale_order_id = '" + m7490Form.getSp_sale_order_id() + "'";
			Vector<Hashtable<String,Object>> v = db.getQuery(sql,null);
		return v;
	}


	/**
	 * getSpSaleOrderList
	 *
	 * @param db DBBean
	 * @throws SQLException
	 */
	public Vector<Hashtable<String,Object>> getSpSaleOrderList(DBBean db) throws SQLException
	{
		/*
		String sql =
			"      select som.sp_sale_order_id,mss_util.code2name(sod.com_part_sys_id,'partnumber') PN,REF_PRICE" +
			"      ,ACTUAL_PRICE,oa.country,mss_util.get_forwarder(som.CUSTOMER_ID)CUSTOMER_NAME,mss_util.get_forwarder(som.DEPOT_ID)DEPOT_NAME," +
			"      ssm.TRACKING_NO, ssm.SHIPPING_REMARK, mss_util.get_forwarder(ssm.CARRIER_ID) CARRIER" +
			"      ,ssm.sp_sale_ship_id ,sod.ORDER_QTY ,to_char(sod.create_date,'dd-Mon-yyyy') create_date," +
			"      to_char(max(ssd.CREATE_DATE),'dd-Mon-yyyy') ship_date,sum(ssd.ship_qty) ship_qty" +
			"      ,som.po_number,MSS_UTIL.get_codename('currency',som.CURRENCY) CURRENCY, mss_util.get_codename ('SP_SALE_ORDER_STATUS', som.status) order_status" +
			"      from sp_sale_order_main som ,sp_sale_order_detail sod,sp_sale_ship_detail ssd,sp_sale_ship_main ssm,org_address oa,organization o,com_part cp" +
			"      where som.sp_sale_order_id = sod.sp_sale_order_id and sod.sp_sale_order_line_id = ssd.sp_sale_order_line_id(+)  and cp.com_part_sys_id = sod.com_part_sys_id" +
			"      and ssd.sp_sale_ship_id = ssm.sp_sale_ship_id(+) and oa.ADDR_SYS_ID = som.sp_sale_ship_addr_id and o.org_id = som.CUSTOMER_ID ";
		Vector<Hashtable<String,Object>> vParam = new Vector();
		if (m7490Form.getSp_sale_order_id() != null && !m7490Form.getSp_sale_order_id().equals("")) {
			sql += " and Upper(som.SP_SALE_ORDER_ID) = ? ";
			vParam.add( m7490Form.getSp_sale_order_id().trim().toUpperCase() );
		}
		if (m7490Form.getCustomerName() != null && !m7490Form.getCustomerName().equals("")) {
			sql += " and Upper(o.ORG_ENG_NAME) like ? ";
			vParam.add("%"+m7490Form.getCustomerName().trim().toUpperCase()+"%");
		}
		if (m7490Form.getPn() != null && !m7490Form.getPn().equals("")) {
			sql += " and Upper(cp.com_part_id ) = ? ";
			vParam.add( m7490Form.getPn().trim().toUpperCase() );
		}
		if (m7490Form.getDepot_id() != null && !m7490Form.getDepot_id().equals(""))
		{
			sql += " and Upper(som.DEPOT_ID) = ? ";
			vParam.add(m7490Form.getDepot_id().trim().toUpperCase());
		}
		if (m7490Form.getCountry() != null && !m7490Form.getCountry().equals(""))
		{
			sql += " and Upper(oa.country) = ? ";
			vParam.add(m7490Form.getCountry().trim().toUpperCase());
		}
		if (m7490Form.getDateType().equals("0"))
		{
			if (m7490Form.getFromDate() != null && !m7490Form.getFromDate().equals(""))
			{
				sql += " AND sod.create_date >= to_date(?,'DD-MM-YYYY')";
				vParam.add(m7490Form.getFromDate().trim().toUpperCase());
			}
			if (m7490Form.getToDate() != null && !m7490Form.getToDate().equals(""))
			{
				sql += " AND trunc(sod.create_date,'dd') <= to_date(?,'DD-MM-YYYY')";
				vParam.add(m7490Form.getToDate().trim().toUpperCase());
			}
		}
		else
		{
			if (m7490Form.getFromDate() != null && !m7490Form.getFromDate().equals(""))
			{
				sql += " AND ssd.create_date >= to_date(?,'DD-MM-YYYY')";
				vParam.add(m7490Form.getFromDate().trim().toUpperCase());
			}
			if (m7490Form.getToDate() != null && !m7490Form.getToDate().equals(""))
			{
				sql += " AND trunc(ssd.create_date,'dd') <= to_date(?,'DD-MM-YYYY')";
				vParam.add(m7490Form.getToDate().trim().toUpperCase());
			}
		}

		sql +=
			"      group by som.sp_sale_order_id, ssm.TRACKING_NO, ssm.SHIPPING_REMARK, ssm.CARRIER_ID ,ssm.sp_sale_ship_id " +
			"      ,sod.com_part_sys_id,sod.ORDER_QTY,sod.create_date,som.po_number,oa.country,sod.REF_PRICE, sod.ACTUAL_PRICE" +
			"      ,som.CUSTOMER_ID,som.DEPOT_ID,som.CURRENCY, som.status";
		Vector<Hashtable<String,Object>> v = db.getQuery(sql,vParam.toArray());
	  */
		Vector<Hashtable<String,Object>> v = db.getQuery(getSpSaleOrderListSql(),null);
		return v;
	}

	/**
	 * getSpSaleOrderList
	 *
	 * @param db DBBean
	 * @throws SQLException
	 */
	public String getSpSaleOrderListSql() throws SQLException
	{
		String sql =
			"      select som.sp_sale_order_id,som.po_number,ssm.REF_NO,mss_util.get_forwarder(som.CUSTOMER_ID)CUSTOMER_NAME,mss_util.get_forwarder(som.DEPOT_ID)DEPOT_NAME" +
			"      ,oa.country,mss_util.code2name(sod.com_part_sys_id,'partnumber') PN,mss_util.code2name(sod.com_part_sys_id,'partname') PN_DESC,MSS_UTIL.get_codename('currency',som.CURRENCY) CURRENCY,"+
			"      DECODE (sod.ref_price,'', 'No Price', ROUND (nvl(sod.ref_price,0), 2) ) ref_price, DECODE (sod.actual_price,'', 'No Price',ROUND (nvl(sod.actual_price,0), 2) )  actual_price," +
			"      mss_util.get_forwarder(max(ssm.CARRIER_ID)) CARRIER ,to_char(sod.create_date,'dd-Mon-yyyy') create_date," +
			"      to_char(max(ssd.CREATE_DATE),'dd-Mon-yyyy') pack_date,to_char(max(ssm.SHIP_DATE),'dd-Mon-yyyy') ship_date,sod.ORDER_QTY,nvl(mss_util.get_stock_qty(sod.com_part_sys_id,'PSP_'||mss_util.get_forwarder(som.depot_id)),0) STOCK_QTY,to_char(sum(nvl(ssd.ship_qty,0))) ship_qty" +
			"      , mss_util.get_codename ('SP_SALE_ORDER_STATUS', som.status) order_status,max(ssm.TRACKING_NO) TRACKING_NO, max(ssm.SHIPPING_REMARK) SHIPPING_REMARK" +
			"      from sp_sale_order_main som ,sp_sale_order_detail sod,sp_sale_ship_detail ssd,sp_sale_ship_main ssm,org_address oa,organization o,com_part cp" +
//			"    ,(select w.com_part_sys_id,w.STK_QTY from wh_stock w, SIC s where" +
//			"    s.sic_name = 'PSP_" + m7490Form.getDepotName() + "' and s.sic = w.sic ) stock" +

			"      where  som.sp_sale_order_id = sod.sp_sale_order_id(+) and sod.sp_sale_order_line_id = ssd.sp_sale_order_line_id(+)  and cp.com_part_sys_id(+) = sod.com_part_sys_id" +
			"      and ssd.sp_sale_ship_id = ssm.sp_sale_ship_id(+) and oa.ADDR_SYS_ID = som.sp_sale_ship_addr_id and o.org_id = som.CUSTOMER_ID ";
		if (m7490Form.getOrder_id() != null && !m7490Form.getOrder_id().equals("")) {
			sql += " and Upper(som.SP_SALE_ORDER_ID) = '"+m7490Form.getOrder_id().trim().toUpperCase()+"' ";
		}
		if (m7490Form.getCustomer_po() != null && !m7490Form.getCustomer_po().equals("")) {
			sql += " and Upper(som.po_number) = '"+m7490Form.getCustomer_po().trim().toUpperCase()+"' ";
		}
		if (m7490Form.getSp_sale_order_id() != null && !m7490Form.getSp_sale_order_id().equals("")) {
			sql += " and Upper(som.SP_SALE_ORDER_ID) = '"+m7490Form.getSp_sale_order_id().trim().toUpperCase()+"' ";
		}
		if (m7490Form.getCustomerName() != null && !m7490Form.getCustomerName().equals("")) {
			sql += " and Upper(o.ORG_ENG_NAME) like '%"+m7490Form.getCustomerName().trim().toUpperCase()+"%' ";
		}
		if (m7490Form.getCustomerId() != null && !m7490Form.getCustomerId().equals("")) {
			sql += " and som.CUSTOMER_ID = '"+m7490Form.getCustomerId()+"' ";
		}
		if (m7490Form.getPn() != null && !m7490Form.getPn().equals("")) {
			sql += " and Upper(cp.com_part_id ) = '"+m7490Form.getPn().trim().toUpperCase()+"' ";
		}
		if (m7490Form.getDepot_id() != null && !m7490Form.getDepot_id().equals(""))
		{
			sql += " and Upper(som.DEPOT_ID) = '"+m7490Form.getDepot_id().trim().toUpperCase()+"' ";
		}
		if (m7490Form.getCountry() != null && !m7490Form.getCountry().equals(""))
		{
			sql += " and Upper(oa.country) = '"+m7490Form.getCountry().trim().toUpperCase()+"' ";
		}
		if (m7490Form.getOrderStatus() != null && !m7490Form.getOrderStatus().equals(""))
		{
			sql += " and Upper(som.status) = '" + m7490Form.getOrderStatus().trim().toUpperCase() + "' ";
		}
		if (m7490Form.getDateType() != null && m7490Form.getDateType().equals("0"))
		{
			if (m7490Form.getFromDate() != null && !m7490Form.getFromDate().equals(""))
			{
				sql += " AND sod.create_date >= to_date('"+m7490Form.getFromDate().trim().toUpperCase()+"','DD-MM-YYYY')";
			}
			if (m7490Form.getToDate() != null && !m7490Form.getToDate().equals(""))
			{
				sql += " AND trunc(sod.create_date,'dd') <= to_date('"+m7490Form.getToDate().trim().toUpperCase()+"','DD-MM-YYYY')";
			}
		}
		else if (m7490Form.getDateType() != null && m7490Form.getDateType().equals("1"))
		{
			if (m7490Form.getFromDate() != null && !m7490Form.getFromDate().equals(""))
			{
				sql += " AND ssd.create_date >= to_date('"+m7490Form.getFromDate().trim().toUpperCase()+"','DD-MM-YYYY')";
			}
			if (m7490Form.getToDate() != null && !m7490Form.getToDate().equals(""))
			{
				sql += " AND trunc(ssd.create_date,'dd') <= to_date('"+m7490Form.getToDate().trim().toUpperCase()+"','DD-MM-YYYY')";
			}
		}

		sql +=
			"      group by som.sp_sale_order_id,ssm.REF_NO " +
			"      ,sod.com_part_sys_id,sod.ORDER_QTY,sod.create_date,som.po_number,oa.country,sod.REF_PRICE, sod.ACTUAL_PRICE" +
			"      ,som.CUSTOMER_ID,som.DEPOT_ID,som.CURRENCY, som.status order by som.sp_sale_order_id desc";

		return sql;
	}
	public Vector<Hashtable<String,Object>> getCurrencyList(DBBean db) throws SQLException
	{
		String sql =
			"      select distinct som.CURRENCY,MSS_UTIL.get_codename('currency',som.CURRENCY) CURRENCY_NAME" +
			"      from sp_sale_order_main som ";
		Vector<Hashtable<String,Object>> v = db.getQuery(sql,null);
		return v;
	}
	/**
	 * getMonthlyReportSql
	 *
	 * @param db DBBean
	 * @throws SQLException
	 */
	public String getMonthlyReportSql(String currency) throws SQLException
	{
		String sql =
			"      select som.sp_sale_order_id,som.po_number,ssm.REF_NO Packing_List_Number,mss_util.get_forwarder(som.CUSTOMER_ID)CUSTOMER_NAME,mss_util.get_forwarder(som.DEPOT_ID)DEPOT_NAME" +
			"      ,oa.country,mss_util.code2name(sod.com_part_sys_id,'partnumber') PN,REF_PRICE,ACTUAL_PRICE," +
			"      mss_util.get_forwarder(max(ssm.CARRIER_ID)) CARRIER ,to_char(sod.create_date,'dd-Mon-yyyy') create_date," +
			"      to_char(max(ssd.CREATE_DATE),'dd-Mon-yyyy') pack_date,to_char(max(ssm.SHIP_DATE),'dd-Mon-yyyy') ship_date,sod.ORDER_QTY,sod.ORDER_QTY,nvl(mss_util.get_stock_qty(sod.com_part_sys_id,'PSP_'||mss_util.get_forwarder(som.depot_id)),0) STOCK_QTY,to_char(sum(nvl(ssd.ship_qty,0))) ship_qty" +
			"      ,ACTUAL_PRICE*sod.ORDER_QTY ORDER_AMOUNT,ACTUAL_PRICE*sum(ssd.ship_qty) SHIP_AMOUNT"+
			"      , mss_util.get_codename ('SP_SALE_ORDER_STATUS', som.status) order_status,max(ssm.TRACKING_NO) TRACKING_NO, max(ssm.SHIPPING_REMARK) SHIPPING_REMARK" +
			"      from sp_sale_order_main som ,sp_sale_order_detail sod,sp_sale_ship_detail ssd,sp_sale_ship_main ssm,org_address oa,organization o,com_part cp" +
//			"    ,(select w.com_part_sys_id,w.STK_QTY from wh_stock w, SIC s where" +
//			"    s.sic_name = 'PSP_" + m7490Form.getDepotName() + "' and s.sic = w.sic ) stock" +

			"      where  som.sp_sale_order_id = sod.sp_sale_order_id(+) and sod.sp_sale_order_line_id = ssd.sp_sale_order_line_id(+)  and cp.com_part_sys_id(+) = sod.com_part_sys_id" +
			"      and ssd.sp_sale_ship_id = ssm.sp_sale_ship_id(+) and oa.ADDR_SYS_ID = som.sp_sale_ship_addr_id and o.org_id = som.CUSTOMER_ID and som.CURRENCY = "+currency ;
		if (m7490Form.getSp_sale_order_id() != null && !m7490Form.getSp_sale_order_id().equals("")) {
			sql += " and Upper(som.SP_SALE_ORDER_ID) = '"+m7490Form.getSp_sale_order_id().trim().toUpperCase()+"' ";
		}
		if (m7490Form.getCustomerName() != null && !m7490Form.getCustomerName().equals("")) {
			sql += " and Upper(o.ORG_ENG_NAME) like '%"+m7490Form.getCustomerName().trim().toUpperCase()+"%' ";
		}
		if (m7490Form.getPn() != null && !m7490Form.getPn().equals("")) {
			sql += " and Upper(cp.com_part_id ) = '"+m7490Form.getPn().trim().toUpperCase()+"' ";
		}
		if (m7490Form.getDepot_id() != null && !m7490Form.getDepot_id().equals(""))
		{
			sql += " and Upper(som.DEPOT_ID) = '"+m7490Form.getDepot_id().trim().toUpperCase()+"' ";
		}
		if (m7490Form.getCountry() != null && !m7490Form.getCountry().equals(""))
		{
			sql += " and Upper(oa.country) = '"+m7490Form.getCountry().trim().toUpperCase()+"' ";
		}
		if (m7490Form.getOrderStatus() != null && !m7490Form.getOrderStatus().equals(""))
		{
			sql += " and Upper(som.status) = '" + m7490Form.getOrderStatus().trim().toUpperCase() + "' ";
		}
		if (m7490Form.getDateType() != null && m7490Form.getDateType().equals("0"))
		{
			if (m7490Form.getFromDate() != null && !m7490Form.getFromDate().equals(""))
			{
				sql += " AND sod.create_date >= to_date('"+m7490Form.getFromDate().trim().toUpperCase()+"','DD-MM-YYYY')";
			}
			if (m7490Form.getToDate() != null && !m7490Form.getToDate().equals(""))
			{
				sql += " AND trunc(sod.create_date,'dd') <= to_date('"+m7490Form.getToDate().trim().toUpperCase()+"','DD-MM-YYYY')";
			}
		}
		else if (m7490Form.getDateType() != null && m7490Form.getDateType().equals("1"))
		{
			if (m7490Form.getFromDate() != null && !m7490Form.getFromDate().equals(""))
			{
				sql += " AND ssd.create_date >= to_date('"+m7490Form.getFromDate().trim().toUpperCase()+"','DD-MM-YYYY')";
			}
			if (m7490Form.getToDate() != null && !m7490Form.getToDate().equals(""))
			{
				sql += " AND trunc(ssd.create_date,'dd') <= to_date('"+m7490Form.getToDate().trim().toUpperCase()+"','DD-MM-YYYY')";
			}
		}

		sql +=
			"      group by som.sp_sale_order_id,ssm.REF_NO " +
			"      ,sod.com_part_sys_id,sod.ORDER_QTY,sod.create_date,som.po_number,oa.country,sod.REF_PRICE, sod.ACTUAL_PRICE" +
			"      ,som.CUSTOMER_ID,som.DEPOT_ID,som.CURRENCY, som.status";

		return sql;
	}

	public void changeSheetStyle(HSSFWorkbook oWB, Vector<Hashtable<String,Object>> v_currency)
	{
		HSSFCellStyle oStyle = oWB.createCellStyle();
		oStyle.setDataFormat( (short) 2);
//		HSSFSheet oSheet = oWB.getSheetAt(0);
		HSSFRow oRow;
		HSSFCell oCell;
		for (int i = 0; i < v_currency.size(); i++)
		{
			for (int iRow = 1; iRow < oWB.getSheetAt(i).getPhysicalNumberOfRows(); iRow++)
			{
				oRow = oWB.getSheetAt(i).getRow( (short) iRow);
				oCell = oRow.getCell(  6);
				oCell.setCellStyle(oStyle);
				oCell = oRow.getCell(  7);
				oCell.setCellStyle(oStyle);
				oCell = oRow.getCell(  14);
				oCell.setCellStyle(oStyle);
				oCell = oRow.getCell(  15);
				oCell.setCellStyle(oStyle);
			}
		}
	}
}
