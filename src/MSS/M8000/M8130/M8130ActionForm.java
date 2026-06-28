/**
 * @author Ivan.xie
 * @version 1.0
 */

package MSS.M8000.M8130;

import java.util.Hashtable;
import java.util.Map;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;

import com.mitac.pub.EAFormatDate;

import org.apache.struts.action.*;

@SuppressWarnings("serial")
public class M8130ActionForm
    extends ActionForm {
 // private String sysCategory;
 // private String customerCategory;
 //  private String customerModel;
 //  private String customerPartNo;
 //  private String engineerId;
 // private String customerSerialNo;
  private String customerDefNo;
  private String customerName;
  private String depotComId;
  private String fromDate;
  private String fromDateU;
  private String function;
  private String sysModel;
  private String orgRegId;
  private String sysPartNo;
  private String replacePSNo;
  private String returnBy;
  private String rmaNo;
  private String datetype;
  private String rmaStatus;
  private String rmaType;
  private String sysSerialNo;
  private String toDate;
  private String toDateU;
  private String tpm;
  private String timetype;
  private String emp_tp;
  private String com_id;
  private String rmaLevel;
  private String warranty;
  private String status_type;
  private String country;
  private String rmaLive;
  private String customer;
//  private String OEMType;
  private String strWebCustomerID;
  private String applyModel;
  private String applyPartNo;
  private String applySerialNo;
  private String webRmaStatus;
  private String customerSN;
  
  //----------for accesssories
  private Vector<Hashtable<String, Object>> rmaaccessory;
  private Vector<Hashtable<String, Object>> recvAccessory;
  private String rmaAccOther;
  private String recvAccOther;
  private String rma_line_sys_id;
  
  private Map<String,Object> rmaDetail;
  public Map<String, Object> getRmaDetail() {
	return rmaDetail;
}

public void setRmaDetail(Map<String, Object> rmaDetail) {
	this.rmaDetail = rmaDetail;
}

private String functionId;//function Id
  
  
  public String getFunctionId()
{
	return functionId;
}

public void setFunctionId(String functionId)
{
	this.functionId = functionId;
}

public String getRma_line_sys_id() {
	return rma_line_sys_id;
}

public void setRma_line_sys_id(String rma_line_sys_id) {
	this.rma_line_sys_id = rma_line_sys_id;
}

public Vector<Hashtable<String, Object>> getRmaaccessory() {
	return rmaaccessory;
}

public void setRmaaccessory(Vector<Hashtable<String, Object>> rmaaccessory) {
	this.rmaaccessory = rmaaccessory;
}

public Vector<Hashtable<String, Object>> getRecvAccessory() {
	return recvAccessory;
}

public void setRecvAccessory(Vector<Hashtable<String, Object>> recvAccessory) {
	this.recvAccessory = recvAccessory;
}

public String getRmaAccOther() {
	return rmaAccOther;
}

public void setRmaAccOther(String rmaAccOther) {
	this.rmaAccOther = rmaAccOther;
}

public String getRecvAccOther() {
	return recvAccOther;
}

public void setRecvAccOther(String recvAccOther) {
	this.recvAccOther = recvAccOther;
}

public void setCustomerSN(String customerSN)
  {
	  this.customerSN = customerSN;
  }

  public String getCustomerSN()
  {
	  return customerSN;
  }

  public void setWebRmaStatus(String webRmaStatus)
  {
	  this.webRmaStatus = webRmaStatus;
  }

  public String getWebRmaStatus()
  {
	  return webRmaStatus;
  }
  public void setApplySerialNo(String applySerialNo)
 {
	 this.applySerialNo = applySerialNo;
 }

 public String getApplySerialNo()
 {
	 return applySerialNo;
 }

  public void setApplyPartNo(String applyPartNo)
  {
	  this.applyPartNo = applyPartNo;
  }

  public String getApplyPartNo()
  {
	  return applyPartNo;
  }

  public void setApplyModel(String applyModel)
   {
	   this.applyModel = applyModel;
   }

   public String getApplyModel()
   {
	   return applyModel;
  }
  public void setStrWebCustomerID(String strWebCustomerID)
  {
	  this.strWebCustomerID = strWebCustomerID;
  }

  public String getStrWebCustomerID()
  {
	  return strWebCustomerID;
  }

  public void setRmaLive(String rmaLive) {
    this.rmaLive = rmaLive;
  }

  public String getRmaLive() {
    return rmaLive;
  }

  public void setCountry(String country) {
    this.country = country;
  }

  public String getCountry() {
    return country;
  }

  public void setStatus_type(String status_type) {
    this.status_type = status_type;
  }

  public String getStatus_type() {
    return status_type;
  }

  public void setWarranty(String warranty) {
    this.warranty = warranty;
  }

  public String getWarranty() {
    return warranty;
  }

  public void setRmaLevel(String rmaLevel) {
    this.rmaLevel = rmaLevel;
  }

  public String getRmaLevel() {
    return rmaLevel;
  }

  public void setCom_id(String com_id) {
    this.com_id = com_id;
  }

  public String getCom_id() {
    return com_id;
  }

  public void setEmp_tp(String emp_tp) {
    this.emp_tp = emp_tp;
  }

  public String getEmp_tp() {
    return emp_tp;
  }

  public void setTimetype(String timetype) {
    this.timetype = timetype;
  }

  public String getTimetype() {
    return timetype;
  }

  public void setDatetype(String datetype) {
    this.datetype = datetype;
  }

  public String getDatetype() {
    return datetype;
  }

/*  public void setSysCategory(String sysCategory) {
    this.sysCategory = sysCategory;
  }

  public String getSysCategory() {
    return sysCategory;
  }

  public void setCustomerCategory(String customerCategory) {
    this.customerCategory = customerCategory;
  }

  public String getCustomerCategory() {
    return customerCategory;
  }
 public void setCustomerModel(String customerModel) {
	this.customerModel = customerModel;
  }

  public String getCustomerModel() {
	return customerModel;
  }
 public void setCustomerPartNo(String customerPartNo) {
	this.customerPartNo = customerPartNo;
  }

  public String getCustomerPartNo() {
	return customerPartNo;
  }
   public void setCustomerSerialNo(String customerSerialNo) {
	this.customerSerialNo = customerSerialNo;
  }

  public String getCustomerSerialNo() {
	return customerSerialNo;
  }
 public void setEngineerId(String engineerId) {
	this.engineerId = engineerId;
  }

  public String getEngineerId() {
	return engineerId;
  }
 public void setOEMType(String szOEMType) {
	 this.OEMType = szOEMType;
   }

   public String getOEMType() {
	 return OEMType;
  }

 */

  public void setCustomerDefNo(String customerDefNo) {
    this.customerDefNo = customerDefNo;
  }

  public String getCustomerDefNo() {
    return customerDefNo;
  }

  public void setCustomerName(String customerName) {
    this.customerName = customerName;
  }

  public String getCustomerName() {
    return customerName;
  }




  public void setDepotComId(String depotComId) {
    this.depotComId = depotComId;
  }

  public String getDepotComId() {
    return depotComId;
  }

  public void setFromDate(String fromDate) {
    this.fromDate = fromDate;
    if (fromDate != null && fromDate.length() >= 10) {
      this.fromDateU = fromDate;
    }
    else {
      this.fromDateU = "";
    }
  }

  public String getFromDate() {
    return fromDate;
  }

  public void setFromDateU(String fromDateU) {
    this.fromDateU = fromDateU;
    if (fromDateU != null && fromDateU.length() >= 10) {
      this.fromDate = EAFormatDate.saveDate(fromDateU).substring(0, 10);
    }
    else {
      this.fromDate = "";
    }
  }

  public String getFromDateU() {
    return fromDateU;
  }

  public void setFunction(String function) {
    this.function = function;
  }

  public String getFunction() {
    return function;
  }

  public void setSysModel(String sysModel) {
    this.sysModel = sysModel;
  }

  public String getSysModel() {
    return sysModel;
  }

  public void setOrgRegId(String orgRegId) {
    this.orgRegId = orgRegId;
  }

  public String getOrgRegId() {
    return orgRegId;
  }

  public void setSysPartNo(String sysPartNo) {
    this.sysPartNo = sysPartNo;
  }

  public String getSysPartNo() {
    return sysPartNo;
  }

  public void setReplacePSNo(String replacePSNo) {
    this.replacePSNo = replacePSNo;
  }

  public String getReplacePSNo() {
    return replacePSNo;
  }

  public void setReturnBy(String returnBy) {
    this.returnBy = returnBy;
  }

  public String getReturnBy() {
    return returnBy;
  }

  public void setRmaNo(String rmaNo) {
    this.rmaNo = rmaNo.trim();
  }

  public String getRmaNo() {
    return rmaNo;
  }

  public void setRmaStatus(String rmaStatus) {
    this.rmaStatus = rmaStatus;
  }

  public String getRmaStatus() {
    return rmaStatus;
  }

  public void setRmaType(String rmaType) {
    this.rmaType = rmaType;
  }

  public String getRmaType() {
    return rmaType;
  }

  public void setSysSerialNo(String sysSerialNo) {
    this.sysSerialNo = sysSerialNo;
  }

  public String getSysSerialNo() {
    return sysSerialNo;
  }

  public void setToDate(String toDate) {
    this.toDate = toDate;
    if (toDate != null && toDate.length() >= 10) {
      this.toDateU = toDate;
    }
    else {
      this.toDateU = "";
    }
  }

  public String getToDate() {
    return toDate;
  }

  public void setToDateU(String toDateU) {
    this.toDateU = toDateU;
    if (toDateU != null && toDateU.length() >= 10) {
      this.toDate = EAFormatDate.saveDate(toDateU).substring(0, 10);
    }
    else {
      this.toDate = "";
    }
  }

  public String getToDateU() {
    return toDateU;
  }


  public ActionErrors validate(ActionMapping actionMapping,
                               HttpServletRequest httpServletRequest) {
    /**@todo: finish this method, this is just the skeleton.*/
    return null;
  }

  public void reset(ActionMapping actionMapping,
                    HttpServletRequest httpServletRequest) {
   /* sysCategory = "";
    customerCategory = "";
    customerModel = "";
    customerName = "";
    customerPartNo = "";
	customerSerialNo = "";*/
	customerDefNo = "";

    depotComId = "";
//    engineerId = "";
    fromDate = "";
    fromDateU = "";
    function = "";
    sysModel = "";
    orgRegId = "";
    sysPartNo = "";
    replacePSNo = "";
    returnBy = "";
    rmaNo = "";
    rmaStatus = "";
    rmaType = "";
    sysSerialNo = "";
    toDate = "";
    toDateU = "";
  }

  public String getTpm() {
    return tpm;
  }

  public String getCustomer() {
    return customer;
  }

  public void setTpm(String tpm) {
    this.tpm = tpm;
  }

  public void setCustomer(String customer) {
    this.customer = customer;
  }
}
