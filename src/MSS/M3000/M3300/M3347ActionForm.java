package MSS.M3000.M3300;

import org.apache.struts.action.*;
import org.apache.struts.upload.FormFile;
import org.apache.struts.util.LabelValueBean;

import javax.servlet.http.*;
import java.util.List;
import java.util.Vector;

/**
 * <p>
 * Title: M3347 Register RMA
 * </p>
 * <p>
 * Description: M3347 Web RMA Apply
 * </p>
 * <p>
 * Copyright: Copyright (c) 2004-9-21
 * </p>
 * <p>
 * Company:
 * </p>
 *
 * @author Kelvin
 * @version 1.0
 *
 * @modified by sunny 20050301
 *           <p>
 *           added variable:country & billcountry
 *           </p>
 *
 * @modified by sunny 20050304
 *           <p>
 *           added variable:ext
 *           </p>
 */
@SuppressWarnings({ "rawtypes", "serial" })
public class M3347ActionForm extends ActionForm {
	// for M3348
	private String symptomName;

	public String getSymptomName() {
		return symptomName;
	}

	public void setSymptomName(String symptomName) {
		this.symptomName = symptomName;
	}

	private String customerName;
	private String customerId;
	private Vector customerList;
	private String rmaNo;
	private String errorMsg;

	// M3347
	private String tpmId;
	private String address;
	private String address2;
	private String attention1;
	private String attention2;
	private String category;
	private String cell;
	private String city;
	private String country1;
	private String description;
	private String email;
	private String fax;
	private String invoice;
	private String model;
	private String partnumber;
	private String partnumber0;
	private String partnumber1;
	private String phone;
	private String rma_group;
	private String serialnumber;
	private String shipping_address;
	private String shipto_sys_id;
	private String state;
	private String state1;
	private String tracking_number;
	private String zip;
	private String others;
	private String[] item;
	private String location_name;
	private String rma_batch_sys_id;
	private String rma_line_sys_id;
	private String approval_status;
	private String status;
	private String site;
	private String warranty;
	private String comment;
	private String customerCategory;
	private String customerModel;
	private String customerPN;
	private String customerSN;
	private String billCountry1;
	private String billCity;
	private String billState;
	private String billZip;
	private String billAddress;
	private String billing_address;
	private String addressType;
	private String billState1;
	private String rma_type;
	private String itemOther;
	private String billattention1;
	private String billattention2;
	private String billphone;
	private String billfax;
	private String billemail;
	private String billcell;
	private String county;
	private String billCounty;
	private String userCategory;
	private String returnTimes;
	private String partnumber_id;
	private String partNumber;
	private String wholeSystemSn;
	// added sunny
	private String country;
	private String billCountry;
	private String ext; // 0304
	// added winters
	private String windowsLoginId;
	private String windowsLoginPw;
	private Vector listAccessory;
	private String isUrgent;
	// for car service
	private String isCarService;
	private String isSelectedCarService;
	private String pCompanyName;
	private String pEmail;
	private String pCountry;
	private String pPhone;
	private String pCity;
	private String pZip;
	private String pMobile;
	// private String pFax;
	private String pAddress;
	private String pAddress2;
	private String pAttention1;
	private String pState;
	private String pState1;
	//
	private String pickup_address_sys_id;
	private String pickup_address;

    private String symptom;
    private String secondSymptom;
	// shipping address list
	private List shipaddressList;

	private int reImage;

    private int reBios;

	// AES (Advanced Exchange Service)
	// private String isAES;
	private String appointedLeg1DeliveryDate;
	private String appointedLeg1DeliveryTime;
	private List<LabelValueBean> appointedDeliveryTimeList;

	// RMA Type: RTB, CAR, AES, DOA (including Upgrade)
	private String rmaType;

	// upgrade id, split by comma
	private String upgradeIds;

	// crom add 2017/10/25 11:29
	private FormFile symptomPic;

	// Crom.lai add 2018/1/25 08:37
	private String pickupFlag;
	private String logisticsComFlag;

	public String getLogisticsComFlag() {
		return logisticsComFlag;
	}

	public void setLogisticsComFlag(String logisticsComFlag) {
		this.logisticsComFlag = logisticsComFlag;
	}

	public String getPickupFlag() {
		return pickupFlag;
	}

	public void setPickupFlag(String pickupFlag) {
		this.pickupFlag = pickupFlag;
	}

	public FormFile getSymptomPic() {
		return symptomPic;
	}

	public void setSymptomPic(FormFile symptomPic) {
		this.symptomPic = symptomPic;
	}

	public int getReImage() {
		return reImage;
	}

	public void setReImage(int reImage) {
		this.reImage = reImage;
	}

	public List getShipaddressList() {
		return shipaddressList;
	}

	public void setShipaddressList(List shipaddressList) {
		this.shipaddressList = shipaddressList;
	}

	public String getIsCarService() {
		return isCarService;
	}

	public void setIsCarService(String isCarService) {
		this.isCarService = isCarService;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public Vector getCustomerList() {
		return customerList;
	}

	public void setCustomerList(Vector customerList) {
		this.customerList = customerList;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getErrorMsg() {
		return errorMsg;
	}

	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}

	public String getRmaNo() {
		return rmaNo;
	}

	public void setRmaNo(String rmaNo) {
		this.rmaNo = rmaNo;
	}

	public void setListAccessory(Vector listAccessory) {
		this.listAccessory = listAccessory;
	}

	public Vector getListAccessory() {
		return listAccessory;
	}

	public void setShipto_sys_id(String shipto_sys_id) {
		this.shipto_sys_id = shipto_sys_id;
	}

	public String getShipto_sys_id() {
		return shipto_sys_id;
	}

	private String companyName;

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getCompanyName() {
		return companyName;
	}

	// model list
	private List modelList;

	public List getModelList() {
		return modelList;
	}

	public void setModelList(List modelList) {
		this.modelList = modelList;
	}

	// USA State list
	private List stateList;

	public List getStateList() {
		return stateList;
	}

	public void setStateList(List stateList) {
		this.stateList = stateList;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getCountry() {
		return country;
	}

	public void setBillCountry(String billCountry) {
		this.billCountry = billCountry;
	}

	public String getBillCountry() {
		return billCountry;
	}

	public void setExt(String ext) {
		this.ext = ext;
	}

	public String getExt() {
		return ext;
	}

	// added end
	public void setReturnTimes(String returnTimes) {
		this.returnTimes = returnTimes;
	}

	public String getReturnTimes() {
		return this.returnTimes;
	}

	public void setUserCategory(String userCategory) {
		this.userCategory = userCategory;
	}

	public String getUserCategory() {
		return this.userCategory;
	}

	public void setBillCounty(String billCounty) {
		this.billCounty = billCounty;
	}

	public String getBillCounty() {
		return this.billCounty;
	}

	public void setCounty(String county) {
		this.county = county;
	}

	public String getCounty() {
		return this.county;
	}

	public void setItemOther(String itemOther) {
		this.itemOther = itemOther;
	}

	public String getItemOther() {
		return this.itemOther;
	}

	public void setRma_type(String rma_type) {
		this.rma_type = rma_type;
	}

	public String getRma_type() {
		return this.rma_type;
	}

	public void setBillState1(String billState1) {
		this.billState1 = billState1;
	}

	public String getBillState1() {
		return this.billState1;
	}

	public void setAddressType(String addressType) {
		this.addressType = addressType;
	}

	public String getAddressType() {
		return this.addressType;
	}

	public void setBilling_address(String billing_address) {
		this.billing_address = billing_address;
	}

	public String getBilling_address() {
		return this.billing_address;
	}

	public void setBillCountry1(String billCountry1) {
		this.billCountry1 = billCountry1;
	}

	public void setBillCity(String billCity) {
		this.billCity = billCity;
	}

	public void setBillState(String billState) {
		this.billState = billState;
	}

	public void setBillZip(String billZip) {
		this.billZip = billZip;
	}

	public String getBillZip() {
		return this.billZip;
	}

	public void setBillAddress(String billAddress) {
		this.billAddress = billAddress;
	}

	public String getBillCountry1() {
		return this.billCountry1;
	}

	public String getBillCity() {
		return this.billCity;
	}

	public String getBillState() {
		return this.billState;
	}

	public String getBillAddress() {
		return this.billAddress;
	}

	public void setCustomerCategory(String customerCategory) {
		this.customerCategory = customerCategory;
	}

	public String getCustomerCategory() {
		return this.customerCategory;
	}

	public void setCustomerModel(String customerModel) {
		this.customerModel = customerModel;
	}

	public String getCustomerModel() {
		return this.customerModel;
	}

	public void setCustomerPN(String customerPN) {
		this.customerPN = customerPN;
	}

	public String getCustomerPN() {
		return this.customerPN;
	}

	public void setCustomerSN(String customerSN) {
		this.customerSN = customerSN;
	}

	public String getCustomerSN() {
		return this.customerSN;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getComment() {
		return this.comment;
	}

	public void setWarranty(String warranty) {
		this.warranty = warranty;
	}

	public String getWarranty() {
		return this.warranty;
	}

	public void setSite(String site) {
		this.site = site;
	}

	public String getSite() {
		return this.site;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getStatus() {
		return this.status;
	}

	public void setApproval_status(String approval_status) {
		this.approval_status = approval_status;
	}

	public String getApproval_status() {
		return this.approval_status;
	}

	public void setRma_line_sys_id(String rma_line_sys_id) {
		this.rma_line_sys_id = rma_line_sys_id;
	}

	public String getRma_line_sys_id() {
		return this.rma_line_sys_id;
	}

	public void setRma_batch_sys_id(String rma_batch_sys_id) {
		this.rma_batch_sys_id = rma_batch_sys_id;
	}

	public String getRma_batch_sys_id() {
		return this.rma_batch_sys_id;
	}

	public void setLocation_name(String location_name) {
		this.location_name = location_name;
	}

	public String getLocation_name() {
		return location_name;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAttention1(String attention1) {
		this.attention1 = attention1;
	}

	public String getAttention1() {
		return attention1;
	}

	public void setAttention2(String attention2) {
		this.attention2 = attention2;
	}

	public String getAttention2() {
		return attention2;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getCategory() {
		return category;
	}

	public void setCell(String cell) {
		this.cell = cell;
	}

	public String getCell() {
		return cell;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getCity() {
		return city;
	}

	public void setCountry1(String country1) {
		this.country1 = country1;
	}

	public String getCountry1() {
		return country1;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getDescription() {
		return description;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getEmail() {
		return email;
	}

	public void setFax(String fax) {
		this.fax = fax;
	}

	public String getFax() {
		return fax;
	}

	public void setInvoice(String invoice) {
		this.invoice = invoice;
	}

	public String getInvoice() {
		return invoice;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getModel() {
		return model;
	}

	public void setPartnumber(String partnumber) {
		this.partnumber = partnumber;
	}

	public String getPartnumber() {
		return partnumber;
	}

	public void setPartnumber0(String partnumber0) {
		this.partnumber0 = partnumber0;
	}

	public String getPartnumber0() {
		return partnumber0;
	}

	public void setPartnumber1(String partnumber1) {
		this.partnumber1 = partnumber1;
	}

	public String getPartnumber1() {
		return partnumber1;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getPhone() {
		return phone;
	}

	public void setRma_group(String rma_group) {
		this.rma_group = rma_group;
	}

	public String getRma_group() {
		return rma_group;
	}

	public void setSerialnumber(String serialnumber) {
		this.serialnumber = serialnumber;
	}

	public String getSerialnumber() {
		return serialnumber;
	}

	public void setShipping_address(String shipping_address) {
		this.shipping_address = shipping_address;
	}

	public String getShipping_address() {
		return shipping_address;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getState() {
		return state;
	}

	public void setState1(String state1) {
		this.state1 = state1;
	}

	public String getState1() {
		return state1;
	}

	public void setTracking_number(String tracking_number) {
		this.tracking_number = tracking_number;
	}

	public String getTracking_number() {
		return tracking_number;
	}

	public void setZip(String zip) {
		this.zip = zip;
	}

	public String getZip() {
		return zip;
	}

	public void setOthers(String others) {
		this.others = others;
	}

	public String getOthers() {
		return others;
	}

	public void setItem(String[] item) {
		this.item = item;
	}

	public String[] getItem() {
		return item;
	}

	public ActionErrors validate(ActionMapping actionMapping, HttpServletRequest httpServletRequest) {
		/**
		 * @todo: finish this method, this is just the skeleton.
		 */
		return null;
	}

	public void reset(ActionMapping actionMapping, HttpServletRequest httpServletRequest) {
	}

	public String getBillattention1() {
		return billattention1;
	}

	public void setBillattention1(String billattention1) {
		this.billattention1 = billattention1;
	}

	public String getBillattention2() {
		return billattention2;
	}

	public void setBillattention2(String billattention2) {
		this.billattention2 = billattention2;
	}

	public String getBillphone() {
		return billphone;
	}

	public void setBillphone(String billphone) {
		this.billphone = billphone;
	}

	public String getBillfax() {
		return billfax;
	}

	public void setBillfax(String billfax) {
		this.billfax = billfax;
	}

	public String getBillemail() {
		return billemail;
	}

	public void setBillemail(String billemail) {
		this.billemail = billemail;
	}

	public String getBillcell() {
		return billcell;
	}

	public void setBillcell(String billcell) {
		this.billcell = billcell;
	}

	public String getPartnumber_id() {
		return partnumber_id;
	}

	public void setPartnumber_id(String partnumber_id) {
		this.partnumber_id = partnumber_id;
	}

	public String getPartNumber() {
		return partNumber;
	}

	public void setPartNumber(String partNumber) {
		this.partNumber = partNumber;
	}

	public String getWholeSystemSn() {
		return wholeSystemSn;
	}

	public void setWholeSystemSn(String wholeSystemSn) {
		this.wholeSystemSn = wholeSystemSn;
	}

	/**
	 * �並螢Ｔ嚙衛永Ｔ繙��<code>{@link #windowsLoginId} </code>.
	 *
	 * @return Returns the windowsLoginId.
	 */
	public String getWindowsLoginId() {
		return windowsLoginId;
	}

	/**
	 * �並捌壅永捌�<code>{@link #windowsLoginId} </code>
	 * �岔￣Ｔ鱉�永Ｔ�珍撳勻蜆疑並壅Ｔ�永Ｔ
	 * 礎�永永純螞衛Ｔ禳�污Ｔ瞽�針indowsLoginId�岔￣Ｔ鱉�永Ｔ�珍�.
	 *
	 * @param windowsLoginId The windowsLoginId to set.
	 */
	public void setWindowsLoginId(String windowsLoginId) {
		this.windowsLoginId = windowsLoginId;
	}

	/**
	 * �並螢Ｔ嚙衛永Ｔ繙��<code>{@link #windowsLoginPw} </code>.
	 *
	 * @return Returns the windowsLoginPw.
	 */
	public String getWindowsLoginPw() {
		return windowsLoginPw;
	}

	/**
	 * �並捌壅永捌�<code>{@link #windowsLoginPw} </code>
	 * �岔￣Ｔ鱉�永Ｔ�珍撳勻蜆疑並壅Ｔ�永Ｔ
	 * 礎�永永純螞衛Ｔ禳�污Ｔ瞽�針indowsLoginPw�岔￣Ｔ鱉�永Ｔ�珍�.
	 *
	 * @param windowsLoginPw The windowsLoginPw to set.
	 */
	public void setWindowsLoginPw(String windowsLoginPw) {
		this.windowsLoginPw = windowsLoginPw;
	}

	// getter and setter of sub
	private String sub;

	public void setSub(String sub) {
		this.sub = sub;
	}

	public String getSub() {
		return sub;
	}

	/**
	 * product list: rugged or commercial
	 */
	private List buList;

	public List getBuList() {
		return buList;
	}

	public void setBuList(List buList) {
		this.buList = buList;
	}

	/**
	 * category list
	 */
	private List categoryList;

	public List getCategoryList() {
		return categoryList;
	}

	public void setCategoryList(List categoryList) {
		this.categoryList = categoryList;
	}

	/**
	 * rmaGroupList: System, MB, K/C
	 */
	private List rmaGroupList;

	public List getRmaGroupList() {
		return rmaGroupList;
	}

	public void setRmaGroupList(List rmaGroupList) {
		this.rmaGroupList = rmaGroupList;
	}

	// country list
	private List countryList;

	public List getCountryList() {
		return countryList;
	}

	public void setCountryList(List countryList) {
		this.countryList = countryList;
	}

	// common Symptom List
	private List symptomList;

	public List getSymptomList() {
		return symptomList;
	}

	public void setSymptomList(List symptomList) {
		this.symptomList = symptomList;
	}

	// getter and setter of shipping_address_id
	private String shipping_address_id;

	public void setShipping_address_id(String shipping_address_id) {
		this.shipping_address_id = shipping_address_id;
	}

	public void setIsUrgent(String isUrgent) {
		this.isUrgent = isUrgent;
	}

	public String getShipping_address_id() {
		return shipping_address_id;
	}

	public String getIsUrgent() {
		return isUrgent;
	}

	public String getpCompanyName() {
		return pCompanyName;
	}

	public void setpCompanyName(String pCompanyName) {
		this.pCompanyName = pCompanyName;
	}

	public String getpEmail() {
		return pEmail;
	}

	public void setpEmail(String pEmail) {
		this.pEmail = pEmail;
	}

	public String getpCountry() {
		return pCountry;
	}

	public void setpCountry(String pCountry) {
		this.pCountry = pCountry;
	}

	public String getpPhone() {
		return pPhone;
	}

	public void setpPhone(String pPhone) {
		this.pPhone = pPhone;
	}

	public String getpCity() {
		return pCity;
	}

	public void setpCity(String pCity) {
		this.pCity = pCity;
	}

	public String getpZip() {
		return pZip;
	}

	public void setpZip(String pZip) {
		this.pZip = pZip;
	}

	public String getpMobile() {
		return pMobile;
	}

	public void setpMobile(String pMobile) {
		this.pMobile = pMobile;
	}

	public String getpAddress() {
		return pAddress;
	}

	public void setpAddress(String pAddress) {
		this.pAddress = pAddress;
	}

	public String getpAddress2() {
		return pAddress2;
	}

	public void setpAddress2(String pAddress2) {
		this.pAddress2 = pAddress2;
	}

	public String getpAttention1() {
		return pAttention1;
	}

	public void setpAttention1(String pAttention1) {
		this.pAttention1 = pAttention1;
	}

	public String getpState() {
		return pState;
	}

	public void setpState(String pState) {
		this.pState = pState;
	}

	public String getpState1() {
		return pState1;
	}

	public void setpState1(String pState1) {
		this.pState1 = pState1;
	}

	public String getPickup_address_sys_id() {
		return pickup_address_sys_id;
	}

	public void setPickup_address_sys_id(String pickup_address_sys_id) {
		this.pickup_address_sys_id = pickup_address_sys_id;
	}

	public String getPickup_address() {
		return pickup_address;
	}

	public void setPickup_address(String pickup_address) {
		this.pickup_address = pickup_address;
	}

	public String getIsSelectedCarService() {
		return isSelectedCarService;
	}

	public void setIsSelectedCarService(String isSelectedCarService) {
		this.isSelectedCarService = isSelectedCarService;
	}

	public void setSymptom(String symptom) {
		this.symptom = symptom;
	}

	public String getSymptom() {
		return symptom;
	}

	// public String getIsAES()
	// {
	// return isAES;
	// }
	//
	// public void setIsAES(String isAES)
	// {
	// this.isAES = isAES;
	// }

	public String getAppointedLeg1DeliveryDate() {
		return appointedLeg1DeliveryDate;
	}

	public void setAppointedLeg1DeliveryDate(String appointedLeg1DeliveryDate) {
		this.appointedLeg1DeliveryDate = appointedLeg1DeliveryDate;
	}

	public String getAppointedLeg1DeliveryTime() {
		return appointedLeg1DeliveryTime;
	}

	public void setAppointedLeg1DeliveryTime(String appointedLeg1DeliveryTime) {
		this.appointedLeg1DeliveryTime = appointedLeg1DeliveryTime;
	}

	public List<LabelValueBean> getAppointedDeliveryTimeList() {
		return appointedDeliveryTimeList;
	}

	public void setAppointedDeliveryTimeList(List<LabelValueBean> appointedDeliveryTimeList) {
		this.appointedDeliveryTimeList = appointedDeliveryTimeList;
	}

	public String getRmaType() {
		return rmaType;
	}

	public void setRmaType(String rmaType) {
		this.rmaType = rmaType;
	}

	public String getUpgradeIds() {
		return upgradeIds;
	}

	public void setUpgradeIds(String upgradeIds) {
		this.upgradeIds = upgradeIds;
	}

	public String getTpmId() {
		return tpmId;
	}

	public void setTpmId(String tpmId) {
		this.tpmId = tpmId;
	}

    public int getReBios() {
        return reBios;
    }

    public void setReBios(int reBios) {
        this.reBios = reBios;
    }
    public String getSecondSymptom() {
        return secondSymptom;
    }

    public void setSecondSymptom(String secondSymptom) {
        this.secondSymptom = secondSymptom;
    }
}
