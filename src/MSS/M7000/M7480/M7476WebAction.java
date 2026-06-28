package MSS.M7000.M7480;

import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionForm;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.ActionForward;
import com.mitac.db.DBBean;
import javax.servlet.http.HttpSession;
import java.util.Vector;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import com.mitac.struts.MSSAction;
import com.mitac.utils.ListTool;
import com.mitac.utils.NullTranslator;

import java.util.ArrayList;
import MSS.Query.InitFormUtilBean;
import org.json.JSONObject;

public class M7476WebAction
	extends MSSAction
{
	public ActionForward processAction(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response, DBBean db) throws Exception
	{

		HttpSession session = request.getSession(true);
		String empSysId = (String) session.getAttribute("emp_sys_id");
		String com_id = (String) session.getAttribute("com_sys_id");
		M7476WebActionForm m7476Form = (M7476WebActionForm) form;
		String sub = NullTranslator.avoidNull(m7476Form.getSub());
		String nextPage = "M7476";

		M7476WebBean oBean = new M7476WebBean(m7476Form, empSysId,com_id);
		//view is used for auto email
		if (sub.equals("viewDetail"))
		{
			if (request.getParameter("noPricePN") != null && request.getParameter("noPricePN").equals("Y"))
			{
				//direct to no price page
				Vector<Hashtable<String, Object>> pnList = oBean.getNoPricePnList(db);
				m7476Form.setSpPartList(pnList);
				nextPage = "M7476NoPricePnList";
				return mapping.findForward(nextPage);

			}
			Vector<Hashtable<String, Object>> spOrderList = oBean.getAllSpOrderListByOrderId(db);
			m7476Form.setSpOrderList(spOrderList);

			nextPage = "M7476SPOrderPnList";
			return mapping.findForward(nextPage);
		}


		Vector<Hashtable<String,Object>> empInfo = null;
		if (empSysId == null)
		{
			empInfo = oBean.getEmpIdByComId(db, com_id);
			oBean.setEmpSysId((empInfo.get(0)).get("EMP_SYS_ID").toString());
		}

		InitFormUtilBean initBean = new InitFormUtilBean();
		m7476Form.setStrMessage("");


		if (sub.equals("WEBSHOW"))
		{
			//show the main frameset
//			Vector<Hashtable<String,Object>> depotList = oBean.getDepotList(db, com_id);
//
//			if (depotList != null)
//			{
//				m7476Form.setDepot_id( (String) (  depotList.get(0)).get("ORG_ID"));
//				m7476Form.setDepotName( (String) (  depotList.get(0)).get("ORG_ENG_NAME"));
//				m7476Form.setVatRate( (  depotList.get(0)).get("VAT_RATE").toString());
//
//				m7476Form.setCustomer_id(com_id);
//			}
		}
		else if (sub.equals("doEntryWeb"))
		{
			//show the right middle frame to search pn
			Vector<Hashtable<String,Object>> depotList = oBean.getDepotList(db,com_id);

			if(depotList != null){
				m7476Form.setDepot_id( (String) (  depotList.get(0)).get("ORG_ID"));
				m7476Form.setDepotName( (String) (  depotList.get(0)).get("ORG_ENG_NAME"));
				m7476Form.setVatRate( (  depotList.get(0)).get("VAT_RATE").toString());
				m7476Form.setCustomer_id(com_id);
				Vector<Hashtable<String,Object>> spOrderList = oBean.getSpOrderInfoByCustomerId(db, com_id);
				if(spOrderList!=null){
					m7476Form.setSp_sale_order_id( (  spOrderList.get(0)).get("SP_SALE_ORDER_ID").toString());
					m7476Form.setItemQty( (  spOrderList.get(0)).get("ITEM_QTY").toString());
					m7476Form.setQty( (  spOrderList.get(0)).get("ORDER_QTY").toString());
				}else{
	
	//				m7476Form.setSp_sale_order_id(oBean.addSPOrderMain(db));
					m7476Form.setItemQty( "0");
					m7476Form.setQty( "0");
				}
			}
			ArrayList<String> valueList = new ArrayList<String>();
			ArrayList<String> labelList = new ArrayList<String>();
			//init category select list
			List<Map<String,Object>> list = oBean.getAllCategory(com_id, db);
			valueList = (ArrayList<String>) ListTool.getList(list, "PM_PART_CATEGORY_SYS_ID");
			labelList = (ArrayList<String>) ListTool.getList(list, "PM_PART_CATEGORY_NAME");
			valueList.add(0,"");
			labelList.add(0,"===Select===");
			
			//initBean.setCategoryList(valueList, labelList, db,true);
			m7476Form.setCategoryLabels(labelList);
			m7476Form.setCategoryValues(valueList);
//init model select list
			valueList = new ArrayList<String>();
			labelList = new ArrayList<String>();
			valueList.add("");
			labelList.add("===Select===");

			initBean.setRuggedModelList(valueList, labelList, db);
			m7476Form.setModelLabels(labelList);
			m7476Form.setModelValues(valueList);
			nextPage = "M7476SearchPN";
		}
		else if (sub.equals("qtyWeb"))
		{
			//show the right top frame to show qty and total price
			Vector<Hashtable<String,Object>> spOrderList = oBean.getSpOrderInfoByCustomerId(db, com_id);
				if (spOrderList != null)
				{
					m7476Form.setItemQty( (  spOrderList.get(0)).get("ITEM_QTY").toString());
					m7476Form.setQty( (  spOrderList.get(0)).get("ORDER_QTY").toString());
					m7476Form.setTotalPrice( (  spOrderList.get(0)).get("PRICE").toString());
				}
				else
				{

					m7476Form.setItemQty("0");
					m7476Form.setQty("0");
					m7476Form.setTotalPrice("0");
				}
			nextPage = "M7476OrderQty";
		}
		else if (sub.equals("doSearchHisList")){
			//show the right bottom frame to show recent 10 parts
			m7476Form.setSpOrderHisList(oBean.getSpOrderHisList(db,com_id));
			nextPage = "M7476SPQuoteHisList";
		}
		else if (sub.equals("doSearchByPnWEB")){
			//action submit by right middle search frame to search by sp PN
			//show in left frame
			oBean.initWeb(db,com_id);
			m7476Form.setSpPartList(oBean.getSystemPnByPn(db,m7476Form.getPn(),m7476Form.getCustomer_id()));

			Vector<Hashtable<String,Object>> spOrderList = oBean.getSpOrderListByOrderId(db);
			m7476Form.setSpOrderList(spOrderList);

			oBean.setShipAddrInfo(db);
			nextPage = "M7476SPQuoteList";
		}
		else if (sub.equals("doSearchBySnWEB")){
			//action submit by right middle search frame to search by sytem sn
			//show in left frame
			oBean.initWeb(db,com_id);
			m7476Form.setSpPartList(oBean.getSystemPnBySn(db,m7476Form.getSn(),m7476Form.getCategorySysId(),m7476Form.getCustomer_id()));

			Vector<Hashtable<String,Object>> spOrderList = oBean.getSpOrderListByOrderId(db);
			m7476Form.setSpOrderList(spOrderList);

			oBean.setShipAddrInfo(db);
			nextPage = "M7476SPQuoteList";
		}
		else if (sub.equals("doSearchByUnitPnWEB")){
			//action submit by right middle search frame to search by system PN
			//show in left frame
			oBean.initWeb(db,com_id);
			m7476Form.setSpPartList(oBean.getSystemPnByUnitPn(db,m7476Form.getUnit_pn(),m7476Form.getCategorySysId_pn(),m7476Form.getCustomer_id()));

			Vector<Hashtable<String,Object>> spOrderList = oBean.getSpOrderListByOrderId(db);
			m7476Form.setSpOrderList(spOrderList);

			oBean.setShipAddrInfo(db);
			nextPage = "M7476SPQuoteList";
		}
		else if (sub.equals("doSearchByTopPn"))
		{
			//user click on "Add" at the right bottom frame (history frame)
			//show in left frame
			oBean.initWeb(db,com_id);

			m7476Form.setSpPartList(oBean.getSystemPnByPn(db, m7476Form.getPn(), com_id));

			if(!m7476Form.getPn().equals("")&&oBean.checkRepeatPnByOrderIdPN(db)){
				m7476Form.setStrMessage("Repeat PN, plese check it!");
				request.setAttribute("message",
												"<font color=red size=+1>Repeat PN ["+m7476Form.getPn()+"] , plese check it! </font>");
				nextPage = "errormsg";

				return mapping.findForward(nextPage);
			}
			Vector<Hashtable<String,Object>> getSpOrderByCusotmer = oBean.getSpOrderInfoByCustomerId(db,com_id);
			if(getSpOrderByCusotmer!=null){
				m7476Form.setSp_sale_order_id( (  getSpOrderByCusotmer.get(0)).get("SP_SALE_ORDER_ID").toString());
			}
			else{
				m7476Form.setStrMessage("No Sp Order,please check it!");
				request.setAttribute("message",
												"<font color=red size=+1>No Sp Order , plese check it! </font>");
				nextPage = "errormsg";

				return mapping.findForward(nextPage);
			}
			oBean.setShipAddrInfo(db);
			nextPage = "M7476SPQuoteList";
		}

		/*else if (sub.equals("doAddWeb")){
			if(!m7476Form.getCom_part_sys_id().equals("")&&oBean.checkRepeatPnByOrderIdPN(db)){
				m7476Form.setStrMessage("Repeat PN, plese check it!");
				request.setAttribute("message",
												"<font color=red size=+1>Repeat PN ["+m7476Form.getPn()+"] , plese check it! </font>");
				nextPage = "errormsg";

				return mapping.findForward(nextPage);
			}
			Vector<Hashtable<String,Object>> getSpOrderByCusotmer = oBean.getSpOrderInfoByCustomerId(db,com_id);
			if(getSpOrderByCusotmer!=null){
				m7476Form.setSp_sale_order_id( (  getSpOrderByCusotmer.get(0)).get("SP_SALE_ORDER_ID").toString());
			}
			else{
				m7476Form.setStrMessage("No Sp Order,please check it!");
				request.setAttribute("message",
												"<font color=red size=+1>No Sp Order , plese check it! </font>");
				nextPage = "errormsg";

				return mapping.findForward(nextPage);
			}


			m7476Form.setSp_sale_order_id(oBean.addSPOrder(db));

			Vector<Hashtable<String,Object>> spOrderList = oBean.getSpOrderListByOrderId(db);
			m7476Form.setSpOrderList(spOrderList);

			oBean.setShipAddrInfo(db);
			nextPage = "M7476SPQuoteList";
		}
		else if (sub.equals("doUpdateWeb"))
		{
			oBean.modifySPOrderLine(db);

			Vector<Hashtable<String,Object>> spOrderList = oBean.getSpOrderListByOrderId(db);
			String spLineId = (spOrderList.get(0)).get("SP_SALE_ORDER_LINE_ID").toString();
			if(spLineId.equals(""))
				m7476Form.setDisabled("true");
			else{
				m7476Form.setSpOrderList(spOrderList);
				m7476Form.setDisabled("false");
			}

			oBean.setShipAddrInfo(db);
			nextPage = "M7476SPQuoteList";
		}
		else if (sub.equals("doRemoveWeb"))
		{
			oBean.removeSPOrder(db);

			Vector<Hashtable<String,Object>> spOrderList = oBean.getSpOrderListByOrderId(db);
			String spLineId = (spOrderList.get(0)).get("SP_SALE_ORDER_LINE_ID").toString();
			if(spLineId.equals(""))
				m7476Form.setDisabled("true");
			else{
				m7476Form.setSpOrderList(spOrderList);
				m7476Form.setDisabled("false");
			}

			oBean.setShipAddrInfo(db);
			nextPage = "M7476SPQuoteList";
		}
		else if (sub.equals("doCompleteQuote"))
		{			//get country
			Vector<Hashtable<String,Object>> shipAddrInfo = oBean.getSpOrderAddrInfo(db, "7");
			Vector<Hashtable<String,Object>> billAddrInfo = oBean.getSpOrderAddrInfo(db, "8");
			if (shipAddrInfo != null && billAddrInfo != null)
			{
				oBean.setSpOrderAddr(shipAddrInfo, billAddrInfo);
			}

			Vector<Hashtable<String,Object>> spOrderVat = oBean.getSpOrderVat(db);
			String vat_rate = "";
			String tpmCountry ="";
			if(spOrderVat!=null){
				vat_rate =  (  spOrderVat.get(0)).get("VAT_RATE").toString();
				tpmCountry = (  spOrderVat.get(0)).get("AREA_EN_NAME").toString();
				if(!tpmCountry.equals(m7476Form.getShipCountry()))
					vat_rate ="0";
			}
			m7476Form.setVatRate(vat_rate);
			Vector<Hashtable<String,Object>> spOrderDetail =  oBean.getSpOrderDetail(db,vat_rate);
			if(spOrderDetail!=null){
					m7476Form.setSubtotal((  spOrderDetail.get(0)).get("CURRENCY").toString() + " " + (  spOrderDetail.get(0)).get("ITEMS_SUBTOTAL").toString());
					m7476Form.setDepotName( (  spOrderDetail.get(0)).get("DEPOT_NAME").toString());
					m7476Form.setTotalAmount( (  spOrderDetail.get(0)).get("CURRENCY").toString() + " " + (  spOrderDetail.get(0)).get("TOTAL_AMOUNT").toString());
					m7476Form.setVat( (  spOrderDetail.get(0)).get("VAT").toString());
					m7476Form.setDiscountRate( (  spOrderDetail.get(0)).get("DISCOUNT_RATE").toString());
			}

			nextPage = "M7476SPQuoteAddr";
		}*/
		else if (sub.equals("doConfirm"))
		{
			String orderStatus = oBean.confirmOrder(db);
			db.commit();
			oBean.sendSpOrderApplyEmail(db,request,session, m7476Form.getSp_sale_order_id(),
				m7476Form.getDepot_id(),orderStatus);
			m7476Form.setStrMessage("");

			nextPage = "M7476Success";
		}
		//-----------------Ajax call---------------------
		else if(sub.equals("addSpPn")||sub.equals("updateSpQty")||sub.equals("deleteSPorderLine"))
		{
			//when Add is clicked at the top of left frame (main frame)
			// or when Update is clicked in this frame
			String spOrderId=m7476Form.getSp_sale_order_id();
			String pn =m7476Form.getSp_pn();
			String msg=null;
			if(sub.equals("addSpPn"))
			{
    			msg=oBean.addSpPn(db, pn, spOrderId, 
    				m7476Form.getCom_part_sys_id(), m7476Form.getOrder_qty(),
    				m7476Form.getPartPrice(), empSysId);
			}
			else if(sub.equals("updateSpQty"))
			{
				msg=oBean.updateSpQty(db, m7476Form.getSp_sale_order_line_id(),
    				m7476Form.getCom_part_sys_id(), m7476Form.getOrder_qty());
			}
			else
			{
				//remove line
				oBean.removeSPOrderLine(db);
			}
			oBean.initWeb(db,com_id);
			Vector<Hashtable<String, Object>> vResult=oBean.getSpOrderListByOrderId(db);
			
			JSONObject root=new JSONObject();
            if(msg==null){
    			root.put("success", true);
    			root.put("orderLineList", vResult);
            	
            } else{
    			root.put("success", false);
    			root.put("message", msg);
    		}
    		this.outputJson(root, response);
    		return null;
		}


        return mapping.findForward(nextPage);
	}
}
