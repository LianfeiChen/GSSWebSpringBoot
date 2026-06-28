package com.getac.gss.web.misc;

import java.util.List;

import org.apache.struts.util.LabelValueBean;

import com.mitac.struts.GSSActionForm;

/**
 * M3340 Create USA/Canada RMA Action Form
 * 
 * @author LianFei
 *
 */
@SuppressWarnings("serial")
public class CommonAddressActionForm extends GSSActionForm {

	// -----------------address page -------------------------
	// <html:optionsCollection property="countryList" />
	private List<LabelValueBean> countryList;
	// <html:optionsCollection property="stateList" />
	private List<LabelValueBean> stateList;

	private String shipAddressId;
	
	private String phone;
	private String email;
	// <html:text property="contactName" styleId="contactName" maxlength="30" styleClass="validate[required]"/>
	private String contactName;
	// <html:text property="companyName" styleId="companyName" maxlength="100" styleClass="validate[required]" />
	private String companyName;
	// <html:select property="country" styleClass="validate[required] form-control" styleId="country">
	private String country;
	// <html:text property="address1" styleId="address1" maxlength="50" styleClass="validate[required]" />
	private String address1;
	// <html:text property="address2" styleId="address2" maxlength="50" />
	private String address2;
	// <html:text property="city" styleId="city" maxlength="30" styleClass="validate[required]" />
	private String city;
	// <html:select property="state" styleClass="validate[required] form-control" styleId="state">
	private String state; // state id
	// <html:text property="postalcode" styleId="postalcode" maxlength="10" styleClass="validate[required]" />
	private String postalcode;
	public List<LabelValueBean> getCountryList() {
		return countryList;
	}
	public void setCountryList(List<LabelValueBean> countryList) {
		this.countryList = countryList;
	}
	public List<LabelValueBean> getStateList() {
		return stateList;
	}
	public void setStateList(List<LabelValueBean> stateList) {
		this.stateList = stateList;
	}
	public String getShipAddressId() {
		return shipAddressId;
	}
	public void setShipAddressId(String shipAddressId) {
		this.shipAddressId = shipAddressId;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getContactName() {
		return contactName;
	}
	public void setContactName(String contactName) {
		this.contactName = contactName;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getAddress1() {
		return address1;
	}
	public void setAddress1(String address1) {
		this.address1 = address1;
	}
	public String getAddress2() {
		return address2;
	}
	public void setAddress2(String address2) {
		this.address2 = address2;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getPostalcode() {
		return postalcode;
	}
	public void setPostalcode(String postalcode) {
		this.postalcode = postalcode;
	}
 

}
