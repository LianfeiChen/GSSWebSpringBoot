package com.getac.gss.web.kasp_action;

import com.mitac.struts.GSSActionForm;

@SuppressWarnings("serial")
public class BiosDriverActionForm extends GSSActionForm{

	private String method;
	private String productTypeName;
	private String productCategoryName;
	private String serial_number;
	
	public String getMethod() {
		return method;
	}
	public void setMethod(String method) {
		this.method = method;
	}
	public String getProductTypeName() {
		return productTypeName;
	}
	public void setProductTypeName(String productTypeName) {
		this.productTypeName = productTypeName;
	}
	public String getProductCategoryName() {
		return productCategoryName;
	}
	public void setProductCategoryName(String productCategoryName) {
		this.productCategoryName = productCategoryName;
	}
	public String getSerial_number() {
		return serial_number;
	}
	public void setSerial_number(String serial_number) {
		this.serial_number = serial_number;
	}
	
	
	
}
