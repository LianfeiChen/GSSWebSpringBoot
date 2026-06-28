package com.getac.gss.web.m6000.m6700;

import java.util.List;
import java.util.Map;

import com.mitac.struts.GSSActionForm;

@SuppressWarnings("serial")
public class M6755MyQuotesActionForm  extends GSSActionForm
{
	//${m6755MyQuotesForm.recentQuoteList}
	private List<Map<String,Object>> recentQuoteList;
	
	private String quoteId;

	//openRMAQuoteList
	private List<Map<String,Object>> openRMAQuoteList;
 
	//to approve RMA Quote
	private Map<String,Object> rmaQuoteInfo;
	//customer remark if reject
	private String customerRemark;
	//is PO customer
	private String isPOCustomer;
	private String customerPo;
	private String paymentMethod;
	public String getQuoteId()
	{
		return quoteId;
	}

	public void setQuoteId(String quoteId)
	{
		this.quoteId = quoteId;
	}

	public List<Map<String, Object>> getRecentQuoteList()
	{
		return recentQuoteList;
	}

	public void setRecentQuoteList(List<Map<String, Object>> recentQuoteList)
	{
		this.recentQuoteList = recentQuoteList;
	}

	public List<Map<String, Object>> getOpenRMAQuoteList()
	{
		return openRMAQuoteList;
	}

	public void setOpenRMAQuoteList(List<Map<String, Object>> openRMAQuoteList)
	{
		this.openRMAQuoteList = openRMAQuoteList;
	}

	public Map<String, Object> getRmaQuoteInfo()
	{
		return rmaQuoteInfo;
	}

	public void setRmaQuoteInfo(Map<String, Object> rmaQuoteInfo)
	{
		this.rmaQuoteInfo = rmaQuoteInfo;
	}

	public String getCustomerRemark()
	{
		return customerRemark;
	}

	public void setCustomerRemark(String customerRemark)
	{
		this.customerRemark = customerRemark;
	}

	public String getIsPOCustomer()
	{
		return isPOCustomer;
	}

	public void setIsPOCustomer(String isPOCustomer)
	{
		this.isPOCustomer = isPOCustomer;
	}

	public String getCustomerPo()
	{
		return customerPo;
	}

	public void setCustomerPo(String customerPo)
	{
		this.customerPo = customerPo;
	}

	public String getPaymentMethod()
	{
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod)
	{
		this.paymentMethod = paymentMethod;
	}
 

}
