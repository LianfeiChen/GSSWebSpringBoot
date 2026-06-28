package com.getac.gss.web.m3000.m3200;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.getac.gss.constants.RmaStatus;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.LabelValueBean;

import com.getac.gss.constants.PSServiceType;
import com.getac.gss.service.eshop.SelfMaintainShoppingCart;
import com.getac.gss.service.rma.RMACreationBean;
import com.getac.gss.service.rma.RMAQueryBean;
import com.getac.gss.service.utils.SelectTypeUtil;
import com.mitac.db.DBBean;
import com.mitac.struts.ActionFormEncoder;
import com.mitac.struts.GSSActionForm;
import com.mitac.struts.MSSAction;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.ListTool;
import com.mitac.utils.MSSException;
import com.mitac.utils.WebUtil;

import MSS.M3000.M3300.M3347Bean;
import MSS.Query.InitFormUtilBean;
import MSS.Query.UnitWarrantyInfoBean;
import org.json.JSONObject;

import static com.mitac.utils.NullTranslator.avoidNull;

/**
 * Create USA/Canada RMA action
 * @author LianFei
 *
 */

public class M3210CreatePartsOrderAction extends MSSAction
{

	
	/**
	 * for send Email, we don't need to check login
	 */
	@Override
	public boolean checkLogin(ActionForm form)
	{
		M3210CreatePartsOrderActionForm m3210Form = (M3210CreatePartsOrderActionForm)form;
        return !"getEmailContent".equalsIgnoreCase(m3210Form.getMethod());
    }

	/**
	 * get ordered items by session
	 * @param session
	 * @param form
	 * @return ordered items json format string
	 */
	final String ORDER_SESSION_NAME = "ORDERED_ITEMS_JSON";
	private String getOrderedItems(HttpSession session){
		return avoidNull(session.getAttribute(ORDER_SESSION_NAME));
	}
	private void setOrderedItems(HttpSession session, String strOrderedItems){
		session.setAttribute(ORDER_SESSION_NAME, strOrderedItems);
	}
//	final String COOKIE_NAME="ORDERED_ITEMS_JSON";
//	private String getOrderedItemsByCookies(HttpServletRequest request,HttpServletResponse response)
//	{
//		CookieUtil cookieUtil  = new CookieUtil(request,response);
//		Cookie cookie=cookieUtil.getCookie(COOKIE_NAME);
//
//		String cookieVal = cookie==null?"": cookie.getValue();
//		if(StringUtils.isEmpty(cookieVal))
//			cookieVal  ="[]";
//		return cookieVal;
//	}
//	private void saveOrderedItemsCookie(HttpServletRequest request,HttpServletResponse response, String strOrderedItems)
//	{
//		//=cart.toJSONString();
//		CookieUtil cookieUtil  = new CookieUtil(request,response);
//		cookieUtil.saveCookie(COOKIE_NAME, strOrderedItems);
//	}
	
	/**
	 * throw error message when sn was not found
	 * @param actionForm
	 * @param nextPage
	 * @param mapping
	 * @return
	 */
	private ActionForward throwError(M3210CreatePartsOrderActionForm actionForm, String nextPage,ActionMapping mapping, 
		String message,HttpSession session )
	{
		if(message==null)
			actionForm.setMessage("<span>The serial number you entered was not found.</span><br/>"
			+ "<span>Please contact Getac Help Desk at "+session.getAttribute("gro_service_contact")+" to create the order.</span>",
			GSSActionForm.ERROR_MESSAGE);
		else 
			actionForm.setMessage(message, GSSActionForm.ERROR_MESSAGE);
		return mapping.findForward(nextPage);
	}
 
	/**
	 *action process, main entrance of the Action 
	 */
	@Override
	public ActionForward processAction(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException, MSSException, IOException 
	{
		String nextPage ;
		
		final String powerCordPattern = "^(power)[\\s]*(cord)";
		Pattern pattern = Pattern.compile(powerCordPattern,Pattern.CASE_INSENSITIVE);//ignore case

		M3210CreatePartsOrderActionForm form = (M3210CreatePartsOrderActionForm) actionForm;
		String method = form.getMethod();
		nextPage = "m3210CreatePartsOrderItems";
		RMAQueryBean queryBean = new RMAQueryBean();
		HttpSession session = request.getSession(true);
		String emp_sys_id = (String) session.getAttribute("emp_sys_id");
		String com_sys_id = (String) session.getAttribute("com_sys_id"); 
		String gro_sys_id = (String) session.getAttribute("gro_id"); 
		
		//decode action form, don't overwrite non-empty fields
		new ActionFormEncoder().decodeActionForm(form, form.getFormEncode(), false);
		String strOrderedItems = getOrderedItems(session); // form.getOrderedItemsJson();
		SelfMaintainShoppingCart cart = new SelfMaintainShoppingCart("SELF_MAINTAIN_PART_ID_SN", strOrderedItems,db);
		SelectTypeUtil stu = new SelectTypeUtil(db);
		
		
		if ("layoutOrderItems".equals(method))
		{
			//Layout Order Parts Item page
			String sn = avoidNull(form.getSn()).toUpperCase().trim();
			if(!sn.isEmpty())
			{
				ActionForward fwd = layoutOrderItems(sn, db, com_sys_id, mapping, form, session,
					 gro_sys_id, pattern,stu);
				if(null!=fwd) return fwd;
			}
		}
		else if ("addPart".equals(method))
		{
			
			String sn = avoidNull(form.getSn()).toUpperCase().trim();
			String selfMaintainPartId = avoidNull(form.getSelfMaintainPartId());
			String partSysId = avoidNull(form.getPartSysId());
			Map<String,Object> item= JavaLangUtil.buildMap("SN",sn,"SELF_MAINTAIN_PART_ID",selfMaintainPartId,
				"SELF_MAINTAIN_PART_ID_SN",selfMaintainPartId+sn,
				"PART_SYS_ID", partSysId,
				"CUSTOMER_ID", com_sys_id);
			JSONObject root=new JSONObject();
			if(!cart.addItem(item))
			{
				form.setMessage(cart.getErrorMessage(), GSSActionForm.ERROR_MESSAGE);
				root.put("success", false);
				root.put("message", cart.getErrorMessage());
				
			}
			else{
				setOrderedItems( session, cart.toJSONString());
				root.put("success", true);
			}
			this.outputJson(root, response);
			
			return null;
			//nextPage = "m3210CreatePartsCart";
		}
		else if ("removePart".equals(method))
		{
			String sn = avoidNull(form.getSn()).toUpperCase().trim();
			String selfMaintainPartId = avoidNull(form.getSelfMaintainPartId());
			//Map<String,Object> item= JavaLangUtil.buildMap("SN",sn,"SELF_MAINTAIN_PART_ID",selfMaintainPartId);
			cart.removeItem(selfMaintainPartId+sn);
			setOrderedItems( session, cart.toJSONString());
			nextPage = "m3210CreatePartsCart";
		}
		else if ("layoutCart".equals(method))
		{
			nextPage = "m3210CreatePartsCart";
		}
		else if ("layoutAddress".equals(method))
		{
			//show default ship address of the customer
			Map<String, Object> shipAddr =queryBean.getDefaultAddress(emp_sys_id, com_sys_id, "1", db);// queryBean.getOrgDefaultAddress(com_sys_id, "1", db);
			String country = avoidNull((String) shipAddr.get("COUNTRY"));
			form.setContactName((String) shipAddr.get("CONTACT_FIRNAME"));
			form.setCompanyName((String) shipAddr.get("COMPANY_NAME"));
			form.setCountry(country);
			form.setAddress1((String) shipAddr.get("ADDRL1"));
			form.setAddress2((String) shipAddr.get("ADDRL2"));
			form.setCity((String) shipAddr.get("CITY"));
			form.setState((String) shipAddr.get("STATE"));
			form.setPostalcode((String) shipAddr.get("POSTCODE"));
			form.setShipAddressId((String) shipAddr.get("ADDR_SYS_ID"));
			form.setPhone((String) shipAddr.get("TELEPHONE"));
			form.setEmail((String) shipAddr.get("E_MAIL"));
			
			String groId =queryBean.getGroIdbyCountry(db,country);

			//init country and state list
			List<Map<String, Object>> countryList ;
			if(queryBean.isGUSA(groId)){
				countryList = queryBean.getGUSARMACountry(db);
			}
			else
			{
				countryList=queryBean.getGRORMACountry(db, country);
			}
			List<LabelValueBean> lvCountryList = ListTool.convert2LabelValueList(countryList, 
				"COUNTRY", "COUNTRY", false);
			form.setCountryList(lvCountryList);
			
			String selectType="State";
			if("CANADA".equalsIgnoreCase(form.getCountry()))
				selectType="CANADA_PROVINCE";
			List<Map<String, Object>> stateList = InitFormUtilBean.getSelectTypeDetailList(db, selectType);
			List<LabelValueBean> lvStateList = ListTool.convert2LabelValueList(stateList, 
				"SELECT_NAME",  "SELECT_ID", true);
			form.setStateList(lvStateList);
			nextPage = "m3210CreatePartsOrderAddress";
		}
		 
		else if("layoutConfirmation".equals(method))
		{
			prepareConfirmInfo(form,db );
			nextPage = "m3210CreatePartsOrderConfirmation";
		}
		else if("finishRMA".equals(method))
		{
			//create an RMA if not created yet
			String rmaId = form.getRmaId();
            String country = avoidNull(form.getCountry());
            RmaStatus rmaStatus = Arrays.asList("USA", "CANADA").contains(country) ?  RmaStatus.RMA_REGISTERED:RmaStatus.RMA_APPROVED;
			if(StringUtils.isEmpty(rmaId)){
				List<Map<String, Object>> lstOrderedParts = cart.getItems();
				queryBean.fillSelfMaintainPartsData(db, lstOrderedParts);
				replaceEMEAPowerCordInfo(lstOrderedParts, stu, pattern);
				form.setOrderedItemList(lstOrderedParts);
				rmaId = new RMACreationBean().createPartsOrder(db, form, com_sys_id, emp_sys_id, request, rmaStatus.toString());
			}
			 
			form.setRmaId(rmaId);
			String encode=new ActionFormEncoder().encodeActionForm(form,"formEncode");
			//save encode to session
			session.setAttribute("m3210Encode", encode);
			//System.out.println("start m3210Encode="+encode);
			
 
			//commit db, then send mail
			db.commit();
			
			//clear cookie
			cart.clear();
			setOrderedItems( session, cart.toJSONString());
			
			//send autoemail
			sendRMAMail( form,request, rmaStatus);
			
			prepareConfirmInfo(form,db );
			List<Map<String, Object>> orderList = queryBean.getSelfMaintainOrderList(db, rmaId);
			replaceEMEAPowerCordInfo(orderList, stu, pattern);
			form.setOrderedItemList(orderList);
			nextPage="m3210CreatePartsOrderSuccess";
			 
		}
		else if("getEmailContent".equals(method))
		{
			//get RMA Detail by Rma batch no
			String rmaBatchId = form.getRmaId();
			List<Map<String, Object>> orderList = queryBean.getSelfMaintainOrderList(db, rmaBatchId);
			replaceEMEAPowerCordInfo(orderList, stu, pattern);
			form.setOrderedItemList(orderList);
			nextPage = "m3210CreatePartsOrderSuccess";
		}
		 
		
		//encode
		String msg = form.getMessage();
		form.setMessage(null);//not encode message
		String encode=new ActionFormEncoder().encodeActionForm(form,"formEncode");
		form.setFormEncode(encode);
//		strOrderedItems=cart.toJSONString();
//		form.setOrderedItemsJson(strOrderedItems);
		//set ordered itetm list
		if(null==form.getOrderedItemList()){
			List<Map<String, Object>> lstOrderedParts = cart.getItems();
			if("m3210CreatePartsCart".equals(nextPage)||
					"m3210CreatePartsOrderConfirmation".equals(nextPage))
				queryBean.fillSelfMaintainPartsData(db, lstOrderedParts);
			replaceEMEAPowerCordInfo(lstOrderedParts, stu, pattern);
			form.setOrderedItemList(lstOrderedParts);
		}
		form.setMessage(msg);
		
		return mapping.findForward(nextPage);
	}

	// check warranty. if system has no warranty or out of warranty, return error action forward, else return null
	private ActionForward checkWarranty(List<Map<String, Object>> standardWarrantyList, String sn,
		M3210CreatePartsOrderActionForm form, String nextPage,ActionMapping mapping, HttpSession session ){
		Object oDate = standardWarrantyList.get(0).get("WARRANTY_EXPIRED_DATE") ;
		Date expiryDate = (oDate instanceof Date)?(Date)oDate:null;
		if(null==expiryDate )
		{
			return throwError(  form,   nextPage,  mapping,null,session );
		}
		if(expiryDate.before(new Date()))
		{
			//out of warranty
			String msg="Error: <br> SERIAL NUMBER [" + sn + "] is out of warranty.";
			if(new ConfigSet().getConfig("gusa_sys_id").equals(session.getAttribute("gro_id")))
				msg =  msg+" Please visit e-Store to buy.";
			else
				msg =  msg+" <br>\r\n Getac recommends to contact your relevant route to purchase a replacement\r\n"  ;
			return throwError(  form,   nextPage,  mapping,msg,session );
		}
		return null;
	}
	// layout acc order items
	private ActionForward layoutAccOrderItems(String sn, DBBean db,  ActionMapping mapping,
		  M3210CreatePartsOrderActionForm form, HttpSession session, String orgEngName, String productType) throws SQLException {
		String nextPage = "/GUSAWeb/web/pages/M3210CreateAccPartsOrderItems.jsp";

		// get warranty info
		UnitWarrantyInfoBean warrantyBean = new UnitWarrantyInfoBean();
		List<Map<String, Object>> warrantyList = warrantyBean.getWarrantyInfoList(sn,db);
		String modelId=null;
		String pn;
		String sysSN = sn;
		if(CollectionUtils.isEmpty(warrantyList)){
			// get its system sn by kc sn
			Map<String, Object> sysSNRec = warrantyBean.getSystemSNByKCSN(db, sn);
			if(null==sysSNRec){
				return throwError(  form,   nextPage,  mapping,null,session );
			}
			pn = avoidNull(sysSNRec.get("PART_NO"));//component pn
			sysSN = avoidNull(sysSNRec.get("SN"));
			warrantyList = warrantyBean.getWarrantyInfoList(sysSN,db);
			if(CollectionUtils.isEmpty(warrantyList)){
				return throwError(  form,   nextPage,  mapping, null,session ); //unable to find the sn
			}
			modelId = avoidNull(warrantyList.get(0).get("MODEL_ID"));

		}
		else{
			pn = avoidNull(warrantyList.get(0).get("PN")); //fru PN
		}
		// check warranty
		ActionForward warForwarder = checkWarranty( warrantyList, sn,form, nextPage, mapping,  session);
		if(null!=warForwarder)
			return warForwarder;

		RMAQueryBean queryBean = new RMAQueryBean();
		List<Map<String, Object>> list = queryBean.getAccSelfMaintainPartsList(db, productType,sysSN, pn, modelId, orgEngName);
		form.setAvailableItemList(list);
		return new ActionForward(nextPage);
	}
	//layout the items
	private ActionForward layoutOrderItems(String sn, DBBean db, String com_sys_id,ActionMapping mapping, M3210CreatePartsOrderActionForm form,  
		HttpSession session, String gro_sys_id,Pattern pattern, SelectTypeUtil stu) throws SQLException {
		String nextPage = "m3210CreatePartsOrderItems";
		//check if the SN has pool warranty
		UnitWarrantyInfoBean warrantyBean = new UnitWarrantyInfoBean();
		InitFormUtilBean initFormUtilBean = new InitFormUtilBean();
		Map <String,Object> groInfoMap = initFormUtilBean.getOrgInfoByOrgId(db, gro_sys_id);
		String orgEngName = "";
		if(null!=groInfoMap && !groInfoMap.isEmpty()){
			orgEngName = avoidNull(groInfoMap.get("ORG_ENG_NAME"));
		}

		final String POOL_SERVICE_TYPE="25";
		Date poolWarDate = warrantyBean.getPremiumExpiryDate(sn, POOL_SERVICE_TYPE, db, "");
		boolean hasNoPoolWar = poolWarDate==null || poolWarDate.before(new Date());
		RMAQueryBean queryBean = new RMAQueryBean();
		
		//is VW Login
		boolean isVWLogin= avoidNull(session.getAttribute("isVWLogin")).equals("true");
		final String PARTS_ORDER = isVWLogin?"Self Maintenance Request":"Parts Order";
		//check if it is already applied RMA or service request
		M3347Bean m3347Bean = new M3347Bean(db);
        List<Hashtable<String, Object>> duplicatedRMA = m3347Bean.isDuplicatedRMAApply(db, com_sys_id, sn, true);
        if (null != duplicatedRMA) {
            String rmaNo = (String) ( duplicatedRMA.get(0)).get("RMA_LINE_SYS_ID");

            String msg="<font color=red size=+1> Error: <br> CANNOT create "+PARTS_ORDER
                    + " because Service Request [" + rmaNo + "] was already created for SERIAL NUMBER [" + sn + "]</font>";
            return throwError(  form,   nextPage,  mapping,msg,session );
        }
        //check if it has applied 30 days ago if it has NO Pool warranty
        if(hasNoPoolWar) {
            String STR_SELF_MAINTAIN_ORDER_DAYS = new ConfigSet().getConfig("SELF_MAINTAIN_ORDER_DAYS");
            int SELF_MAINTAIN_ORDER_DAYS=JavaLangUtil.parseInt(STR_SELF_MAINTAIN_ORDER_DAYS);
            List<Map<String, Object>> rmaList = queryBean.getCustomerRMAList( db, com_sys_id, 
        		null,   sn, null, null,  SELF_MAINTAIN_ORDER_DAYS) ;
            if(CollectionUtils.isNotEmpty(rmaList))
            {
            	for(Map<String, Object> rmaItem:rmaList)
            	{
	            	String rmaNo = (String) rmaItem.get("RMA_BATCH_SYS_ID");
	            	String reqType = avoidNull(rmaItem.get("RMA_TYPE"));
	            	if(reqType.toUpperCase().endsWith("ORDER"))
	            	{
		                String msg="<font color=red size=+1> Error: <br> CANNOT create "+PARTS_ORDER
	                        + " because there's a "+PARTS_ORDER+" [" + rmaNo + "] for SERIAL NUMBER ["  
		                	+ sn + "] created within "+SELF_MAINTAIN_ORDER_DAYS+" days</font>";
		                return throwError(  form,   nextPage,  mapping,msg,session);
	            	}
            	}
            }
        }
		//check if it is Battery
		String productType = warrantyBean.getProductType(db, sn);
		if("BATTERY".equals(productType)) // layout acc items
			return layoutAccOrderItems(  sn,   db,     mapping,   form, session,   orgEngName, productType );

		//check warranty first
		List<Map<String, Object>> standardWarrantyList = warrantyBean.getWarrantyInfoList(sn,db);
		
//		Date expiryDate = warrantyBean.getExpiryDate(sn, db);
		//check expiry date or warranty info
		if(CollectionUtils.isEmpty(standardWarrantyList))
		{
			return throwError(  form,   nextPage,  mapping,null,session );
		}
		// check warranty
		ActionForward warForwarder = checkWarranty( standardWarrantyList, sn,form, nextPage, mapping,  session);
		if(null!=warForwarder)
			return warForwarder;

		//search parts list by sn
		List<Map<String, Object>> pnInfoList = warrantyBean.getProductInfoList(sn,db);
		if(  CollectionUtils.isEmpty(pnInfoList))
			return throwError(  form,   nextPage,  mapping,null,session );
		String modelId="";
		String modelName="";
		for(Map<String, Object> pnInfoItem : pnInfoList)
		{
			String pn = pnInfoItem.get("ITEM_NUMBER")+"";
			if(pn.length()==12){
				modelId = avoidNull(pnInfoItem.get("COM_MODEL_ID"));
				modelName = avoidNull(pnInfoItem.get("MODEL"));
				break;
			}
		}
		if(modelId.isEmpty())
			return throwError(  form,   nextPage,  mapping,null,session );
		form.setModelName(modelName);
		String orgCountry = (String) session.getAttribute("org_country");
		String countryGroup = (String) session.getAttribute("country_group");
		final String EEA_GROUP = "EEA"; // European Economic Area
        boolean isEEACustomer = EEA_GROUP.equalsIgnoreCase(countryGroup);
		UnitWarrantyInfoBean warBean = new UnitWarrantyInfoBean();
		//check if this SN has priority care(HDD Kit)
		Date date=warBean.getPremiumExpiryDate(sn, PSServiceType.KEEP_YOU_HDD.toString(), db, orgCountry);
		boolean hasHDDPriorityCare = null != date && date.after(new Date());


		List<Map<String, Object>> list = queryBean.getSelfMaintainCategoryList(db, modelId,sn, com_sys_id,hasHDDPriorityCare,isEEACustomer,orgEngName);
		List<LabelValueBean> lvCategoryList = ListTool.convert2LabelValueList(list, "CATEGORY", "CATEGORY_ID", true);
		if(isVWLogin  && CollectionUtils.isNotEmpty(lvCategoryList)) {
			//change the first item label to "All" for VW customer
			lvCategoryList.get(0).setLabel("All");
		}
		//set category list
		form.setPartsCategoryList(lvCategoryList);
		//set available part list
		String categoryId = form.getPartsCategory();
		// When EMEA customer tries to order POWER CORD, we will change below pictures to below for all models except: EX80,PS336,Z710,ZX70
//		final String AC_ADAPTER_CATEGORY_ID = "R00001";
		final String [] ADAPTER_CATEGORIES = {"R00001","pc00000063"};
		boolean replacePowerCord = false;
		List<String> powerCordNotNeedReplaceModelList = Arrays.asList(
				avoidNull(new ConfigSet().getConfig("M3210_POWER_CORD_MODEL")).split(","));
		if (isEEACustomer && Arrays.asList(ADAPTER_CATEGORIES).contains(categoryId)
				&& powerCordNotNeedReplaceModelList.stream().noneMatch(modelItem -> avoidNull(form.getModelName()).startsWith(modelItem))) {
			replacePowerCord = true;
		}
		// check model + category id, if there's an ecr notice
		form.setEcrNoticeMsgTag("");// clear ecr notice
		if (StringUtils.isNotEmpty(categoryId)){
			String selectId = modelName+"_"+categoryId;
			Map<String, Object> std = stu.getSelectTypeItem("ECR_SM_NOTICE", selectId);
			if(null!=std){
				// ECR notice found, show it in the popup
				form.setEcrNoticeMsgTag(avoidNull(std.get("SELECT_NAME")));
				form.setEcrNoticePicRefId(avoidNull( std.get("SELECT_CODE")));
			}
		}

		if (StringUtils.isNotEmpty(categoryId) || isVWLogin ) {
			list = queryBean.getSelfMaintainPartsList(db, modelId, sn, com_sys_id, categoryId,orgEngName, lvCategoryList);
			List<Map<String, Object>> powerCordList=null;
			if(null!=list)
				powerCordList = list.stream().filter(
					item -> pattern.matcher(avoidNull(item.get("PART_SPEC"))).matches())
					.collect(Collectors.toList());
			if (replacePowerCord && CollectionUtils.isNotEmpty(powerCordList)) {

				for (int x = powerCordList.size() - 1; x >= 0; x--) {
                    // get EMEA power cord part
                    String cordPn = avoidNull( powerCordList.get(x).get("PN"));
                    List<Map<String,Object>> powerCordRelationList = stu.getEMEAPowerCordList("M3210_POWER_CORD_RELATION",cordPn );
					// Delete the original item(power cord)
					list.remove(powerCordList.get(x));
					for (Map<String, Object> powerCordRelationItem : powerCordRelationList) {
						
						// get com_part_sys_id
						Map<String, Object> map = JavaLangUtil.buildMap("CATEGORY_ID", powerCordList.get(x).get("CATEGORY_ID"), 
								"PART_SPEC", avoidNull(powerCordRelationItem.get("SELECT_NAME")),
								"SELF_MAINTAIN_PART_ID", powerCordList.get(x).get("SELF_MAINTAIN_PART_ID"), 
								"IMG_URL", StringUtils.isEmpty(avoidNull(powerCordRelationItem.get("SELECT_DESC")))?
									powerCordList.get(x).get("IMG_URL"):powerCordRelationItem.get("SELECT_DESC"), 
								"COM_PART_SYS_ID", powerCordRelationItem.get("COM_PART_SYS_ID"), 
								"CATEGORY", powerCordList.get(x).get("CATEGORY"));
						list.add(map);
					}
				}
			}
			form.setAvailableItemList(list);
		}
		return null;
	}



	/**
	 * @desc replace EMEA power cord info(ex:POWER CORD replace to UK POWER CORD)
	 * @param lstOrderedParts
	 * @param stu
	 * @param pattern
	 * @throws SQLException
	 */
	private void replaceEMEAPowerCordInfo(List<Map<String, Object>> lstOrderedParts, SelectTypeUtil stu,
			Pattern pattern) throws SQLException {
		if(CollectionUtils.isEmpty(lstOrderedParts)) return;
		List<Map<String, Object>> list = lstOrderedParts.stream().filter(
				orderPartItem -> pattern.matcher(avoidNull(orderPartItem.get("PART_SPEC"))).matches())
				.collect(Collectors.toList());
		if (!CollectionUtils.isEmpty(list)) {
			// get EMEA power cord part
			List<Map<String, Object>> powerCordRelationList = stu.getSelectTypeList("M3210_POWER_CORD_RELATION");
			for (Map<String, Object> item : list) {
				for (Map<String, Object> powerCordRelationItem : powerCordRelationList) {
					if (avoidNull(item.get("COM_PART_SYS_ID"))
							.equals(powerCordRelationItem.get("COM_PART_SYS_ID"))) {
						// replace power part name & image
						item.put("PART_SPEC", powerCordRelationItem.get("SELECT_NAME"));
						item.put("IMG_URL", StringUtils.isEmpty(avoidNull(powerCordRelationItem.get("SELECT_DESC")))?item.get("IMG_URL"):powerCordRelationItem.get("SELECT_DESC"));
					}
				}
			}
		}
	}
	
	/**
	 * send auto email to customer and TPM Admin 
	 * @param db
	 * @param actionForm
	 * @param request
	 */
	private void sendRMAMail(  M3210CreatePartsOrderActionForm actionForm, HttpServletRequest request, RmaStatus rmaStatus)
	{
        String rma_batch_sys_id=actionForm.getRmaId();
        // send create email
        String funcId = "M3210_CREATED_GUSA_SELF_MAINTAIN_PARTS_ORDER";
        Map<String,Object> params = JavaLangUtil.buildMap("RMA_LINE_SYS_ID",rma_batch_sys_id +"-1",
                "RMA_BATCH_SYS_ID", rma_batch_sys_id);
        WebUtil.sendMail(funcId, "en",  params,  request);

        // send approve email
        if(RmaStatus.RMA_APPROVED.equals(rmaStatus)){
            funcId = "M3220_AUTH_GUSA_SM_PARTS_ORDER";
            params = JavaLangUtil.buildMap("RMA_LINE_SYS_ID",rma_batch_sys_id +"-1",
                    "RMA_BATCH_SYS_ID", rma_batch_sys_id);
            WebUtil.sendMail(funcId, "en",  params,  request);
        }
	}

	
	 

	/**
	 * prepare confirmation page information 
	 * @param actionForm
	 * @param db
	 * @throws SQLException
	 */
	private void prepareConfirmInfo(M3210CreatePartsOrderActionForm actionForm, DBBean db) throws SQLException
	{
		//${m3340CreateRMAForm.stateName}
		String state = actionForm.getState();
		Map<String, Object> selectMap = InitFormUtilBean.getSelectTypeItem(db, "State", state, null);
		if(null!=selectMap)
			state = (String) selectMap.get("SELECT_NAME");
		actionForm.setStateName(state);
	} 
	
}
