package MSS.M6000.M6700;

import com.mitac.db.DBBean;
import java.sql.SQLException;
import java.util.Vector;
import java.util.Hashtable;
import com.mitac.mail.Mail;
import com.mitac.utils.ConfigSet;

public class M6755Bean
{
	public M6755Bean()
	{
	}
	public boolean checkParams(M6755ActionForm oForm)
	{
		if(!(oForm.getStrRMALineSysID().length()>0))
		{
			oForm.setStrMessage("Please tick off one RMA at least!");
			return false;
		}
		return true;
	}
	public boolean updateRMAQuotationStatus(M6755ActionForm oForm, DBBean db, String strStatus)throws SQLException
	{
		String strSQL = "Update rma_detail set rma_status = ? where rma_line_sys_id = ?";
		String strSQLQuotation = "Update quotation_oow set quot_status = ? where quotation_sys_id = ? and rma_no =?";
		String[] aRMALineSysID = oForm.getStrRMALineSysID().split(",");
		String[] aQuotationID = oForm.getStrQuotationID().split(",");
		int iResult = 0;
		for(int i = 0; i<aRMALineSysID.length; i++)
		{
			Object[] oParams = {strStatus, aRMALineSysID[i]};
			iResult = db.executeDML(strSQL, oParams);
			if(iResult == 0)
				return false;

			Object[] oParamsQuotation = {strStatus, aQuotationID[i], aRMALineSysID[i]};
			iResult = db.executeDML(strSQLQuotation, oParamsQuotation);
			if(iResult == 0)
				return false;
		}

		return true;
	}
	public void getTablePendingQuotation(M6755ActionForm oForm,String com_id, DBBean db)throws SQLException
	{
		Vector<Hashtable<String,Object>> vResult = null;
		String strSQL = "SELECT /*+rule*/ rd.rma_line_sys_id, qo.quotation_sys_id,    "+
			"	mss_util.get_codename('Warranty',rd.engineer_iow) AS warranty,        " +
		    "       o.org_eng_name, rcd.model_sys_id, mss_util.code2name(rcd.com_part_sys_id,'partnumber') com_part_sys_id, " +
			"       mss_util.code2name(rcd.com_part_sys_id,'partname') com_part_desc, " +
			"       qo.total_cost, rcd.sn                                             " +
			"  FROM rma_main rm,                                                      " +
			"       rma_detail rd,                                                    " +
			"       quotation_oow qo,                                                 " +
			"       ORGANIZATION o,                                                   " +
			"       receive_confirm_detail rcd                                        " +
			" WHERE rm.rma_batch_sys_id = rd.rma_batch_sys_id                         " +
			"   AND rm.customer_sys_id = o.org_id                                     " +
			"   AND rd.rma_line_sys_id = rcd.rma_line_sys_id                          " +
			"   AND qo.rma_no = rd.rma_line_sys_id                                    " +
			"   AND rd.rma_status = '34' 						                      ";

		String strDepotSysID = new ConfigSet().getConfig("depot_sys_id");
		if(!strDepotSysID.equals(""))
		{
			strSQL = strSQL + "AND rm.depot_sys_id = ? ";
			Object[] oParams = {strDepotSysID};
			if(!strDepotSysID.equals(com_id))
			{
				//this is logged by customer not GTK window
				strSQL += " AND rm.customer_sys_id = ? ";
				oParams = new Object[2];
				oParams[0] = strDepotSysID;
				oParams[1] = com_id;
			}
			vResult = db.getQuery(strSQL, oParams);
		
			if(vResult != null)
			{
				oForm.setTablePendingQuotation(vResult);
			}
		}
	}
	public boolean sendEmail(DBBean db, M6755ActionForm oForm, String strAction)
	{
		boolean bFlag = false;
		String quotationId = oForm.getStrQuotationID();
		Mail mail = new Mail("smtp.userve.net");
		String sendFrom = "noreply@getacuk.com";
		mail.setFrom(sendFrom); //sendFrom
		//get sendto mail address
		String sql = "select EMAIL from AUTO_EMAIL_SETUP where func_id='M6755' and valid=1 order by id";
		String strMail = "";
		Vector<Hashtable<String,Object>> vResult = null;
		try
		{
			vResult = db.getQuery(sql, null);
			if (null == vResult || vResult.size() == 0)return false;
			String sendto[] = new String[vResult.size()];
			for (int iPtr = 0; iPtr < vResult.size(); iPtr++)
			{
				sendto[iPtr] = (  vResult.get(iPtr)).get("EMAIL").toString();
				strMail = strMail + (  vResult.get(iPtr)).get("EMAIL").toString()+"<br>";
			}

			mail.setTos(sendto);
			//check if this DOA raised by china backend
			sql = "select * from sales_quotation_main"; //quotation_main
			vResult = db.getQuery(sql, null);

			if (null == vResult)return false;
			//String tpmName = (  vResult.get(0)).get("CUSTOMER_SYS_ID").toString();
			//get mail information
			String mailcontent ="Quotation was "+strAction+" with Quotation ID " +quotationId;
			String mailsubject = "Quotation on " + quotationId + " was "+strAction+"!";
			mail.setSubject(mailsubject);
			mail.setMessage(mailcontent);
			bFlag = mail.startSend();
			if(bFlag == true)
				oForm.setMailto(strMail);
		}
		catch (SQLException ex)
		{
			bFlag = false;
			ex.printStackTrace();
		}

		return bFlag;
	}

 


}
