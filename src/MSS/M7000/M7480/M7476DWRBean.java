/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package MSS.M7000.M7480;

import com.mitac.db.DBBean;

import java.sql.SQLException;
import java.util.Hashtable;
import java.util.Vector;

/**
 *
 * @author Allen
 */
public class M7476DWRBean
{

    /*public boolean checkRepeatPnByOrderIdPN(String spSaleOrderID, String pn) throws SQLException
    {
        DBBean db = null;

        boolean flag = false;
        try
        {

            db = DBBean.createInstance();
            db.getConnection();

            String sql = "select  * from sp_sale_order_main sm,sp_sale_order_Detail sd,com_part cp  where sm.sp_sale_order_id = sd.sp_sale_order_id and sm.sp_sale_order_id='"
                + spSaleOrderID + "' and sd.com_part_sys_id = cp.com_part_sys_id and cp.com_part_id = '" + pn + "'";
            Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
            if (null == v)
                flag = false;
            else
                flag = true;
        }
        catch (Exception ex)
        {
            flag = true;
            db.closeConnection();

        }
        finally
        {
            db.closeConnection();
           

        }
        return flag;
    }

    public String getSpOrderInfoByCustomerId(String CUSTOMER_ID) throws SQLException
    {
        DBBean db = null;
        String orderID = "";
        try
        {

            db = DBBean.createInstance();
            db.getConnection();
            String sql =
                "        select sm.SP_SALE_ORDER_ID,CUSTOMER_ID,count(COM_PART_SYS_ID) item_Qty, sum(nvl(order_qty,0)) order_qty from sp_sale_order_main sm, sp_sale_order_detail sd"
                + "        where sm.sp_sale_order_id = sd.sp_sale_order_id(+) AND sm.CUSTOMER_ID = '" + CUSTOMER_ID + "' and STATUS = 1 group by CUSTOMER_ID,sm.SP_SALE_ORDER_ID";
            Vector<Hashtable<String, Object>> v = db.getQuery(sql, null);
            if (null == v)
                orderID = null;
            else
                orderID = (String) ( v.get(0)).get("SP_SALE_ORDER_ID");
        }
        catch (Exception ex)
        {
            orderID = null;

        }
        finally
        {
            db.closeConnection();

        }
        return orderID;
    }

    public boolean insertPartToDB(String spOrderID, String com_part_sys_id, int order_qty, String partPrice, String emp_sys_id) throws SQLException
    {
        String sp_sale_order_id = spOrderID;
        boolean flag = false;
        String sp_sale_order_line_id = "";
        DBBean db = null;
        try
        {

            db = DBBean.createInstance();
            db.getConnection();
            sp_sale_order_line_id = db.getSequence("SPD", "SP_SALE_SEQ", 7);


            String sql = "insert into sp_sale_order_Detail (SP_SALE_ORDER_LINE_ID,SP_SALE_ORDER_ID,COM_PART_SYS_ID,ORDER_QTY,REF_PRICE,ACTUAL_PRICE,CREATE_BY,CREATE_DATE) "
                + " values (?, ?, ?,?,?,?,?,  current_date)";
            String[] aParam =
            {
                sp_sale_order_line_id, sp_sale_order_id, com_part_sys_id,
                "" + order_qty, partPrice, partPrice, emp_sys_id
            };
            if (-1 == db.executeDML(sql, aParam))
                flag = false;
            else
                flag = true;
            db.commit();
        }
        catch (Exception ex)
        {
            db.rollback();

        }
        finally
        {
            
            db.closeConnection();
        }
        return flag;
    }*/

    /**
     * getSpOrderListByOrderId
     * @param depotId
     * @param spOrderID
     * @param depotName
     * @return
     * @throws SQLException
     */
    public Vector<Hashtable<String,Object>>  getSpOrderListByOrderId(String depotId, String spOrderID, String depotName) throws SQLException
    {
        DBBean db = DBBean.createInstance();
        Vector<Hashtable<String,Object>>  v = null;
        try
        {
            db.getConnection();

			String sql = "   select ROWNUM-1 item,nvl2(c.PICTURE_CHOOSE,'Y','N')PICTURE_CHOOSE, sm.REMARKS,sd.sp_sale_order_line_id,sm.sp_sale_order_id,sd.com_part_sys_id,sd.order_qty,mss_util.code2name(sd.com_part_sys_id,'partnumber') pn,"
					+ "  decode(sd.REF_PRICE,'','No Price',ROUND(sd.REF_PRICE ,2))  UNIT_PRICE,std.SELECT_Name currency, decode(sd.actual_price ,'','No Price',ROUND(sd.actual_price ,2)) ACTUAL_PRICE,std.SELECT_Name ||' '|| decode(sd.actual_price,'','No Price',ROUND(sd.actual_price*sd.order_qty ,2))  SUBTOTAL,"
					+ "   NVL (mss_util.get_pn_stock_qty (sd.com_part_sys_id, '" + depotId + "', 'GOOD' ),0) qty,"
					+ "    nvl(mss_util.code2name(sd.part_mordel_id ,'model'),mss_util.code2name (sd.com_part_sys_id, 'PART2MODEL')) model_name,sd.part_mordel_ID model,nvl(sd.Part_Desc,mss_util.code2name(sd.com_part_sys_id,'partname')) PN_DESC"
					+ "    from sp_sale_order_main sm,sp_sale_order_Detail sd,com_part c,"
					+ "    ep.select_type_detail std"
					+ "    where sm.sp_sale_order_id = sd.sp_sale_order_id(+) "
					+ "     AND sd.COM_PART_SYS_ID = c.COM_PART_SYS_ID and sm.sp_sale_order_id = '" + spOrderID + "'"
					+ "     and std.type_id = 'CL0000911' AND std.status = '1'  "
					+ "      and std.select_id = sm.currency and sm.depot_id = '" + depotId + "'" 
					+ "      AND sm.status in ('1')";

            v = db.getQuery(sql, null);
            String spLineId = ( v.get(0)).get("SP_SALE_ORDER_LINE_ID").toString();
            if ("".equals(spLineId))
                v = null;
        }
        catch (Exception ex)
        {

        }
        finally
        {
            db.closeConnection();
        }
        return v;
    }

    /*
    public boolean modifySPOrderLine(String sp_sale_order_line_id, int order_qty) throws SQLException
    {
        DBBean db = null;
        boolean flag = false;
        try
        {

            db = DBBean.createInstance();
            db.getConnection();

            if (order_qty == 0)
            {
                removeSPOrderLine(db, sp_sale_order_line_id);
            }
            else
            {
                String sql = "update sp_sale_order_Detail set  ORDER_QTY = ? "
                    + " where sp_sale_order_line_id = ?";
                String[] aParam =
                {
                    "" + order_qty, sp_sale_order_line_id
                };
                int result = db.executeDML(sql, aParam);
                if (result != -1)
                    flag = true;
                db.commit();
            }
        }
        catch (Exception ex)
        {
            flag = false;
            db.rollback();

        }
        finally
        {
            
            db.closeConnection();
            

        }
        return flag;

    }
    

    public void removeSPOrderLine(DBBean db, String sp_sale_order_line_id) throws SQLException
    {
        String sql;
        sql = "delete from sp_sale_order_Detail where sp_sale_order_line_id = ?";
        String[] aParam =
        {
            sp_sale_order_line_id
        };
        db.executeDML(sql, aParam);
    }
*/
    /**
     * 
     * @param sp_sale_order_line_id
     * @return
     * @throws SQLException
     */
    public boolean deleteSPorderLine(String sp_sale_order_line_id) throws SQLException
    {
        DBBean db = DBBean.createInstance();
        boolean flag = false;
        try
        {

            db.getConnection();


            String sql = "delete from sp_sale_order_Detail where sp_sale_order_line_id = ?";
            String[] aParam =
            {
                sp_sale_order_line_id
            };
            int result = db.executeDML(sql, aParam);
            if (result != -1)
                flag = true;
            db.commit();

        }
        catch (Exception ex)
        {
            flag = false;
            db.rollback();

        }
        finally
        {
            db.closeConnection();
            

        }
        return flag;
    }

    /**
     * changeSPOrderStatus
     * @param sp_sale_order_id
     * @return
     * @throws SQLException
     */
    public String changeSPOrderStatus(String sp_sale_order_id) throws SQLException
    {

        String sql;
        String order_status = "11";
        DBBean db = DBBean.createInstance();
        try
        {
            db.getConnection();

            sql = " select count(cp.COM_PART_SYS_ID) pn,count(SP_SALE_ORDER_LINE_ID) ORDER_Qty,count(decode(ACTUAL_PRICE,0,'',ACTUAL_PRICE)) a_price "
                + "   from sp_sale_order_Detail  ssod, com_part cp where sp_sale_order_id = ? and ssod.com_part_sys_id = cp.com_part_sys_id(+)";
            String[] aParam =
            {
                sp_sale_order_id
            };
            Vector<Hashtable<String,Object>>  v = db.getQuery(sql, aParam);
            if (v != null)
            {
                String pnCount = ( v.get(0)).get("PN").toString();
                String orderCount = ( v.get(0)).get("ORDER_QTY").toString();
                String priceCount = ( v.get(0)).get("A_PRICE").toString();
                if (Integer.parseInt(orderCount) > Integer.parseInt(pnCount))
                    order_status = "11";
                else if ((Integer.parseInt(orderCount) > Integer.parseInt(priceCount)))
                    order_status = "12";
                else
                    order_status = "3";
            }
            db.commit();
        }
        catch (Exception ex)
        {

            db.rollback();

        }
        finally
        {
            db.closeConnection();

        }
        return order_status;

    }
}
