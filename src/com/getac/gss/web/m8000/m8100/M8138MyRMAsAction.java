package com.getac.gss.web.m8000.m8100;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import com.getac.gss.service.rma.RMAQueryBean;

import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;

import MSS.Query.UploadUtilBean;

/**
 * Query USA/Canada RMA action to search RMA
 * 
 * @author LianFei
 *
 */
public class M8138MyRMAsAction extends MSSAction
{

	//todownload 4KHH, don't need to check login
	@Override
	public boolean checkLogin(ActionForm actionForm)
	{
		M8138MyRMAsActionForm form = (M8138MyRMAsActionForm) actionForm;
		String method = form.getMethod();
		return !"download4KHH".equals(method);
	}

	@Override
	public ActionForward processAction(ActionMapping mapping, ActionForm form, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException, MSSException, IOException
	{
		String nextPage = null;
		M8138MyRMAsActionForm actionForm = (M8138MyRMAsActionForm) form;
		String method = actionForm.getMethod();
		nextPage = "m8138MyRMAs";
		RMAQueryBean queryBean = new RMAQueryBean();
		HttpSession session = request.getSession(true);
		String com_sys_id = (String) session.getAttribute("com_sys_id");
		boolean isVideo = "true".equals(NullTranslator.avoidNull(session.getAttribute("isVideo")));

		if ("init".equals(method))
		{
			// get recent 10 days RMA List
			List<Map<String, Object>> recentList = 
				queryBean.getCustomerRMAList(db, com_sys_id, null, null, null, null,10,isVideo);
			actionForm.setRecentRMAList(recentList);
		}
		else if("searchRMA".equals(method))
		{
			//search rma
			//get recent 10 days rma first
			List<Map<String, Object>> rmaList = 
				queryBean.getCustomerRMAList(db, com_sys_id, null, null, null, null, 10,isVideo);
			actionForm.setRecentRMAList(rmaList);
			//search the rmas
			rmaList = queryBean.getCustomerRMAList(db, com_sys_id, actionForm.getRmaId(),
				actionForm.getSn(), actionForm.getFromDate(), actionForm.getToDate(), null,isVideo);
			actionForm.setSearchedRMAList(rmaList);
		}
		else if("download4KHH".equals(method)) {
			UploadUtilBean uploadBean = new UploadUtilBean();
			Integer fileId = JavaLangUtil.parseInt(actionForm.getFileId());
			if(null==fileId)
				throw new MSSException("invalid web request!");
			uploadBean.downloadFile(db, fileId , response);
			return null;
		}
		return mapping.findForward(nextPage);
	}

}
