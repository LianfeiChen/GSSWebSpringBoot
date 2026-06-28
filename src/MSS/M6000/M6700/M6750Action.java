package MSS.M6000.M6700;

import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionForm;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.ActionForward;
import javax.servlet.http.HttpSession;
import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.NullTranslator;


public class M6750Action
	extends MSSAction
{
	public ActionForward processAction(ActionMapping actionMapping, ActionForm actionForm, HttpServletRequest servletRequest,
								 HttpServletResponse servletResponse,DBBean oDB) throws Exception
{

		String strNextPage = "M6750";

		M6750ActionForm oForm = (M6750ActionForm) actionForm;
		String strSub = NullTranslator.avoidNull(oForm.getSub());

		//check login
		HttpSession session = servletRequest.getSession(true);

		String com_id = (String) session.getAttribute("com_sys_id");
		String empSysId = (String) session.getAttribute("emp_sys_id");
		M6750Bean oBean = new M6750Bean(oDB, oForm, com_id, empSysId);
		oForm.setDoQoutation("FALSE");
		ConfigSet conf = new ConfigSet(); //for getting mail address from properties.properties
		String s_doQoutation = conf.getConfig("do_web_qoutation");
		String[] doQoutationTpms = s_doQoutation.split(",");

		//reset Message
		oForm.setStrMessage("");

		if (strSub.equals("btnEnterQuotationApproved"))
		{
			strNextPage = "M6750_enterQuotation";
		}
		else if (strSub.equals("btnApprove"))
		{
			oBean.clickApprove();
			oForm.setStrAction("Approved");
			oBean.sendMail(servletRequest, empSysId,"Approved");
			strNextPage = "M6750";
		}
		else if (strSub.equals("btnReject"))
		{
			oBean.clickReject();
			oForm.setStrAction("Rejected");
			oBean.sendMail(servletRequest, empSysId,"Rejected");
			strNextPage = "M6750";
		}
		else if (strSub.equals("btnEmail"))
		{
			if ( (oForm.getStrAction() == null || oForm.getStrAction().equals("")) && servletRequest.getParameter("action") != null)
				oForm.setStrAction(servletRequest.getParameter("action"));
			if ( servletRequest.getParameter("quot_sys_id") != null)
				oForm.setStrQuotationSysID(servletRequest.getParameter("quot_sys_id"));
			if ( (empSysId == null || empSysId.equals("")) && servletRequest.getParameter("emp_sys_id") != null)
				empSysId = servletRequest.getParameter("emp_sys_id");
			oBean.setQuotationEmailTable(empSysId);
			strNextPage = "M6750_autoMail";
		}
		if (com_id != null && "M6750".equals(strNextPage)){
			String tpmSite = oBean.setQuotationApproveTable();
			if (doQoutationTpms != null && !tpmSite.equals(""))
			{
				for (int i = 0; i < doQoutationTpms.length; i++)
				{
					if (doQoutationTpms[i].equals(tpmSite))
					{
						oForm.setDoQoutation("TRUE");
						break;
					}
				}
			}
		}
		return actionMapping.findForward(strNextPage);

	}
	
	  public boolean checkLogin()
	  {
		  return false;
	  }

}
