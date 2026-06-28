package com.getac.gss.web.m3000.m3200;

import java.util.List;
import java.util.Map;

import org.apache.struts.upload.FormFile;
import org.apache.struts.util.LabelValueBean;

import com.mitac.struts.GSSActionForm;

@SuppressWarnings("serial")
public class M3240PRSRegisterProductActionForm extends GSSActionForm
{
//step 1 page
	//<html:text property="emailAddress" styleClass="validate[required]" tabindex="2"  styleId="emailAddress" />
	private String emailAddress;
	//<html:text property="userId" styleClass="validate[required]" tabindex="2"  styleId="userId" />
//	private String userId;
	//<html:password property="password" styleClass="validate[required]" tabindex="2"  styleId="password" />
	private String password;
	//<html:text property="shiptoCompanyName" styleClass="validate[required]" tabindex="2"  styleId="shiptoCompanyName" />
	private String shiptoCompanyName;
	//<html:text property="shiptoFirstname" styleClass="validate[required]" tabindex="3"  styleId="shiptoFirstname" />
	private String shiptoFirstname;
	//<html:text property="shiptoSurname" styleClass="validate[required]" tabindex="4"  styleId="shiptoSurname" />
	private String shiptoSurname;
	//<html:text property="shiptoEmail" styleClass="validate[required,custom[email]]" tabindex="6"  styleId="shiptoEmail" />
	//private String shiptoEmail;
	//<html:text property="shiptophone" styleClass="validate[required]" tabindex="7"  styleId="shiptophone" />
	private String shiptophone;
	//<html:select property="job" styleClass="form-control" styleId="job">
	private String job;
	//<html:optionsCollection property="jobList" />
	private List<LabelValueBean> jobList;
	//<html:select property="shiptocountry" styleId="shiptocountry" tabindex="8" styleClass=" validate[required]">
	private String shiptocountry;
	//<html:optionsCollection property="countryList" />
	private List<LabelValueBean> countryList;
	//<html:text property="txtShiptoProvince" styleId="txtShiptoProvince" tabindex="9"  style="display:none" />
	private String txtShiptoProvince;
	//<html:select property="shiptoState" styleId="shiptoState" tabindex="9" >
	private String shiptoState;
	//<html:optionsCollection property="stateList" />
	private List<LabelValueBean> stateList;
	//<html:text property="shiptocity" styleClass="validate[required]" tabindex="11"  styleId="shiptocity" />
	private String shiptocity;
	//<html:text property="shiptoaddr" styleClass="validate[required]" tabindex="12"  styleId="shiptoaddr" />
	private String shiptoaddr;
	
//is happy to receive Getac News
	private String recvNews;//=="1" means happy to receive news
	// for login user, its shipto addr sysid
	private String shiptoAddrSysId;
	private String isLoggedIn;//=Y or N or empty
	
	//<html:select property="verticalMarket" styleId="verticalMarket" styleClass="validate[required]"  tabindex="9" >
	private String verticalMarket;
	
	//<html:optionsCollection property="verticalMarketList" />
	private List<LabelValueBean> verticalMarketList;

 
	//${m3240PRSRegisterProductForm.contactPreference}
	private String contactPreference;
	//<html:optionsCollection property="contactPrefList" />
	private List<LabelValueBean> contactPrefList;	
//stage 2 page
	//<input type="file" id="fileExcel" name="fileExcel" size="20" />
	private FormFile  fileExcel;
	private String sn;

//state 3 confirm page
	//${m3240PRSRegisterProductForm.errorSNList}
	private List<String> errorSNList;
	private String [] snList;

//auto mail
	private String userEmpSysId;
	
	//${m3230RegisterProductForm.registeredSNList}
	private List<Map<String,Object>> registeredSNList;
	
	public List<Map<String, Object>> getRegisteredSNList()
	{
		return registeredSNList;
	}
	public void setRegisteredSNList(List<Map<String, Object>> registeredSNList)
	{
		this.registeredSNList = registeredSNList;
	}
	public FormFile getFileExcel()
	{
		return fileExcel;
	}
	public void setFileExcel(FormFile fileExcel)
	{
		this.fileExcel = fileExcel;
	}
	public String getSn()
	{
		return sn;
	}
	public void setSn(String sn)
	{
		this.sn = sn;
	}
	public String getEmailAddress()
	{
		return emailAddress;
	}
	public void setEmailAddress(String emailAddress)
	{
		this.emailAddress = emailAddress;
	}
//	public String getUserId()
//	{
//		return userId;
//	}
//	public void setUserId(String userId)
//	{
//		this.userId = userId;
//	}
	public String getPassword()
	{
		return password;
	}
	public void setPassword(String password)
	{
		this.password = password;
	}
	public String getShiptoCompanyName()
	{
		return shiptoCompanyName;
	}
	public void setShiptoCompanyName(String shiptoCompanyName)
	{
		this.shiptoCompanyName = shiptoCompanyName;
	}
	public String getShiptoFirstname()
	{
		return shiptoFirstname;
	}
	public void setShiptoFirstname(String shiptoFirstname)
	{
		this.shiptoFirstname = shiptoFirstname;
	}
	public String getShiptoSurname()
	{
		return shiptoSurname;
	}
	public void setShiptoSurname(String shiptoSurname)
	{
		this.shiptoSurname = shiptoSurname;
	}
//	public String getShiptoEmail()
//	{
//		return shiptoEmail;
//	}
//	public void setShiptoEmail(String shiptoEmail)
//	{
//		this.shiptoEmail = shiptoEmail;
//	}
	public String getShiptophone()
	{
		return shiptophone;
	}
	public void setShiptophone(String shiptophone)
	{
		this.shiptophone = shiptophone;
	}
	public String getJob()
	{
		return job;
	}
	public void setJob(String job)
	{
		this.job = job;
	}
	public List<LabelValueBean> getJobList()
	{
		return jobList;
	}
	public void setJobList(List<LabelValueBean> jobList)
	{
		this.jobList = jobList;
	}
	public String getShiptocountry()
	{
		return shiptocountry;
	}
	public void setShiptocountry(String shiptocountry)
	{
		this.shiptocountry = shiptocountry;
	}
	public List<LabelValueBean> getCountryList()
	{
		return countryList;
	}
	public void setCountryList(List<LabelValueBean> countryList)
	{
		this.countryList = countryList;
	}
	public String getTxtShiptoProvince()
	{
		return txtShiptoProvince;
	}
	public void setTxtShiptoProvince(String txtShiptoProvince)
	{
		this.txtShiptoProvince = txtShiptoProvince;
	}
	public String getShiptoState()
	{
		return shiptoState;
	}
	public void setShiptoState(String shiptoState)
	{
		this.shiptoState = shiptoState;
	}
	public List<LabelValueBean> getStateList()
	{
		return stateList;
	}
	public void setStateList(List<LabelValueBean> stateList)
	{
		this.stateList = stateList;
	}
	public String getShiptocity()
	{
		return shiptocity;
	}
	public void setShiptocity(String shiptocity)
	{
		this.shiptocity = shiptocity;
	}
	public String getShiptoaddr()
	{
		return shiptoaddr;
	}
	public void setShiptoaddr(String shiptoaddr)
	{
		this.shiptoaddr = shiptoaddr;
	}
	public String getVerticalMarket()
	{
		return verticalMarket;
	}
	public void setVerticalMarket(String verticalMarket)
	{
		this.verticalMarket = verticalMarket;
	}
	public List<LabelValueBean> getVerticalMarketList()
	{
		return verticalMarketList;
	}
	public void setVerticalMarketList(List<LabelValueBean> verticalMarketList)
	{
		this.verticalMarketList = verticalMarketList;
	}
 
	public String getContactPreference()
	{
		return contactPreference;
	}
	public void setContactPreference(String contactPreference)
	{
		this.contactPreference = contactPreference;
	}
 
	public String getUserEmpSysId()
	{
		return userEmpSysId;
	}
	public void setUserEmpSysId(String userEmpSysId)
	{
		this.userEmpSysId = userEmpSysId;
	}
	public String[] getSnList()
	{
		return snList;
	}
	public void setSnList(String[] snList)
	{
		this.snList = snList;
	}
	public List<String> getErrorSNList()
	{
		return errorSNList;
	}
	public void setErrorSNList(List<String> errorSNList)
	{
		this.errorSNList = errorSNList;
	}
	public String getShiptoAddrSysId()
	{
		return shiptoAddrSysId;
	}
	public void setShiptoAddrSysId(String shiptoAddrSysId)
	{
		this.shiptoAddrSysId = shiptoAddrSysId;
	}
 
	public String getIsLoggedIn()
	{
		return isLoggedIn;
	}
	public void setIsLoggedIn(String isLoggedIn)
	{
		this.isLoggedIn = isLoggedIn;
	}
	public List<LabelValueBean> getContactPrefList()
	{
		return contactPrefList;
	}
	public void setContactPrefList(List<LabelValueBean> contactPrefList)
	{
		this.contactPrefList = contactPrefList;
	}
	public String getRecvNews()
	{
		return recvNews;
	}
	public void setRecvNews(String recvNews)
	{
		this.recvNews = recvNews;
	}
 
}
