package MSS.M3000.M3300;

import org.apache.struts.action.*;

import java.util.Map;
import java.util.List; 

/**
 * <p>Title:W2100 Register RMA </p>
 * <p>Description: W2100 Web RMA Apply</p>
 * <p>Copyright: Copyright (c) 2004-9-21</p>
 * <p>Company: </p>
 *
 * @author Kelvin
 * @version 1.0
 *
 * @modified by sunny 20050301
 * <p>added variable:country & billcountry</p>
 *
 * @modified by sunny 20050304
 * <p>added variable:ext</p>
 */
@SuppressWarnings({ "serial" })
public class M3345ActionForm extends ActionForm
{ 
    //M3347
    private String address;
    private String address2;
    private String city;
    private String country;
    private String zip;
    private String email;
    private String phone;
    private String userCategory;
    private String userCategoryName;
    private List<?> categoryList;
    private String serialnumber;
    private String tagNo;
    private String newBufferSN;
    private String tracking_number;
    private String symptom;
	private List<?> symptomList;
    private String description;
    private String sub;
    private String ship_address_id;
    private String bill_address_id;
    private String rma_line_sys_id;
    private String emailMessage;
    private String isUsedBuffer;

    private List<?> showMessageCategoryList;


    private Map<?,?> tableRMAInfo;
	private List<?> imagesList;
	private List<?> fieldNames;
    
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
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
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getZip() {
		return zip;
	}
	public void setZip(String zip) {
		this.zip = zip;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getUserCategory() {
		return userCategory;
	}
	public void setUserCategory(String userCategory) {
		this.userCategory = userCategory;
	}
	public List<?> getCategoryList() {
		return categoryList;
	}
	public void setCategoryList(List<?> categoryList) {
		this.categoryList = categoryList;
	}
	public String getSerialnumber() {
		return serialnumber;
	}
	public void setSerialnumber(String serialnumber) {
		this.serialnumber = serialnumber;
	}
	public String getTagNo() {
		return tagNo;
	}
	public void setTagNo(String tagNo) {
		this.tagNo = tagNo;
	}
	public String getTracking_number() {
		return tracking_number;
	}
	public void setTracking_number(String tracking_number) {
		this.tracking_number = tracking_number;
	}
	public String getSymptom() {
		return symptom;
	}
	public void setSymptom(String symptom) {
		this.symptom = symptom;
	}
	public List<?> getSymptomList() {
		return symptomList;
	}
	public void setSymptomList(List<?> symptomList) {
		this.symptomList = symptomList;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getSub() {
		return sub;
	}
	public void setSub(String sub) {
		this.sub = sub;
	}
 
	public String getShip_address_id() {
		return ship_address_id;
	}
	public void setShip_address_id(String ship_address_id) {
		this.ship_address_id = ship_address_id;
	}
	public String getBill_address_id() {
		return bill_address_id;
	}
	public void setBill_address_id(String bill_address_id) {
		this.bill_address_id = bill_address_id;
	}
	public Map<?,?> getTableRMAInfo() {
		return tableRMAInfo;
	}
	public void setTableRMAInfo(Map<?,?> tableRMAInfo) {
		this.tableRMAInfo = tableRMAInfo;
	}
	public String getUserCategoryName() {
		return userCategoryName;
	}
	public void setUserCategoryName(String userCategoryName) {
		this.userCategoryName = userCategoryName;
	}
	public String getRma_line_sys_id() {
		return rma_line_sys_id;
	}
	public void setRma_line_sys_id(String rma_line_sys_id) {
		this.rma_line_sys_id = rma_line_sys_id;
	}
	public String getEmailMessage() {
		return emailMessage;
	}
	public void setEmailMessage(String emailMessage) {
		this.emailMessage = emailMessage;
	}
	public String getIsUsedBuffer() {
		return isUsedBuffer;
	}
	public void setIsUsedBuffer(String isUsedBuffer) {
		this.isUsedBuffer = isUsedBuffer;
	}
	public String getNewBufferSN() {
		return newBufferSN;
	}
	public void setNewBufferSN(String newBufferSN) {
		this.newBufferSN = newBufferSN;
	}
	public List<?> getImagesList() {
		return imagesList;
	}
	public void setImagesList(List<?> imagesList) {
		this.imagesList = imagesList;
	}
	public List<?> getShowMessageCategoryList() {
		return showMessageCategoryList;
	}
	public void setShowMessageCategoryList(List<?> showMessageCategoryList) {
		this.showMessageCategoryList = showMessageCategoryList;
	}
	public List<?> getFieldNames() {
		return fieldNames;
	}
	public void setFieldNames(List<?> fieldNames) {
		this.fieldNames = fieldNames;
	}
    
}
