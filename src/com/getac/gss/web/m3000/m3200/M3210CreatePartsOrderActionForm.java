package com.getac.gss.web.m3000.m3200;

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
public class M3210CreatePartsOrderActionForm extends GSSActionForm
{
	//${m3210CreatePartsOrderForm.rmaId}
	private String rmaId;
	//-------------------- order item list
	//${m3210CreatePartsOrderForm.orderedItemList}
	private List<Map<String,Object>> orderedItemList;
	private List<Map<String,Object>> availableItemList;
 
	private String sn;
//	private String orderedItemsJson;//a cookie string using json format
	private String selfMaintainPartId;//to add or delete self maintain part id 
	private String partSysId;//to add part
	private String modelName;
	private String partsCategory;
	private List<LabelValueBean> partsCategoryList;

    private String ecrNoticeMsgTag;

    public String getEcrNoticeMsgTag() {
        return ecrNoticeMsgTag;
    }

    public void setEcrNoticeMsgTag(String ecrNoticeMsgTag) {
        this.ecrNoticeMsgTag = ecrNoticeMsgTag;
    }

    public String getEcrNoticePicRefId() {
        return ecrNoticePicRefId;
    }

    public void setEcrNoticePicRefId(String ecrNoticePicRefId) {
        this.ecrNoticePicRefId = ecrNoticePicRefId;
    }

    private String ecrNoticePicRefId;
	 
	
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


	private String ukIMS;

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
	public String getSn()
	{
		return sn;
	}
	public void setSn(String sn)
	{
		this.sn = sn;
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
	public String getSelfMaintainPartId()
	{
		return selfMaintainPartId;
	}
	public void setSelfMaintainPartId(String selfMaintainPartId)
	{
		this.selfMaintainPartId = selfMaintainPartId;
	}
	public String getModelName()
	{
		return modelName;
	}
	public void setModelName(String modelName)
	{
		this.modelName = modelName;
	}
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
	public String getUkIMS() {
		return ukIMS;
	}

	public void setUkIMS(String ukIMS) {
		this.ukIMS = ukIMS;
	}

}
