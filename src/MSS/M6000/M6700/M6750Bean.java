package MSS.M6000.M6700;

import com.mitac.db.DBBean;

import java.util.Vector;

import com.mitac.utils.ConfigSet;

import MSS.Update.UploadFile;

import org.apache.struts.upload.FormFile;

import com.mitac.mail.DownPage;

import javax.servlet.http.HttpServletRequest;

import com.mitac.mail.Mail;

import java.util.Hashtable;

public class M6750Bean
{
	DBBean oDB;
	M6750ActionForm m6750Fom;
	String com_sys_id ;
	String strShortDateFormat = new ConfigSet().getConfig("shortdateformat");
        String empSysId = "";

	public M6750Bean(DBBean db, M6750ActionForm oForm, String com_sys_id, String empSysId)
	{
		this.oDB = db;
		this.m6750Fom = oForm;
		this.com_sys_id =com_sys_id;
                this.empSysId = empSysId;

	}
	// get Approve Quotation List ,return TPM SITE ID
	public String setQuotationApproveTable()throws Exception
	{
		String strSQL = " SELECT rd.rma_line_sys_id, rm.depot_sys_id,"+
			"                 qo.quotation_sys_id, " +
			"                 mss_util.code2name (rd.model_sys_id, 'MODEL') model_name," +
			"                 rd.serial_number, "+
		//	"                 rd.customer_sn, " +
			"                 TO_CHAR (qo.quot_date, ?) quot_date, " +
			"                 DECODE (rd.engineer_iow, 0, 'Y', 'N') approve_iow," +
			"                 TO_CHAR (rcd.confirm_date, ?) receive_date," +
			"                 TAT.CALC_RMA_TAT(rcd.RMA_LINE_SYS_ID) tat" +
			"            FROM rma_main rm, rma_detail rd, receive_confirm_detail rcd, quotation_oow qo" +
			"            WHERE rm.rma_batch_sys_id = rd.rma_batch_sys_id" +
//			"             AND rd.rma_batch_sys_id = rd.rma_line_sys_id" +
			"             AND rd.rma_line_sys_id = rcd.rma_line_sys_id" +
			"             AND qo.rma_no = rd.rma_line_sys_id" +
			"             AND rd.rma_status = '34'" +
			"             AND qo.quot_status = '1'" +
			"             AND rd.rma_live = '1'" +
			"             AND qo.valid_status = '1'" +
			"             AND rm.customer_sys_id = ?" +
			"        ORDER BY rma_line_sys_id";
		Object[] oParams ={strShortDateFormat, strShortDateFormat, com_sys_id};
		Vector<Hashtable<String, Object>> vResult = oDB.getQuery(strSQL, oParams);
		m6750Fom.setTableQuotation(vResult);
		if(vResult != null)
		{
			m6750Fom.setStrRMALineSysID((String) (  vResult.get(0)).get("RMA_LINE_SYS_ID"));
			m6750Fom.setStrQuotationSysID((String) (  vResult.get(0)).get("QUOTATION_SYS_ID"));
			return (vResult.get(0)).get("DEPOT_SYS_ID").toString();
		}
		return "";
	}

	public String getTPMSite(String comId) throws Exception
	{
		String sql = "select * from org_relation where relation_id = 4 and ex_org_id = ?";
		Object[] oParams =
			{
			comId};
		Vector<Hashtable<String, Object>> vResult = oDB.getQuery(sql, oParams);
		if (vResult != null)
			return (vResult.get(0)).get("ORG_ID").toString();
		else return "";
	}

	public Vector<Hashtable<String, Object>> setTPMInfoTable(String strQuotSysID) throws Exception
	{
		if (strQuotSysID == null || strQuotSysID.equals(""))
			return null;
		String strSQL = " select oa.addrl1||','||oa.addrl2 addr, oa.city||','||oa.district city_district, "+
			" oa.postcode, oa.country, oa.telephone, oa.fax, o.org_window_mail, to_char(sysdate, ?) print_date "+
			" from org_address oa, organization o "+
			" where o.org_id = oa.org_id and oa.addr_type = '2' "+
			" and oa.org_id = (select rm.depot_sys_id "+
							" from rma_main rm, rma_detail rd, quotation_oow qo "+
							" where rm.rma_batch_sys_id = rd.rma_batch_sys_id and rd.rma_line_sys_id = qo.rma_no and qo.quotation_sys_id = ?) and rownum=1";
		Object[] oParams = {strShortDateFormat, strQuotSysID};
		Vector<Hashtable<String, Object>> vResult = oDB.getQuery(strSQL, oParams);
		return vResult;
	}

	public void setQuotationEmailTable(String emp_sys_id) throws Exception
	{
		String strSQL = " SELECT mss_util.get_forwarder (rm.customer_sys_id) customer_name, " +
			"        qo.quotation_sys_id," +
			"        TO_CHAR (qo.quot_date, ?) quot_date, " +
			"        rd.rma_line_sys_id," +
			"        qo.payment_term, " +
			"        qo.total_cost, " +
			"        rd.serial_number," +
			"        mss_util.get_emp_name ('"+emp_sys_id+"') update_user, "+
			"        rd.remark Customer_Comment, " +
			"        rr.comments tech_comments, rd.window_remark, " +
			"        qo.quot_remark, mss_util.get_codename('currency',qo.currency) currency "+
			"   FROM rma_main rm, rma_detail rd, quotation_oow qo, repair_rec rr" +
			"  WHERE rm.rma_batch_sys_id = rd.rma_batch_sys_id" +
			"    AND rd.rma_line_sys_id = qo.rma_no" +
			"    AND rd.rma_line_sys_id = rr.rma_line_sys_id(+)" +
			"    AND qo.quotation_sys_id = ?";

		Object[] oParams ={strShortDateFormat, m6750Fom.getStrQuotationSysID()};
		Vector<Hashtable<String, Object>> vResult = oDB.getQuery(strSQL, oParams);
		m6750Fom.setTableQuotationEmail(vResult);
		if(vResult != null)
			m6750Fom.setStrWindowRemark((String) (  vResult.get(0)).get("WINDOW_REMARK"));

	    Vector<Hashtable<String, Object>> vTPMInfo = setTPMInfoTable(m6750Fom.getStrQuotationSysID());
//		m6750Fom.setStrSendtoEmail( new ConfigSet().getConfig("GUSA_sendtoEmail"));
	//	m6750Fom.setStrHotline( new ConfigSet().getConfig("GUSA_TELEPHONE"));
	    m6750Fom.setStrSendtoEmail( vTPMInfo != null ? (String) (  vTPMInfo.get(0)).get("ORG_WINDOW_MAIL") : "");
		m6750Fom.setStrHotline( vTPMInfo != null ? (String) (  vTPMInfo.get(0)).get("TELEPHONE") : "");
	}

	public boolean updateQuotationOOW(String strStatus) throws Exception
	{
		String strSQL = null;
		String fileID = "";
		if (m6750Fom.getStrQuotationSysID() == null)
			return false;

	    if(m6750Fom.getFileExcel() != null)
		{
			String file_seq = oDB.getSequence("PAYPO", "picfile_seq", 10);
			FormFile file = m6750Fom.getFileExcel();
			fileID = UploadFile.uploadFile(file, oDB, file_seq, empSysId);
		}
		strSQL = "Update quotation_oow set QUOT_STATUS = ?, file_ID = ?, "+
			" CUSTOMER_REMARK = ?, "+
			" customer_po = ?," +
			" customer_appr_date = sysdate " +
			" where quotation_sys_id =?";
		Object[] oParams =	{strStatus, fileID, m6750Fom.getStrCustomerRemark(), m6750Fom.getStrCustomerPONo(), m6750Fom.getStrQuotationSysID()};
		//m6750Fom.getStrCustomerRemark(),
		int iResult = oDB.executeDML(strSQL, oParams);
		if (! (iResult > 0))
			return false;

		return true;
	}

	public boolean updateRMAStatus(String strStatus) throws Exception
	{
		String strSQL = "update rma_detail set rma_status=? where rma_line_sys_id=?";
		Object[] oParams = {strStatus, m6750Fom.getStrRMALineSysID()};
		int iResult = oDB.executeDML(strSQL, oParams);
		if (! (iResult > 0))
			return false;

		return true;
	}

	public boolean clickApprove()throws Exception
	{
		if(!this.updateQuotationOOW("12"))
			return false;
		//if(!this.updateRMAStatus("12"))
		//	return false;
		oDB.commit();
		return true;
	}

	public boolean clickReject() throws Exception
	{
		if (!this.updateQuotationOOW("11"))
			return false;
	
		oDB.commit();
		return true;
	}
	
	public boolean sendMail(HttpServletRequest servletRequest, String emp_sys_id, String action)
	{
		String rma_line_sys_id = m6750Fom.getStrRMALineSysID();
		String sendtoEmail = "";//new ConfigSet().getConfig("GUSA_sendtoEmail");
		
		String smtp = new ConfigSet().getConfig("smtpServer");
		Mail mail = new Mail(smtp);
		String sendFrom = new ConfigSet().getConfig("sendFrom");
		String mailsubject = " [Automail] Quotation "+m6750Fom.getStrAction()+" '" + rma_line_sys_id + "'";
		mail.setFrom(sendFrom);

		boolean bRet=false;
		try
		{
			//search send to email by rma_main.DEPOT_SYS_ID.
			String strSQL = "select o.org_window_mail from rma_main rm, rma_detail rd, organization o " +
					" where rm.DEPOT_SYS_ID = o.org_id and rm.RMA_BATCH_SYS_ID = rd.RMA_BATCH_SYS_ID and  rd.RMA_LINE_SYS_ID = ?";
			Object[] oParams = { m6750Fom.getStrRMALineSysID()};
			Vector<Hashtable<String, Object>> vResult = oDB.getQuery(strSQL, oParams);
			if(vResult != null)
				sendtoEmail = (vResult.get(0)).get("ORG_WINDOW_MAIL").toString();

			String sendto[] ={sendtoEmail};
			mail.setTos(sendto);
			mail.setSubject(mailsubject);
			DownPage downPage = new DownPage();
		    String host = servletRequest.getScheme()+"://"+servletRequest.getServerName()+":"+servletRequest.getServerPort()+servletRequest.getContextPath();
			String url1 = host + "/m6750Action.do?sub=btnEmail&rma_line_sys_id="+rma_line_sys_id+
				"&strQuotationSysID="+m6750Fom.getStrQuotationSysID()+"&emp_sys_id="+emp_sys_id+"&strAction="+action;
			downPage.setUrl(url1);
			String message = downPage.downloadWithoutEncoding();
			mail.setMessage(message);
			bRet = mail.startSend();
			if(!bRet)
				m6750Fom.setStrMessage("<font color='red'>Fail to send Email to "+sendtoEmail+".</font>");
		}
		catch (Exception ex)
		{
			bRet = false;
			ex.printStackTrace();
		}
		return bRet;
	}


}
