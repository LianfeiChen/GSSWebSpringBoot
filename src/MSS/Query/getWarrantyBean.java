package MSS.Query;

import java.util.*;

import com.mitac.utils.ListTool;
import com.mitac.db.DBBean;

public class getWarrantyBean
{

	private String rma_line_sys_id = "";
	private String rma_batch_sys_id = "";
	public getWarrantyBean()
	{
	}

	public void setRma(String rma_line_sys_id)
	{
		this.rma_line_sys_id = rma_line_sys_id;
	}

	public String setRma_batch_sys_id(String rma_batch_sys_id)
	{
		return this.rma_batch_sys_id = rma_batch_sys_id;
	}

	public Hashtable<String,Object>[] getWarranty(DBBean db) throws Exception
	{
		String sql = "";
		sql = " select rd.rma_line_sys_id,rcd.sn"
			+ " ,MSS_UTIL.get_codename('Warranty',rd.apply_iow)app_iow"
			+ " ,MSS_UTIL.get_codename('Warranty',rd.approve_iow)appr_iow"
			+ " ,decode(rd.ENGINEER_IOW,'0','IW','1','OOW','2','CID') engi_iow"
			+ " ,MSS_UTIL.get_codename('Warranty',rcd.receive_iow)rec_iow"
			+ " from rma_detail rd,receive_confirm_detail rcd where rd.rma_line_sys_id=rcd.rma_line_sys_id(+)";
		if (rma_batch_sys_id.length() >= 1)
			sql += " and rd.rma_batch_sys_id='" + rma_batch_sys_id + "'";
		else
			sql += " and rd.rma_line_sys_id='" + rma_line_sys_id + "'";
		Hashtable<String,Object>[] result = ListTool.convertList2Array(db.getQuery(sql,null));
		return result;
	}


 

 

	 

	public Vector<Hashtable<String,Object>> getWarrantyCommentTable(DBBean oDB, String sn) throws Exception
	{
		String strSQL = " select WARRANTY_ITEM, WARRANTY_TYPE, WARRANTY_DESCRIPTION, Warranty_GG, to_char(WARRANTY_SHIP_DATE,'dd-MON-yyyy') WARRANTY_SHIP_DATE, "+
			" to_char(eXPIRE_DATE,'yyyy-mm-dd') eXPIRE_DATE, decode(WARRANTY_TYPE,'Protection Plus', 'warning', '') highlight "+
			" from MOE_WARRANTY_DETAIL_V where serial_number='" +
			sn + "'";
		Vector<Hashtable<String,Object>> vResult = oDB.getQuery(strSQL,null);
		return vResult;
	}

	public Vector<Hashtable<String,Object>> getWarrantyCommentPssTable(DBBean oDB, String sn) throws Exception
	{
		String strSQL = "  SELECT DISTINCT pqm.quotation_sys_id, pqm.invoice_no,TO_CHAR (invoice_date, 'dd-MON-yyyy') invoice_date,pqd.service_pn, "+
			"  description, decode(service_type, '16', 'warning','') highlight " +
			"  FROM pss_quotation_main pqm, pss_quotation_sn pqs, pss_quotation_detail pqd, ps_list pl" +
			"  WHERE pqm.quotation_sys_id = pqs.quotation_sys_id  AND pqd.quotation_sys_id = pqm.quotation_sys_id AND pqd.service_pn = pl.service_pn" +
			"  AND pqs.serial_number = '" + sn + "' and pqs.status = 1";

		Vector<Hashtable<String,Object>> vResult = oDB.getQuery(strSQL,null);
		return vResult;
	}

	public Hashtable<String,Object> getWarrantyInfobySN(DBBean oDB, String sn ,String snType) throws Exception
	{
		String strSQL = "  select ss.SN,ss.PRODUCT_SN,ss.MB_SN,gdwd.item_number part_no,'' gg_no,ss.SHIP_TIME,gdwd.SHIP_DATE SHIP_DATE, " +
			"  gdwd.warranty_month warranty_month,gdwd.warranty_expired_date warranty_expiry_date, ORDER_NUMBER so_number" +
			"  from sfcs_sn ss, GS_DW_WARRANTY_DETAILS gdwd where ss.sn = gdwd.serial_number ";

		if (snType.equals("3"))
		{
			strSQL =  strSQL + " and ss.mb_sn= '"+sn+"' "; //example UHGDA6051980155 (PBU), J8ISP7110350065 (IBU)
		}
		else
		{
			strSQL = strSQL + " and (ss.sn = '"+sn+"' or ss.product_sn = '"+sn+"') "; //example I8106O0035 (IBU), KNB801000001 (PBU)//example GTK62435800010
		}

		Vector<Hashtable<String, Object>> vResult = oDB.getQuery(strSQL,null);
		return vResult==null?null:vResult.get(0);
	}

}
