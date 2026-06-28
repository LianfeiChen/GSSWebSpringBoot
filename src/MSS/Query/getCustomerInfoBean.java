package MSS.Query;

import com.mitac.db.DBBean;
import com.mitac.utils.ListTool;

import java.sql.SQLException;
import java.util.*;

public class getCustomerInfoBean
{

	private String rma_batch_sys_id = "", rma_line_sys_id = "";

	public getCustomerInfoBean()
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

	public String getCustomerName(DBBean db, String cus_id) throws SQLException
	{
		String sql = "select ORG_ENG_NAME from organization where ORG_REG_ID='" + cus_id + "'";
		Hashtable<String, Object>[] hash = ListTool.convertList2Array(db.getQuery(sql, null));
		String customerName = "";
		if (hash != null)
		{
			customerName = (String) hash[0].get("ORG_ENG_NAME");
		}
		return customerName;
	}

	public Hashtable<String, Object>[] getCustomerInfo() throws Exception
	{
		DBBean db = DBBean.createInstance();
		db.getConnection();
		Hashtable<String, Object>[] result = getCustomerInfo(db);
		db.closeConnection();
		return result;
	}

	public Hashtable<String, Object>[] getCustomerInfo(DBBean db) throws Exception
	{
		String sql = "";
		sql = "select rma.*,org.title title1,org.contact_firname firname1,org.contact_surname surname1," +
			" org.addrl1 street1,org.addrl2 street2,org.district district1,org.city city1,org.postcode zip," +
			" org.state state1,org.province province1,org.county county1,org.country country1 ,org.FAX FAX1 , org.TELEPHONE TELEPHONE1 , "
			+ " org.company_name company_name1 , org.CELL_PHONE CELL_PHONE1 , org.E_MAIL E_MAIL1 " +
			" from (select rd.*,MSS_UTIL.get_codename('status',rd.rma_status)status,MSS_UTIL.get_codename('rma life',rd.rma_live)live," +
			" rm.customer_sys_id,o.org_eng_name,o.org_reg_id,o.CONTACT_PERSON_NAME," +
			" o.ORG_FAX_ID,o.ORG_TEL,o.org_mail, to_char(rm.apply_date,'yyyy-mm-dd')apply_date,oad.*" +
			" from rma_main rm,rma_detail rd,organization o,org_address oad" +
			" where rm.rma_batch_sys_id=rd.rma_batch_sys_id and rm.customer_sys_id=o.org_id" +
			" and oad.addr_sys_id(+)=rd.shipto_sys_id)rma,org_address org" +
			" where rma.billto_sys_id=org.addr_sys_id(+)";
		// if(!rma_line_sys_id.equals(""))sql+=" and rma.rma_line_sys_id='"+rma_line_sys_id+"'";
		if (!rma_batch_sys_id.equals(""))
			sql += " and rma.rma_batch_sys_id='" + rma_batch_sys_id + "'";
		else
			sql += " and rma.rma_line_sys_id='" + rma_line_sys_id + "'";
		// System.out.println("getCustomerInfoBean--------"+sql);
		Hashtable<String, Object>[] result = ListTool.convertList2Array(db.getQuery(sql, null));
		return result;

	}

	public Hashtable<String, Object>[] getCustomer_type(DBBean db) throws Exception
	{
		String sql =
			"  select mss_util.get_codename ('Service Type', nvl(rcd.req_type, rd.req_type)) rma_type"
			+ "  ,nvl(rcd.req_type, rd.req_type)  req_type"
			+ " ,MSS_UTIL.code2name(rcd.model_sys_id,'MODEL')com_model_name   "
			+ " from receive_confirm_detail rcd, rma_detail rd "
			+ "	where rcd.rma_line_sys_id(+)=rd.rma_line_sys_id ";
		// if(rma_line_sys_id.length()>=1)sql+=" where  rcd.rma_line_sys_id='"+rma_line_sys_id+"'";
		if (rma_batch_sys_id.length() >= 1)
			sql += " and rd.rma_batch_sys_id='" + rma_batch_sys_id + "'";
		else
			sql += " and  rd.rma_line_sys_id='" + rma_line_sys_id + "'";
		// System.out.println("getCustomerInfoBean--------"+sql);

		Hashtable<String, Object>[] result = ListTool.convertList2Array(db.getQuery(sql, null));
		return result;
	}

	public Hashtable<String, Object>[] RmaBook(DBBean db) throws Exception
	{ // book 2004-12-13-julin.ren
		String sql =
			"select decode(WH_BOOK_STAT ,'0','Book Applied','1','Book','2','Book Quotation','3'"
				+ " ,'Release ','4','Release Confirm','5','Finished')book  "
				+ " from quotation_oow  where RMA_NO='" + rma_line_sys_id + "'";
		Hashtable<String, Object>[] result = ListTool.convertList2Array(db.getQuery(sql, null));
		return result;
	}

}
