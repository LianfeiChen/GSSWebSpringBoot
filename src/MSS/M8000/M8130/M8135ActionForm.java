/*
 $Id: M8135ActionForm.java,v 1.3 2016/03/18 10:12:23 lianfei Exp $
 */
package MSS.M8000.M8130;

import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.*;

/**
 * show BMW rma list
 *
 * @author :$Author: lianfei $
 * @version :$Revision: 1.3 $
 * @see MSS.M8000.M8130.M8131Action
 * @since
 */
@SuppressWarnings("serial")
public class M8135ActionForm extends ActionForm {
  
    private String rmaLineSysId;
    private String method;
    private Vector<Hashtable<String,Object>> rmaList; 
    private List<Map<String,Object>> snList;
  
    public void reset(ActionMapping actionMapping, HttpServletRequest httpServletRequest) {}

	public String getMethod() {
		return method;
	}

	public void setMethod(String method) {
		this.method = method;
	}

	public Vector<Hashtable<String,Object>> getRmaList() {
		return rmaList;
	}

	public void setRmaList(Vector<Hashtable<String,Object>> rmaList) {
		this.rmaList = rmaList;
	}

	public String getRmaLineSysId() {
		return rmaLineSysId;
	}

	public void setRmaLineSysId(String rmaLineSysId) {
		this.rmaLineSysId = rmaLineSysId;
	}

	public List<Map<String, Object>> getSnList()
	{
		return snList;
	}

	public void setSnList(List<Map<String, Object>> snList)
	{
		this.snList = snList;
	}

}