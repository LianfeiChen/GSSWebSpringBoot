package com.getac.gss.web.m3000.m3300;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.struts.util.LabelValueBean;
import org.springframework.web.multipart.MultipartFile;

import com.mitac.struts.GSSActionForm;

/**
 * M3340 Create USA/Canada RMA Action Form
 * @author LianFei
 *
 */
public class M3340CreateRMAActionForm extends GSSActionForm
{
	//------------product page -------------------------------
	//${m3340CreateRMAForm.model}
	private String model;
	private String modelId;
	//${m3340CreateRMAForm.pn}
	private String pn;
	//${m3340CreateRMAForm.warranty}
	private String warranty;
	private String warrantyId;
	private Date 	warrantyExpiryDate;
	//<html:text styleId="sn" property="sn" />
	private String sn;	
	private String primaryFaultArea;
	//<html:optionsCollection property="faultAreaList" />
	private List<LabelValueBean> faultAreaList;
	private String secondFaultArea;

	private String selUpgradeOption;
	private String [] upgradeOption;
	private List<LabelValueBean> upgradeOptionList;
	
	
	//-----------------address page -------------------------
	private String phone;
	private String email;
	//<html:text property="contactName" styleId="contactName" maxlength="30"  styleClass="validate[required]"/>
	private String contactName;
	//<html:text property="companyName" styleId="companyName" maxlength="100"  styleClass="validate[required]" />
	private String companyName;
	//<html:select property="country"  styleClass="validate[required] form-control" styleId="country">
	private String country;
	//<html:optionsCollection property="countryList" />
	private List<LabelValueBean>  countryList;
	//<html:text property="address1" styleId="address1" maxlength="50"  styleClass="validate[required]" />
	private String address1;
	//<html:text property="address2" styleId="address2" maxlength="50"    />
	private String address2;
	//<html:text property="city" styleId="city" maxlength="30"  styleClass="validate[required]" />
	private String city;
	//<html:select property="state"  styleClass="validate[required] form-control" styleId="state">
	private String state;
	//<html:optionsCollection property="stateList" />
	private List<LabelValueBean>  stateList;
	//<html:text property="postalcode" styleId="postalcode" maxlength="10"  styleClass="validate[required]" />
	private String postalcode;
	private String shipAddressId;
//	private String groId;//calculated by ship to country

	//-----------------problem page -------------------------
	//${m3340CreateRMAForm.accList}
	private List<LabelValueBean>  accList;
	//<input type="checkbox" name="accItem" class="form-control" id="accItem${itemIndex.index}" value="${item.SELECT_ID}" />
	private String [] accItem;
	
	//<html:optionsCollection property="problemList" />
	private List<LabelValueBean>  problemList;
	private String problemCode;


    private String secondProblemCode;
	
	//<html:text property="customerRefNo" styleClass=" form-control" />
	private String customerRefNo;
	//<html:textarea styleClass=" form-control" property="problemNotes"/>
	private String problemNotes;
	private String windowsUsername;
	private String windowsPassword;
	
	private String reImage;//reimage

    private String reBios;// , update bios, update firmware



    //<html:select property="currency"  styleId="currency">
	private String currency;
	private String currencyName;
	//<html:optionsCollection property="currencyList" />
	private List<LabelValueBean>  currencyList;	
	private double  discount=0.0;	
	
	//--------------------shipment page ----------------------
	//${m3340CreateRMAForm.shipServiceList}
	private List<Map<String,Object>> shipServiceList;
	//<input type="radio" name="shipService" id="shipService${itemIndex.index}" value="${item.SELECT_ID}" />
	private String shipService;
	private String expressShipCover;//express or priority cover
	//<input type="radio" name="selfPackaging" id="selfPackaging0" value="Y" onclick="showPackagingMsg(true)">
	private String selfPackaging;
	//<input type="radio" name="scheduledPickup" id="scheduledPickup0" value="N">
	private String scheduledPickup;
	
	//add pickup address
	//${m3340CreateRMAForm.shipAddress}
	private String shipAddressText;
	//<input type="checkbox" id="address-incorrect" name="differentAddress" value="1"/>
	private String differentAddress;
	//<input type="text" class="form-control" name="pickupContactName" placeholder="Contact name">
	private String pickupContactName;
	//<input type="text" class="form-control" name="pickupCompanyName" placeholder="Company Name">
	private String pickupCompanyName;
	//<input type="text" class="form-control" name="pickupCountry" placeholder="Country">
	private String pickupCountry;
	//<input type="text" class="form-control" name="pickupAddress1" placeholder="Address 1">
	private String pickupAddress1;
	//<input type="text" class="form-control" name="pickupAddress2" placeholder="Address 2">
	private String pickupAddress2;
	//<input type="text" class="form-control" name="pickupCity" placeholder="City">
	private String pickupCity;
	//<input type="text" class="form-control" name="pickupState" placeholder="State/Province">
	private String pickupState;
	//<input type="text" class="form-control width" name="pickupPostalcode" placeholder="Zip/Postal Code">
	private String pickupPostalcode;
	//<input type="text" class="form-control width" name="pickupPhone" placeholder="Contact Phone">
	private String pickupPhone;
	//<input type="text" class="form-control width" name="pickupEmail" placeholder="Contact Email">
	private String pickupEmail;
	
	//---------------------confirmation page --------------------------------
	//${m3340CreateRMAForm.stateName}
	private String stateName;
	//${m3340CreateRMAForm.problemDescription}
	private String problemDescription;
	//${m3340CreateRMAForm.shipServiceInfo}
	private String shipServiceInfo;
	//${m3340CreateRMAForm.packagingInfo}
	private String packagingInfo;
	//${m3340CreateRMAForm.quoteInfo}
	private String quoteInfo;
	//tax or vat
	private String vatFee;
	private Double vatRate;//the vat rate applied to customer
	private Double groVatRate;//the gro vat rate which is used to calc dynamic vat
	private String vatNumber;
	private String euVATStatus;//=Y means compulsory/mandatory, N means optional
 
	//${m3340CreateRMAForm.totalFee}
	private String totalFee;
	//="1" it is a customer can pay by PO, ="0" the customer can only pay by credit card
	private String isPOCustomer;
	//payment method
	private String paymentMethod;
	//po for the quote
	private String po;
	//PO File
	private MultipartFile poFile;
	// problem picture or video
	private MultipartFile problemPicture;
	private String pictureFileId;
	private String pictureFileName;

	public String getPictureFileId() {
		return pictureFileId;
	}

	public void setPictureFileId(String pictureFileId) {
		this.pictureFileId = pictureFileId;
	}

	public String getPictureFileName() {
		return pictureFileName;
	}

	public void setPictureFileName(String pictureFileName) {
		this.pictureFileName = pictureFileName;
	}

	public MultipartFile getProblemPicture() {
		return problemPicture;
	}

	public void setProblemPicture(MultipartFile problemPicture) {
		this.problemPicture = problemPicture;
	}

	//-------------------Save Quote Result Page
	private String preRMAQuoteId;
	
	//-----------------encode variable
	private String formEncode;
	private String rmaId;
	
	//----------------------feed back info
	private Map<String,Object> tpmAddress;
	private Integer labelFileId;
	private String trackingNumber;

    private String logisticsCom;
	private String restCountryCARFlag;//Y mean rest country CAR, N mean not rest country CAR
	//variables to be used when check VAT
	private String groCountry;
	private String customerBillCountry;

	private String tpmId;

    public String getTpmId() {
        return tpmId;
    }

    public void setTpmId(String tpmId) {
        this.tpmId = tpmId;
    }

    //----------------------- func Id (M3340 Create RMA or M3341 Create Upgrade)
	private String funcId;
	
	private boolean specialSerialNumber;

	//-----------for M3350 Create AES RMA
	private String appointedLeg1DeliveryDate;
	private String appointedLeg1DeliveryTime;
	private List<LabelValueBean> appointedDeliveryTimeList;

	//---- VW category
    private String customerCategory;

	private String ukIMS;

	private String aesWarningMessage;



	public boolean getSpecialSerialNumber() {
		return specialSerialNumber;
	}
	public void setSpecialSerialNumber(boolean specialSerialNumber) {
		this.specialSerialNumber = specialSerialNumber;
	}
	public String getModel()
	{
		return model;
	}
	public void setModel(String model)
	{
		this.model = model;
	}
	public String getPn()
	{
		return pn;
	}
	public void setPn(String pn)
	{
		this.pn = pn;
	}
	public String getWarranty()
	{
		return warranty;
	}
	public void setWarranty(String warranty)
	{
		this.warranty = warranty;
	}
	public String getSn()
	{
		if(null!=sn)
			sn = sn.toUpperCase();
		return sn;
	}
	public void setSn(String sn)
	{
		this.sn = sn;
	}
	public List<LabelValueBean> getFaultAreaList()
	{
		return faultAreaList;
	}
	public void setFaultAreaList(List<LabelValueBean> faultAreaList)
	{
		this.faultAreaList = faultAreaList;
	}
	public String getWarrantyId()
	{
		return warrantyId;
	}
	public void setWarrantyId(String warrantyId)
	{
		this.warrantyId = warrantyId;
	}
	public String getPrimaryFaultArea()
	{
		return primaryFaultArea;
	}
	public void setPrimaryFaultArea(String primaryFaultArea)
	{
		this.primaryFaultArea = primaryFaultArea;
	}
	public String getContactName()
	{
		return contactName;
	}
	public void setContactName(String contactName)
	{
		this.contactName = contactName;
	}
	public String getCompanyName()
	{
		return companyName;
	}
	public void setCompanyName(String companyName)
	{
		this.companyName = companyName;
	}
	public String getCountry()
	{
		return country;
	}
	public void setCountry(String country)
	{
		this.country = country;
	}
	public List<LabelValueBean> getCountryList()
	{
		return countryList;
	}
	public void setCountryList(List<LabelValueBean> countryList)
	{
		this.countryList = countryList;
	}
	public String getAddress1()
	{
		return address1;
	}
	public void setAddress1(String address1)
	{
		this.address1 = address1;
	}
	public String getAddress2()
	{
		return address2;
	}
	public void setAddress2(String address2)
	{
		this.address2 = address2;
	}
	public String getCity()
	{
		return city;
	}
	public void setCity(String city)
	{
		this.city = city;
	}
	public String getState()
	{
		return state;
	}
	public void setState(String state)
	{
		this.state = state;
	}
	public List<LabelValueBean> getStateList()
	{
		return stateList;
	}
	public void setStateList(List<LabelValueBean> stateList)
	{
		this.stateList = stateList;
	}
	public String getPostalcode()
	{
		return postalcode;
	}
	public void setPostalcode(String postalcode)
	{
		this.postalcode = postalcode;
	}
	public List<LabelValueBean> getAccList()
	{
		return accList;
	}
	public void setAccList(List<LabelValueBean> accList)
	{
		this.accList = accList;
	}
	public String[] getAccItem()
	{
		return accItem;
	}
	public void setAccItem(String[] accItem)
	{
		this.accItem = accItem;
	}
	public List<LabelValueBean> getProblemList()
	{
		return problemList;
	}
	public void setProblemList(List<LabelValueBean> problemList)
	{
		this.problemList = problemList;
	}
	public String getProblemCode()
	{
		return problemCode;
	}
	public void setProblemCode(String problemCode)
	{
		this.problemCode = problemCode;
	}
	public String getCustomerRefNo()
	{
		return customerRefNo;
	}
	public void setCustomerRefNo(String customerRefNo)
	{
		this.customerRefNo = customerRefNo;
	}
	public String getProblemNotes()
	{
		return problemNotes;
	}
	public void setProblemNotes(String problemNotes)
	{
		this.problemNotes = problemNotes;
	}
	public String getPhone()
	{
		return phone;
	}
	public void setPhone(String phone)
	{
		this.phone = phone;
	}
	public String getEmail()
	{
		return email;
	}
	public void setEmail(String email)
	{
		this.email = email;
	}
	public String getWindowsUsername()
	{
		return windowsUsername;
	}
	public void setWindowsUsername(String windowsUsername)
	{
		this.windowsUsername = windowsUsername;
	}
	public String getWindowsPassword()
	{
		return windowsPassword;
	}
	public void setWindowsPassword(String windowsPassword)
	{
		this.windowsPassword = windowsPassword;
	}
	public List<Map<String, Object>> getShipServiceList()
	{
		return shipServiceList;
	}
	public void setShipServiceList(List<Map<String, Object>> shipServiceList)
	{
		this.shipServiceList = shipServiceList;
	}
	public String getShipService()
	{
		return shipService;
	}
	public void setShipService(String shipService)
	{
		this.shipService = shipService;
	}
	public String getSelfPackaging()
	{
		return selfPackaging;
	}
	public void setSelfPackaging(String selfPackaging)
	{
		this.selfPackaging = selfPackaging;
	}
	public String getScheduledPickup()
	{
		return scheduledPickup;
	}
	public void setScheduledPickup(String scheduledPickup)
	{
		this.scheduledPickup = scheduledPickup;
	}
	public String getStateName()
	{
		return stateName;
	}
	public void setStateName(String stateName)
	{
		this.stateName = stateName;
	}
	public String getProblemDescription()
	{
		return problemDescription;
	}
	public void setProblemDescription(String problemDescription)
	{
		this.problemDescription = problemDescription;
	}
	public String getShipServiceInfo()
	{
		return shipServiceInfo;
	}
	public void setShipServiceInfo(String shipServiceInfo)
	{
		this.shipServiceInfo = shipServiceInfo;
	}
	public String getPackagingInfo()
	{
		return packagingInfo;
	}
	public void setPackagingInfo(String packagingInfo)
	{
		this.packagingInfo = packagingInfo;
	}
	public String getQuoteInfo()
	{
		return quoteInfo;
	}
	public void setQuoteInfo(String quoteInfo)
	{
		this.quoteInfo = quoteInfo;
	}
	public String getTotalFee()
	{
		return totalFee;
	}
	public void setTotalFee(String totalFee)
	{
		this.totalFee = totalFee;
	}
	public String getFormEncode()
	{
		return formEncode;
	}
	public void setFormEncode(String formEncode)
	{
		this.formEncode = formEncode;
	}
	public String getShipAddressId()
	{
		return shipAddressId;
	}
	public void setShipAddressId(String shipAddressId)
	{
		this.shipAddressId = shipAddressId;
	}
	public String getRmaId()
	{
		return rmaId;
	}
	public void setRmaId(String rmaId)
	{
		this.rmaId = rmaId;
	}
	public Map<String, Object> getTpmAddress()
	{
		return tpmAddress;
	}
	public void setTpmAddress(Map<String, Object> tpmAddress)
	{
		this.tpmAddress = tpmAddress;
	}
	public Integer getLabelFileId()
	{
		return labelFileId;
	}
	public void setLabelFileId(Integer labelFileId)
	{
		this.labelFileId = labelFileId;
	}
	public Date getWarrantyExpiryDate()
	{
		return warrantyExpiryDate;
	}
	public void setWarrantyExpiryDate(Date warrantyExpiryDate)
	{
		this.warrantyExpiryDate = warrantyExpiryDate;
	}
	public String getExpressShipCover()
	{
		return expressShipCover;
	}
	public void setExpressShipCover(String expressShipCover)
	{
		this.expressShipCover = expressShipCover;
	}
	public String getFuncId()
	{
		return funcId;
	}
	public void setFuncId(String funcId)
	{
		this.funcId = funcId;
	}
	public String [] getUpgradeOption()
	{
		return upgradeOption;
	}
	public void setUpgradeOption(String [] upgradeOption)
	{
		this.upgradeOption = upgradeOption;
	}
	public List<LabelValueBean> getUpgradeOptionList()
	{
		return upgradeOptionList;
	}
	public void setUpgradeOptionList(List<LabelValueBean> upgradeOptionList)
	{
		this.upgradeOptionList = upgradeOptionList;
	}
	public String getSelUpgradeOption()
	{
		return selUpgradeOption;
	}
	public void setSelUpgradeOption(String selUpgradeOption)
	{
		this.selUpgradeOption = selUpgradeOption;
	}
 
	public String getIsPOCustomer()
	{
		return isPOCustomer;
	}
	public void setIsPOCustomer(String isPOCustomer)
	{
		this.isPOCustomer = isPOCustomer;
	}
	public String getPaymentMethod()
	{
		return paymentMethod;
	}
	public void setPaymentMethod(String paymentMethod)
	{
		this.paymentMethod = paymentMethod;
	}
	public String getPo()
	{
		return po;
	}
	public void setPo(String po)
	{
		this.po = po;
	}
	public String getPreRMAQuoteId()
	{
		return preRMAQuoteId;
	}
	public void setPreRMAQuoteId(String preRMAQuoteId)
	{
		this.preRMAQuoteId = preRMAQuoteId;
	}
	public String getTrackingNumber()
	{
		return trackingNumber;
	}
	public void setTrackingNumber(String trackingNumber)
	{
		this.trackingNumber = trackingNumber;
	}
	public String getReImage()
	{
		return reImage;
	}
	public void setReImage(String reImage)
	{
		this.reImage = reImage;
	}
	public String getCurrency()
	{
		return currency;
	}
	public void setCurrency(String currency)
	{
		this.currency = currency;
	}
	public List<LabelValueBean> getCurrencyList()
	{
		return currencyList;
	}
	public void setCurrencyList(List<LabelValueBean> currencyList)
	{
		this.currencyList = currencyList;
	}
	public String getCurrencyName()
	{
		return currencyName;
	}
	public void setCurrencyName(String currencyName)
	{
		this.currencyName = currencyName;
	}

	public String getModelId()
	{
		return modelId;
	}
	public void setModelId(String modelId)
	{
		this.modelId = modelId;
	}
 
	public double getDiscount() {
		return discount;
	}
	public void setDiscount(double discount) {
		this.discount = discount;
	}
	public String getShipAddressText() {
		return shipAddressText;
	}
	public void setShipAddressText(String shipAddressText) {
		this.shipAddressText = shipAddressText;
	}
	public String getDifferentAddress() {
		return differentAddress;
	}
	public void setDifferentAddress(String differentAddress) {
		this.differentAddress = differentAddress;
	}
	public String getPickupContactName() {
		return pickupContactName;
	}
	public void setPickupContactName(String pickupContactName) {
		this.pickupContactName = pickupContactName;
	}
	public String getPickupCompanyName() {
		return pickupCompanyName;
	}
	public void setPickupCompanyName(String pickupCompanyName) {
		this.pickupCompanyName = pickupCompanyName;
	}
	public String getPickupCountry() {
		return pickupCountry;
	}
	public void setPickupCountry(String pickupCountry) {
		this.pickupCountry = pickupCountry;
	}
	public String getPickupAddress1() {
		return pickupAddress1;
	}
	public void setPickupAddress1(String pickupAddress1) {
		this.pickupAddress1 = pickupAddress1;
	}
	public String getPickupAddress2() {
		return pickupAddress2;
	}
	public void setPickupAddress2(String pickupAddress2) {
		this.pickupAddress2 = pickupAddress2;
	}
	public String getPickupCity() {
		return pickupCity;
	}
	public void setPickupCity(String pickupCity) {
		this.pickupCity = pickupCity;
	}
	public String getPickupState() {
		return pickupState;
	}
	public void setPickupState(String pickupState) {
		this.pickupState = pickupState;
	}
	public String getPickupPostalcode() {
		return pickupPostalcode;
	}
	public void setPickupPostalcode(String pickupPostalcode) {
		this.pickupPostalcode = pickupPostalcode;
	}
	public String getPickupPhone() {
		return pickupPhone;
	}
	public void setPickupPhone(String pickupPhone) {
		this.pickupPhone = pickupPhone;
	}
	public String getPickupEmail() {
		return pickupEmail;
	}
	public void setPickupEmail(String pickupEmail) {
		this.pickupEmail = pickupEmail;
	}
	public MultipartFile getPoFile() {
		return poFile;
	}
	public void setPoFile(MultipartFile poFile) {
		this.poFile = poFile;
	}
	public String getVatFee() {
		return vatFee;
	}
	public void setVatFee(String vatFee) {
		this.vatFee = vatFee;
	}
	public Double getVatRate() {
		return vatRate;
	}
	public void setVatRate(Double vatRate) {
		this.vatRate = vatRate;
	}
	public String getVatNumber() {
		return vatNumber;
	}
	public void setVatNumber(String vatNumber) {
		this.vatNumber = vatNumber;
	}
	public Double getGroVatRate() {
		return groVatRate;
	}
	public void setGroVatRate(Double groVatRate) {
		this.groVatRate = groVatRate;
	}
	public String getEuVATStatus() {
		return euVATStatus;
	}
	public void setEuVATStatus(String euVATStatus) {
		this.euVATStatus = euVATStatus;
	}
	public String getGroCountry() {
		return groCountry;
	}
	public void setGroCountry(String groCountry) {
		this.groCountry = groCountry;
	}
	public String getCustomerBillCountry() {
		return customerBillCountry;
	}
	public void setCustomerBillCountry(String customerBillCountry) {
		this.customerBillCountry = customerBillCountry;
	}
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
	public String getRestCountryCARFlag() {
		return restCountryCARFlag;
	}
	public void setRestCountryCARFlag(String restCountryCARFlag) {
		this.restCountryCARFlag = restCountryCARFlag;
	}

    public String getCustomerCategory() {
        return customerCategory;
    }

    public void setCustomerCategory(String customerCategory) {
        this.customerCategory = customerCategory;
    }
    public String getReBios() {
        return reBios;
    }

    public void setReBios(String reBios) {
        this.reBios = reBios;
    }
    public String getLogisticsCom() {
        return logisticsCom;
    }

    public void setLogisticsCom(String logisticsCom) {
        this.logisticsCom = logisticsCom;
    }

	private String quoteId;
	public void setQuoteId(String quoteId) {
		this.quoteId = quoteId;
	}

	public String getQuoteId() {
		return quoteId;
	}
    public String getSecondFaultArea() {
        return secondFaultArea;
    }

    public void setSecondFaultArea(String secondFaultArea) {
        this.secondFaultArea = secondFaultArea;
    }

    public String getSecondProblemCode() {
        return secondProblemCode;
    }

    public void setSecondProblemCode(String secondProblemCode) {
        this.secondProblemCode = secondProblemCode;
    }
	public String getUkIMS() {
		return ukIMS;
	}

	public void setUkIMS(String ukIMS) {
		this.ukIMS = ukIMS;
	}

	public String getAesWarningMessage() {
		return aesWarningMessage;
	}

	public void setAesWarningMessage(String aesWarningMessage) {
		this.aesWarningMessage =  "<span class='"+GSSActionForm.WARNING_MESSAGE+"'>"+aesWarningMessage+"</span>";
	}
}
