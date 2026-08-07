package com.getac.gss.web.m1000.m1100;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;

public class M1200Action extends MSSAction {

	public ActionForward processAction(ActionMapping mapping, ActionForm form, HttpServletRequest request,
					HttpServletResponse response, DBBean oDB) throws Exception
				{
					String nextPage = "M1200";

					// check login
					HttpSession session = request.getSession(true);
					String empSysId = (String) session.getAttribute("emp_sys_id");
					String com_id = (String) session.getAttribute("com_sys_id");
					// get Form
					M1200ActionForm m1200Form = (M1200ActionForm) form;
					String sub = "";

					if (StringUtils.isNotEmpty(m1200Form.getSub()))
					{
						sub = m1200Form.getSub();
					}
					String webFlag = "";
					if (StringUtils.isNotEmpty(m1200Form.getStrWebFlag()))
						webFlag = m1200Form.getStrWebFlag();

					if (empSysId == null && ((!webFlag.equals("Y") || (webFlag.equals("Y") && com_id == null)) &&
						(!sub.equals("WEBUpdate") || (sub.equals("WEBUpdate") && com_id == null))))
					{
						throw new Exception("Please login first!");
					}

					M1200Bean oBean = new M1200Bean(m1200Form);
					if (sub.equals("WEBUpdate"))
					{
						m1200Form.setOrg_id(com_id);
						m1200Form.setEmp_sys_id(empSysId);
						m1200Form.setStrWebFlag("Y");
					}else if (sub.equals("doUpdate"))
					{
						oBean.modfiyUser(oDB);
						m1200Form.setEmp_sys_id(empSysId);
						m1200Form.setStrWebFlag("Y");
					}
					oBean.setLoginUserInfo(oDB);
					return mapping.findForward(nextPage);
				}

}

