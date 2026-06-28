package MSS.M7000.M7480;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

import javax.servlet.http.HttpServletRequest;

import java.util.Hashtable;
import java.util.Vector;

@SuppressWarnings("serial")
public class M7478ActionForm
	extends ActionForm
{
	private String sp_sale_order_id;
	private String[] sp_sale_order_line_id;
	private String sp_sale_ship_addr_id;
	private String customer_id;
	private String depot_id;
	private String po_number;
	private String poDate;
	private String pn;
	private String com_part_sys_id;
	private String sub;
	private String customerName;
	private String depotName;
	private String create_order_qty;
	private int shiped_qty;
	private Integer[] ordered_qty;
	private int new_order_qty;
	private int order_qty;
	private String currency_id;
	private String[] actualed_price;
	private String actual_price;
	private String refPrice;
	private String new_actual_price;
	private Vector<Hashtable<String,Object>> spApproveOrderList;
	private Vector<Hashtable<String,Object>> spApproveOrderDetailList;
	private String strRemark;


	private String strMessage;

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

	public void setSp_sale_ship_addr_id(String sp_sale_ship_addr_id)
	{
		this.sp_sale_ship_addr_id = sp_sale_ship_addr_id;
	}

	public void setSp_sale_order_line_id(String[] sp_sale_order_line_id)
	{
		this.sp_sale_order_line_id = sp_sale_order_line_id;
	}

	public void setSp_sale_order_id(String sp_sale_order_id)
	{
		this.sp_sale_order_id = sp_sale_order_id;
	}

	public void setPo_number(String po_number)
	{
		this.po_number = po_number;
	}

	public void setPn(String pn)
	{
		this.pn = pn;
	}

	public void setDepot_id(String depot_id)
	{
		this.depot_id = depot_id;
	}

	public void setCustomer_id(String customer_id)
	{
		this.customer_id = customer_id;
	}

	public String getSp_sale_ship_addr_id()
	{
		return sp_sale_ship_addr_id;
	}

	public String[] getSp_sale_order_line_id()
	{
		return sp_sale_order_line_id;
	}

	public String getSp_sale_order_id()
	{
		return sp_sale_order_id;
	}

	public String getPo_number()
	{
		return po_number;
	}

	public String getPn()
	{
		return pn;
	}

	public String getDepot_id()
	{
		return depot_id;
	}

	public String getCustomer_id()
	{
		return customer_id;
	}

	public void setDepotName(String depotName)
	{
		this.depotName = depotName;
	}

	public void setSpApproveOrderList(Vector<Hashtable<String,Object>> spApproveOrderList)
	{
		this.spApproveOrderList = spApproveOrderList;
	}

	public void setSpApproveOrderDetailList(Vector<Hashtable<String,Object>> spApproveOrderDetailList)
	{
		this.spApproveOrderDetailList = spApproveOrderDetailList;
	}

	public void setCreate_order_qty(String create_order_qty)
	{
		this.create_order_qty = create_order_qty;
	}

	public void setNew_order_qty(int new_order_qty)
	{
		this.new_order_qty = new_order_qty;
	}

	public void setOrder_qty(int order_qty)
	{
		this.order_qty = order_qty;
	}

	public void setShiped_qty(int shiped_qty)
	{
		this.shiped_qty = shiped_qty;
	}

	public void setOrdered_qty(Integer[] ordered_qty)
	{
		this.ordered_qty = ordered_qty;
	}

	public void setCurrency_id(String currency_id)
	{
		this.currency_id = currency_id;
	}

	public void setActualed_price(String[] actualed_price)
	{
		this.actualed_price = actualed_price;
	}

	public void setActual_price(String actual_price)
	{
		this.actual_price = actual_price;
	}

	public void setNew_actual_price(String new_actual_price)
	{
		this.new_actual_price = new_actual_price;
	}

	public void setRefPrice(String refPrice)
	{
		this.refPrice = refPrice;
	}

	public void setStrMessage(String strMessage)
	{
		this.strMessage = strMessage;
	}

	public void setStrRemark(String strRemark)
	{
		this.strRemark = strRemark;
	}

	public void setPoDate(String poDate)
	{
		this.poDate = poDate;
	}

	public String getDepotName()
	{
		return depotName;
	}

	public Vector<Hashtable<String,Object>> getSpApproveOrderList()
	{
		return spApproveOrderList;
	}

	public Vector<Hashtable<String,Object>> getSpApproveOrderDetailList()
	{
		return spApproveOrderDetailList;
	}

	public String getCreate_order_qty()
	{
		return create_order_qty;
	}

	public int getNew_order_qty()
	{
		return new_order_qty;
	}

	public int getOrder_qty()
	{
		return order_qty;
	}

	public int getShiped_qty()
	{
		return shiped_qty;
	}

	public Integer[] getOrdered_qty()
	{
		return ordered_qty;
	}

	public String getCurrency_id()
	{
		return currency_id;
	}

	public String[] getActualed_price()
	{
		return actualed_price;
	}

	public String getActual_price()
	{
		return actual_price;
	}

	public String getNew_actual_price()
	{
		return new_actual_price;
	}

	public String getRefPrice()
	{
		return refPrice;
	}

	public String getStrMessage()
	{
		return strMessage;
	}

	public String getStrRemark()
	{
		return strRemark;
	}

	public String getPoDate()
	{
		return poDate;
	}

	public ActionErrors validate(ActionMapping actionMapping, HttpServletRequest httpServletRequest)
	{ /** @todo: finish this method, this is just the skeleton.*/
		return null;
	}

	public void reset(ActionMapping actionMapping, HttpServletRequest servletRequest)
	{
	}
}
