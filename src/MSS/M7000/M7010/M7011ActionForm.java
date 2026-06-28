package MSS.M7000.M7010;

import org.apache.struts.action.ActionForm;

import java.util.Hashtable;
import java.util.Vector;

import org.apache.struts.upload.FormFile;

@SuppressWarnings("serial")
public class M7011ActionForm
    extends ActionForm {
  private String sub;
  private String rmaNo;
  private String category;
  private String qty;
  private String customer;
  private String applyDate;
  private String rmaStatus;
  private Vector<Hashtable<String,Object>> rmaLineList;
  private String trackNo;
  private FormFile uploadFile;
  private String shipDate;

  public void setSub(String sub) {
    this.sub = sub;
  }

  public String getSub() {
    return sub;
  }

  public void setRmaNo(String rmaNo) {
    this.rmaNo = rmaNo;
  }

  public String getRmaNo() {
    return rmaNo;
  }

  public void setCategory(String category) {
    this.category = category;
  }

  public String getCategory() {
    return category;
  }

  public void setQty(String qty) {
    this.qty = qty;
  }

  public String getQty() {
    return qty;
  }

  public void setCustomer(String customer) {
    this.customer = customer;
  }

  public String getCustomer() {
    return customer;
  }

  public void setApplyDate(String applyDate) {
    this.applyDate = applyDate;
  }

  public String getApplyDate() {
    return applyDate;
  }

  public void setRmaStatus(String rmaStatus) {
    this.rmaStatus = rmaStatus;
  }

  public String getRmaStatus() {
    return rmaStatus;
  }

  public void setRmaLineList(Vector<Hashtable<String,Object>> rmaLineList) {
    this.rmaLineList = rmaLineList;
  }

  public Vector<Hashtable<String,Object>> getRmaLineList() {
    return rmaLineList;
  }

  public void setTrackNo(String trackNo) {
    this.trackNo = trackNo;
  }

  public String getTrackNo() {
    return trackNo;
  }
  public void setUploadFile(FormFile uploadFile) {
    this.uploadFile = uploadFile;
  }

  public FormFile getUploadFile() {
    return uploadFile;
  }

  public void setShipDate(String shipDate) {
    this.shipDate = shipDate;
  }

  public String getShipDate() {
    return shipDate;
  }
}
