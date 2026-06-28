package MSS.M6000.M6700;

import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionForm;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.Action;
import javax.servlet.http.HttpSession;
import com.mitac.db.DBBean;

public class M6755Action
	extends Action
{
	public ActionForward execute(ActionMapping actionMapping, ActionForm actionForm, HttpServletRequest servletRequest,
								 HttpServletResponse servletResponse)
	{
		String strNextPage = null;
		String strSub = "";
		DBBean db = DBBean.createInstance();

		try
		{
			M6755Bean oBean = new M6755Bean();
			db.getConnection();
			//check login
			HttpSession session = servletRequest.getSession(true);
			String com_id = (String) session.getAttribute("com_sys_id");
			if (com_id == null)
			{
				throw new Exception("Please login first!");
			}
			//get Form
			M6755ActionForm oForm = (M6755ActionForm) actionForm;
			if (oForm.getSub() != null)
				strSub = oForm.getSub();
			//reset Message
			oForm.setStrMessage("");
			String strMessage = "";

			if (strSub.length()>0)
			{
				if (oBean.checkParams(oForm))
				{
					if(strSub.equals("btnApprovetoRepair") && oBean.updateRMAQuotationStatus(oForm, db, "12"))
					{
						strMessage = "Approve to Repair successfully!<br>";
						if(oBean.sendEmail(db,oForm, "Approved to Repair"))
							strMessage = strMessage + "Email has been sent to :" +oForm.getMailto();
						else
							strMessage = strMessage + "<font color = red>Email sending Fail</font>";
					}
					else if(strSub.equals("btnRejectReturnBack") && oBean.updateRMAQuotationStatus(oForm, db, "11"))
					{
						strMessage = "Reject & Return Back successfully!<br>";
						if (oBean.sendEmail(db, oForm, "Rejected & Returned Back"))
							strMessage = strMessage + "Email has been sent to :" + oForm.getMailto();
						else
							strMessage = strMessage + "<font color = red>Email sending Fail</font>";
					}
					else if(strSub.equals("btnRejectScrap") && oBean.updateRMAQuotationStatus(oForm, db, "10"))
					{
						strMessage = "Reject & Scrap successfully!<br>";
						if (oBean.sendEmail(db, oForm, "Rejected & Scraped"))
							strMessage = strMessage + "Email has been sent to :" + oForm.getMailto();
						else
							strMessage = strMessage + "<font color = red>Email sending Fail</font>";
					}
					else
						strMessage = "<font color=red size=+1>Action Failed!</>";

					oForm.setStrMessage(strMessage);
				}

			}

			//set tablePendingQuotation
			oBean.getTablePendingQuotation(oForm,com_id, db);
			strNextPage = "M6755";
			return actionMapping.findForward(strNextPage);
		}
		catch (Exception e)
		{
			servletRequest.setAttribute("message",
										"<font color=red size=+1> Exception: <br>" + e.getMessage() + "</font>");
			strNextPage = "errormsg";
			e.printStackTrace();
			return actionMapping.findForward(strNextPage);
		}
		finally
		{
			db.closeConnection();

		}
	}
}
