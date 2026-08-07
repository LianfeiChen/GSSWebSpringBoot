/** ep.presentation.LoginAction.java
 generated at 2008-11-4 3:6:41 */
package MSS.Login;

import org.json.JSONObject;

import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.*;
import javax.servlet.http.*;
import com.mitac.db.DBBean;
import com.mitac.struts.GSSActionForm;
import com.mitac.struts.MSSAction;
import com.mitac.utils.NullTranslator;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Map;

//Action classs: +
// @struts-config.xml: path="/loginAction" parameter="method"
public class LoginAction extends MSSAction
{
	@Override
	public boolean checkLogin(ActionForm form)
	{
		return false;
	}

	//    private static final Log log = LogFactory.getLog(LoginAction.class);
	@Override
	public ActionForward processAction(ActionMapping mapping,
		ActionForm form, HttpServletRequest request,
		HttpServletResponse response, DBBean oDB) throws IOException, SQLException
	{
		LoginForm oForm = (LoginForm) form;

		String strSub = NullTranslator.avoidNull(oForm.getSub());

		LoginBean oLogin = new LoginBean();
		JSONObject root = new JSONObject();
		String nextPage = null;
		if (strSub.equals("checkLogin"))
		{

			if (oForm.getUsername() != null || oForm.getPassword() != null)
			{
				Map<String, Object> hash = oLogin.checkLogin(oDB, oForm.getUsername(), oForm.getPassword());

				if (null != hash)
				{
					root.put("success", true);
				}
				else
				{
					root.put("success", false);
					root.put("message", "You have entered an invalid User name and/or Password.");
				}

			}
			else
			{
				root.put("success", false);
				root.put("message", "You have entered an invalid User name and/or Password.");
			}
			//output JSON object 
			this.outputJson(root, response);
		}
		else if (strSub.equals("ajaxLogin"))
		{
			boolean isSuc = oLogin.loginGUSACustomer(oDB, oForm.getUsername(), oForm.getPassword(), request);
			root.put("success", isSuc);
			if (!isSuc)
				root.put("message", "Invalid user name and/or password.");
			//output JSON object 
			this.outputJson(root, response);
		}

		else if(strSub.equals("loginFromServicePortal")) {
			HttpSession session=request.getSession(true);
			String emp_sys_id = oLogin.checkToken(oForm.getTkn(), oDB, session);
			if(StringUtils.isNotEmpty(emp_sys_id)) {
				// oLogin.loginUser(oDB, emp_sys_id, session);
				nextPage = oLogin.calcNextPage(oDB, emp_sys_id, session, request, true);
				MSSAction.getLang(request, session);
			}
			else {
				//failed to login
				oForm.setMessage("Fail to Login!",  GSSActionForm.ERROR_MESSAGE);
				nextPage = "/index.jsp";
			}
		}
		
		
		if(null==nextPage)
			return null;
		else
			return new ActionForward(nextPage, true);
	}

}
