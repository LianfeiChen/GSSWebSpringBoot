package MSS.Query;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
 
import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;

public class ShowPNPictureAction extends MSSAction {
	public ActionForward processAction(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response, DBBean db)
			throws Exception {
		String nextPage = "showPNPic";
		ShowPNPictureForm showPicForm = (ShowPNPictureForm) form;
		if (null != showPicForm.getPn() && !"".equals(showPicForm.getPn().trim())) {
			String sql = "select FILE_ID from UPLOAD_FILE where  Upper(REFERENCE_ID) like ? ";
			Object[] params = {"PN_PHOTO_"+showPicForm.getPn().trim().toUpperCase()+"%"};
			
			showPicForm.setPictureIdVector(db.getQuery(sql, params));
			//System.out.println(showPicForm.getPictureIdVector().size());
		}
		return mapping.findForward(nextPage);
	}
}