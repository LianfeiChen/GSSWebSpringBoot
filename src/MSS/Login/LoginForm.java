/** ep.presentation.LoginForm.java
 generated at 2008-11-4 3:6:41 */
package MSS.Login;

import org.apache.struts.action.*;

import com.mitac.struts.GSSActionForm;

import javax.servlet.http.*;

@SuppressWarnings("serial")
public class LoginForm extends GSSActionForm
{
//form fields and getter/setter methods

	String password;
	private String strTimeZone;
	public void setStrTimeZone(String strTimeZone)
	{
		this.strTimeZone = strTimeZone;
	}

	public String getStrTimeZone()
	{
		return strTimeZone;
	}

	public void setPassword(String password)
	{
		this.password=password;
	}
	public String getPassword()
	{
		return this.password;
	}

	String username;
	public void setUsername(String username)
	{
		this.username=username;
	}
	public String getUsername()
	{
		return this.username;
	}

	private String sub;

	public String getSub()
	{
		return sub;
	}

	public void setSub(String sub)
	{
		this.sub = sub;
	}


	//getter and setter of loginFailMsg
	private String loginFailMsg;
	public void setLoginFailMsg(String loginFailMsg)
	{
		this.loginFailMsg = loginFailMsg;
	}

	public String getLoginFailMsg()
	{
		return loginFailMsg;
	}


	//token from service portal
	private String tkn;
	public String getTkn() {
		return tkn;
	}

	public void setTkn(String tkn) {
		this.tkn = tkn;
	}
	

	public ActionErrors validate(ActionMapping actionMapping,
                                  HttpServletRequest httpServletRequest)
	{	/**@todo: finish this method, this is just the skeleton.*/
		return null;
	}
	public void reset(ActionMapping actionMapping,
		HttpServletRequest httpServletRequest)
	{
	}
}
