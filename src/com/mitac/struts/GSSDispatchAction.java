/**
 * <p>Title: Getac Service System</p>
 *
 * <p>Description: This is the base action for GSS SSH framework</p>
 *
 * <p>Copyright: Copyright (c) 2013</p>
 *
 * <p>Company: Getac UK</p>
 *
 * @author Lianfei
 * @version 1.0
 */

package com.mitac.struts;

import org.json.JSONObject;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.actions.DispatchAction;
 


import javax.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;


/**
 * Base action of GSS SSH Action 
 * @author lianfei.chen
 *
 */
public  class GSSDispatchAction extends DispatchAction
{
    protected static final Log log = LogFactory.getLog(GSSDispatchAction.class);
    // ---------------------------------------------------------- Public Methods

    /**
     * Process the specified HTTP request, and create the corresponding HTTP
     * response (or forward to another web component that will create it).
     * Return an <code>ActionForward</code> instance describing where and how
     * control should be forwarded, or <code>null</code> if the response has
     * already been completed.
     *
     * @param mapping  The ActionMapping used to select this instance
     * @param request  The HTTP request we are processing
     * @param response The HTTP response we are creating
     * @param form     The optional ActionForm bean for this request (if any)
     * @return Describes where and how control should be forwarded.
     * @throws Exception if an error occurs
     */
	public ActionForward execute(ActionMapping mapping, ActionForm form,
								 HttpServletRequest request,
								 HttpServletResponse response)
	{


		HttpSession session = request.getSession(false);
		String com_sys_id = null==session?null:(String) session.getAttribute("com_sys_id"); //get user company id in session
		ActionForward fw = null;
		final String DOWNLOAD_COOKIE_NAME="DownloadID";
		try
		{
			//set download cookie
			Cookie newCookie= new Cookie(DOWNLOAD_COOKIE_NAME, "1");
			response.addCookie(newCookie);

			if (com_sys_id == null && checkLogin(form))
			{
				//not login
				request.setAttribute("message", "<center><font color=red>Login Session is Lost, please login again!</p></center>");
				fw = new ActionForward("/index.jsp");
			}
			else
			{
				//user has logged in
				//String strTimeZone = (String) session.getAttribute("TIME_ZONE");
				fw = super.execute(mapping, form, request, response);
			}
		}
		catch(java.lang.Error mex){
			log.error(mex.getMessage(), mex);
			request.setAttribute("message", "<font color=red size=+1>Exception:<br/>" + mex.getMessage() + "</font>");
			fw = mapping.findForward("errormsg");
		}
		catch (Exception ex)
		{
			log.error(ex.getMessage(), ex);
			String msg = ex.getMessage();
			if(ex instanceof SQLException)
			{
				if(msg.startsWith("ORA-20000"))//negativestock
				{
					//msg = "Fail to Update Stock because of negative stock qty";
					int iIndex = msg.indexOf('\n');
					if(iIndex>0) msg = msg.substring(0, iIndex);
				}
					
			}
			request.setAttribute("message", "<font color=red size=+1>Exception:<br/>" + msg + "</font>");
			fw = mapping.findForward("errormsg");

		}
		finally
		{
			//clear session
			if(com_sys_id==null && null!=session)
			{
				session.invalidate();
			}
		}
		return fw;
	}

	/**
	 * flag to check login, can be override by its descendant
	 * if it is true, Action will check login, else it will ignore login
	 * @param form
	 * @return
	 */
	protected boolean checkLogin(ActionForm form)
	{
		return true;
	}
	
	
	/**
	 * output JSON object to web output 
	 * @param jo: Json object
	 * @param response: http response object
	 * @throws IOException
	 */
	protected void outputJson(JSONObject jo, HttpServletResponse response) throws IOException
	{
		response.setContentType("text/html;charset=UTF-8");
	    PrintWriter out = response.getWriter();
	    out.println(jo.toString());
	    out.flush();		
	}



  }
