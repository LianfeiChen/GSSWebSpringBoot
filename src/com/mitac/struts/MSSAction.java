/**
 * <p>Title: DEMO UNIT Tracking System</p>
 *
 * <p>Description: </p>
 *
 * <p>Copyright: Copyright (c) 2010</p>
 *
 * <p>Company: Getac UK</p>
 *
 * @author not attributable
 * @version 1.0
 */

package com.mitac.struts;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.json.JSONObject;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.actions.DispatchAction;
import javax.servlet.http.HttpSession;
import com.mitac.db.DBBean;
import com.mitac.utils.MSSException;

import java.io.IOException;
import java.io.PrintWriter;

public class MSSAction extends DispatchAction
{

	protected int iProcessingCounter = 0;

	// ---------------------------------------------------------- Public Methods

	/**
	 * Process the specified HTTP request, and create the corresponding HTTP
	 * response (or forward to another web component that will create it).
	 * Return an <code>ActionForward</code> instance describing where and how
	 * control should be forwarded, or <code>null</code> if the response has
	 * already been completed.
	 *
	 * @param mapping
	 *            The ActionMapping used to select this instance
	 * @param request
	 *            The HTTP request we are processing
	 * @param response
	 *            The HTTP response we are creating
	 * @param form
	 *            The optional ActionForm bean for this request (if any)
	 * @return Describes where and how control should be forwarded.
	 * @throws Exception
	 *             if an error occurs
	 */
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
		HttpServletResponse response)
	{
		final String DOWNLOAD_COOKIE_NAME="DownloadID";
		iProcessingCounter++; // in processing

		HttpSession session = request.getSession(true);
		ActionForward fw = null;
		String sub = "";
		DBBean oDB = DBBean.createInstance();
		try
		{
			//set download cookie
			Cookie newCookie= new Cookie(DOWNLOAD_COOKIE_NAME, "1");
			response.addCookie(newCookie);			

			// String emp_sys_id = (String) session.getAttribute("emp_sys_id");
			String com_sys_id = (String) session.getAttribute("com_sys_id"); // Julin.Ren
			if (request.getParameter("sub") != null)
				sub =  request.getParameter("sub");

			if (com_sys_id == null && !sub.equals("viewDetail") && this.checkLogin() && this.checkLogin(form))
			{
				request.setAttribute("message",
					"<center><font color=red>Login Session is Lost, please login again!</p></center>");
				fw = new ActionForward("/index.jsp");//mapping.findForward("/index.jsp");
			}

			else
			{
				// not login
				oDB.getConnection();
				oDB.beginTransaction();
				String strTimeZone = (String) session.getAttribute("TIME_ZONE");
				if (strTimeZone != null && !strTimeZone.equals(""))
				{
					String strSQL = " alter session set time_zone ='" + strTimeZone + "'";
					oDB.executeDML(strSQL, null);
				}

				fw = processAction(mapping, form, request, response, oDB);
				oDB.commit();
			}
		}
		catch (java.lang.Error mex)
		{
			mex.printStackTrace();
			oDB.rollback();
			request.setAttribute("message", "<font color=red size=+1>Exception:<br/>" + mex.getMessage() + "</font>");
			fw = mapping.findForward("errormsg");
		}
		catch (Exception ex)
		{
			
			ex.printStackTrace();
			oDB.rollback();
			String msg = ex.getMessage();
			if(!(ex instanceof MSSException))
			{
				msg="System Error!";
			}
			/*
			if (ex instanceof SQLException)
			{
				if (msg.startsWith("ORA-20000")) // negativestock
					msg = "Fail to Update Stock because of negative stock qty";
			}
			*/
			//String msg = "System Error!";
			request.setAttribute("message", "<font color=red size=+1>Exception:<br/>" + msg + "</font>");
			
			
			fw = mapping.findForward("errormsg");

		}
		finally
		{
			if (null != oDB)
				oDB.closeConnection();
			oDB = null;
			iProcessingCounter--;
			String com_sys_id = (String) session.getAttribute("com_sys_id");
			if (com_sys_id == null)
			{
				// session.invalidate();
			}
		}
		return fw;
	}

	//2 functions for check login
	/**
	 * check login, can be override by its descendant
	 * this function is deprecated, you can use checkLogin(ActionForm) instead
	 * @return true if must check login, else false
	 */
	public boolean checkLogin()
	{
		return true;
	}
	/**
	 * check login, can be override by its descendant. It replaces checkLogin()
	 * @param form : actionform
	 * @return true if must check login, else false
	 */
	public boolean checkLogin(ActionForm form)
	{
		return true;
	}
	
	public ActionForward processAction(ActionMapping mapping, ActionForm form, HttpServletRequest request,
		HttpServletResponse response, DBBean oDB) throws Exception
	{
		return null;
	}

	/**
	 * output JSON object to web output
	 * 
	 * @param jo:
	 *            Json object
	 * @param response:
	 *            http response object
	 * @throws IOException
	 */
	protected void outputJson(JSONObject jo, HttpServletResponse response) throws IOException
	{
		response.setContentType("text/html;charset=UTF-8");
		//response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		out.println(jo.toString());
		out.flush();
	}

	/**
	 * get Language from request (1st priority) or session (2nd priority). if
	 * not found return 'en'
	 * 
	 * @param request
	 * @param session
	 * @return language
	 */
	public static String getLang(HttpServletRequest request, HttpSession session)
	{
		String lang = "";
		if ("".equals(lang))
		{
			if (request.getParameter("lang_code") != null)
			{
				lang = request.getParameter("lang_code");
				session.setAttribute("TAG_LANG", lang);
			}
			else
			{
				if (session.getAttribute("TAG_LANG") != null)
				{
					lang = (String) session.getAttribute("TAG_LANG");
				}
			}
		}
		if ("".equals(lang)) // may from MSS rma registration function
		{
			lang = "en";
		}
		//reset session tag_lang if not set
		if(session.getAttribute("TAG_LANG") == null)
		{
			session.setAttribute("TAG_LANG", lang);
		}
		return lang;
	}
	/**
	 * select box only accept english, cn, tw
	 * @param lang
	 * @return 'en' ,'cn' or tw
	 */
	public static String getSelectBoxLang(String lang)
	{
		String sLang = "en";
		if (lang != null && (lang.equals("cn") || lang.equals("tw"))) 
			sLang = lang;
		return sLang;
	}

}
