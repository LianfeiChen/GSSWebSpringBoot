package MSS.M8000.M8130;

import java.util.List;
import java.util.Map;

import org.apache.struts.action.ActionForm;

public class M8136ActionForm extends ActionForm {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String sn;
	private String sub;

	public String getSub() {
		return sub;
	}

	public void setSub(String sub) {
		this.sub = sub;
	}

	public List<Map<String, Object>> getSnList() {
		return snList;
	}

	public void setSnList(List<Map<String, Object>> snList) {
		this.snList = snList;
	}

	private List<Map<String, Object>> snList;

	public String getSn() {
		return sn;
	}

	public void setSn(String sn) {
		this.sn = sn;
	}

}
