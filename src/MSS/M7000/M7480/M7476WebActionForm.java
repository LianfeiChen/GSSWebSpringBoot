package MSS.M7000.M7480;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

import javax.servlet.http.HttpServletRequest;

import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.ArrayList;

@SuppressWarnings("serial")
public class M7476WebActionForm
	extends ActionForm
{
	private String sp_sale_order_id;
	private String sp_sale_order_line_id;
	private String sp_sale_ship_addr_id;
	private String customer_id;
	private String depot_id;
	private String depot_id_temp;
	private String pn;
	private String sn;
	private String partDesc;
	private String sp_pn;
	private String sp_part_id;
	private String vat;
	private String subtotal;
	private String totalAmount;
	private String deliveryFee;
	private String com_part_sys_id;
	private int order_qty;
	private int ship_qty;
	private String sub;
	private String customerName;
	private String depotName;
	private String billCompany;
	private String billContactName;
	private String billContactTel;
	private String billCity;
	private String billTown;
	private String billCounty;
	private String billPostcode;
	private String billAddress1;
	private String billAddress2;
	private String billCountry;
	private String billEmail;
	private  ArrayList<String> shipCountryLabels;
	private  ArrayList<String> shipCountryValues;
	private String shipEmail;
	private String shipCountry;
	private String shipCompany;
	private String shipContactName;
	private String shipContactTel;
	private String shipCity;
	private String shipTown;
	private String shipCounty;
	private String shipPostcode;
	private String shipAddress1;
	private String shipAddress2;
	private String shipAddrId;
	private String partPrice;
	private String stockQty;
	private String currencyName;
	private String vatRate;
	private String actual_price;
	private String strMessage;
	private String strRemark;
	private String discountRate;
	private Integer[] ordered_qty;
	private Integer[] ordered_qty_pn;
	private String[] actualed_price;
	private int order_qty_m;
	private String actual_price_m;
	private String poDate;
	private String po_number;
	private String spSaleOrderStatus;


	private String categorySysId;
	private  ArrayList<String> categoryLabels;
	private  ArrayList<String> categoryValues;

	private String unit_pn;
	private String categorySysId_pn;
 

	private String modelSysId;
	private String modelName;
	private  ArrayList<String> modelLabels;
	private  ArrayList<String> modelValues;

	private String itemQty;
	private String qty;

	//getter and setter of partList
	private Vector<Hashtable<String,Object>> spPartList;
	private Vector<Hashtable<String,Object>> spOrderHisList;

	//getter and setter of OrderList
	private String totalPrice;
	private String radDeliveryOption;
	private List<Map<String,Object>> deliveryOptionList;
	
	public String getTotalPrice()
	{
		return totalPrice;
	}

	public void setTotalPrice(String totalPrice)
	{
		this.totalPrice = totalPrice;
	}

		private Vector<Hashtable<String,Object>> spOrderList;
	public void setSpOrderList(Vector<Hashtable<String,Object>> spOrderList)
	{
		this.spOrderList = spOrderList;
	}

	public Vector<Hashtable<String,Object>> getSpOrderList()
	{
		return spOrderList;
	}

	public String getSub()
	{
		return sub;
	}

	public void setSub(String sub)
	{
		this.sub = sub;
	}

	public String getCom_part_sys_id()
	{
		return com_part_sys_id;
	}

	public void setCom_part_sys_id(String com_part_sys_id)
	{
		this.com_part_sys_id = com_part_sys_id;
	}

	public String getCustomerName()
	{
		return customerName;
	}

	public void setCustomerName(String customerName)
	{
		this.customerName = customerName;
	}

	private Vector<Hashtable<String,Object>> spTotalOrderList;

	//getter and setter of rmaList
	private Vector<Hashtable<String,Object>> rmaList;
	public void setRmaList(Vector<Hashtable<String,Object>> rmaList)
	{
		this.rmaList = rmaList;
	}

	public void setSp_sale_ship_addr_id(String sp_sale_ship_addr_id)
	{
		this.sp_sale_ship_addr_id = sp_sale_ship_addr_id;
	}

	public void setSp_sale_order_line_id(String sp_sale_order_line_id)
	{
		this.sp_sale_order_line_id = sp_sale_order_line_id;
	}

	public void setSp_sale_order_id(String sp_sale_order_id)
	{
		this.sp_sale_order_id = sp_sale_order_id;
	}

	public void setShip_qty(int ship_qty)
	{
		this.ship_qty = ship_qty;
	}

	public void setPn(String pn)
	{
		this.pn = pn;
	}

	public void setOrder_qty(int order_qty)
	{
		this.order_qty = order_qty;
	}

	public void setDepot_id(String depot_id)
	{
		this.depot_id = depot_id;
	}

	public void setCustomer_id(String customer_id)
	{
		this.customer_id = customer_id;
	}

	public Vector<Hashtable<String,Object>> getRmaList()
	{
		return rmaList;
	}

	public String getSp_sale_ship_addr_id()
	{
		return sp_sale_ship_addr_id;
	}

	public String getSp_sale_order_line_id()
	{
		return sp_sale_order_line_id;
	}

	public String getSp_sale_order_id()
	{
		return sp_sale_order_id;
	}

	public int getShip_qty()
	{
		return ship_qty;
	}

	public String getPn()
	{
		return pn;
	}

	public int getOrder_qty()
	{
		return order_qty;
	}

	public String getDepot_id()
	{
		return depot_id;
	}

	public String getCustomer_id()
	{
		return customer_id;
	}

//getter and setter of customerLabels
	private  ArrayList<String> customerLabels;

	public void setCustomerLabels( ArrayList<String> customerLabels)
	{
		this.customerLabels = customerLabels;
	}

	public  ArrayList<String> getCustomerLabels()
	{
		return customerLabels;
	}

//getter and setter of customerValues
	private  ArrayList<String> customerValues;

	public void setCustomerValues( ArrayList<String> customerValues)
	{
		this.customerValues = customerValues;
	}

	public  ArrayList<String> getCustomerValues()
	{
		return customerValues;
	}

	//getter and setter of depotLabels
	private  ArrayList<String> depotLabels;

	public void setDepotLabels( ArrayList<String> depotLabels)
	{
		this.depotLabels = depotLabels;
	}

	public  ArrayList<String> getDepotLabels()
	{
		return depotLabels;
	}

//getter and setter of depotValues
	private  ArrayList<String> depotValues;

	public void setDepotValues( ArrayList<String> depotValues)
	{
		this.depotValues = depotValues;
	}

	public void setShipTown(String shipTown)
	{
		this.shipTown = shipTown;
	}

	public void setShipPostcode(String shipPostcode)
	{
		this.shipPostcode = shipPostcode;
	}

	public void setShipCounty(String shipCounty)
	{
		this.shipCounty = shipCounty;
	}

	public void setShipCountryValues( ArrayList<String> shipCountryValues)
	{
		this.shipCountryValues = shipCountryValues;
	}

	public void setShipCountryLabels( ArrayList<String> shipCountryLabels)
	{
		this.shipCountryLabels = shipCountryLabels;
	}

	public void setShipCountry(String shipCountry)
	{
		this.shipCountry = shipCountry;
	}

	public void setShipContactName(String shipContactName)
	{
		this.shipContactName = shipContactName;
	}

	public void setShipCompany(String shipCompany)
	{
		this.shipCompany = shipCompany;
	}

	public void setShipCity(String shipCity)
	{
		this.shipCity = shipCity;
	}

	public void setShipAddress2(String shipAddress2)
	{
		this.shipAddress2 = shipAddress2;
	}

	public void setShipAddress1(String shipAddress1)
	{
		this.shipAddress1 = shipAddress1;
	}

	public void setBillTown(String billTown)
	{
		this.billTown = billTown;
	}

	public void setBillPostcode(String billPostcode)
	{
		this.billPostcode = billPostcode;
	}

	public void setBillCounty(String billCounty)
	{
		this.billCounty = billCounty;
	}

	public void setBillCountry(String billCountry)
	{
		this.billCountry = billCountry;
	}

	public void setBillContactName(String billContactName)
	{
		this.billContactName = billContactName;
	}

	public void setBillCompany(String billCompany)
	{
		this.billCompany = billCompany;
	}

	public void setBillCity(String billCity)
	{
		this.billCity = billCity;
	}

	public void setBillAddress2(String billAddress2)
	{
		this.billAddress2 = billAddress2;
	}

	public void setBillAddress1(String billAddress1)
	{
		this.billAddress1 = billAddress1;
	}

	public void setVat(String vat)
	{
		this.vat = vat;
	}

	public void setTotalAmount(String totalAmount)
	{
		this.totalAmount = totalAmount;
	}

	public void setSubtotal(String subtotal)
	{
		this.subtotal = subtotal;
	}

	public void setDepotName(String depotName)
	{
		this.depotName = depotName;
	}

	public void setPartPrice(String partPrice)
	{
		this.partPrice = partPrice;
	}

	public void setSpTotalOrderList(Vector<Hashtable<String,Object>> spTotalOrderList)
	{
		this.spTotalOrderList = spTotalOrderList;
	}

	public void setStockQty(String stockQty)
	{
		this.stockQty = stockQty;
	}

	public void setShipContactTel(String shipContactTel)
	{
		this.shipContactTel = shipContactTel;
	}

	public void setBillContactTel(String billContactTel)
	{
		this.billContactTel = billContactTel;
	}

	public void setDepot_id_temp(String depot_id_temp)
	{
		this.depot_id_temp = depot_id_temp;
	}

 

	public void setVatRate(String vatRate)
	{
		this.vatRate = vatRate;
	}


	public void setShipAddrId(String shipAddrId)
	{
		this.shipAddrId = shipAddrId;
	}

	public void setActual_price(String actual_price)
	{
		this.actual_price = actual_price;
	}

	public void setStrMessage(String strMessage)
	{
		this.strMessage = strMessage;
	}

	public void setStrRemark(String strRemark)
	{
		this.strRemark = strRemark;
	}

	public void setDiscountRate(String discountRate)
	{
		this.discountRate = discountRate;
	}

	public void setOrdered_qty(Integer[] ordered_qty)
	{
		this.ordered_qty = ordered_qty;
	}

	public void setActualed_price(String[] actualed_price)
	{
		this.actualed_price = actualed_price;
	}

	public void setOrder_qty_m(int order_qty_m)
	{
		this.order_qty_m = order_qty_m;
	}

	public void setActual_price_m(String actual_price_m)
	{
		this.actual_price_m = actual_price_m;
	}

	public void setShipEmail(String shipEmail)
	{
		this.shipEmail = shipEmail;
	}

	public void setBillEmail(String billEmail)
	{
		this.billEmail = billEmail;
	}

	public void setCategoryValues( ArrayList<String> categoryValues)
	{
		this.categoryValues = categoryValues;
	}

	public void setCategoryLabels( ArrayList<String> categoryLabels)
	{
		this.categoryLabels = categoryLabels;
	}

	public void setSp_pn(String sp_pn)
	{
		this.sp_pn = sp_pn;
	}

	public void setSp_part_id(String sp_part_id)
	{
		this.sp_part_id = sp_part_id;
	}

	public void setSn(String sn)
	{
		this.sn = sn;
	}

	public void setPartDesc(String partDesc)
	{
		this.partDesc = partDesc;
	}

	public void setModelValues( ArrayList<String> modelValues)
	{
		this.modelValues = modelValues;
	}

	public void setModelSysId(String modelSysId)
	{
		this.modelSysId = modelSysId;
	}

	public void setModelLabels( ArrayList<String> modelLabels)
	{
		this.modelLabels = modelLabels;
	}

	public void setCategorySysId(String categorySysId)
	{
		this.categorySysId = categorySysId;
	}

	public void setQty(String qty)
	{
		this.qty = qty;
	}

	public void setItemQty(String itemQty)
	{
		this.itemQty = itemQty;
	}

	public void setModelName(String modelName)
	{
		this.modelName = modelName;
	}

	public void setSpPartList(Vector<Hashtable<String,Object>> spPartList)
	{
		this.spPartList = spPartList;
	}

	public void setSpOrderHisList(Vector<Hashtable<String,Object>> spOrderHisList)
	{
		this.spOrderHisList = spOrderHisList;
	}

	public void setOrdered_qty_pn(Integer[] ordered_qty_pn)
	{
		this.ordered_qty_pn = ordered_qty_pn;
	}

	public void setUnit_pn(String unit_pn)
	{
		this.unit_pn = unit_pn;
	}

 

	public void setCategorySysId_pn(String categorySysId_pn)
	{
		this.categorySysId_pn = categorySysId_pn;
	}

 

	public void setSpSaleOrderStatus(String spSaleOrderStatus)
	{
		this.spSaleOrderStatus = spSaleOrderStatus;
	}

	public void setPo_number(String po_number)
	{
		this.po_number = po_number;
	}

	public void setPoDate(String poDate)
	{
		this.poDate = poDate;
	}

	public  ArrayList<String> getDepotValues()
	{
		return depotValues;
	}

	public String getShipTown()
	{
		return shipTown;
	}

	public String getShipPostcode()
	{
		return shipPostcode;
	}

	public String getShipCounty()
	{
		return shipCounty;
	}

	public  ArrayList<String> getShipCountryValues()
	{
		return shipCountryValues;
	}

	public  ArrayList<String> getShipCountryLabels()
	{
		return shipCountryLabels;
	}

	public String getShipCountry()
	{
		return shipCountry;
	}

	public String getShipContactName()
	{
		return shipContactName;
	}

	public String getShipCompany()
	{
		return shipCompany;
	}

	public String getShipCity()
	{
		return shipCity;
	}

	public String getShipAddress2()
	{
		return shipAddress2;
	}

	public String getShipAddress1()
	{
		return shipAddress1;
	}

	public String getBillTown()
	{
		return billTown;
	}

	public String getBillPostcode()
	{
		return billPostcode;
	}

	public String getBillCounty()
	{
		return billCounty;
	}

	public String getBillCountry()
	{
		return billCountry;
	}

	public String getBillContactName()
	{
		return billContactName;
	}

	public String getBillCompany()
	{
		return billCompany;
	}

	public String getBillCity()
	{
		return billCity;
	}

	public String getBillAddress2()
	{
		return billAddress2;
	}

	public String getBillAddress1()
	{
		return billAddress1;
	}

	public String getVat()
	{
		return vat;
	}

	public String getTotalAmount()
	{
		return totalAmount;
	}

	public String getSubtotal()
	{
		return subtotal;
	}

	public String getDepotName()
	{
		return depotName;
	}

	public String getPartPrice()
	{
		return partPrice;
	}

	public Vector<Hashtable<String,Object>> getSpTotalOrderList()
	{
		return spTotalOrderList;
	}

	public String getStockQty()
	{
		return stockQty;
	}

	public String getShipContactTel()
	{
		return shipContactTel;
	}

	public String getBillContactTel()
	{
		return billContactTel;
	}

	public String getDepot_id_temp()
	{
		return depot_id_temp;
	}

 
	public String getVatRate()
	{
		return vatRate;
	}

	public String getShipAddrId()
	{
		return shipAddrId;
	}

	public String getActual_price()
	{
		return actual_price;
	}

	public String getStrMessage()
	{
		return strMessage;
	}

	public String getStrRemark()
	{
		return strRemark;
	}

	public String getDiscountRate()
	{
		return discountRate;
	}

	public Integer[] getOrdered_qty()
	{
		return ordered_qty;
	}

	public String[] getActualed_price()
	{
		return actualed_price;
	}

	public int getOrder_qty_m()
	{
		return order_qty_m;
	}

	public String getActual_price_m()
	{
		return actual_price_m;
	}

	public String getShipEmail()
	{
		return shipEmail;
	}

	public String getBillEmail()
	{
		return billEmail;
	}

	public  ArrayList<String> getCategoryValues()
	{
		return categoryValues;
	}

	public  ArrayList<String> getCategoryLabels()
	{
		return categoryLabels;
	}

	public String getSp_pn()
	{
		return sp_pn;
	}

	public String getSp_part_id()
	{
		return sp_part_id;
	}

	public String getSn()
	{
		return sn;
	}

	public String getPartDesc()
	{
		return partDesc;
	}

	public  ArrayList<String> getModelValues()
	{
		return modelValues;
	}

	public String getModelSysId()
	{
		return modelSysId;
	}

	public  ArrayList<String> getModelLabels()
	{
		return modelLabels;
	}

	public String getCategorySysId()
	{
		return categorySysId;
	}

	public String getQty()
	{
		return qty;
	}

	public String getItemQty()
	{
		return itemQty;
	}

	public String getModelName()
	{
		return modelName;
	}

	public Vector<Hashtable<String,Object>> getSpPartList()
	{
		return spPartList;
	}

	public Vector<Hashtable<String,Object>> getSpOrderHisList()
	{
		return spOrderHisList;
	}

	public Integer[] getOrdered_qty_pn()
	{
		return ordered_qty_pn;
	}

	public String getUnit_pn()
	{
		return unit_pn;
	}
 

	public String getCategorySysId_pn()
	{
		return categorySysId_pn;
	}

 

	public String getSpSaleOrderStatus()
	{
		return spSaleOrderStatus;
	}

	public String getPo_number()
	{
		return po_number;
	}

	public String getPoDate()
	{
		return poDate;
	}

	public ActionErrors validate(ActionMapping actionMapping, HttpServletRequest httpServletRequest)
	{
	/** @todo: finish this method, this is just the skeleton.*/
		return null;
	}

	public void reset(ActionMapping actionMapping, HttpServletRequest servletRequest)
	{
	}

	public String getCurrencyName()
	{
		return currencyName;
	}

	public void setCurrencyName(String currencyName)
	{
		this.currencyName = currencyName;
	}



	public List<Map<String, Object>> getDeliveryOptionList()
	{
		return deliveryOptionList;
	}

	public void setDeliveryOptionList(List<Map<String, Object>> deliveryOptionList)
	{
		this.deliveryOptionList = deliveryOptionList;
	}

	public String getRadDeliveryOption()
	{
		return radDeliveryOption;
	}

	public void setRadDeliveryOption(String radDeliveryOption)
	{
		this.radDeliveryOption = radDeliveryOption;
	}

	public String getDeliveryFee()
	{
		return deliveryFee;
	}

	public void setDeliveryFee(String deliveryFee)
	{
		this.deliveryFee = deliveryFee;
	}


}
