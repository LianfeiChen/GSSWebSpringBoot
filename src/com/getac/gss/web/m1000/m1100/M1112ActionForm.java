package com.getac.gss.web.m1000.m1100;

import org.apache.struts.action.*;

@SuppressWarnings("serial")
public class M1112ActionForm extends ActionForm
{
	private String email;
	private String secret_answer;
	private String secret_question;
	private String customerName;
	private String userId;
	private String password;
	//for reset password
	private String resetCode;
	private String empSysId;

	public void setEmail(String email)
	{
		this.email = email;
	}

	public String getEmail()
	{
		return email;
	}

	public String getSecret_answer()
	{
		return secret_answer;
	}

	public void setSecret_answer(String secret_answer)
	{
		this.secret_answer = secret_answer;
	}

	public String getSecret_question()
	{
		return secret_question;
	}

	public void setSecret_question(String secret_question)
	{
		this.secret_question = secret_question;
	}

	public String getCustomerName()
	{
		return customerName;
	}

	public void setCustomerName(String customerName)
	{
		this.customerName = customerName;
	}

	public String getUserId()
	{
		return userId;
	}

	public void setUserId(String userId)
	{
		this.userId = userId;
	}

	public String getResetCode()
	{
		return resetCode;
	}

	public void setResetCode(String resetCode)
	{
		this.resetCode = resetCode;
	}

	public String getEmpSysId()
	{
		return empSysId;
	}

	public void setEmpSysId(String empSysId)
	{
		this.empSysId = empSysId;
	}

	public String getPassword()
	{
		return password;
	}

	public void setPassword(String password)
	{
		this.password = password;
	}

}
