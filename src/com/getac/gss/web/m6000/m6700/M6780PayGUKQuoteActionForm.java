package com.getac.gss.web.m6000.m6700;

import com.mitac.struts.GSSActionForm;

import java.util.Date;
import java.util.List;
import java.util.Map;

public class M6780PayGUKQuoteActionForm extends GSSActionForm
{
	
 
	
	//${m6780PayGUKQuoteActionForm.today}
	private Date today;
	//${m6780PayGUKQuoteActionForm.itemList}
	private List<Map<String,Object>> itemList;


	//${m6780PayGUKQuoteActionForm.tax}
	private String tax;
	//${m6780PayGUKQuoteActionForm.totalFee}
	private String totalFee;
	private String customerPo;
	
	private String paypalTransactionId;
    private String paymentMethod;

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    //service quote options
	private String quoteId;
	private Map<String,Object> quoteDetail;
	public Date getToday()
	{
		return today;
	}
	public void setToday(Date today)
	{
		this.today = today;
	}
	 
	public List<Map<String, Object>> getItemList()
	{
		return itemList;
	}
	public void setItemList(List<Map<String, Object>> itemList)
	{
		this.itemList = itemList;
	}

	public String getTax()
	{
		return tax;
	}
	public void setTax(String tax)
	{
		this.tax = tax;
	}
	public String getTotalFee()
	{
		return totalFee;
	}
	public void setTotalFee(String totalFee)
	{
		this.totalFee = totalFee;
	}
 
	public String getPaypalTransactionId()
	{
		return paypalTransactionId;
	}
	public void setPaypalTransactionId(String paypalTransactionId)
	{
		this.paypalTransactionId = paypalTransactionId;
	}
	public String getCustomerPo()
	{
		return customerPo;
	}
	public void setCustomerPo(String customerPo)
	{
		this.customerPo = customerPo;
	}
	public String getQuoteId()
	{
		return quoteId;
	}
	public void setQuoteId(String quoteId)
	{
		this.quoteId = quoteId;
	}
	public Map<String, Object> getQuoteDetail()
	{
		return quoteDetail;
	}
	public void setQuoteDetail(Map<String, Object> quoteDetail)
	{
		this.quoteDetail = quoteDetail;
	}


}
