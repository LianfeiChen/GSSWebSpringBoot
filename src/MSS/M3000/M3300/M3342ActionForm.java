package MSS.M3000.M3300;

import org.apache.struts.action.ActionForm;

import java.util.Hashtable;
import java.util.Vector;
import java.util.ArrayList;

@SuppressWarnings("serial")
public class M3342ActionForm
    extends ActionForm {
  private String customerid;
  private String orgid;
  private String customername;
  private String sub;
  private Vector<Hashtable<String,Object>> customerList;
  private String model;
  private String contact;
  private ArrayList<String> contactListValues;
  private ArrayList<String> contactListLabels;
  private String addrSysId;
  private String addressLine1;
  private String addressLine2;
  private String district;
  private String cityZip;
  private String stateProvince;
  private String countyCountry;
  private String nbRadio;
  private String serialNumber;
  private String trackingNumber;
  private String partNo;
  private String symptomDesc;
  private String remark;
  private String[] acc;
  private boolean other;
  private String textOther;
  private String rmaNo;
  private String modelDesc;

  public void setCustomerid(String customerid) {
    this.customerid = customerid;
  }

  public String getCustomerid() {
    return customerid;
  }

  public void setOrgid(String orgid) {
    this.orgid = orgid;
  }

  public String getOrgid() {
    return orgid;
  }

  public void setCustomername(String customername) {
    this.customername = customername;
  }

  public String getCustomername() {
    return customername;
  }
  public void setSub(String sub) {
    this.sub = sub;
  }

  public String getSub() {
    return sub;
  }
  public void setCustomerList(Vector<Hashtable<String,Object>> customerList) {
    this.customerList = customerList;
  }

  public Vector<Hashtable<String,Object>> getCustomerList() {
    return customerList;
  }

  public void setModel(String model) {
    this.model = model;
  }

  public String getModel() {
    return model;
  }

  public void setContact(String contact) {
    this.contact = contact;
  }

  public String getContact() {
    return contact;
  }

  public void setContactListValues(ArrayList<String> contactListValues) {
    this.contactListValues = contactListValues;
  }

  public ArrayList<String> getContactListValues() {
    return contactListValues;
  }

  public void setContactListLabels(ArrayList<String> contactListLabels) {
    this.contactListLabels = contactListLabels;
  }

  public ArrayList<String> getContactListLabels() {
    return contactListLabels;
  }

  public void setAddrSysId(String addrSysId) {
    this.addrSysId = addrSysId;
  }

  public String getAddrSysId() {
    return addrSysId;
  }

  public void setAddressLine1(String addressLine1) {
    this.addressLine1 = addressLine1;
  }

  public String getAddressLine1() {
    return addressLine1;
  }

  public void setAddressLine2(String addressLine2) {
    this.addressLine2 = addressLine2;
  }

  public String getAddressLine2() {
    return addressLine2;
  }

  public void setDistrict(String district) {
    this.district = district;
  }

  public String getDistrict() {
    return district;
  }

  public void setCityZip(String cityZip) {
    this.cityZip = cityZip;
  }

  public String getCityZip() {
    return cityZip;
  }

  public void setStateProvince(String stateProvince) {
    this.stateProvince = stateProvince;
  }

  public String getStateProvince() {
    return stateProvince;
  }

  public void setCountyCountry(String countyCountry) {
    this.countyCountry = countyCountry;
  }

  public String getCountyCountry() {
    return countyCountry;
  }

  public void setNbRadio(String nbRadio) {
    this.nbRadio = nbRadio;
  }

  public String getNbRadio() {
    return nbRadio;
  }

  public void setSerialNumber(String serialNumber) {
    this.serialNumber = serialNumber;
  }

  public String getSerialNumber() {
    return serialNumber;
  }

  public void setTrackingNumber(String trackingNumber) {
    this.trackingNumber = trackingNumber;
  }

  public String getTrackingNumber() {
    return trackingNumber;
  }

  public void setPartNo(String partNo) {
    this.partNo = partNo;
  }

  public String getPartNo() {
    return partNo;
  }

  public void setSymptomDesc(String symptomDesc) {
    this.symptomDesc = symptomDesc;
  }

  public String getSymptomDesc() {
    return symptomDesc;
  }

  public void setRemark(String remark) {
    this.remark = remark;
  }

  public String getRemark() {
    return remark;
  }

  public void setAcc(String[] acc) {
    this.acc = acc;
  }

  public String[] getAcc() {
    return acc;
  }

  public void setOther(boolean other) {
    this.other = other;
  }

  public boolean getOther() {
    return other;
  }

  public void setTextOther(String textOther) {
    this.textOther = textOther;
  }

  public String getTextOther() {
    return textOther;
  }

  public void setRmaNo(String rmaNo) {
    this.rmaNo = rmaNo;
  }

  public String getRmaNo() {
    return rmaNo;
  }

  public void setModelDesc(String modelDesc) {
    this.modelDesc = modelDesc;
  }

  public String getModelDesc() {
    return modelDesc;
  }
}
