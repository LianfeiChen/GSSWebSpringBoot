package com.getac.gss.web.m8000.m8100;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.getac.gss.service.rma.RMAQueryBean;
import com.getac.gss.web.GSSBaseController;

import com.mitac.db.DBBean;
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
@Controller
public class M8138MyRMAsAction extends GSSBaseController
{
	private final Map<String, Object> m8138Map = JavaLangUtil.buildMap(
			"m8138MyRMAs", "/GUSAWeb/web/pages/M8138MyRMAs.jsp",
			"m8138TrackRMALogistics", "/M8000/M8100/M8138TrackRMALogistics.jsp"
	);

	/**
	 * Controller entry point for M8138 My RMAs Action
	 */
	@RequestMapping(value = {"/m8138MyRMAsAction", "/m8138MyRMAsAction.do"}, method = { RequestMethod.POST, RequestMethod.GET })
	public String execute(@ModelAttribute("m8138MyRMAsForm") M8138MyRMAsActionForm form, HttpServletRequest request,
						  HttpServletResponse response, Model model) {
		String fw = super.execute(form, request, response);
		model.addAttribute("m8138MyRMAsForm", form);
		Object mapFw = m8138Map.get(fw);
		return null != mapFw ? mapFw.toString() : fw;
	}

	//todownload 4KHH, don't need to check login
	@Override
	public boolean checkLogin(ActionForm actionForm)
	{
		M8138MyRMAsActionForm form = (M8138MyRMAsActionForm) actionForm;
		String method = form.getMethod();
		return !"download4KHH".equals(method);
	}

	@Override
	public String processAction(ActionForm form, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException, MSSException, IOException
	{
		M8138MyRMAsActionForm actionForm = (M8138MyRMAsActionForm) form;
		String method = actionForm.getMethod();
		String nextPage = "m8138MyRMAs";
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
		return nextPage;
	}

}
