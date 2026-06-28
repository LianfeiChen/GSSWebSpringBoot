/*
 * $Header: /MSM_ROOT/GSSWeb/src/com/mitac/tag/MessageTag.java,v 1.7 2022/07/26 20:16:07 lianfei Exp $
 * $Revision: 1.7 $
 * $Date: 2022/07/26 20:16:07 $
 *
 * ====================================================================
 */


package com.mitac.tag;

import java.io.IOException;
import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.TagSupport;
import javax.servlet.http.HttpSession;
import com.mitac.utils.ConfigSetfile;
import org.apache.commons.lang3.StringUtils;

/**
 * Custom tag that retrieves an internationalized messages string (with
 * optional parametric replacement) from the <code>ActionResources</code>
 * object stored as a context attribute by our associated
 * <code>ActionServlet</code> implementation.
 *
 * @author Craig R. McClanahan
 * @version $Revision: 1.7 $ $Date: 2022/07/26 20:16:07 $
 */

public class MessageTag	extends TagSupport
{
	// ------------------------------------------------------------- Properties
	/**
	 * The message key of the message to be retrieved.
	 */
	protected String key = null;
	protected boolean escapeJS = false;


    protected String escapeString = null;

	public String getKey()
	{
		return (this.key);
	}
	public void setKey(String key)
	{
		this.key = key;
	}
	public boolean getEscapeJS() {
		return escapeJS;
	}
	public void setEscapeJS(boolean escapeJS) {
		this.escapeJS = escapeJS;
	}

    public String getEscapeString() {
        return escapeString;
    }

    public void setEscapeString(String escapeString) {
        this.escapeString = escapeString;
    }
	// --------------------------------------------------------- Public Methods


	/**
	 * Process the start tag.
	 *
	 * @exception JspException if a JSP exception has occurred
	 */
	public int doStartTag() throws JspException
	{

		JspWriter out = pageContext.getOut();
		HttpSession session = pageContext.getSession();
		String sLang = (String) session.getAttribute("TAG_LANG"); //it will be 'en','fr',...
		if (null == sLang || sLang.equals(""))
		{
			sLang = "en"; //default is english
		}
		// Retrieve the message string we are looking for
		String message =  ConfigSetfile.hashMsgTagList.get(sLang + "." + key);
		if (message == null)
		{
			JspException e = new JspException("Unable to find Key " + key + " for language:" + sLang);
			//RequestUtils.saveException(pageContext, e);
			throw e;
		}

		// Print the retrieved message to our output writer
		try
		{
			if(escapeJS) {
				message = message.replace("\'", "\\\'");
			}
			if(StringUtils.isNotEmpty(escapeString)){
				// do transation
				String[] aEscString = escapeString.split(",");
				for(String escStr: aEscString){
					String[] aItem = escStr.split("=");
					if(aItem.length>=2){
						message = message.replace("${"+aItem[0]+"}", aItem[1]);
					}
				}
			}
			out.print(message);
		}
		catch (IOException ex)
		{
		}

		// Continue processing this page
		return (SKIP_BODY);

	}

	/**
	 * Release any acquired resources.
	 */
	public void release()
	{

		super.release();

		key = null;

	}


}
