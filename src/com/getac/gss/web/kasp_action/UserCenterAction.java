package com.getac.gss.web.kasp_action;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;
import com.mitac.utils.MSSException;

public class UserCenterAction extends MSSAction {

	@Override
	public ActionForward processAction(ActionMapping mapping, ActionForm form, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException, MSSException, IOException {
		UserCenterActionForm  userCenterActionForm=(UserCenterActionForm)form;
		String sub=userCenterActionForm.getSub();
		if("myProfile".equals(sub)){
			return mapping.findForward("myProfile");
		}
		return null;
	}
}
