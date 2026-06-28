package com.getac.gss.web.m6000.m6100;

import java.util.Map;

import com.mitac.struts.GSSActionForm;
import org.apache.struts.upload.FormFile;

public class M6115ActivatePSSActionForm extends GSSActionForm {

	private static final long serialVersionUID = 1L;

	private String serialNumber;
	private String companyName;
	private String contactEmail;
	private String promotionCode;
	private String model;
	private String customerId;
    private Map<String, Object> promotionInfo;

	private FormFile snFile;



	public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }


	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getContactEmail() {
		return contactEmail;
	}

	public void setContactEmail(String contactEmail) {
		this.contactEmail = contactEmail;
	}

	public String getPromotionCode() {
		return promotionCode;
	}

	public void setPromotionCode(String promotionCode) {
		this.promotionCode = promotionCode;
	}

	public Map<String, Object> getPromotionInfo() {
		return promotionInfo;
	}

	public void setPromotionInfo(Map<String, Object> promotionInfo) {
		this.promotionInfo = promotionInfo;
	}
	public FormFile getSnFile() {
		return snFile;
	}

	public void setSnFile(FormFile snFile) {
		this.snFile = snFile;
	}
}
