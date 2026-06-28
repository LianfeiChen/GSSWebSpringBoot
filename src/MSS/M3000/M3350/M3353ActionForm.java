package MSS.M3000.M3350;

import org.apache.struts.action.ActionForm;

import java.util.List;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.LabelValueBean;

import javax.servlet.http.HttpServletRequest;

import java.util.Hashtable;

@SuppressWarnings("serial")
public class M3353ActionForm
	extends ActionForm
{
	private String address;
	private String address2;
	private String attention1;
	private String checkMailBox;
	private String city;
	private String companyName;
	private String country;
	private String description;
	private String email;
	private String fax;
	private List<LabelValueBean> listAddress;
	private List<LabelValueBean> listCountry;
	private List<LabelValueBean> listModel;
	private List<LabelValueBean> listState;
	private String model;
	private String partnumber;
	private String phone;
	private String serialnumber;
	private String shipping_address;
	private String state;
	private String state1;
	private String strMessage;
	private String war_agree;
	private String zip;
	private String sub;
	private String shipto_sys_id;
	private String warranty;
	private Hashtable<String,Object> tableTPMInfo;
	public void setTableTPMInfo(Hashtable<String,Object> tableTPMInfo) {
		this.tableTPMInfo = tableTPMInfo;
	}

	public Hashtable<String,Object> getTableTPMInfo() {
		return this.tableTPMInfo;
	}

	private Hashtable<String,Object> tableRMAInfo;
	public void setTableRMAInfo(Hashtable<String,Object> tableRMAInfo) {
		this.tableRMAInfo = tableRMAInfo;
	}

	public Hashtable<String,Object> getTableRMAInfo() {
		return this.tableRMAInfo;
	}

	private Hashtable<String,Object> tableCustomerInfo;
	public void setTableCustomerInfo(Hashtable<String,Object> tableCustomerInfo) {
		this.tableCustomerInfo = tableCustomerInfo;
	}

	public Hashtable<String,Object> getTableCustomerInfo() {
		return this.tableCustomerInfo;
	}

	public void setWarranty(String warranty) {
		this.warranty = warranty;
	}

	public String getWarranty() {
		return this.warranty;
	}

	public void setShipto_sys_id(String shipto_sys_id) {
		this.shipto_sys_id = shipto_sys_id;
	}

	public String getShipto_sys_id() {
		return shipto_sys_id;
	}

	public void setSub(String sub)
	{
		this.sub = sub;
	}
	public String getSub()
	{
		return sub;
	}


	public String getAddress()
	{
		return address;
	}

	public void setAddress(String address)
	{
		this.address = address;
	}

	public void setZip(String zip)
	{
		this.zip = zip;
	}

	public void setWar_agree(String war_agree)
	{
		this.war_agree = war_agree;
	}

	public void setStrMessage(String strMessage)
	{
		this.strMessage = strMessage;
	}

	public void setState1(String state1)
	{
		this.state1 = state1;
	}

	public void setState(String state)
	{
		this.state = state;
	}

	public void setShipping_address(String shipping_address)
	{
		this.shipping_address = shipping_address;
	}

	public void setSerialnumber(String serialnumber)
	{
		this.serialnumber = serialnumber;
	}

	public void setPhone(String phone)
	{
		this.phone = phone;
	}

	public void setPartnumber(String partnumber)
	{
		this.partnumber = partnumber;
	}

	public void setModel(String model)
	{
		this.model = model;
	}

	public void setListState(List<LabelValueBean> listState)
	{
		this.listState = listState;
	}

	public void setListModel(List<LabelValueBean> listModel)
	{
		this.listModel = listModel;
	}

	public void setListCountry(List<LabelValueBean> listCountry)
	{
		this.listCountry = listCountry;
	}

	public void setListAddress(List<LabelValueBean> listAddress)
	{
		this.listAddress = listAddress;
	}

	public void setFax(String fax)
	{
		this.fax = fax;
	}

	public void setEmail(String email)
	{
		this.email = email;
	}

	public void setDescription(String description)
	{
		this.description = description;
	}

	public void setCountry(String country)
	{
		this.country = country;
	}

	public void setCompanyName(String companyName)
	{
		this.companyName = companyName;
	}

	public void setCity(String city)
	{
		this.city = city;
	}

	public void setCheckMailBox(String checkMailBox)
	{
		this.checkMailBox = checkMailBox;
	}

	public void setAttention1(String attention1)
	{
		this.attention1 = attention1;
	}

	public void setAddress2(String address2)
	{
		this.address2 = address2;
	}

	public String getAddress2()
	{
		return address2;
	}

	public String getAttention1()
	{
		return attention1;
	}

	public String getCheckMailBox()
	{
		return checkMailBox;
	}

	public String getCity()
	{
		return city;
	}

	public String getCompanyName()
	{
		return companyName;
	}

	public String getCountry()
	{
		return country;
	}

	public String getDescription()
	{
		return description;
	}

	public String getEmail()
	{
		return email;
	}

	public String getFax()
	{
		return fax;
	}

	public List<LabelValueBean> getListAddress()
	{
		return listAddress;
	}

	public List<LabelValueBean> getListCountry()
	{
		return listCountry;
	}

	public List<LabelValueBean> getListModel()
	{
		return listModel;
	}

	public List<LabelValueBean> getListState()
	{
		return listState;
	}

	public String getModel()
	{
		return model;
	}

	public String getPartnumber()
	{
		return partnumber;
	}

	public String getPhone()
	{
		return phone;
	}

	public String getSerialnumber()
	{
		return serialnumber;
	}

	public String getShipping_address()
	{
		return shipping_address;
	}

	public String getState()
	{
		return state;
	}

	public String getState1()
	{
		return state1;
	}

	public String getStrMessage()
	{
		return strMessage;
	}

	public String getWar_agree()
	{
		return war_agree;
	}

	public String getZip()
	{
		return zip;
	}

	public ActionErrors validate(ActionMapping actionMapping, HttpServletRequest httpServletRequest)
	{ /** @todo: finish this method, this is just the skeleton.*/
		return null;
	}

	public void reset(ActionMapping actionMapping, HttpServletRequest servletRequest)
	{
	}
}
