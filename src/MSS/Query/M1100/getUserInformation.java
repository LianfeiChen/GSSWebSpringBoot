/**
 * @author Abbie.Ai
 * @version 1.0
 * @Create Date: 2004/09
 * 存放用户信息，根据用户系统号码就可以查询，然后被M1110_success.jsp这个页面所调用
 */
package MSS.Query.M1100;

import java.sql.SQLException;
import java.util.Hashtable;

import com.mitac.db.DBBean;
import com.mitac.utils.ListTool;

public class getUserInformation
{

	public static String user_sys_id = "";
	public static String comid = "";

	private DBBean db;

	public getUserInformation(DBBean db)
	{
		this.db = db;
	}

	public Hashtable<String, Object>[] getUserInfo(String user_sys_id1) throws SQLException
	{
		user_sys_id = user_sys_id1;
		return getUserInfo();
	}

	public Hashtable<String, Object>[] getUserInfo() throws SQLException
	{
		String sql = "select u.user_pid,u.user_pwd,u.user_name,u.user_surname,u.user_mail,user_mail1,user_mail2,a.area_en_name,a1.area_en_name as area,"
			+ "u.user_title,u.USER_COMPANY,u.RESELLER_ID,u.USER_STREET,u.USER_CITY,u.USER_STATE,u.USER_POST,u.area_sys_id,"
			+ "u.user_tp_id customer_type,u.category_sys_id,u.CELL_CARRIER,u.secret_question secret_question_id,u.status,u.admin_status,"
			+ "u.USER_PHONE,u.USER_EXT,u.MSG_PHONE,u.USER_FAX,u.SECRET_ANSWER,ctd.select_name category_name,sqd.select_name Secret_Question, "
			+ "u.BILL_COUNTRY,u.BILL_STREET,u.BILL_CITY,u.BILL_STATE,u.BILL_ZIP,u.emp_sys_id "
			+ "from user_register u,area a,area a1,select_type ct,select_type_detail ctd,select_type sq,select_type_detail sqd "
			+ "where a.AREA_TYPE_ID=1 and a1.AREA_TYPE_ID=1 and ct.type_id=ctd.type_id and ct.TYPE_CODE='USER CATEGORY' "
			+ "and sq.type_id=sqd.type_id and sq.TYPE_CODE='Secret Question' and u.area_sys_id=a.area_sys_id and "
			+ "u.bill_country=a1.area_sys_id and "
			+ "u.secret_question=sqd.select_id and u.category_sys_id=ctd.select_id and u.user_sys_id='" +
			user_sys_id + "'";
		System.out.println(sql);
		Hashtable<String, Object>[] results = ListTool.convertList2Array(db.getQuery(sql, null));
		return results;
	}

	public Hashtable<String, Object>[] getUserInfombe(String comid, String shipaddrid, String billaddrid)
		throws SQLException
	{
		String sql = "select o.ORG_ENG_NAME,o.org_passid,o.org_passwd,o.org_mail,o.org_id,oa.addr_sys_id,oa.contact_firname, "
			+ "oa.contact_surname,oa.addrl1,oa.TELEPHONE,oa.FAX,oa.city,oa.postcode,oa.country from organization o,org_address oa "
			+ "where oa.org_id=o.org_id and o.org_id='" + comid + "' and oa.addr_sys_id='" + shipaddrid + "' "
			+ "union "
			+ "select o.ORG_ENG_NAME,o.org_passid,o.org_passwd,o.org_mail,o.org_id,oa.addr_sys_id,oa.contact_firname,"
			+ "oa.contact_surname,oa.addrl1,oa.TELEPHONE,oa.FAX,oa.city,oa.postcode,oa.country from organization o,org_address oa "
			+ "where oa.org_id=o.org_id and o.org_id='" + comid + "' and oa.addr_sys_id='" + billaddrid + "'";
		// System.out.println(sql);
		Hashtable<String, Object>[] resultsmbe = ListTool.convertList2Array(db.getQuery(sql, null));
		return resultsmbe;
	}

}
