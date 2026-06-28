package MSS.M7000.M7480;

import java.sql.*;
import java.util.*;

import com.mitac.db.*;
import com.mitac.mail.Mail;
import com.mitac.utils.ConfigSet;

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
public class M7478Bean
{

	M7478ActionForm m7478Form=null;
	String empSysId = "";

	public M7478Bean(M7478ActionForm oForm ,String empSysId)
	{
		this.empSysId = empSysId;
		m7478Form = oForm;
	}

	public void setEmpSysId(String empSysId)
	{
		this.empSysId = empSysId;
	}


	public Vector<Hashtable<String,Object>> getSpOrderDetail(DBBean db) throws SQLException
	{
		String sql = "     select  ROWNUM-1 item, a.* from ( select sd.REF_PRICE,ACTUAL_PRICE,ROUND(ACTUAL_PRICE * ORDER_QTY,2) Subtotal,sd.sp_sale_order_line_id,sd.com_part_sys_id,mss_util.code2name(sd.com_part_sys_id,'partnumber') pn,ORDER_QTY "+
			"         ,nvl(PART_DESC,mss_util.code2name(sd.com_part_sys_id,'partname')) PN_DESC,nvl(mss_util.code2name(PART_MORDEL_ID ,'model'),mss_util.code2name(sd.com_part_sys_id,'PART2MODEL')) model_name"+
			"  ,mss_util.code2name(cp.PM_PART_CATEGORY_SYS_ID ,'CATEGORY') CATEGORY_NAME,MSS_UTIL.get_codename('currency',sm.CURRENCY) CURRENCY_NAME ,sm.PO_NUMBER,to_char(PO_DATE,'dd-mm-yyyy')PO_DATE "+
			"  from sp_sale_order_Detail sd ,sp_sale_order_main sm,com_part cp where sm.sp_sale_order_id = sd.sp_sale_order_id and sd.sp_sale_order_id ='"+m7478Form.getSp_sale_order_id()+"' and sd.com_part_sys_id = cp.com_part_sys_id  order by PN) a" ;
		Vector<Hashtable<String,Object>> v = db.getQuery(sql,null);
		return v;
	}

	public Vector<Hashtable<String,Object>> getSpWaitApproveOrderList(DBBean db,String tpm_id) throws SQLException
	{
		String sql =  "   SELECT mss_util.get_emp_name(sm.CREATE_BY) CREATE_BY,  sm.sp_sale_order_id, sm.po_number,mss_util.get_codename ('SP_SALE_ORDER_STATUS', sm.status) order_status," +
					"                  mss_util.get_forwarder(sm.customer_id) CUSTOMERNAME,sm.customer_id, to_char(sm.po_date,'DD-Mon-YYYY') po_date, SUM (nvl(sd.order_qty,0)) t_order_qty," +
					"                  std.SELECT_Name ||' '|| ROUND(SUM (ACTUAL_PRICE * sd.order_qty),2) price " + //std.SELECT_Name ||' '|| ROUND(SUM (gop.price)*std.SELECT_CODE,2) price
					"             FROM sp_sale_order_main sm,sp_sale_order_detail sd," +
					"                  org_address oa,ep.select_type st, ep.select_type_detail std," + //organization o,gtk_oow_price gop,
					"                  com_part c" +
					"            WHERE sm.sp_sale_order_id = sd.sp_sale_order_id(+) " +
					"             and oa.addr_sys_id(+) = sm.sp_sale_ship_addr_id" + // and sm.customer_id = o.org_id AND gop.item_number = c.com_part_id
					"              and st.type_id = 'CL0000911' and std.type_id = st.type_id   AND std.status = '1'  " +
					"              AND st.status = '1' and std.select_id = sm.currency and sm.depot_id ='"+tpm_id+"'" + // and std.select_id = o.currency
					"              AND c.com_part_sys_id(+) = sd.com_part_sys_id  and VALID_STATUS = '1' " +// and c.status =1 and PRICE_BOOK = 'TSD-IBU (Standard)'

					"      and sm.STATUS in ('14')   GROUP BY sm.CREATE_BY,sm.sp_sale_order_id,sm.currency,   " + //2 : SP_SALE_ORDER_STATUS is Pending for Approve ;3:Approved; 5:Rejected
					"                  sm.po_number," +
					"                  sm.customer_id," +
					"                  sm.po_date,std.SELECT_Name, sm.status order by CUSTOMERNAME,sm.po_number";


		Vector<Hashtable<String,Object>> v = db.getQuery(sql,null);
		return v;
	}

	public Vector<Hashtable<String,Object>> getSpWaitApproveOrderListByCustoemrID(DBBean db,String customer_id) throws SQLException
	{
		String sql =  "   SELECT   sm.sp_sale_order_id, sm.po_number,mss_util.get_codename ('SP_SALE_ORDER_STATUS', sm.status) order_status," +
					"                  mss_util.get_forwarder(sm.customer_id) CUSTOMERNAME,sm.customer_id, to_char(sm.po_date,'DD-Mon-YYYY') po_date, SUM (nvl(sd.order_qty,0)) t_order_qty," +
					"                  std.SELECT_Name ||' '|| ROUND(SUM (ACTUAL_PRICE * sd.order_qty),2) price " +
					"             FROM sp_sale_order_main sm,sp_sale_order_detail sd," +
					"                  org_address oa,ep.select_type st, ep.select_type_detail std," +
					"                  com_part c" +
					"            WHERE sm.sp_sale_order_id = sd.sp_sale_order_id(+) " +
					"             and oa.addr_sys_id(+) = sm.sp_sale_ship_addr_id" +
					"              and st.type_id = 'CL0000911' and std.type_id = st.type_id   AND std.status = '1'  " +
					"              AND st.status = '1' and std.select_id = sm.currency and sm.CUSTOMER_ID ='"+customer_id+"'" +
					"              AND c.com_part_sys_id(+) = sd.com_part_sys_id  and VALID_STATUS = '1' " +
					"      and sm.STATUS in ('14')   GROUP BY sm.sp_sale_order_id,sm.currency,   " +
					"                  sm.po_number," +
					"                  sm.customer_id," +
					"                  sm.po_date,std.SELECT_Name, sm.status order by CUSTOMERNAME,sm.po_number";


		Vector<Hashtable<String,Object>> v = db.getQuery(sql,null);
		return v;
	}

	/**
	 * approveSPOrderLine
	 *
	 * @param db DBBean
	 * @throws SQLException
	 */
	public void approveSPOrderLine(DBBean db,String emp_id,String com_id) throws SQLException
	{
		String sql = "";

		sql = "update sp_sale_order_main set  status = 3,Approve_by=?,Approve_company=?,Approve_date=current_date, PO_NUMBER =?,PO_DATE = to_date(?,'DD-MM-YYYY')  where sp_sale_order_id = ?";
		String[] aParam =
			{emp_id,com_id,m7478Form.getPo_number(),m7478Form.getPoDate(),m7478Form.getSp_sale_order_id()};
		db.executeDML(sql, aParam);
	}

	/**
	 * rejectSPOrderLine
	 *
	 * @param db DBBean
	 * @throws SQLException
	 */
	public void rejectSPOrderLine(DBBean db) throws SQLException
	{
		String sp_sale_order_id = m7478Form.getSp_sale_order_id();
		String sql ;
		sql = "update sp_sale_order_main set  status = 5, REMARKS=? where sp_sale_order_id = ?";
		String[] aParam =
			{m7478Form.getStrRemark(),sp_sale_order_id};
		db.executeDML(sql, aParam);
	}

	public String sendEmail(DBBean db,String orderStatus) throws Exception
	{
		String sql = "select CREATE_BY,mss_util.get_forwarder(CUSTOMER_ID) customer_name,ea.EMP_PID  " +
		"     from sp_sale_order_main sm,emp_agent ea  where sm.CREATE_BY = ea.EMP_SYS_ID and sm.SP_SALE_ORDER_ID = '"+m7478Form.getSp_sale_order_id()+"'";
		Vector<Hashtable<String,Object>> vSPResult = db.getQuery(sql, null);
		String customerName = "";
		String userLoginId = "";
		if(vSPResult!=null){
			customerName = (String) (  vSPResult.get(0)).get("CUSTOMER_NAME");
			userLoginId = (String) (  vSPResult.get(0)).get("EMP_PID");
		}

		String mailsubject = "SP Sale Request [" + m7478Form.getSp_sale_order_id() + "] pending rejected!";
		String mailcontent = "Dear All,<br>"
			+ "<br>SP Sale Order <b>[" + m7478Form.getSp_sale_order_id() + "]</b> pending rejected."
			+ "<br><br>====================================="
			+ "<br><a href='http://tpm.getacuk.com/'>http://tpm.getacuk.com/</a>"
			+ "<br>=====================================";

		String sqlMail =
			"  select oa.e_mail EMP_MAIL from SP_SALE_ORDER_MAIN ssom, org_address oa  where addr_type ='8' and oa.org_id = ssom.customer_id" +
			"  and ssom.SP_SALE_ORDER_ID = '"+m7478Form.getSp_sale_order_id()+"' and  PRIMARY_FLAG = 'Y'" +
			"  union select oa.e_mail EMP_MAIL from SP_SALE_ORDER_MAIN ssom,org_address oa where " +
			"  ssom.SP_SALE_SHIP_ADDR_ID = oa.ADDR_SYS_ID " +
			"  and ssom.SP_SALE_ORDER_ID = '"+m7478Form.getSp_sale_order_id()+"' and oa.e_mail  is not null ";

		if (orderStatus.equals("approved")){
			sqlMail += "  union " +
				"  select EMP_MAIL from employee where emp_sys_id in(select EMP_ID from  V_EMP_FUN where fun_id in ('M7481'))" +
				"  and com_id in (select ssom.depot_id from sp_sale_order_main ssom where ssom.SP_SALE_ORDER_ID ='"+m7478Form.getSp_sale_order_id()+"') and EMP_MAIL is not null";
			mailsubject = "SP Sale Order [" + m7478Form.getSp_sale_order_id() + "]  has been booked into system!";
			mailcontent = "Dear Customer,<br>"
				+ "<br>SP Sale Order <b>[" + m7478Form.getSp_sale_order_id() + "]</b> has been booked into system and will provide lead time as soon as possible."
				+ "<br>Order requested by : ["+userLoginId+"]  For : ["+customerName+"]"
				+ "<br><br>====================================="
				+ "<br><a href='http://tpm.getacuk.com/'>http://tpm.getacuk.com/</a>"
				+ "<br>=====================================";
		}


		Vector<Hashtable<String,Object>> vResult = db.getQuery(sqlMail, null);
		String[] sendto = null;
		String sendToEmail = "";
		if (vResult != null)
		{
			sendto = new String[vResult.size()];
			for (int i = 0; i < vResult.size(); i++)
			{
				sendto[i] = (String) (  vResult.get(i)).get("EMP_MAIL");
				sendToEmail += (String) (  vResult.get(i)).get("EMP_MAIL") +" ";
			}
			String smtpServer = new ConfigSet().getConfig("smtpServer");
			String sendFrom = new ConfigSet().getConfig("sendFrom");
			Mail mail = new Mail(smtpServer);
//			Mail mail = new Mail("smtp.userve.net");
//			String sendFrom = "noreply@getacuk.com";

			mail.setFrom(sendFrom); //sendFrom
			mail.setTos(sendto);
//			String mailsubject = "SP Sale Order [" + m7478Form.getSp_sale_order_id() + "] "+orderStatus+"!";
//			String mailcontent = "Dear All,<br>"
//				+ "<br>SP Sale Order <b>[" +  m7478Form.getSp_sale_order_id() + "]</b> "+orderStatus+"!"
//				+ "<br><br>====================================="
//				+ "<br><a href='http://tpm.getacuk.com/'>http://tpm.getacuk.com/</a>"
//				+ "<br>=====================================";

			mail.setSubject(mailsubject);
			mail.setMessage(mailcontent);
			boolean success = mail.startSend();
			if (!success)
				sendToEmail = mailsubject + "<br> <font color='red'>Fail to send Email to "+sendToEmail+".</font><br>";
			else
				sendToEmail = mailsubject + "<br> <font color='green'>Send Email to "+sendToEmail+".</font><br>";

		}
		return sendToEmail;
	}


}
