package MSS.M7000.M7010;

import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionForm;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForward;

import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;
import com.mitac.utils.MSSException;

import javax.servlet.http.HttpSession;

import java.sql.SQLException;

/**
 * <p>
 * Title:
 * </p>
 * 
 * <p>
 * Description:
 * </p>
 * 
 * <p>
 * Copyright: Copyright (c) 2010
 * </p>
 * 
 * <p>
 * Company:
 * </p>
 * 
 * @author willy
 * @version 1.0
 */

public class M7011Action extends MSSAction
{
	@Override
	public ActionForward processAction(ActionMapping mapping, ActionForm form,
		HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws MSSException, SQLException
	{
		String nextPage = null;

		// check login
		HttpSession session = request.getSession(true);
		String empSysId = (String) session.getAttribute("emp_sys_id");
		String com_id = (String) session.getAttribute("com_sys_id");
		if (com_id == null)
		{
			throw new MSSException("Please login first!");
		}
		// get Form
		M7011ActionForm m7011Form = (M7011ActionForm) form;
		String sub = "";
		if (m7011Form.getSub() != null)
			sub = m7011Form.getSub();
		M7011Bean oBean = new M7011Bean(m7011Form);
		if (sub.equals("SEARCH"))
		{
			boolean rmaList = oBean.getRmaList(db, m7011Form.getRmaNo());
			if (!rmaList)
			{
				throw new MSSException("RMA List is null, Please check RMA No!");
			}
			else
			{
				nextPage = "M7011Detail";
			}
		}
		else if (sub.equals("SUBMIT"))
		{
			String referenceId = oBean.getReferenceId(m7011Form.getRmaNo());
			db.beginTransaction();
			oBean.uploadFile(db, m7011Form.getUploadFile(), referenceId, empSysId);
			oBean.updateRmaDetail(db, m7011Form.getTrackNo(), m7011Form.getShipDate(), m7011Form.getRmaNo());
			db.commit();
			nextPage = "M7011";
		}
		return mapping.findForward(nextPage);

	}
}
