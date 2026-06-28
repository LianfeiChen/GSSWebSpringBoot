/**
 * @author Abbie.Ai
 * @version 1.0
 * @Create Date: 2004/10
 * @get parameters from the first page
 */
package MSS.M1000.M1100;

import java.util.List;
import java.util.Map;

import org.apache.struts.util.LabelValueBean;

import com.mitac.struts.GSSActionForm;

@SuppressWarnings("serial")
public class M1110ActionForm extends   GSSActionForm
{
	
	private String customer_type;
	private String customer_name;
	private String customer_referno; 
	  
	private String currency;
	private String title;
	private String firstname;
//	private String surname;
//	private String phone;
//	private String fax;
//	private String mobile;
//	private String email;
	private String shiptoaddr;
	private String billtoaddr;
	private String shiptocity;
	private String billtocity;
	private String shiptocountry;
	private String billtocountry;
	private String shiptozip;
	private String billtozip;
	private String payment_term;
	private String username;
	private String password;
	private String oldPassword;
	private String cfmpwd;
	private String other_desc;

	private String billtoCounty;
	private String shiptoCounty;
	private String shiptoFirstname;
	private String billtoFirstname;
	private String shiptoCompanyName;
	private String billtoCompanyName;
	private String shiptoSurname;
	private String billtoSurname;
	private String shiptophone;
	private String billtophone;
	private String shiptoEmail;
	private String billtoEmail;
	private String shiptoFax;
	private String billtoFax;
	private String shiptoMobile;
	private String billtoMobile;

	private String txtShiptoProvince;
	private String txtBilltoProvince;
	private String shiptoState;
	private String billtoState;
	private String shiptolocation;
	private String billtolocation;

	private String avai;
	private String shiptoaddr2; 
	private String billtoaddr2; 
//	private String county;//  county
	
	//tpm addresses list
	private String jsonAddressList;
	private String tpmId;
	
	//country to EEA map
	private String jsonEEACountryList;
	private String gdprAgreed;
	
	private List<LabelValueBean> countryList;
	private List<LabelValueBean> stateList;
	private List<LabelValueBean> currencyList;
	
	//customer branch list
	private List<Map<String,Object>> branchList;
	private String branchOrgId;
	private String branchEmpSysId;
	
	//user list
	private List<Map<String,Object>> userList;
	private String userEmpSysId;
	
	//OTS customerId
	private String customerId;//Example: 160909T5KF9779X59M0S
	private String otsTrackingNumber;//Ex: G161017014
	private String customerOrgId;//GSS organization.org_id
	private String soNumber;//sales order number
	private List<Map<String,Object>> registeredSNList;
	
	//from M3240 PRS Register
	private String verticalMarket;
	private String job;
	private String contactPref;
	private String recvNews;
	
	//video customer registration
	private String registerFrom;
	
	public void setShiptolocation(String shiptolocation)
	{
		this.shiptolocation = shiptolocation;
	}

	public String getShiptolocation()
	{
		return shiptolocation;
	}

	public void setBilltolocation(String billtolocation)
	{
		this.billtolocation = billtolocation;
	}

	public String getBilltolocation()
	{
		return billtolocation;
	}

	public void setAvai(String avai)
	{
		this.avai = avai;
	}

	public String getAvai()
	{
		return avai;
	}

	public void setShiptoState(String shiptoState)
	{
		this.shiptoState = shiptoState;
	}

	public String getShiptoState()
	{
		return shiptoState;
	}

	public void setBilltoState(String billtoState)
	{
		this.billtoState = billtoState;
	}

	public String getBilltoState()
	{
		return billtoState;
	}

	public void setTxtBilltoProvince(String txtBilltoProvince)
	{
		this.txtBilltoProvince = txtBilltoProvince;
	}

	public String getTxtBilltoProvince()
	{
		return txtBilltoProvince;
	}

	public void setTxtShiptoProvince(String txtShiptoProvince)
	{
		this.txtShiptoProvince = txtShiptoProvince;
	}

	public String getTxtShiptoProvince()
	{
		return txtShiptoProvince;
	}

	public void setShiptoFirstname(String shiptoFirstname)
	{
		this.shiptoFirstname = shiptoFirstname;
	}

	public String getShiptoFirstname()
	{
		return shiptoFirstname;
	}

	public void setBilltoFirstname(String billtoFirstname)
	{
		this.billtoFirstname = billtoFirstname;
	}

	public String getBilltoFirstname()
	{
		return billtoFirstname;
	}

	public void setShiptoSurname(String shiptoSurname)
	{
		this.shiptoSurname = shiptoSurname;
	}

	public String getShiptoSurname()
	{
		return shiptoSurname;
	}

	public void setBilltoSurname(String billtoSurname)
	{
		this.billtoSurname = billtoSurname;
	}

	public String getBilltoSurname()
	{
		return billtoSurname;
	}

	public void setShiptophone(String shiptophone)
	{
		this.shiptophone = shiptophone;
	}

	public String getShiptophone()
	{
		return shiptophone;
	}

	public void setBilltophone(String billtophone)
	{
		this.billtophone = billtophone;
	}

	public String getBilltophone()
	{
		return billtophone;
	}

	public void setShiptoEmail(String shiptoEmail)
	{
		this.shiptoEmail = shiptoEmail;
	}

	public String getShiptoEmail()
	{
		return shiptoEmail;
	}

	public void setBilltoEmail(String billtoEmail)
	{
		this.billtoEmail = billtoEmail;
	}

	public String getBilltoEmail()
	{
		return billtoEmail;
	}

	public void setBilltoFax(String billtoFax)
	{
		this.billtoFax = billtoFax;
	}

	public String getBilltoFax()
	{
		return billtoFax;
	}

	public void setShiptoFax(String shiptoFax)
	{
		this.shiptoFax = shiptoFax;
	}

	public String getShiptoFax()
	{
		return shiptoFax;
	}

	public void setBilltoMobile(String billtoMobile)
	{
		this.billtoMobile = billtoMobile;
	}

	public String getBilltoMobile()
	{
		return billtoMobile;
	}

	public void setShiptoMobile(String shiptoMobile)
	{
		this.shiptoMobile = shiptoMobile;
	}

	public String getShiptoMobile()
	{
		return shiptoMobile;
	}

	public void setCustomer_type(String customer_type)
	{
		this.customer_type = customer_type;
	}

	public String getCustomer_type()
	{
		return customer_type;
	}

	public String getCustomer_name()
	{
		return customer_name;
	}

	public void setCustomer_name(String customer_name)
	{
		this.customer_name = customer_name;
	}

	public String getCustomer_referno()
	{
		return customer_referno;
	}

	public void setCustomer_referno(String customer_referno)
	{
		this.customer_referno = customer_referno;
	}

	 
	 

	public String getCurrency()
	{
		return currency;
	}

	public void setCurrency(String currency)
	{
		this.currency = currency;
	}

	public String getTitle()
	{
		return title;
	}

	public void setTitle(String title)
	{
		this.title = title;
	}

	public String getFirstname()
	{
		return firstname;
	}

	public void setFirstname(String firstname)
	{
		this.firstname = firstname;
	}
//
//	public String getSurname()
//	{
//		return surname;
//	}
//
//	public void setSurname(String surname)
//	{
//		this.surname = surname;
//	}
//
//	public String getPhone()
//	{
//		return phone;
//	}
//
//	public void setPhone(String phone)
//	{
//		this.phone = phone;
//	}
//
//	public String getFax()
//	{
//		return fax;
//	}
//
//	public void setFax(String fax)
//	{
//		this.fax = fax;
//	}
//
//	public String getMobile()
//	{
//		return mobile;
//	}
//
//	public void setMobile(String mobile)
//	{
//		this.mobile = mobile;
//	}
//
//	public String getEmail()
//	{
//		return email;
//	}
//
//	public void setEmail(String email)
//	{
//		this.email = email;
//	}

	public String getShiptoaddr()
	{
		return shiptoaddr;
	}

	public void setShiptoaddr(String shiptoaddr)
	{
		this.shiptoaddr = shiptoaddr;
	}

	public String getBilltoaddr()
	{
		return billtoaddr;
	}

	public void setBilltoaddr(String billtoaddr)
	{
		this.billtoaddr = billtoaddr;
	}

	public String getShiptocity()
	{
		return shiptocity;
	}

	public void setShiptocity(String shiptocity)
	{
		this.shiptocity = shiptocity;
	}

	public String getBilltocity()
	{
		return billtocity;
	}

	public void setBilltocity(String billtocity)
	{
		this.billtocity = billtocity;
	}

	public String getShiptocountry()
	{
		return shiptocountry;
	}

	public void setShiptocountry(String shiptocountry)
	{
		this.shiptocountry = shiptocountry;
	}

	public String getBilltocountry()
	{
		return billtocountry;
	}

	public void setBilltocountry(String billtocountry)
	{
		this.billtocountry = billtocountry;
	}

	public String getShiptozip()
	{
		return shiptozip;
	}

	public void setShiptozip(String shiptozip)
	{
		this.shiptozip = shiptozip;
	}

	public String getBilltozip()
	{
		return billtozip;
	}

	public void setBilltozip(String billtozip)
	{
		this.billtozip = billtozip;
	}

	public String getPayment_term()
	{
		return payment_term;
	}

	public void setPayment_term(String payment_term)
	{
		this.payment_term = payment_term;
	}

	public String getUsername()
	{
		return username;
	}

	public void setUsername(String username)
	{
		this.username = username;
	}

	public String getPassword()
	{
		return password;
	}

	public void setPassword(String password)
	{
		this.password = password;
	}

	public String getOther_desc()
	{
		return other_desc;
	}

	public void setOther_desc(String other_desc)
	{
		this.other_desc = other_desc;
	}

	public String getShiptoaddr2()
	{
		return shiptoaddr2;
	}

	public void setShiptoaddr2(String shiptoaddr2)
	{
		this.shiptoaddr2 = shiptoaddr2;
	}

	public String getBilltoaddr2()
	{
		return billtoaddr2;
	}

	public void setBilltoaddr2(String billtoaddr2)
	{
		this.billtoaddr2 = billtoaddr2;
	}

//	public String getCounty()
//	{
//		return county;
//	}
//
//	public void setCounty(String county)
//	{
//		this.county = county;
//	}

	public String getShiptoCounty()
	{
		return shiptoCounty;
	}

	public void setShiptoCounty(String shiptoCounty)
	{
		this.shiptoCounty = shiptoCounty;
	}

	public String getBilltoCounty()
	{
		return billtoCounty;
	}

	public void setBilltoCounty(String billtoCounty)
	{
		this.billtoCounty = billtoCounty;
	}

 
	public List<LabelValueBean> getCountryList()
	{
		return countryList;
	}

	public void setCountryList(List<LabelValueBean> countryList)
	{
		this.countryList = countryList;
	}

	public List<LabelValueBean> getCurrencyList()
	{
		return currencyList;
	}

	public void setCurrencyList(List<LabelValueBean> currencyList)
	{
		this.currencyList = currencyList;
	}

	public String getJsonAddressList()
	{
		return jsonAddressList;
	}

	public void setJsonAddressList(String jsonAddressList)
	{
		this.jsonAddressList = jsonAddressList;
	}

	public String getTpmId()
	{
		return tpmId;
	}

	public void setTpmId(String tpmId)
	{
		this.tpmId = tpmId;
	}

	public List<LabelValueBean> getStateList()
	{
		return stateList;
	}

	public void setStateList(List<LabelValueBean> stateList)
	{
		this.stateList = stateList;
	}

	public String getShiptoCompanyName()
	{
		return shiptoCompanyName;
	}

	public void setShiptoCompanyName(String shiptoCompanyName)
	{
		this.shiptoCompanyName = shiptoCompanyName;
	}

	public String getBilltoCompanyName()
	{
		return billtoCompanyName;
	}

	public void setBilltoCompanyName(String billtoCompanyName)
	{
		this.billtoCompanyName = billtoCompanyName;
	}

	public List<Map<String, Object>> getBranchList()
	{
		return branchList;
	}

	public void setBranchList(List<Map<String, Object>> branchList)
	{
		this.branchList = branchList;
	}

	public String getBranchOrgId()
	{
		return branchOrgId;
	}

	public void setBranchOrgId(String branchOrgId)
	{
		this.branchOrgId = branchOrgId;
	}

	public String getCfmpwd()
	{
		return cfmpwd;
	}

	public void setCfmpwd(String cfmpwd)
	{
		this.cfmpwd = cfmpwd;
	}

	public String getBranchEmpSysId()
	{
		return branchEmpSysId;
	}

	public void setBranchEmpSysId(String branchEmpSysId)
	{
		this.branchEmpSysId = branchEmpSysId;
	}

	public List<Map<String, Object>> getUserList()
	{
		return userList;
	}

	public void setUserList(List<Map<String, Object>> userList)
	{
		this.userList = userList;
	}

	public String getUserEmpSysId()
	{
		return userEmpSysId;
	}

	public void setUserEmpSysId(String userEmpSysId)
	{
		this.userEmpSysId = userEmpSysId;
	}

	public String getOldPassword()
	{
		return oldPassword;
	}

	public void setOldPassword(String oldPassword)
	{
		this.oldPassword = oldPassword;
	}

	public String getCustomerId()
	{
		return customerId;
	}

	public void setCustomerId(String customerId)
	{
		this.customerId = customerId;
	}

	public String getCustomerOrgId()
	{
		return customerOrgId;
	}

	public void setCustomerOrgId(String customerOrgId)
	{
		this.customerOrgId = customerOrgId;
	}

	public String getSoNumber()
	{
		return soNumber;
	}

	public void setSoNumber(String soNumber)
	{
		this.soNumber = soNumber;
	}

	public String getOtsTrackingNumber()
	{
		return otsTrackingNumber;
	}

	public void setOtsTrackingNumber(String otsTrackingNumber)
	{
		this.otsTrackingNumber = otsTrackingNumber;
	}

	public List<Map<String, Object>> getRegisteredSNList()
	{
		return registeredSNList;
	}

	public void setRegisteredSNList(List<Map<String, Object>> registeredSNList)
	{
		this.registeredSNList = registeredSNList;
	}

	public String getVerticalMarket()
	{
		return verticalMarket;
	}

	public void setVerticalMarket(String verticalMarket)
	{
		this.verticalMarket = verticalMarket;
	}

	public String getJob()
	{
		return job;
	}

	public void setJob(String job)
	{
		this.job = job;
	}

	public String getContactPref()
	{
		return contactPref;
	}

	public void setContactPref(String contactPref)
	{
		this.contactPref = contactPref;
	}

	public String getRecvNews()
	{
		return recvNews;
	}

	public void setRecvNews(String recvNews)
	{
		this.recvNews = recvNews;
	}

	public String getRegisterFrom() {
		return registerFrom;
	}

	public void setRegisterFrom(String registerFrom) {
		this.registerFrom = registerFrom;
	}

	public String getJsonEEACountryList() {
		return jsonEEACountryList;
	}

	public void setJsonEEACountryList(String jsonEEACountryList) {
		this.jsonEEACountryList = jsonEEACountryList;
	}

	public String getGdprAgreed() {
		return gdprAgreed;
	}

	public void setGdprAgreed(String gdprAgreed) {
		this.gdprAgreed = gdprAgreed;
	}
}
