package MSS.M7000;

import org.apache.struts.action.*;
import javax.servlet.http.*;
import org.apache.struts.upload.FormFile;

@SuppressWarnings("serial")
public class UploadActionForm extends ActionForm {
  protected FormFile data_name;
  private String sys_id;
  private String operation;

  public void setOperation(String operation) {
    this.operation = operation;
  }
  public String getOperation() {
    return operation;
  }

  public void setData_name(FormFile data_name) {
    this.data_name = data_name;
  }
  public FormFile getData_name() {
    return data_name;
  }
  public void setSys_id(String sys_id) {
    this.sys_id = sys_id;
  }
  public String getSys_id() {
    return sys_id;
  }
  public ActionErrors validate(ActionMapping actionMapping, HttpServletRequest httpServletRequest) {
    /**@todo: finish this method, this is just the skeleton.*/
    return null;
  }
  public void reset(ActionMapping actionMapping, HttpServletRequest httpServletRequest) {
  }
}