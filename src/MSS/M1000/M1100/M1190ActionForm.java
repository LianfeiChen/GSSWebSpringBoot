/**
 * @author Abbie.Ai
 * @version 1.0
 * @Create Date: 2004/10
 * @get parameters from the first page
 */
package MSS.M1000.M1100;

import org.apache.struts.util.LabelValueBean;

import com.mitac.struts.GSSActionForm;

import java.util.List;
import java.util.Vector;
import java.util.ArrayList;

@SuppressWarnings("serial")
public class M1190ActionForm
        extends GSSActionForm {

    private String customer_type;
    private String customer_name;
    private String customer_referno; 
    private String currency;
    private String title;
    private String firstname;
    private String surname;
    private String phone;
    private String fax;
    private String mobile;
    private String email;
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
    private String other_desc;
    private String billtoCounty;
    private String shiptoCounty;
    private String shiptoFirstname;
    private String billtoFirstname;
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
    private String sub;
    private String avai;
    private String shiptoaddr2;//矇癒繕矇嚙蝓〡刈衙氐〣壅汀刈詹瓣繡穠疇�冕伐蕭�瓣聶癒疆嚙蝓�
    private String billtoaddr2;//矇癒繕矇嚙蝓〡刈衙氐〣壅汀刈詹瓣繡穠疇�冕伐蕭�瓣聶癒疆嚙蝓�//疆繚罈疇�剁蕭�岑麻酵刈甄�
    private String county;//疆繚罈疇�ounty
    private String shiptoState;
    private String billtoState;
    private String txtShiptoProvince;
	private String txtBilltoProvince;
    private String strWebFlag;
    private String strActivateReturn;
    private String shiptolocation;
    private String billtolocation;
    private String shiptoCompanyName;
    private String billtoCompanyName;
	
	private String jsonAddressList;
	private String tpmId;
	private List<LabelValueBean> countryList;
	private List<LabelValueBean> usaStateList;
	private List<LabelValueBean> currencyList;
	
	private String billVatNumber;
	
    public String getBillVatNumber() {
		return billVatNumber;
	}

	public void setBillVatNumber(String billVatNumber) {
		this.billVatNumber = billVatNumber;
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
//	private ArrayList<String> shipStateValues;
//    private ArrayList<String> billStateValues;
//    private ArrayList<String> shipStateLabels;
//    private ArrayList<String> billStateLabels;
    private String shipStates;
    private  String billStates;

//    public ArrayList<String> getBillStateLabels() {
//        return billStateLabels;
//    }
//
//    public void setBillStateLabels(ArrayList<String> billStateLabels) {
//        this.billStateLabels = billStateLabels;
//    }
//
//    public ArrayList<String> getBillStateValues() {
//        return billStateValues;
//    }
//
//    public void setBillStateValues(ArrayList<String> billStateValues) {
//        this.billStateValues = billStateValues;
//    }
//
//  
//
//    public ArrayList<String> getShipStateLabels() {
//        return shipStateLabels;
//    }
//
//    public void setShipStateLabels(ArrayList<String> shipStateLabels) {
//        this.shipStateLabels = shipStateLabels;
//    }
//
//    public ArrayList<String> getShipStateValues() {
//        return shipStateValues;
//    }
//
//    public void setShipStateValues(ArrayList<String> shipStateValues) {
//        this.shipStateValues = shipStateValues;
//    }

    public String getBillStates() {
        return billStates;
    }

    public void setBillStates(String billStates) {
        this.billStates = billStates;
    }

    public String getShipStates() {
        return shipStates;
    }

    public void setShipStates(String shipStates) {
        this.shipStates = shipStates;
    }

    
    public void setShiptolocation(String shiptolocation) {
        this.shiptolocation = shiptolocation;
    }

    public String getShiptolocation() {
        return shiptolocation;
    }

    public void setBilltolocation(String billtolocation) {
        this.billtolocation = billtolocation;
    }

    public String getBilltolocation() {
        return billtolocation;
    }

    public void setStrActivateReturn(String strActivateReturn) {
        this.strActivateReturn = strActivateReturn;
    }

    public String getStrActivateReturn() {
        return strActivateReturn;
    }

    public void setStrWebFlag(String strWebFlag) {
        this.strWebFlag = strWebFlag;
    }

    public String getStrWebFlag() {
        return strWebFlag;
    }

    public void setShiptoState(String shiptoState) {
        this.shiptoState = shiptoState;
    }

    public String getShiptoState() {
        return shiptoState;
    }

    public void setBilltoState(String billtoState) {
        this.billtoState = billtoState;
    }

    public String getBilltoState() {
        return billtoState;
    }

    public void setAvai(String avai) {
        this.avai = avai;
    }

    public String getAvai() {
        return avai;
    }

    public void setSub(String sub) {
        this.sub = sub;
    }

    public String getSub() {
        return sub;
    }
    private String use_id;

    public void setUse_id(String use_id) {
        this.use_id = use_id;
    }

    public String getUse_id() {
        return use_id;
    }
    private String use_pw;

    public void setUse_pw(String use_pw) {
        this.use_pw = use_pw;
    }

    public String getUse_pw() {
        return use_pw;
    }
    private String cfmpwd;

    public void setCfmpwd(String cfmpwd) {
        this.cfmpwd = cfmpwd;
    }

    public String getCfmpwd() {
        return cfmpwd;
    }
    private String org_id;

    public void setOrg_id(String org_id) {
        this.org_id = org_id;
    }

    public String getOrg_id() {
        return org_id;
    }
    private String flag;

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getFlag() {
        return flag;
    }
    private String emp_sys_id;

    public void setEmp_sys_id(String emp_sys_id) {
        this.emp_sys_id = emp_sys_id;
    }

    public String getEmp_sys_id() {
        return emp_sys_id;
    }

    public void setShiptoFirstname(String shiptoFirstname) {
        this.shiptoFirstname = shiptoFirstname;
    }

    public String getShiptoFirstname() {
        return shiptoFirstname;
    }

    public void setBilltoFirstname(String billtoFirstname) {
        this.billtoFirstname = billtoFirstname;
    }

    public String getBilltoFirstname() {
        return billtoFirstname;
    }

    public void setShiptoSurname(String shiptoSurname) {
        this.shiptoSurname = shiptoSurname;
    }

    public String getShiptoSurname() {
        return shiptoSurname;
    }

    public void setBilltoSurname(String billtoSurname) {
        this.billtoSurname = billtoSurname;
    }

    public String getBilltoSurname() {
        return billtoSurname;
    }

    public void setShiptophone(String shiptophone) {
        this.shiptophone = shiptophone;
    }

    public String getShiptophone() {
        return shiptophone;
    }

    public void setBilltophone(String billtophone) {
        this.billtophone = billtophone;
    }

    public String getBilltophone() {
        return billtophone;
    }

    public void setShiptoEmail(String shiptoEmail) {
        this.shiptoEmail = shiptoEmail;
    }

    public String getShiptoEmail() {
        return shiptoEmail;
    }

    public void setBilltoEmail(String billtoEmail) {
        this.billtoEmail = billtoEmail;
    }

    public String getBilltoEmail() {
        return billtoEmail;
    }

    public void setBilltoFax(String billtoFax) {
        this.billtoFax = billtoFax;
    }

    public String getBilltoFax() {
        return billtoFax;
    }

    public void setShiptoFax(String shiptoFax) {
        this.shiptoFax = shiptoFax;
    }

    public String getShiptoFax() {
        return shiptoFax;
    }

    public void setBilltoMobile(String billtoMobile) {
        this.billtoMobile = billtoMobile;
    }

    public String getBilltoMobile() {
        return billtoMobile;
    }

    public void setShiptoMobile(String shiptoMobile) {
        this.shiptoMobile = shiptoMobile;
    }

    public String getShiptoMobile() {
        return shiptoMobile;
    }

    public void setCustomer_type(String customer_type) {
        this.customer_type = customer_type;
    }

    public String getCustomer_type() {
        return customer_type;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public String getCustomer_referno() {
        return customer_referno;
    }

    public void setCustomer_referno(String customer_referno) {
        this.customer_referno = customer_referno;
    }

    

 
   

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getShiptoaddr() {
        return shiptoaddr;
    }

    public void setShiptoaddr(String shiptoaddr) {
        this.shiptoaddr = shiptoaddr;
    }

    public String getBilltoaddr() {
        return billtoaddr;
    }

    public void setBilltoaddr(String billtoaddr) {
        this.billtoaddr = billtoaddr;
    }

    public String getShiptocity() {
        return shiptocity;
    }

    public void setShiptocity(String shiptocity) {
        this.shiptocity = shiptocity;
    }

    public String getBilltocity() {
        return billtocity;
    }

    public void setBilltocity(String billtocity) {
        this.billtocity = billtocity;
    }

    public String getShiptocountry() {
        return shiptocountry;
    }

    public void setShiptocountry(String shiptocountry) {
        this.shiptocountry = shiptocountry;
    }
    //getter and setter of shiptocountryValues
    private ArrayList<String> shiptocountryValues;

    public void setShiptocountryValues(ArrayList<String> shiptocountryValues) {
        this.shiptocountryValues = shiptocountryValues;
    }

    public ArrayList<String> getShiptocountryValues() {
        return shiptocountryValues;
    }
    //getter and setter of shiptocountryLabels
    private ArrayList<String> shiptocountryLabels;

    public void setshiptocountryLabels(ArrayList<String> shiptocountryLabels) {
        this.shiptocountryLabels = shiptocountryLabels;
    }

    public ArrayList<String> getShiptocountryLabels() {
        return shiptocountryLabels;
    }

    public String getBilltocountry() {
        return billtocountry;
    }

    public void setBilltocountry(String billtocountry) {
        this.billtocountry = billtocountry;
    }
    //getter and setter of shiptocountryValues
    private ArrayList<String> billtocountryValues;

    public void setBilltocountryValues(ArrayList<String> billtocountryValues) {
        this.billtocountryValues = billtocountryValues;
    }

    public ArrayList<String> getBilltocountryValues() {
        return billtocountryValues;
    }
    //getter and setter of shiptocountryLabels
    private ArrayList<String> billtocountryLabels;

    public void setBilltocountryLabels(ArrayList<String> billtocountryLabels) {
        this.billtocountryLabels = billtocountryLabels;
    }

    public ArrayList<String> getBilltocountryLabels() {
        return billtocountryLabels;
    }
//  String paymentTerm ="";
//  public String getPaymentTerm() {
//	return paymentTerm;
//  }
//  public void setPaymentTerm(String paymentTerm) {
//	this.paymentTerm = paymentTerm;
//  }
    //getter and setter of shiptocountryValues
    private ArrayList<String> paymentTermValues;

    public void setPaymentTermValues(ArrayList<String> paymentTermValues) {
        this.paymentTermValues = paymentTermValues;
    }

    public ArrayList<String> getPaymentTermValues() {
        return paymentTermValues;
    }
    //getter and setter of shiptocountryLabels
    private ArrayList<String> paymentTermLabels;

    public void setPaymentTermLabels(ArrayList<String> paymentTermLabels) {
        this.paymentTermLabels = paymentTermLabels;
    }

    public ArrayList<String> getPaymentTermLabels() {
        return paymentTermLabels;
    }

    public String getShiptozip() {
        return shiptozip;
    }

    public void setShiptozip(String shiptozip) {
        this.shiptozip = shiptozip;
    }

    public String getBilltozip() {
        return billtozip;
    }

    public void setBilltozip(String billtozip) {
        this.billtozip = billtozip;
    }

    public String getPayment_term() {
        return payment_term;
    }

    public void setPayment_term(String payment_term) {
        this.payment_term = payment_term;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getOther_desc() {
        return other_desc;
    }

    public void setOther_desc(String other_desc) {
        this.other_desc = other_desc;
    }

    public String getShiptoaddr2() {
        return shiptoaddr2;
    }

    public void setShiptoaddr2(String shiptoaddr2) {
        this.shiptoaddr2 = shiptoaddr2;
    }

    public String getBilltoaddr2() {
        return billtoaddr2;
    }

    public void setBilltoaddr2(String billtoaddr2) {
        this.billtoaddr2 = billtoaddr2;
    }

    public String getCounty() {
        return county;
    }

    public void setCounty(String county) {
        this.county = county;
    }

    public String getShiptoCounty() {
        return shiptoCounty;
    }

    public void setShiptoCounty(String shiptoCounty) {
        this.shiptoCounty = shiptoCounty;
    }

    public String getBilltoCounty() {
        return billtoCounty;
    }

    public void setBilltoCounty(String billtoCounty) {
        this.billtoCounty = billtoCounty;
    }
    private Vector<?> loginUserList;

    public void setLoginUserList(Vector<?> loginUserList) {
        this.loginUserList = loginUserList;
    }

    public Vector<?> getLoginUserList() {
        return loginUserList;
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

	public String getTxtShiptoProvince()
	{
		return txtShiptoProvince;
	}

	public void setTxtShiptoProvince(String txtShiptoProvince)
	{
		this.txtShiptoProvince = txtShiptoProvince;
	}

	public String getTxtBilltoProvince()
	{
		return txtBilltoProvince;
	}

	public void setTxtBilltoProvince(String txtBilltoProvince)
	{
		this.txtBilltoProvince = txtBilltoProvince;
	}

	public List<LabelValueBean> getUsaStateList()
	{
		return usaStateList;
	}

	public void setUsaStateList(List<LabelValueBean> usaStateList)
	{
		this.usaStateList = usaStateList;
	}

	
	public String getOldPassword()
	{
		return oldPassword;
	}

	public void setOldPassword(String oldPassword)
	{
		this.oldPassword = oldPassword;
	}
}
