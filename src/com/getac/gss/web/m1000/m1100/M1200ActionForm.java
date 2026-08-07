package com.getac.gss.web.m1000.m1100;

import org.apache.struts.action.ActionForm;



public class M1200ActionForm extends ActionForm {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
    public String getCustomer_name() {
		return customer_name;
	}
	public void setCustomer_name(String customer_name) {
		this.customer_name = customer_name;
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
	public String getCfmpwd() {
		return cfmpwd;
	}
	public void setCfmpwd(String cfmpwd) {
		this.cfmpwd = cfmpwd;
	}
	private String customer_name;
    private String username;
    private String password;
    private String cfmpwd;
    public String getFlag() {
		return flag;
	}
	public void setFlag(String flag) {
		this.flag = flag;
	}
	private String flag;
    public String getSub() {
		return sub;
	}
	public void setSub(String sub) {
		this.sub = sub;
	}
	private String sub;
    public String getStrWebFlag() {
		return strWebFlag;
	}
	public void setStrWebFlag(String strWebFlag) {
		this.strWebFlag = strWebFlag;
	}
	private String strWebFlag;
    public String getTpmId() {
		return tpmId;
	}
	public void setTpmId(String tpmId) {
		this.tpmId = tpmId;
	}
	private String tpmId;
    public String getOrg_id() {
		return org_id;
	}
	public void setOrg_id(String org_id) {
		this.org_id = org_id;
	}
	public String getEmp_sys_id() {
		return emp_sys_id;
	}
	public void setEmp_sys_id(String emp_sys_id) {
		this.emp_sys_id = emp_sys_id;
	}
	private String org_id;
    private String emp_sys_id;

}
