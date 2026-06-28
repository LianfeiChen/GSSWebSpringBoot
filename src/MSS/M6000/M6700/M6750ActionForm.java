package MSS.M6000.M6700;

import org.apache.struts.action.ActionForm;
import org.apache.struts.upload.FormFile;

import java.util.Hashtable;
import java.util.Vector;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

import javax.servlet.http.HttpServletRequest;

@SuppressWarnings("serial")
public class M6750ActionForm
	extends ActionForm
{
	private FormFile fileExcel;
	private String strCustomerPONo;
	private String strCustomerRemark;
	private String strMessage;
	private String doQoutation;
	private String strQuotationSysID;
	private String strRMALineSysID;
	private String sub;
	private Vector<Hashtable<String,Object>> tableQuotation;
	private Vector<Hashtable<String,Object>> tableQuotationEmail;
	private String strAction;
	private String strSendtoEmail;
	private String strTollFree;
	private String strHotline;
	private String strWindowRemark;

	public void setDoQoutation(String doQoutation)
	{
		this.doQoutation = doQoutation;
	}

	public String getDoQoutation()
	{
		return doQoutation;
	}
	public void setStrWindowRemark(String strWindowRemark)
	{
		this.strWindowRemark = strWindowRemark;
	}

	public String getStrWindowRemark()
	{
		return strWindowRemark;
	}
	public void setStrHotline(String strHotline)
	{
		this.strHotline = strHotline;
	}
	public String getStrHotline()
	{
		return strHotline;
	}

	public void setStrTollFree(String strTollFree)
	{
		this.strTollFree = strTollFree;
	}
	public String getStrTollFree()
	{
		return strTollFree;
	}
	public void setStrSendtoEmail(String strSendtoEmail)
	{
		this.strSendtoEmail = strSendtoEmail;
	}
	public String getStrSendtoEmail()
	{
		return strSendtoEmail;
	}


	public Vector<Hashtable<String,Object>> getTableQuotationEmail()
	{
		return tableQuotationEmail;
	}

	public void setTableQuotationEmail(Vector<Hashtable<String,Object>> tableQuotationEmail)
	{
		this.tableQuotationEmail = tableQuotationEmail;
	}

	public void setStrAction(String strAction)
	{
		this.strAction = strAction;
	}
	public String getStrAction()
	{
		return strAction;
	}

	public FormFile getFileExcel()
	{
		return fileExcel;
	}

	public void setFileExcel(FormFile fileExcel)
	{
		this.fileExcel = fileExcel;
	}

	public void setTableQuotation(Vector<Hashtable<String,Object>> tableQuotation)
	{
		this.tableQuotation = tableQuotation;
	}

	public void setSub(String sub)
	{
		this.sub = sub;
	}

	public void setStrRMALineSysID(String strRMALineSysID)
	{
		this.strRMALineSysID = strRMALineSysID;
	}

	public void setStrQuotationSysID(String strQuotationSysID)
	{
		this.strQuotationSysID = strQuotationSysID;
	}

	public void setStrMessage(String strMessage)
	{
		this.strMessage = strMessage;
	}

	public void setStrCustomerRemark(String strCustomerRemark)
	{
		this.strCustomerRemark = strCustomerRemark;
	}

	public void setStrCustomerPONo(String strCustomerPONo)
	{
		this.strCustomerPONo = strCustomerPONo;
	}

	public String getStrCustomerPONo()
	{
		return strCustomerPONo;
	}

	public String getStrCustomerRemark()
	{
		return strCustomerRemark;
	}

	public String getStrMessage()
	{
		return strMessage;
	}

	public String getStrQuotationSysID()
	{
		return strQuotationSysID;
	}

	public String getStrRMALineSysID()
	{
		return strRMALineSysID;
	}

	public String getSub()
	{
		return sub;
	}

	public Vector<Hashtable<String,Object>> getTableQuotation()
	{
		return tableQuotation;
	}

	public ActionErrors validate(ActionMapping actionMapping, HttpServletRequest httpServletRequest)
	{ /** @todo: finish this method, this is just the skeleton.*/
		return null;
	}

	public void reset(ActionMapping actionMapping, HttpServletRequest servletRequest)
	{
	}
}
