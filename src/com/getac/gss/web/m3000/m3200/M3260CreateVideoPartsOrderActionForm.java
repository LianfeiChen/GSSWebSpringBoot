package com.getac.gss.web.m3000.m3200;

import com.mitac.struts.GSSActionForm;
import org.apache.struts.util.LabelValueBean;

import java.util.List;
import java.util.Map;

/**
 * M3340 Create USA/Canada RMA Action Form
 * @author LianFei
 *
 * no longer used by GVS
 */
@Deprecated
public class M3260CreateVideoPartsOrderActionForm extends GSSActionForm
{
	//${m3210CreatePartsOrderForm.rmaId}
	private String rmaId;
	//-------------------- order item list
	//${m3210CreatePartsOrderForm.orderedItemList}
	private List<Map<String,Object>> orderedItemList;
	private List<Map<String,Object>> availableItemList;
 
	private String partSysId;//to add part
	private String partsCategory;
	private List<LabelValueBean> partsCategoryList;
	 
	
	//---------------------address page
	//${m3210CreatePartsOrderForm.contactName}
	private String contactName;
	//${m3210CreatePartsOrderForm.phone}
	private String phone;
	//${m3210CreatePartsOrderForm.email}
	private String email;
	//${m3210CreatePartsOrderForm.companyName}
	private String companyName;
	//${m3210CreatePartsOrderForm.country}
	private String country;
	//${m3210CreatePartsOrderForm.address1}
	private String address1;
	//${m3210CreatePartsOrderForm.address2}
	private String address2;
	//${m3210CreatePartsOrderForm.city}
	private String city;
	//<html:select property="state"  styleClass="validate[required] form-control" styleId="state">
	private String state;
	//<html:optionsCollection property="stateList" />
	private List<LabelValueBean> stateList;
	//${m3210CreatePartsOrderForm.postalcode}
	private String postalcode;
	//<html:optionsCollection property="countryList" />
	private List<LabelValueBean> countryList;
	
	//------------------confirmation page
	//${m3210CreatePartsOrderForm.stateName}
	private String stateName;
	//<html:hidden property="formEncode" styleId="formEncode" />
	private String formEncode;
	//<html:hidden property="shipAddressId" styleId="shipAddressId" />
	private String shipAddressId;
	public String getRmaId()
	{
		return rmaId;
	}
	public void setRmaId(String rmaId)
	{
		this.rmaId = rmaId;
	}
	public List<Map<String, Object>> getOrderedItemList()
	{
		return orderedItemList;
	}
	public void setOrderedItemList(List<Map<String, Object>> orderedItemList)
	{
		this.orderedItemList = orderedItemList;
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
	public List<LabelValueBean> getCountryList()
	{
		return countryList;
	}
	public void setCountryList(List<LabelValueBean> countryList)
	{
		this.countryList = countryList;
	}
	
	public String getStateName()
	{
		return stateName;
	}
	public void setStateName(String stateName)
	{
		this.stateName = stateName;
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

	public List<Map<String, Object>> getAvailableItemList()
	{
		return availableItemList;
	}
	public void setAvailableItemList(List<Map<String, Object>> availableItemList)
	{
		this.availableItemList = availableItemList;
	}
//	public String getOrderedItemsJson()
//	{
//		return orderedItemsJson;
//	}
//	public void setOrderedItemsJson(String orderedItemsJson)
//	{
//		this.orderedItemsJson = orderedItemsJson;
//	}
	public String getPartsCategory()
	{
		return partsCategory;
	}
	public void setPartsCategory(String partsCategory)
	{
		this.partsCategory = partsCategory;
	}
	public List<LabelValueBean> getPartsCategoryList()
	{
		return partsCategoryList;
	}
	public void setPartsCategoryList(List<LabelValueBean> partsCategoryList)
	{
		this.partsCategoryList = partsCategoryList;
	}
	public String getPartSysId()
	{
		return partSysId;
	}
	public void setPartSysId(String partSysId)
	{
		this.partSysId = partSysId;
	}


//--------------
private String customerId;
	private String customerName;
	private List<Map<String, Object>> customerList;
	private String flag;
	private String method;
	private List<Map<String, Object>> videoPartsOrder;
	private int qty;
	private int itemSize;
	private String pn;
	private String pnDesc;
	private String category;
	private List<Map<String, Object>> videoPartsCarts;
	private List<Map<String, Object>> videoPartsOrderList;

    public String getTpmOrgId() {
        return tpmOrgId;
    }

    public void setTpmOrgId(String tpmOrgId) {
        this.tpmOrgId = tpmOrgId;
    }

    private String tpmOrgId;

	public List<LabelValueBean> getTpmList() {
		return tpmList;
	}

	public void setTpmList(List<LabelValueBean> tpmList) {
		this.tpmList = tpmList;
	}

	private List<LabelValueBean> tpmList;
	private String pnSysId;
	private String categoryId;

	public String getPnSysId() {
		return pnSysId;
	}

	public void setPnSysId(String pnSysId) {
		this.pnSysId = pnSysId;
	}

	public String getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(String categoryId) {
		this.categoryId = categoryId;
	}


	public List<Map<String, Object>> getVideoPartsOrderList() {
		return videoPartsOrderList;
	}

	public void setVideoPartsOrderList(List<Map<String, Object>> videoPartsOrderList) {
		this.videoPartsOrderList = videoPartsOrderList;
	}



	public List<Map<String, Object>> getVideoPartsCarts() {
		return videoPartsCarts;
	}

	public void setVideoPartsCarts(List<Map<String, Object>> videoPartsCarts) {
		this.videoPartsCarts = videoPartsCarts;
	}

	public String getPn() {
		return pn;
	}

	public void setPn(String pn) {
		this.pn = pn;
	}

	public String getPnDesc() {
		return pnDesc;
	}

	public void setPnDesc(String pnDesc) {
		this.pnDesc = pnDesc;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public int getItemSize() {
		return itemSize;
	}

	public void setItemSize(int itemSize) {
		this.itemSize = itemSize;
	}

	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	public List<Map<String, Object>> getVideoPartsOrder() {
		return videoPartsOrder;
	}

	public void setVideoPartsOrder(List<Map<String, Object>> videoPartsOrder) {
		this.videoPartsOrder = videoPartsOrder;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public List<Map<String, Object>> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<Map<String, Object>> customerList) {
		this.customerList = customerList;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getMethod() {
		return method;
	}

	public void setMethod(String method) {
		this.method = method;
	}



}
