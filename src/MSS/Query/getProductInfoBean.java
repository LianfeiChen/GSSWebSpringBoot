package MSS.Query;

import com.mitac.db.DBBean;
import com.mitac.utils.ListTool;

import java.util.*;

public class getProductInfoBean
{
	private String rma_batch_sys_id = "", rma_line_sys_id = "";
	private String query_type = "";

	public getProductInfoBean()
	{
	}

	public String setRma_batch_sys_id(String rma_batch_sys_id)
	{
		return this.rma_batch_sys_id = rma_batch_sys_id;
	}

	public String setRma(String rma_line_sys_id)
	{
		return this.rma_line_sys_id = rma_line_sys_id;
	}

	public String setRma_status(String rma_status)
	{
		return rma_status;
	}

	public String setQuerytype(String query_type)
	{
		return this.query_type = query_type;
	}

	public Hashtable<String,Object>[] getProductInfo() throws Exception
	{
		DBBean db = DBBean.createInstance();
		db.getConnection();
		Hashtable<String,Object>[] result = getProductInfo(db);
		db.closeConnection();
		return result;
	}

	public Hashtable<String,Object>[] getProductInfo(DBBean db) throws Exception
	{
		String sql = "";
		// String
		// str_sql="select rd.rma_line_sys_id,rd.rma_batch_sys_id,rd.model_sys_id,rd.part_sys_id,rd.date_code,MSS_UTIL.get_codename('GENERAL_CATEGORY',return_by)return_by,rd.dealer_name,rd.invoice_date,rd.remark,rd.return_times,rs.symptom_desc from rma_detail rd,rma_sym_info rs where rd.rma_line_sys_id=rs.rma_line_sys_id";
		if (query_type.equalsIgnoreCase("0"))
		{
			sql = "select '' QTY,rd.rma_line_sys_id,rd.rma_batch_sys_id,rd.category_sys_id,rm.total_qty,rd.model_sys_id," +
				" rd.part_sys_id,rd.serial_number,MSS_UTIL.code2name(rd.category_sys_id,'CATEGORY')PM_PART_CATEGORY_EN_NAME,MSS_UTIL.code2name(rd.model_sys_id,'MODEL')com_model_name,MSS_UTIL.code2name(rd.part_sys_id,'PARTNUMBER')com_part_id,MSS_UTIL.code2name(rd.part_sys_id,'PARTNAME') apl_part_name, " +
				" rd.customer_category,rd.customer_model,rd.customer_pn,rd.customer_sn,rd.date_code,MSS_UTIL.get_codename('GENERAL_CATEGORY',rd.return_by)return_by,rd.dealer_name,rd.invoice_date,rd.remark,rd.return_times,rs.symptom_desc,mss_util.get_codename('RMA_SYMPTOM',rs.SYMPTOM_CODE) SYMPTOM_CODE from rma_main rm,rma_detail rd,rma_sym_info rs where rm.rma_batch_sys_id=rd.rma_batch_sys_id and " +
				" rd.rma_line_sys_id=rs.rma_line_sys_id(+) ";
			 
		}
		if (query_type.equalsIgnoreCase("1"))
		{
			sql = "select rcd.ACTUAL_QTY qty,rd.rma_line_sys_id,rd.rma_batch_sys_id,rd.customer_category,rd.customer_model,rd.customer_pn,rd.customer_sn,MSS_UTIL.get_codename('GENERAL_CATEGORY',rd.return_by)return_by " +
				" ,MSS_UTIL.code2name(rcd.com_part_sys_id,'PART2CATE') PM_PART_CATEGORY_EN_NAME,MSS_UTIL.code2name(rcd.com_part_sys_id,'PARTNUMBER') com_part_id, MSS_UTIL.code2name(rcd.com_part_sys_id,'PARTNAME') rec_part_name ,MSS_UTIL.code2name(rcd.model_sys_id,'MODEL')com_model_name,rcd.sn ,rcd.date_code date_code" +
				" from rma_detail rd,receive_confirm_detail rcd where rcd.rma_line_sys_id=rd.rma_line_sys_id";
		}
		if (rma_line_sys_id.length() > 1)
			sql += " and rd.rma_line_sys_id='" + rma_line_sys_id + "'";// 2
		else if (rma_batch_sys_id.length() > 1)
			sql += " and rd.rma_batch_sys_id='" + rma_batch_sys_id + "'";// 2
		else
			sql += " and 1=2";// invalid condition

		Hashtable<String,Object>[] result =  ListTool.convertList2Array(db.getQuery(sql,null));
		return result;

	}
}
