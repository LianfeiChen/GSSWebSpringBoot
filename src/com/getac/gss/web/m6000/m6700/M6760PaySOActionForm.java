package com.getac.gss.web.m6000.m6700;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.mitac.struts.GSSActionForm;

@SuppressWarnings("serial")
public class M6760PaySOActionForm extends GSSActionForm
{
	
	//crom add 2017/09/26 08:43
	private String orderNumber;
	
	//${m6760PaySOActionForm.today}
	private Date today;
	//${m6760PaySOActionForm.itemList}
	private List<Map<String,Object>> itemList;
	//${m6760PaySOActionForm.subtotalFee}
	private String subtotalFee;
	//${m6760PaySOActionForm.freightFee}
	private String freightFee;
	//${m6760PaySOActionForm.tax}
	private String tax;
	//${m6760PaySOActionForm.totalFee}
	private String totalFee;
	//<html:hidden property="ggNumber" styleId="ggNumber" />
	private String ggNumber;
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
	public String getSubtotalFee()
	{
		return subtotalFee;
	}
	public void setSubtotalFee(String subtotalFee)
	{
		this.subtotalFee = subtotalFee;
	}
	public String getFreightFee()
	{
		return freightFee;
	}
	public void setFreightFee(String freightFee)
	{
		this.freightFee = freightFee;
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
	public String getGgNumber()
	{
		return ggNumber;
	}
	public void setGgNumber(String ggNumber)
	{
		this.ggNumber = ggNumber;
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

	
	//crom add 2017/09/26 08:43
	public String getOrderNumber() {
		return orderNumber;
	}
	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}
	
}
