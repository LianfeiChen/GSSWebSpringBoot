package com.getac.gss.web.m3000.m3300;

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
public class M3341RequestUpgradeActionForm extends GSSActionForm
{
	//--------------product page
	//<html:select property="model" onchange="showPrice();"   >
	private String model;
	//<html:optionsCollection property="modelList" />
	private List<LabelValueBean> modelList;
	//<html:text property="qty" />
	private String qty;
	//<html:select property="upgradeItem"  ">
	private String upgradeItem;
	//<html:optionsCollection property="upgradeItemList" />
	private List<LabelValueBean> upgradeItemList;
	//<html:textarea property="remark" styleClass="form-control"/>
	private String remark;
	
	
	//----------------------Address Page
	//<html:text property="contactName" />
	private String contactName;
	//<html:text property="phone" styleId="phone" maxlength="14"  styleClass="validate[required] form-control"/>
	private String phone;
	//<html:text property="email" styleId="email" maxlength="40"  styleClass="validate[required] form-control"/>
	private String email;
	//<html:text property="companyName" styleId="companyName" maxlength="100"  styleClass="validate[required] form-control" />
	private String companyName;
	//<html:select property="country"  >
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


	//--------------------------Shipping service page
	private String groId;
	private String currencyId;
	//${m3341RequestUpdateForm.shipServiceList}
	private List<Map<String,Object>> shipServiceList;
	//<input type="radio" class="validate[required] radio-inline" name="shipService" id="shipService${itemIndex.index}" value="${item.SELECT_ID}" />
	private String shipService;
	//<input type="radio" name="selfPackaging" id="selfPackaging0" value="Y" class="validate[required] radio-inline" onclick="showPackagingMsg(true)">
	private String selfPackaging;
	//<input type="radio" name="scheduledPickup" id="scheduledPickup0"  class="validate[required] radio-inline" value="Y">
	private String scheduledPickup;
	
	//------------------------confirmation page
	
	//${m3341RequestUpdateForm.modelName}
	private String modelName;
	//${m3341RequestUpdateForm.upgradeItemName}
	private String upgradeItemName;

	private String stateName;
	 
	//${m3341RequestUpdateForm.shipServiceInfo}
	private String shipServiceInfo;
	//${m3341RequestUpdateForm.packagingInfo}
	private String packagingInfo;
	//${m3341RequestUpdateForm.quoteInfo}
	private String quoteInfo;
	//${m3341RequestUpdateForm.totalFee}
	private String totalFee;
 
	
	//------------global used items
	//${m3341RequestUpdateForm.rmaId}
	private String rmaId;
	//<html:hidden property="formEncode" styleId="formEncode" />
	private String formEncode;
	
	
	
	public String getModel()
	{
		return model;
	}
	public void setModel(String model)
	{
		this.model = model;
	}
	public List<LabelValueBean> getModelList()
	{
		return modelList;
	}
	public void setModelList(List<LabelValueBean> modelList)
	{
		this.modelList = modelList;
	}
	public String getQty()
	{
		return qty;
	}
	public void setQty(String qty)
	{
		this.qty = qty;
	}
	public String getUpgradeItem()
	{
		return upgradeItem;
	}
	public void setUpgradeItem(String upgradeItem)
	{
		this.upgradeItem = upgradeItem;
	}
	public List<LabelValueBean> getUpgradeItemList()
	{
		return upgradeItemList;
	}
	public void setUpgradeItemList(List<LabelValueBean> upgradeItemList)
	{
		this.upgradeItemList = upgradeItemList;
	}
	public String getRemark()
	{
		return remark;
	}
	public void setRemark(String remark)
	{
		this.remark = remark;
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
	public String getModelName()
	{
		return modelName;
	}
	public void setModelName(String modelName)
	{
		this.modelName = modelName;
	}
	public String getUpgradeItemName()
	{
		return upgradeItemName;
	}
	public void setUpgradeItemName(String upgradeItemName)
	{
		this.upgradeItemName = upgradeItemName;
	}
	public String getStateName()
	{
		return stateName;
	}
	public void setStateName(String stateName)
	{
		this.stateName = stateName;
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
	public String getRmaId()
	{
		return rmaId;
	}
	public void setRmaId(String rmaId)
	{
		this.rmaId = rmaId;
	}
	public String getFormEncode()
	{
		return formEncode;
	}
	public void setFormEncode(String formEncode)
	{
		this.formEncode = formEncode;
	}
	public String getGroId()
	{
		return groId;
	}
	public void setGroId(String groId)
	{
		this.groId = groId;
	}
	public String getCurrencyId()
	{
		return currencyId;
	}
	public void setCurrencyId(String currencyId)
	{
		this.currencyId = currencyId;
	}

}
