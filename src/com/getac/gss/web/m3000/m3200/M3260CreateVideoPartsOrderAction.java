package com.getac.gss.web.m3000.m3200;

import java.io.IOException;
import java.net.URLEncoder;
import java.sql.SQLException;
import java.util.*;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import MSS.Query.InitFormUtilBean;
import com.getac.gss.service.eshop.VideoPartOrderCart;
import com.getac.gss.service.eshop.VideoPartsOrderService;
import com.getac.gss.service.rma.RMAQueryBean;
import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;
import com.mitac.utils.*;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.LabelValueBean;


import com.getac.gss.constants.AddressType;
import com.mitac.struts.ActionFormEncoder;
import com.mitac.struts.GSSActionForm;

import org.json.JSONObject;

import static com.mitac.utils.NullTranslator.avoidNull;

/**
 * 2018/02/02 08:36
 * @author crom.lai
 *
 */
public class M3260CreateVideoPartsOrderAction extends MSSAction {

	/**
	 * Init page
	 * @param mapping
	 * @param actionForm
	 * @param request
	 * @param response
	 * @return
	 * @throws MSSException
	 */
	@SuppressWarnings("unused")
	public ActionForward init(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request,
							  HttpServletResponse response) throws MSSException, SQLException {
		// init page
		M3260CreateVideoPartsOrderActionForm form = (M3260CreateVideoPartsOrderActionForm) actionForm;
		String nextPage = "m3260CreateVideoPartsOrderInit";
		String method = form.getMethod();
		if("searchUserInfo".equals(method)){
			nextPage = "m3260CreateVideoPartsOrderInit";
		}
		return mapping.findForward(nextPage);
	}

    private String getSupplyTPMId(String[] aTpmId,VideoPartOrderCart cart){
        if(aTpmId.length==1) return aTpmId[0];
        if(aTpmId.length<1) return null;
		if(StringUtils.isNotEmpty(cart.getSupplySiteId()))
			return cart.getSupplySiteId();
		return aTpmId[0];
    }

	public ActionForward processAction(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request,
									   HttpServletResponse response, DBBean db) throws MSSException, SQLException, IOException {
		M3260CreateVideoPartsOrderActionForm oForm = (M3260CreateVideoPartsOrderActionForm) actionForm;
		String nextPage = "m3260VideoPartsList";
		String flag = oForm.getMethod();
		HttpSession session = request.getSession(true);
		String emp_sys_id = (String) session.getAttribute("emp_sys_id");
		// String com_sys_id = (String) session.getAttribute("com_sys_id");
		String tpmOrgIds = new ConfigSet().getConfig("VIDEO_SM_SUPPLY_ORG_ID");
		String orgId = (String) session.getAttribute("com_sys_id");
		String strOrderedItems = getOrderedItemsByCookies(request,response);
		VideoPartOrderCart cart = new VideoPartOrderCart("PN", strOrderedItems);
		VideoPartsOrderService videoPartsOrderService = new VideoPartsOrderService(db);
		RMAQueryBean queryBean = new RMAQueryBean();

		String [] aTpmId = tpmOrgIds.split(",");
		String tpmOrgId = getSupplyTPMId(aTpmId, cart);
		if(null==tpmOrgId)
			throw new MSSException("Unable to find Supply site");
		//get video Parts Order List
		if("videoPartsList".equals(flag)||"backPartList".equals(flag)){
			if(StringUtils.isNotEmpty(cart.getSupplySiteId()) &&
					!cart.getSupplySiteId().equals(oForm.getTpmOrgId())){
				// change back supply id
				oForm.setTpmOrgId(tpmOrgId);
				oForm.setMessage("Can NOT change supply site because cart is not empty", GSSActionForm.ERROR_MESSAGE);
			}
			if(StringUtils.isNotEmpty(oForm.getTpmOrgId()))
				tpmOrgId = oForm.getTpmOrgId();
			List<Map<String, Object>> list = videoPartsOrderService.getVideoPartsList(tpmOrgId, null);
			int cartSize = cart.getCartSize();
			oForm.setItemSize(cartSize);
			oForm.setVideoPartsOrder(list);
		}
		else if("addCart".equals(flag)){
			String category = NullTranslator.avoidNull(oForm.getCategory(),"");
			String pn = NullTranslator.avoidNull(oForm.getPn(),"");
			String pnSysId = NullTranslator.avoidNull(oForm.getPnSysId(),"");
			String categoryId = NullTranslator.avoidNull(oForm.getCategoryId(),"");
            String tpmId = oForm.getTpmOrgId();
			//String pnDesc = NullTranslator.avoidNull(oForm.getPnDesc(),"");
			Integer qty = oForm.getQty();
			Map<String, Object> item = JavaLangUtil.buildMap("CATEGORY", category, "PN", pn, "COM_PART_SYS_ID", pnSysId,
					"CATEGORY_ID", categoryId, "CUSTOMER_ID", orgId, "QTY", qty, "TPM_ORG_ID", tpmId);
			JSONObject root=new JSONObject();
            // check tpm id
            if(StringUtils.isEmpty(tpmId)){
                String msg = "Please select a TPM";
                oForm.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
                root.put("success", false);
                root.put("message", msg);
            }
			else if(!cart.setSupplySite(tpmId)){
				String msg = "Can't mix 2 supply site parts into 1 order";
				oForm.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
				root.put("success", false);
				root.put("message", msg);
			}
			else if(!cart.addItem(item)){
				oForm.setMessage(cart.getErrorMessage(), GSSActionForm.ERROR_MESSAGE);
				root.put("success", false);
				root.put("message", cart.getErrorMessage());
			}else{
				saveOrderedItemsCookie(  request,  response, cart.toJSONString());
				root.put("success", true);
				root.put("count", cart.getItems().size());
			}
			this.outputJson(root, response);
			return null;
		}
		else if("checkOut".equals(flag)){
			nextPage = "m3260VideoPartsCart";
			List<Map<String, Object>> list = cart.getItems();
			if(CollectionUtils.isEmpty(list)){
				oForm.setMessage("No items have been added to the shopping cart.", GSSActionForm.ERROR_MESSAGE);
			}
		}
		else if("updateItem".equals(flag)){
			nextPage = "m3260VideoPartsCart";
			String pn = NullTranslator.avoidNull(oForm.getPn(),"");
			int qty = oForm.getQty();
			if(!cart.modifyItem(pn,qty)){
				oForm.setMessage("modify fail.", GSSActionForm.ERROR_MESSAGE);
			}else{
				oForm.setMessage(cart.getErrorMessage(), GSSActionForm.SUCCESS_MESSAGE);
				saveOrderedItemsCookie(  request,  response, cart.toJSONString());
			}
		}
		else if ("next".equals(flag))
		{
			nextPage = "m3260VideoPartsOrderAdress";
			//show default ship address of the customer
			Map<String, Object> shipAddr =queryBean.getDefaultAddress(emp_sys_id, orgId, "1", db);// queryBean.getOrgDefaultAddress(com_sys_id, "1", db);
			String country = avoidNull((String) shipAddr.get("COUNTRY"));
			oForm.setContactName((String) shipAddr.get("CONTACT_FIRNAME"));
			oForm.setCompanyName((String) shipAddr.get("COMPANY_NAME"));
			oForm.setCountry(country);
			oForm.setAddress1((String) shipAddr.get("ADDRL1"));
			oForm.setAddress2((String) shipAddr.get("ADDRL2"));
			oForm.setCity((String) shipAddr.get("CITY"));
			oForm.setState((String) shipAddr.get("STATE"));
			oForm.setPostalcode((String) shipAddr.get("POSTCODE"));
			oForm.setShipAddressId((String) shipAddr.get("ADDR_SYS_ID"));
			oForm.setPhone((String) shipAddr.get("TELEPHONE"));
			oForm.setEmail((String) shipAddr.get("E_MAIL"));



			//init country and state list
			List<Map<String, Object>> countryList = queryBean.getGUSARMACountry(db,true);
			List<LabelValueBean> lvCountryList = ListTool.convert2LabelValueList(countryList,
					"COUNTRY", "COUNTRY", false);
			oForm.setCountryList(lvCountryList);

			//get stateList
			List<LabelValueBean> lvStateList = getStateList(oForm, db);
			oForm.setStateList(lvStateList);
		}
		//When the chosen country changes, the corresponding state/province will also change
		else if("getStateList".equals(flag))
		{
			List<LabelValueBean> lvStateList = getStateList(oForm, db);
			JSONObject root=new JSONObject();
			root.put("success", true);
			root.put("stateList", lvStateList);
			this.outputJson(root, response);
			return null;
		}
		else if("backSelectCart".equals(flag)){
			nextPage = "m3260VideoPartsCart";
		}
		else if("finishRMA".equals(flag))
		{
			//create an RMA if not created yet
			String rmaId = oForm.getRmaId();
			if(StringUtils.isEmpty(rmaId)){
				List<Map<String, Object>> list = this.getVideoPartsCarts( cart,  db);
				rmaId = videoPartsOrderService.createPartsOrder( oForm.getShipAddressId(), oForm,null,"P",list,
						orgId, tpmOrgId, emp_sys_id);
			}
			videoPartsOrderService.updateRma(rmaId,tpmOrgId,emp_sys_id);
			oForm.setRmaId(rmaId);
			String encode=new ActionFormEncoder().encodeActionForm(oForm,"formEncode");
			//save encode to session
			session.setAttribute("m3260Encode", encode);
			//System.out.println("start m3210Encode="+encode);
			//clear cookie
			List<Map<String, Object>> list = videoPartsOrderService.getOrderList(oForm.getRmaId());
			oForm.setVideoPartsOrderList(list);
			db.commit();
			//send autoemail
			sendRMAMail(oForm.getEmail(),rmaId,request);
			cart.clear();
			saveOrderedItemsCookie(  request,  response, cart.toJSONString());
			String tpmName = new InitFormUtilBean().getTpmNameByCustomerId(db, tpmOrgId);
			request.setAttribute("supplySiteName", tpmName);
			nextPage="m3260CreateVideoPartsOrderSuccess";

		}
		else if("getMailContext".equals(flag))
		{
			//List<Map<String, Object>> orderList = partsOrderService.getSelfMaintainOrderList(rmaBatchId);
			List <Map<String, Object>> list = videoPartsOrderService.getOrderList(oForm.getRmaId());
			oForm.setVideoPartsOrderList(list);

			Map<String, Object> addressVO = queryBean.getRMAShippingAddress(oForm.getRmaId(), db, AddressType.ORG_BILL_ADDRESS);
			String country = NullTranslator.avoidNull(addressVO.get("COUNTRY"));
			oForm.setContactName(avoidNull(addressVO.get("CONTACT_FIRNAME")));
			oForm.setCompanyName(avoidNull(addressVO.get("COMPANY_NAME")));
			oForm.setCountry(country);
			oForm.setAddress1(avoidNull(addressVO.get("ADDRL1")));
			oForm.setAddress2(avoidNull(addressVO.get("ADDRL2")));
			oForm.setCity(avoidNull(addressVO.get("CITY")));
			oForm.setState(avoidNull(addressVO.get("STATE")));
			oForm.setPostalcode(avoidNull(addressVO.get("POSTCODE")));
			oForm.setShipAddressId(avoidNull(addressVO.get("ADDR_SYS_ID")));
			oForm.setPhone(avoidNull(addressVO.get("TELEPHONE")));
			oForm.setEmail(avoidNull(addressVO.get("E_MAIL")));
			nextPage = "m3260CreateVideoPartsOrderSuccess";
		}

		if("m3260VideoPartsList".equals(nextPage)){
			List<LabelValueBean> tpmList = videoPartsOrderService.getSupplySiteList(aTpmId);
			oForm.setTpmList(tpmList);
		}
		else if("m3260VideoPartsCart".equals(nextPage)){
			List<Map<String, Object>> list = this.getVideoPartsCarts( cart,db);
			oForm.setVideoPartsCarts(list);
		}
		return mapping.findForward(nextPage);
	}

	/**
	 * set Video Parts Carts list
	 * @param nextPage
	 * @param cart
	 * @param supplyTpmId : TPM
	 */
	private List<Map<String, Object>> getVideoPartsCarts( VideoPartOrderCart cart,   DBBean db) throws SQLException {
		VideoPartsOrderService videoPartsOrderForCustomer = new VideoPartsOrderService(db);

		List<Map<String, Object>> list = cart.getItems();
		if(CollectionUtils.isEmpty(list))
			return list;
		String tpmOrgId = cart.getSupplySiteId();
		for (Map<String, Object> videoItem : list) {
			String pnCurrent = videoItem.get("PN").toString();
			List<Map<String, Object>> currentPartInfo = videoPartsOrderForCustomer.getVideoPartsList(tpmOrgId ,
					pnCurrent);
			System.out.println(currentPartInfo+",pn="+pnCurrent);
			if(null!=currentPartInfo) {
				videoItem.put("PN_DESC", NullTranslator.avoidNull(currentPartInfo.get(0).get("PN_DESC"), " "));
				videoItem.put("INVENTORY", currentPartInfo.get(0).get("QTY").toString());
			}
		}
		return list;
	}

	final String COOKIE_NAME="ORDERED_ITEMS_JSON";
	/**
	 * ref gss-web
	 * @param request
	 * @param response
	 * @param strOrderedItems
	 */
	private void saveOrderedItemsCookie(HttpServletRequest request,HttpServletResponse response, String strOrderedItems)
	{
		//=cart.toJSONString();
		CookieUtil cookieUtil  = new CookieUtil(request,response);
		cookieUtil.saveCookie(COOKIE_NAME, strOrderedItems);
	}


	/**
	 * get ordered items by cookie
	 * ref gss-web
	 * @param request
	 * @param response
	 * @return ordered items json format string
	 */
	private String getOrderedItemsByCookies(HttpServletRequest request,HttpServletResponse response)
	{
		CookieUtil cookieUtil  = new CookieUtil(request,response);
		Cookie cookie=cookieUtil.getCookie(COOKIE_NAME);

		String cookieVal = cookie==null?"": cookie.getValue();
		if(StringUtils.isEmpty(cookieVal))
			cookieVal  ="[]";
		return cookieVal;
	}

	/**
	 * get stateList
	 * @param form
	 * @return List<LabelValueBean>
	 * @exception SQLException
	 */
	private List<LabelValueBean> getStateList(M3260CreateVideoPartsOrderActionForm form, DBBean db) throws SQLException {
		String selectType="State";
		if("CANADA".equalsIgnoreCase(form.getCountry()))
			selectType="CANADA_PROVINCE";
		List<Map<String, Object>> stateList = InitFormUtilBean.getSelectTypeDetailList(db, selectType);
		return ListTool.convert2LabelValueList(stateList,
				"SELECT_NAME",  "SELECT_ID", true);
	}

	/**
	 * send auto email to customer and TPM Admin
	 * @param email
	 * @param rma_batch_sys_id
	 * @param request
	 */
	@SuppressWarnings("deprecation")
	private void sendRMAMail(String email,String rma_batch_sys_id,HttpServletRequest request)
	{
		final String MAIL_FUNC_ID = "M3260_CREATE_VEDIO_PART_ORDER_SUCCESSFUL";
		Map<String, Object> params = JavaLangUtil.buildMap(
				"RMA_LINE_SYS_ID", rma_batch_sys_id+"-1",
				"RMA_BATCH_SYS_ID", rma_batch_sys_id,
				"email",URLEncoder.encode(email)
		);
		WebUtil.sendMail(MAIL_FUNC_ID, "en",  params,  request);
	}

	/**
	 * for send Email, we don't need to check login
	 */
	@Override
	public boolean checkLogin(ActionForm form)
	{
		M3260CreateVideoPartsOrderActionForm m3260Form = (M3260CreateVideoPartsOrderActionForm)form;
		return !"getMailContext".equalsIgnoreCase(m3260Form.getFlag()) || !"processAction".equals(m3260Form.getMethod());
	}

}
