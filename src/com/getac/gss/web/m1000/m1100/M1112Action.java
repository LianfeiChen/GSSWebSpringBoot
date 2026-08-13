package com.getac.gss.web.m1000.m1100;

import com.getac.gss.service.login.LoginBean;
import com.getac.gss.web.GSSBaseController;
import com.mitac.db.DBBean;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;

import java.io.UnsupportedEncodingException;
import java.sql.SQLException;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.http.*;
import MSS.Query.M1100.M1112sendInfo;
import nl.captcha.Captcha;
import com.mitac.struts.MSSAction;

@Controller
public class M1112Action extends GSSBaseController
{
	private final Map<String, Object> m1112Map = JavaLangUtil.buildMap(
			"show", "/M1000/M1100/M1112_help",
			"send", "/M1000/M1100/M1112_result",
			"automail", "/M1000/M1100/M1112_letter",
			"resetPassword", "/M1000/M1100/M1112_resetPassword",
			"errormsg", "/ErrorMsg"
	);

	/**
	 * Controller entry point for M1112 Action
	 */
	@RequestMapping(value = {"/M1112action", "/M1112action.do"}, method = { RequestMethod.POST, RequestMethod.GET })
	public String execute(@ModelAttribute("M1112ActionForm") M1112ActionForm form, HttpServletRequest request,
						  HttpServletResponse response, Model model) {
		String fw = super.execute(form, request, response);
		model.addAttribute("M1112ActionForm", form);
		Object mapFw = m1112Map.get(fw);
		return null != mapFw ? mapFw.toString() : fw;
	}
	//check validation
	private void validateResetcode(M1112ActionForm form, DBBean db) throws MSSException, SQLException{
		String empSysId = form.getEmpSysId();
		if(StringUtils.isEmpty(empSysId))
			throw new MSSException("Invalid Request!");
		Map<String, Object> userInfo = new M1112sendInfo().getUserInfoById(db, empSysId);
		if(null==userInfo)
			throw new MSSException("Invalid Request!");
		//verify passcode
		String pageResetCode = NullTranslator.avoidNull(form.getResetCode());
		String dbResetCode = NullTranslator.avoidNull(userInfo.get("RESET_CODE"));
		if(pageResetCode.isEmpty() || dbResetCode.isEmpty())
			throw new MSSException("Invalid Request!");

		if(!dbResetCode.equals(pageResetCode))
			throw new MSSException("Invalid Request!");
		form.setCustomerName((String) userInfo.get("EMP_ENG_NAME"));
		form.setUserId((String) userInfo.get("EMP_PID"));

	}
	@Override
	public String processAction(ActionForm actionForm, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException, UnsupportedEncodingException, MSSException
	{
		M1112ActionForm form = (M1112ActionForm) actionForm;
		String method = NullTranslator.avoidNull(request.getParameter("method"));
		String nextPage;
		if (method.equals("send"))
		{
			//verify captcha
			HttpSession session = request.getSession();
			Captcha captcha = (Captcha) session.getAttribute(Captcha.NAME);
			if(null==captcha) {
				request.setAttribute("errorMessage", "Invalid Request!");
				return "show";
			}
			request.setCharacterEncoding("UTF-8");
			String capAnswer = NullTranslator.avoidNull(request.getParameter("captchaId"));//avoid null
			if(!captcha.isCorrect(capAnswer)) {
				request.setAttribute("errorMessage", "Incorrect Captcha!");
				return "show";
			}
			else {
				//send email to customer
				new M1112sendInfo().sendInfo(form, request,  db);
			}
			//then show result page
			return "send";
		}
		else if(method.equals("automail_content"))
		{
			//show auto content
			MSSAction.getLang(request, request.getSession(true));
			String empSysId = form.getEmpSysId();
			if(StringUtils.isNotEmpty(empSysId)){
				//get emp data
				Map<String, Object> userInfo = new M1112sendInfo().getUserInfoById(db, empSysId);
				if(null!=userInfo){
					form.setCustomerName((String) userInfo.get("EMP_ENG_NAME"));
					form.setEmpSysId(empSysId);
					form.setUserId((String) userInfo.get("EMP_PID"));
					form.setResetCode((String) userInfo.get("RESET_CODE"));
				}
			}
			nextPage ="automail";
		}
		else if (method.equals("layoutResetPassword"))
		{
			//validate reset code
			validateResetcode(form,db);

			//layout reset pass word page
			nextPage = "resetPassword";

		}
		else if (method.equals("resetPassword"))
		{
			//validate reset code
			validateResetcode(form,db);

			//update password
			String empSysId = form.getEmpSysId();
			String password = form.getPassword();
            new LoginBean().changePassword(db, password,empSysId);
			request.setAttribute("message", "<font color='green'>Successfully Update your password!</font>");
			nextPage = "errormsg";//show result
		}
		else{
			//show M1112_help.jsp to let customer input email address
			// Set standard HTTP/1.1 no-cache headers.
			response.setHeader("Cache-Control", "private, no-store, no-cache, must-revalidate");

			// Set standard HTTP/1.0 no-cache header.
			response.setHeader("Pragma", "no-cache");
			nextPage = "show";

		}
		return nextPage;
	}

	@Override
	public boolean checkLogin()
	{
		return false;
	}
}
