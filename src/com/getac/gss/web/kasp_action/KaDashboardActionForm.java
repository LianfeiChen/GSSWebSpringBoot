package com.getac.gss.web.kasp_action;

import java.util.List;

import org.apache.struts.util.LabelValueBean;

import com.mitac.struts.GSSActionForm;

@SuppressWarnings("serial")
public class KaDashboardActionForm extends GSSActionForm{

	private String method;
	private String module;
	private String modelId;
	private String rangeTime;
	private String itemNumber;
	private String country;
	private String serialNumber;
	private String srType;
	private List<LabelValueBean> modelList;
	private List<LabelValueBean> countryList;

	public String getMethod() {
		return method;
	}

	public void setMethod(String method) {
		this.method = method;
	}

	public String getModelId() {
		return modelId;
	}

	public void setModelId(String modelId) {
		this.modelId = modelId;
	}

	public String getRangeTime() {
		return rangeTime;
	}

	public void setRangeTime(String rangeTime) {
		this.rangeTime = rangeTime;
	}

	public String getModule() {
		return module;
	}

	public void setModule(String module) {
		this.module = module;
	}

	public String getItemNumber() {
		return itemNumber;
	}

	public void setItemNumber(String itemNumber) {
		this.itemNumber = itemNumber;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}

	public String getSrType()
	{
		return srType;
	}

	public void setSrType(String srType)
	{
		this.srType = srType;
	}

	public List<LabelValueBean> getModelList()
	{
		return modelList;
	}

	public void setModelList(List<LabelValueBean> modelList)
	{
		this.modelList = modelList;
	}

	public List<LabelValueBean> getCountryList()
	{
		return countryList;
	}

	public void setCountryList(List<LabelValueBean> countryList)
	{
		this.countryList = countryList;
	}


}
