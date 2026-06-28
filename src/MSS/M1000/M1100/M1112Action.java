package MSS.M1000.M1100;

import MSS.Login.LoginBean;
import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;

import java.io.UnsupportedEncodingException;
import java.sql.SQLException;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.*;
import javax.servlet.http.*;
import MSS.Query.M1100.M1112sendInfo;
import nl.captcha.Captcha;

public class M1112Action extends MSSAction
{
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
	public ActionForward processAction(ActionMapping actionMapping, ActionForm actionForm, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException, UnsupportedEncodingException, MSSException
	{
		M1112ActionForm form = (M1112ActionForm) actionForm;
		String method = NullTranslator.avoidNull(request.getParameter("method"));
		String nextPage = "show";
		if (method.equals("send"))
		{
			//verify captcha
			HttpSession session = request.getSession();
			Captcha captcha = (Captcha) session.getAttribute(Captcha.NAME);
			if(null==captcha) {
				request.setAttribute("errorMessage", "Invalid Request!");
				return actionMapping.findForward("show");
			}
			request.setCharacterEncoding("UTF-8");
			String capAnswer = NullTranslator.avoidNull(request.getParameter("captchaId"));//avoid null
			if(!captcha.isCorrect(capAnswer)) {
				request.setAttribute("errorMessage", "Incorrect Captcha!");
				return actionMapping.findForward("show");
			}
			else {
				//send email to customer
				new M1112sendInfo().sendInfo(form, request,  db);
			}
			//then show result page
			return actionMapping.findForward("send");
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
		return actionMapping.findForward(nextPage);
	}

	@Override
	public boolean checkLogin()
	{
		return false;
	}	
}