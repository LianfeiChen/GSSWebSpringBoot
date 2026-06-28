package MSS.M7000.M7480;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;
import javax.servlet.http.HttpServletRequest;
import java.util.Vector;
import java.util.ArrayList;
import java.util.*;

@SuppressWarnings("serial")
public class M7490ActionForm
	extends ActionForm
{
	private String sp_sale_order_id;
	private String sp_sale_ship_id;
	private String pn;
	private String sub;
	private String customerName;
	private String customerId;
	private String depotName;
	private Vector<Hashtable<String,Object>> spOrderList;
	private String fromDate;
	private String toDate;
	private String dateType;
	private String order_id;
	private String customer_po;

	private String depot_id;
	private List<String> depotValues;
	private List<String> depotLabels;
	private String country;
	private ArrayList<String> countryValues;
	private ArrayList<String> countryLabels;

	private String orderStatus;
	private ArrayList<String> orderStatusValues;
	private ArrayList<String> orderStatusLabels;

	private Hashtable<String,Object> spOrderInfo;
	private Vector<Hashtable<String,Object>> spOrderDetail;
	private Vector<Hashtable<String,Object>> spOrderShipment;
	private Vector<Hashtable<String,Object>> spOrderDeliveryNote;


	public String getSub()
	{
		return sub;
	}

	public void setSub(String sub)
	{
		this.sub = sub;
	}

	public String getCustomerName()
	{
		return customerName;
	}

	public void setCustomerName(String customerName)
	{
		this.customerName = customerName;
	}

	public void setSp_sale_order_id(String sp_sale_order_id)
	{
		this.sp_sale_order_id = sp_sale_order_id;
	}

	public void setPn(String pn)
	{
		this.pn = pn;
	}

	public void setDepot_id(String depot_id)
	{
		this.depot_id = depot_id;
	}

	public String getSp_sale_order_id()
	{
		return sp_sale_order_id;
	}

	public String getPn()
	{
		return pn;
	}

	public String getDepot_id()
	{
		return depot_id;
	}

	public void setDepotValues(List<String> depotValues)
	{
		this.depotValues = depotValues;
	}

	public void setDepotLabels(List<String> depotLabels)
	{
		this.depotLabels = depotLabels;
	}

	public void setToDate(String toDate)
	{
		this.toDate = toDate;
	}

	public void setSpOrderList(Vector<Hashtable<String,Object>> spOrderList)
	{
		this.spOrderList  = spOrderList;
	}

	public void setFromDate(String fromDate)
	{
		this.fromDate = fromDate;
	}

	public void setDepotName(String depotName)
	{
		this.depotName = depotName;
	}

	public void setCountryValues(ArrayList<String> countryValues)
	{
		this.countryValues = countryValues;
	}

	public void setCountryLabels(ArrayList<String> countryLabels)
	{
		this.countryLabels = countryLabels;
	}

	public void setCountry(String country)
	{
		this.country = country;
	}

	public void setDateType(String dateType)
	{
		this.dateType = dateType;
	}

	public void setSpOrderDetail(Vector<Hashtable<String,Object>> spOrderDetail)
	{
		this.spOrderDetail = spOrderDetail;
	}

	public void setSpOrderShipment(Vector<Hashtable<String,Object>> spOrderShipment)
	{
		this.spOrderShipment = spOrderShipment;
	}

	public void setSpOrderInfo(Hashtable<String,Object> spOrderInfo)
	{
		this.spOrderInfo = spOrderInfo;
	}

	public void setSp_sale_ship_id(String sp_sale_ship_id)
	{
		this.sp_sale_ship_id = sp_sale_ship_id;
	}

	public void setOrderStatusValues(ArrayList<String> orderStatusValues)
	{
		this.orderStatusValues = orderStatusValues;
	}

	public void setOrderStatusLabels(ArrayList<String> orderStatusLabels)
	{
		this.orderStatusLabels = orderStatusLabels;
	}

	public void setOrderStatus(String orderStatus)
	{
		this.orderStatus = orderStatus;
	}

	public void setCustomerId(String customerId)
	{
		this.customerId = customerId;
	}

	public void setOrder_id(String order_id)
	{
		this.order_id = order_id;
	}

	public void setCustomer_po(String customer_po)
	{
		this.customer_po = customer_po;
	}

	public void setSpOrderDeliveryNote(Vector<Hashtable<String,Object>> spOrderDeliveryNote)
	{
		this.spOrderDeliveryNote = spOrderDeliveryNote;
	}

	public List<String> getDepotValues()
	{
		return depotValues;
	}

	public List<String> getDepotLabels()
	{
		return depotLabels;
	}

	public String getToDate()
	{
		return toDate;
	}

	public Vector<Hashtable<String,Object>> getSpOrderList()
	{
		return spOrderList;
	}

	public String getFromDate()
	{
		return fromDate;
	}

	public String getDepotName()
	{
		return depotName;
	}

	public ArrayList<String> getCountryValues()
	{
		return countryValues;
	}

	public ArrayList<String> getCountryLabels()
	{
		return countryLabels;
	}

	public String getCountry()
	{
		return country;
	}

	public String getDateType()
	{
		return dateType;
	}

	public Vector<Hashtable<String,Object>> getSpOrderDetail()
	{
		return spOrderDetail;
	}

	public Vector<Hashtable<String,Object>> getSpOrderShipment()
	{
		return spOrderShipment;
	}

	public Hashtable<String,Object> getSpOrderInfo()
	{
		return spOrderInfo;
	}

	public String getSp_sale_ship_id()
	{
		return sp_sale_ship_id;
	}

	public ArrayList<String> getOrderStatusValues()
	{
		return orderStatusValues;
	}

	public ArrayList<String> getOrderStatusLabels()
	{
		return orderStatusLabels;
	}

	public String getOrderStatus()
	{
		return orderStatus;
	}

	public String getCustomerId()
	{
		return customerId;
	}

	public String getOrder_id()
	{
		return order_id;
	}

	public String getCustomer_po()
	{
		return customer_po;
	}

	public Vector<Hashtable<String,Object>> getSpOrderDeliveryNote()
	{
		return spOrderDeliveryNote;
	}

	public ActionErrors validate(ActionMapping actionMapping, HttpServletRequest httpServletRequest)
	{
	/** @todo: finish this method, this is just the skeleton.*/
		return null;
	}

	public void reset(ActionMapping actionMapping, HttpServletRequest servletRequest)
	{
	}
}
