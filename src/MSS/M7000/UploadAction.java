package MSS.M7000;

import org.apache.struts.action.*;

import javax.servlet.http.*;



import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;


import MSS.Update.updatePicBean;

import org.apache.struts.upload.FormFile;

public class UploadAction extends MSSAction
{
	@Override
	public ActionForward processAction(ActionMapping actionMapping, ActionForm actionForm,
		HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, DBBean db) throws Exception
	{
		UploadActionForm Form = (UploadActionForm) actionForm;
		HttpSession session = httpServletRequest.getSession(true);

		String emp_sys_id = (String) session.getAttribute("emp_sys_id");
		if (emp_sys_id == null)
		{
			httpServletRequest.setAttribute("error_type", "error.sysexec");
			httpServletRequest.setAttribute("DB_message", "error.no_login");
			return actionMapping.findForward("login");
		}
		String file_seq = "";
		String next_page = "";
		String upload_type = httpServletRequest.getParameter("upload_type");
		if (upload_type == null || upload_type.equals(""))
			upload_type = (String) session.getAttribute("upload_type");

		if (upload_type == null || upload_type.equals(""))
		{
			httpServletRequest.setAttribute("error_type", "error.sysexec");
			httpServletRequest.setAttribute("DB_message", "error.no_login");
			return actionMapping.findForward("login");
		}

		session.setAttribute("upload_type", upload_type);
		FormFile file = Form.getData_name();
		if (Form.getOperation() != null && Form.getOperation().compareToIgnoreCase("add") == 0)
		{
			if (file != null && file.getFileSize() > 0)
			{
				ResAttUplBean Upl = new ResAttUplBean();
				Upl.setActionfrom(Form);
				String[] info = Upl.upload(file, emp_sys_id);
				if (info != null)
				{
					file_seq = info[2];
					String file_name = info[0];
					String file_url = info[1];
					updatePicBean pic = new updatePicBean();

					if (upload_type.compareTo("2") == 0)
					{
						next_page = "forward";
					}
					else if (upload_type.equals("1"))
					{
						next_page = "forward_apply";
					}
					else
					{
						next_page = "forward_repair";
					}

					pic.setUpload_type(upload_type);// repair=3;receive=2;
					pic.setStat(1);// insert
					pic.setEmp_sys_id(emp_sys_id);
					pic.setFileseq(file_seq);
					pic.setFilname(file_name);
					pic.setFileurl(file_url);
					pic.setSysid(Form.getSys_id());
					pic.updatePic(db);
					return actionMapping.findForward(next_page);
					 
				}
			}
		}
		else if (Form.getOperation() != null && Form.getOperation().compareToIgnoreCase("delete") == 0)
		{
			String picfile_sys_id = httpServletRequest.getParameter("picfilesysid");
			updatePicBean pic = new updatePicBean();
			pic.setStat(2);
			pic.setFileseq(picfile_sys_id);
			// String upload_type=httpServletRequest.getParameter("upload_type");
			if (upload_type.compareTo("2") == 0)
			{
				next_page = "forward";
			}
			else
			{
				next_page = "forward_repair";
			}
			pic.updatePic(db);
			return actionMapping.findForward(next_page);
		}
		return actionMapping.findForward("sysface");

		// throw new java.lang.UnsupportedOperationException("Method perform() not yet implemented.");
	}
}
