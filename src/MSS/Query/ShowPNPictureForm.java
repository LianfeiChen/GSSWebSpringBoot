package MSS.Query;

import java.util.Hashtable;
import java.util.Vector;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class ShowPNPictureForm extends ActionForm
{

	private Vector<Hashtable<String,Object>> pictureIdVector;
	private String pn;
	private String sub;
	
	
	
	
	

	public String getSub() {
		return sub;
	}

	public void setSub(String sub) {
		this.sub = sub;
	}

	public String getPn() {
		return pn;
	}

	public void setPn(String pn) {
		this.pn = pn;
	}

	public Vector<Hashtable<String,Object>> getPictureIdVector() {
		return pictureIdVector;
	}

	public void setPictureIdVector(Vector<Hashtable<String,Object>> pictureIdVector) {
		this.pictureIdVector = pictureIdVector;
	}
	
	
}
