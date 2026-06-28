package MSS.M3000.M3350;

import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionForm;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.ActionForward;
import javax.servlet.http.HttpSession;
import com.mitac.struts.MSSAction;
import com.mitac.db.DBBean;
import com.mitac.utils.ConfigSet;

public class M3353Action
	extends MSSAction
{
	public ActionForward processAction(ActionMapping actionMapping, ActionForm actionForm,
									   HttpServletRequest request, HttpServletResponse servletResponse,
									   DBBean oDB) throws Exception

	{
		//servletRequest.setCharacterEncoding("UTF-8");
		HttpSession session = request.getSession(true);
		M3353ActionForm oForm = (M3353ActionForm) actionForm;
		String strSub = null;
//		String lang = MSSAction.getLang(request, session);

		
		String emp_sys_id = (String) session.getAttribute("emp_sys_id");
		String com_sys_id = (String) session.getAttribute("com_sys_id");

		String next_page = "M3353";
		if (oForm.getSub() != null)
			strSub = oForm.getSub();
		if ( (strSub == null || strSub.equals("")) && request.getParameter("sub") != null)
			strSub = request.getParameter("sub");


		M3353Bean oBean = new M3353Bean(oForm, oDB, com_sys_id, emp_sys_id);

		if (strSub != null && strSub.equals("init"))
		{
			oBean.doInit();

		}
		else if (strSub != null && strSub.equals("doApply"))
		{
			//this TAG_LANG is for WEB RMA Registration auto-email
			String rma_Line_sys_id = oBean.doApply();

			if (rma_Line_sys_id != null)
			{
				next_page = "M3353_success";
				//String toEmail = form.getEmail();
				if (rma_Line_sys_id.equals("")){
					request.setAttribute("approval_status", "0");
				}
				else
					request.setAttribute("approval_status", "1");
				request.setAttribute("rma_batch_sys_id", rma_Line_sys_id);
				request.setAttribute("account_name", "Customer");
				request.setAttribute("tpm_id", new ConfigSet().getConfig("depot_sys_id"));
				//oBean.sendApplyMail(request,rma_Line_sys_id,toEmail,tpm_id, lang);
			}
			else
			{
				oBean.doInit();
				oBean.doReset();
			}



		}


		return actionMapping.findForward(next_page);

	}
}
