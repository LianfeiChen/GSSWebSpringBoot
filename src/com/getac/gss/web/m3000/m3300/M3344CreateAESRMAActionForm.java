package com.getac.gss.web.m3000.m3300;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.struts.util.LabelValueBean;

import com.mitac.struts.GSSActionForm;

/**
 * M3340 Create USA/Canada RMA Action Form
 * @author LianFei
 *
 */
@SuppressWarnings("serial")
public class M3344CreateAESRMAActionForm extends GSSActionForm
{
	//------------product page -------------------------------
	//${m3344CreateAESRMAForm.availableItems}
	private List<Map<String,Object>> availableItems;
	//<html:text styleId="sn" property="sn" onchange="$('#divUnitInfo').hide();" 
	private String sn;
	//<html:hidden property="formEncode" styleId="formEncode" />
	private String formEncode;
	//<input type="radio" class="" name="chosenItem" value="${item.COM_PART_SYS_ID}"
	private String  chosenItem;//com_part_sys_Id
	private String chosenVRItemId;//veretos_item_id
	private String needSystemSN;//Y or (empty or N)
	private String systemSn;
	
	private String warranty;
	private String warrantyId;
	private Date 	warrantyExpiryDate;

	//-- problem page
	//<html:optionsCollection property="problemList" />
	private List<LabelValueBean>  problemList;
	private String problemCode;
	//<html:textarea styleClass="validate[required] form-control" property="problemNotes" />
	private String problemNotes;
	

	//------ address page-----
	//<html:text property="contactName" styleId="contactName" maxlength="30"  styleClass="validate[required] form-control"/>
	private String contactName;
	//<html:text property="phone" styleId="phone" maxlength="14"  styleClass="validate[required] form-control"/>
	private String phone;
	//<html:text property="email" styleId="email" maxlength="40"  styleClass="validate[required] form-control"/>
	private String email;
	//<html:text property="companyName" styleId="companyName" maxlength="100"  styleClass="validate[required] form-control" />
	private String companyName;
	//<html:select property="country"  styleClass="validate[required] form-control" styleId="country" onchange="updateStateList(this.value);">
	private String country;
	//<html:optionsCollection property="countryList" />
	private List<LabelValueBean> countryList;
	//<html:text property="address1" styleId="address1" maxlength="50"  styleClass="validate[required] form-control" />
	private String address1;
	//<html:text property="address2" styleId="address2" maxlength="50"  styleClass="form-control"  />
	private String address2;
	//<html:text property="city" styleId="city" maxlength="30"  styleClass="validate[required] form-control" />
	private String city;
	//<html:select property="state"  styleClass="validate[required] form-control" styleId="state">
	private String state;
	//<html:optionsCollection property="stateList" />
	private List<LabelValueBean> stateList;
	//<html:text property="postalcode" styleId="postalcode" maxlength="10"  styleClass="validate[required] form-control" />
	private String postalcode;
	//<html:hidden property="shipAddressId" styleId="shipAddressId" />
	private String shipAddressId;
    private String ukIMS;

    //---------------confirm page
	//${m3344CreateAESRMAForm.itemName}
	private String itemName; 
	//${m3344CreateAESRMAForm.stateName}
	private String stateName; 
	//quote total price
	private String totalPrice;
	
	//-----------------successful page
	//${m3344CreateAESRMAForm.rmaId}
	private String rmaId;
	
	private Map<String,Object> tpmAddress;
	private String formAction;
	private boolean isApprove;
	private String rmaType;

	public boolean getIsApprove() {
		return isApprove;
	}

	public void setIsApprove(boolean isApprove) {
		this.isApprove = isApprove;
	}

	public List<Map<String, Object>> getAvailableItems()
	{
		return availableItems;
	}

	public void setAvailableItems(List<Map<String, Object>> availableItems)
	{
		this.availableItems = availableItems;
	}

	public String getSn()
	{
		return sn;
	}

	public void setSn(String sn)
	{
		this.sn = sn;
	}

	public String getProblemNotes()
	{
		return problemNotes;
	}

	public void setProblemNotes(String problemNotes)
	{
		this.problemNotes = problemNotes;
	}

	public String getFormEncode()
	{
		return formEncode;
	}

	public void setFormEncode(String formEncode)
	{
		this.formEncode = formEncode;
	}

	public String  getChosenItem()
	{
		return chosenItem;
	}

	public void setChosenItem(String  chosenItem)
	{
		this.chosenItem = chosenItem;
	}

	public String getContactName()
	{
		return contactName;
	}

	public void setContactName(String contactName)
	{
		this.contactName = contactName;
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

	public String getShipAddressId()
	{
		return shipAddressId;
	}

	public void setShipAddressId(String shipAddressId)
	{
		this.shipAddressId = shipAddressId;
	}

	public String getItemName()
	{
		return itemName;
	}

	public void setItemName(String itemName)
	{
		this.itemName = itemName;
	}

	public String getStateName()
	{
		return stateName;
	}

	public void setStateName(String stateName)
	{
		this.stateName = stateName;
	}

	public String getRmaId()
	{
		return rmaId;
	}

	public void setRmaId(String rmaId)
	{
		this.rmaId = rmaId;
	}

	public String getChosenVRItemId()
	{
		return chosenVRItemId;
	}

	public void setChosenVRItemId(String chosenVRItemId)
	{
		this.chosenVRItemId = chosenVRItemId;
	}

	public Map<String, Object> getTpmAddress() {
		return tpmAddress;
	}

	public void setTpmAddress(Map<String, Object> tpmAddress) {
		this.tpmAddress = tpmAddress;
	}

	public String getFormAction() {
		return formAction;
	}

	public void setFormAction(String formAction) {
		this.formAction = formAction;
	}

	public String getNeedSystemSN() {
		return needSystemSN;
	}

	public void setNeedSystemSN(String needSystemSN) {
		this.needSystemSN = needSystemSN;
	}

	public String getSystemSn() {
		return systemSn;
	}

	public void setSystemSn(String systemSn) {
		this.systemSn = systemSn;
	}

	public String getWarranty() {
		return warranty;
	}

	public void setWarranty(String warranty) {
		this.warranty = warranty;
	}

	public String getWarrantyId() {
		return warrantyId;
	}

	public void setWarrantyId(String warrantyId) {
		this.warrantyId = warrantyId;
	}

	public Date getWarrantyExpiryDate() {
		return warrantyExpiryDate;
	}

	public void setWarrantyExpiryDate(Date warrantyExpiryDate) {
		this.warrantyExpiryDate = warrantyExpiryDate;
	}

	public List<LabelValueBean> getProblemList() {
		return problemList;
	}

	public void setProblemList(List<LabelValueBean> problemList) {
		this.problemList = problemList;
	}

	public String getProblemCode() {
		return problemCode;
	}

	public void setProblemCode(String problemCode) {
		this.problemCode = problemCode;
	}

	public String getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(String totalPrice) {
		this.totalPrice = totalPrice;
	}

	public String getRmaType() {
		return rmaType;
	}

	public void setRmaType(String rmaType) {
		this.rmaType = rmaType;
	}

	public String getUkIMS() {
		return ukIMS;
	}

	public void setUkIMS(String ukIMS) {
		this.ukIMS = ukIMS;
	}

	
}
