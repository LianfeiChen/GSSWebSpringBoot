package MSS.Query;

import java.sql.*;
import java.util.*;

import com.mitac.db.*;

/**
 * <p>Title: </p>
 *
 * <p>Description: Query SN information by SN</p>
 *
 * <p>Copyright: Copyright (c) 2009</p>
 *
 * <p>Company: </p>
 *
 * @author not attributable
 * @version 1.0
 */
public class QuerySN
{
	//sn type
	public final int SYSTEM_SN = 1;
	public final int PRODUCT_SN = 2;
	public final int MB_SN = 3;

    public QuerySN()
    {
    }

    /**
     * querySNWarrantyInfo: query warranty information of a system SN
     * sometimes, it return a hashtable with warranty_expiry_date=null, so must check it first if you want to check warranty
	 * but SHIP_DATE is not empty if return result is not null
	 *
     * @param db DBBean
     * @param sn String: the sn to query
     * @throws SQLException
	 * @return Hashtable: the result list in the hash table. if it is not foud, return null
	 * SN, PRODUCT_SN, MB_SN, PART_NO, GG_NO, SHIP_DATE, WARRANTY_MONTH, WARRANTY_EXPIRY_DATE, SO_NUMBER
     */
    public Hashtable<String,Object> queryWarrantyInfobySystemSN(DBBean db,String sn) throws        SQLException
    {
        return queryWarrantyInfobySN(db, sn, this.SYSTEM_SN);
    }

	/**
	 * queryWarrantyInfobySN: query warranty information of a  SN
	 * 	sometimes, it return with warranty_expiry_date=null, so must check it first if you want to check warranty
	 *  but SHIP_DATE is not empty if return result is not null
	 *
	 * @param db DBBean
	 * @param sn String: the sn to query
	 * @param snType int: QuerySN.SYSTEM_SN,QuerySN.MB_SN,QuerySN.PRODUCT_SN,
	 * @throws SQLException
	 * @return Hashtable: the result list in the hash table. if it is not foud, return null
	 * SN, PRODUCT_SN, MB_SN, PART_NO, GG_NO, SHIP_DATE, WARRANTY_MONTH, WARRANTY_EXPIRY_DATE, SO_NUMBER
	 */
	public Hashtable<String,Object> queryWarrantyInfobySN(DBBean db, String sn, int snType) throws 		SQLException
	{
			//build sql to query gtk_serial_number_v
			//culculate condition by snType
			String condition = "";
			if (snType == SYSTEM_SN)
			{
				condition= "  and g.serial_number = '"+sn+"'"; //example I8106O0035 (IBU), KNB801000001 (PBU)
			}
			else if (snType == PRODUCT_SN)
			{
				condition= "  and ss.product_sn = '"+sn+"'";//example GTK62435800010
			}
			else if (snType == MB_SN)
			{
				condition= " and ss.mb_sn= '"+sn+"'";//example UHGDA6051980155 (PBU), J8ISP7110350065 (IBU)
			}
			else
			{
				return null;
			}
			
			String sql =" SELECT g.serial_number sn, ss.product_sn, ss.mb_sn, g.item_number part_no," +
					"        g.shipping_number gg_no, g.ship_date, g.warranty_month," +
					"        g.warranty_expired_date warranty_expiry_date, g.order_number so_number" +
					"   FROM gs_dw_warranty_details g, sfcs_sn ss" +
					"  WHERE g.serial_number = ss.sn(+)     " +condition;
			Vector<Hashtable<String,Object>> vRet = db.getQuery(sql,null);

			if (null != vRet)return   vRet.get(0);
			return null;
    }
 


}
