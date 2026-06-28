package MSS.M7000;

import org.apache.struts.action.*;

import javax.servlet.http.*;

import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;

import MSS.Query.UploadUtilBean;

import org.apache.struts.upload.FormFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
 

public class UploadDeliveryFileAction extends MSSAction
{
	@Override
	public ActionForward processAction(ActionMapping actionMapping, ActionForm actionForm,
		HttpServletRequest request, HttpServletResponse response, DBBean db)
		throws SQLException, FileNotFoundException, IOException
	{
		UploadDeliveryFileActionForm Form = (UploadDeliveryFileActionForm) actionForm;
		HttpSession session = request.getSession(true);
		String emp_sys_id = (String) session.getAttribute("emp_sys_id");
		FormFile file = Form.getFileDeliveryNote();
		if (uploadFile(file, db, Form.getTRANS_SYS_ID(),emp_sys_id) < 0)
		{
			request.setAttribute("error_type", "error.sysexec");
			request.setAttribute("DB_message", "Error to upload File");
			return actionMapping.findForward("sysface");
		}

		request.setAttribute("TRANS_SYS_ID", Form.getTRANS_SYS_ID());
		return actionMapping.findForward("upload_delivery_file");
	}

	// upload file into table UPLOAD_FILE
	private int uploadFile(FormFile file, DBBean db, String szTransID, String empSysId) 
		throws SQLException, FileNotFoundException, IOException
	{
		ArrayList<String> arrayList = new ArrayList<String> ();

		int intFileId = UploadUtilBean.UploadFile(file, db, szTransID, empSysId,
			arrayList);
		
		return intFileId; 
	}
}