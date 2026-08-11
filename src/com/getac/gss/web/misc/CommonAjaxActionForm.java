package com.getac.gss.web.misc;

import org.apache.struts.action.ActionForm;

import com.mitac.utils.NullTranslator;

@SuppressWarnings("serial")
public class CommonAjaxActionForm extends ActionForm
{
	private String addressId;
	private String method;
	private String sn;

	//used to get category list
	private String buSite;
	private String rmaGroup;
	private String lang;

	//used to get model list
	private String categoryId;

	//verify user name
	private String username;

	public String getAddressId()
	{
		return addressId;
	}

	public void setAddressId(String addressId)
	{
		this.addressId = addressId;
	}

	public String getMethod()
	{
		return NullTranslator.avoidNull(method);
	}

	public void setMethod(String method)
	{
		this.method = method;
	}

	public String getSn()
	{
		return sn;
	}

	public void setSn(String sn)
	{
		this.sn = sn;
	}

	public String getBuSite()
	{
		return buSite;
	}

	public void setBuSite(String buSite)
	{
		this.buSite = buSite;
	}

	public String getRmaGroup()
	{
		return rmaGroup;
	}

	public void setRmaGroup(String rmaGroup)
	{
		this.rmaGroup = rmaGroup;
	}

	public String getLang()
	{
		return lang;
	}

	public void setLang(String lang)
	{
		this.lang = lang;
	}

	public String getCategoryId()
	{
		return categoryId;
	}

	public void setCategoryId(String categoryId)
	{
		this.categoryId = categoryId;
	}

	public String getUsername()
	{
		return username;
	}

	public void setUsername(String username)
	{
		this.username = username;
	}
}

