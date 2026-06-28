package MSS.M7000;

import org.apache.struts.action.*;
import javax.servlet.http.*;
import org.apache.struts.upload.FormFile;


@SuppressWarnings("serial")
public class UploadDeliveryFileActionForm extends ActionForm {
  private String TRANS_SYS_ID;
  protected FormFile fileDeliveryNote;
  public void setTRANS_SYS_ID(String TRANS_SYS_ID) {
    this.TRANS_SYS_ID = TRANS_SYS_ID;
  }
  public String getTRANS_SYS_ID() {
    return TRANS_SYS_ID;
  }
  public void setFileDeliveryNote(FormFile fileDeliveryNote) {
    this.fileDeliveryNote = fileDeliveryNote;
  }
  public FormFile getFileDeliveryNote() {
    return fileDeliveryNote;
  }
  public ActionErrors validate(ActionMapping actionMapping, HttpServletRequest httpServletRequest) {
    /**@todo: finish this method, this is just the skeleton.*/
    return null;
  }
  public void reset(ActionMapping actionMapping, HttpServletRequest httpServletRequest) {
  }
}