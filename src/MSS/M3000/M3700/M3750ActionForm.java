package MSS.M3000.M3700;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.*;

import java.util.List;
import java.util.Hashtable;
import java.util.ArrayList;

@SuppressWarnings("serial")
public class M3750ActionForm extends ActionForm {
    private String rmano;


    private String customer;

    private String addr1;

    private String addr2;

    private String city;

    private String country;

    private String zip;

    private String firstname;

    private String surname;

    private String tel;

    private String fax;


    private String custSysId;
    
    private String county;

    public String getCounty() {
        return county;
    }

    public void setCounty(String county) {
        this.county = county;
    }
    
    


    public void setCustSysId(String custSysId) {
        this.custSysId = custSysId;
    }

    public String getCustSysId() {
        return custSysId;
    }

    public void setRmano(String rmano) {
        this.rmano = rmano;
    }


    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public void setAddr1(String addr1) {
        this.addr1 = addr1;
    }

    public void setAddr2(String addr2) {
        this.addr2 = addr2;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getRmano() {
        return rmano;
    }


    public String getCustomer() {
        return customer;
    }

    public String getAddr1() {
        return addr1;
    }

    public String getAddr2() {
        return addr2;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }

    public String getZip() {
        return zip;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getSurname() {
        return surname;
    }

    public String getTel() {
        return tel;
    }

    public String getFax() {
        return fax;
    }

	//getter and setter of state
	private String state;
	public void setState(String state)
	{
		this.state = state;
	}

	public String getState()
	{
		return state;
	}

	//getter and setter of shipBy
	private String shipBy;
	public void setShipBy(String shipBy)
	{
		this.shipBy = shipBy;
	}

	public String getShipBy()
	{
		return shipBy;
	}
	//getter and setter of statusLabels
	private ArrayList<String> shipByLabels;
	public void setShipByLabels(ArrayList<String> shipByLabels)
	{
		this.shipByLabels = shipByLabels;
	}

	public ArrayList<String> getShipByLabels()
	{
		return shipByLabels;
	}

	private ArrayList<String> shipByValues;
	public void setShipByValues(ArrayList<String> shipByValues)
	{
		this.shipByValues = shipByValues;
	}

	public ArrayList<String> getShipByValues()
	{
		return shipByValues;
	}


//getter and setter of shipAccountNo
	private String shipAccountNo;
	public void setShipAccountNo(String shipAccountNo)
	{
		this.shipAccountNo = shipAccountNo;
	}

	public String getShipAccountNo()
	{
		return shipAccountNo;
	}


//getter and setter of companyName
	private String companyName;
	public void setCompanyName(String companyName)
	{
		this.companyName = companyName;
	}

	public String getCompanyName()
	{
		return companyName;
	}

//getter and setter of email
	private String email;
	public void setEmail(String email)
	{
		this.email = email;
	}

	public String getEmail()
	{
		return email;
	}


	//getter and setter of sub
	private String sub;
	public void setSub(String sub)
	{
		this.sub = sub;
	}

	public String getSub()
	{
		return sub;
	}

	//getter and setter of shipAddr
	private Hashtable<String,Object> shipAddr;
	public void setShipAddr(Hashtable<String,Object> shipAddr)
	{
		this.shipAddr = shipAddr;
	}

	public Hashtable<String,Object> getShipAddr()
	{
		return shipAddr;
	}

	//getter and setter of rmaList
	private List<Hashtable<String,Object>> rmaList;
	public void setRmaList(List<Hashtable<String,Object>> rmaList)
	{
		this.rmaList = rmaList;
	}

	public List<Hashtable<String,Object>> getRmaList()
	{
		return rmaList;
	}

	//getter and setter of countryList
	private List<String> countryList;
	public void setCountryList(List<String> countryList)
	{
		this.countryList = countryList;
	}

	public List<String> getCountryList()
	{
		return countryList;
	}



    public ActionErrors validate(ActionMapping actionMapping, HttpServletRequest httpServletRequest) {
        /**@todo: finish this method, this is just the skeleton.*/
        return null;
    }

    public void reset(ActionMapping actionMapping, HttpServletRequest httpServletRequest) {
    }
}
