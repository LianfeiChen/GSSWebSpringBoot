package MSS.M6000.M6700;

import org.apache.struts.action.ActionForm;

import java.util.Hashtable;
import java.util.List;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

import javax.servlet.http.HttpServletRequest;

@SuppressWarnings("serial")
public class M6755ActionForm
	extends ActionForm
{
	private String strMessage;
	private String strRMALineSysID;
	private String strQuotationID;
	private String sub;
	private List<Hashtable<String,Object>>  tablePendingQuotation;
	private String strMailto;
	public String getMailto()
	{
		return strMailto;
	}
	public void setMailto(String strMailto)
	{
		this.strMailto = strMailto;
	}

	public String getStrQuotationID()
	{
		return strQuotationID;
	}

	public void setStrQuotationID(String strQuotationID)
	{
		this.strQuotationID = strQuotationID;
	}

	public String getStrMessage()
	{
		return strMessage;
	}

	public void setStrMessage(String strMessage)
	{
		this.strMessage = strMessage;
	}

	public void setTablePendingQuotation(List<Hashtable<String,Object>> tablePendingQuotation)
	{
		this.tablePendingQuotation = tablePendingQuotation;
	}

	public void setSub(String sub)
	{
		this.sub = sub;
	}

	public void setStrRMALineSysID(String strRMALineSysID)
	{
		this.strRMALineSysID = strRMALineSysID;
	}

	public String getStrRMALineSysID()
	{
		return strRMALineSysID;
	}

	public String getSub()
	{
		return sub;
	}

	public List<Hashtable<String,Object>> getTablePendingQuotation()
	{
		return tablePendingQuotation;
	}

	public ActionErrors validate(ActionMapping actionMapping, HttpServletRequest httpServletRequest)
	{ /** @todo: finish this method, this is just the skeleton.*/
		return null;
	}

	public void reset(ActionMapping actionMapping, HttpServletRequest servletRequest)
	{
	}
}
