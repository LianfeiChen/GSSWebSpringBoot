<%@ page import="org.apache.commons.lang3.StringUtils" %>
<%@ page import="com.getac.gss.web.m3000.m3300.*" %>
<%@ page import="com.getac.gss.service.rma.*" %>
<%@ page import="com.mitac.db.*" %>
<%@ page import="com.mitac.utils.*" %>
<%@ page import="java.util.*" %>
<%@ page import="java.sql.*" %>
<%@ page import="MSS.Query.M3300.*" %>
<%@ page import="com.getac.gss.constants.*" %>
<%!
double getQuoteInfo(M3340CreateRMAActionForm form,String groId , DBBean db)  throws SQLException
{
	double nTotal = 0.0;
	//${m3340CreateRMAForm.quoteInfo}
	String problemCode = form.getProblemCode();
	String warrantyId= form.getWarrantyId();
	if(StringUtils.isNotBlank(problemCode) && "1".equals(warrantyId))
	{
		Map<String, Object> priceItem = new RMAQueryBean().getOOWPriceItem(db, problemCode, form.getPn(),
			groId , form.getCurrency());
		if(null!=priceItem)
		{
			String quoteInfo =  priceItem.get("CURRENCY_NAME")+" "+priceItem.get("PRICE");
			form.setQuoteInfo(quoteInfo);
			Double oowPrice =  JavaLangUtil.parseDouble(priceItem.get("PRICE")+"");
			if(null!=oowPrice)
				nTotal += oowPrice;
		}
	}
	
	//get upgrade information
	String []upgradeOption = form.getUpgradeOption();
	if(null!=upgradeOption&&
		StringUtils.isNotEmpty(upgradeOption[0]))
	{
		StringBuilder quoteInfo = new StringBuilder();
		for(String optionItem: upgradeOption){
			String upgradeItem = optionItem.split("-")[0];
			String price = optionItem.split("-")[1];
			if(quoteInfo.length()>0)
				quoteInfo.append("<br/>");
			quoteInfo.append(upgradeItem + " - "+form.getCurrencyName()+" " + price);
			Double oowPrice =  JavaLangUtil.parseDouble(price);
			if(null!=oowPrice)
				nTotal += oowPrice;
		}
		//apply discount if any
		
		
		if(quoteInfo.length()>0)
			form.setQuoteInfo(quoteInfo.toString());
	}
	return nTotal;
}
%> 
<%
String rmaId = request.getParameter("RMA_ID");
if(StringUtils.isEmpty(rmaId))
	return;
M3340CreateRMAActionForm form = new M3340CreateRMAActionForm();
form.setFuncId(rmaId.startsWith("U")?"M3341":"M3340");
form.setRmaId(rmaId);
form.setSpecialSerialNumber(false);

	DBBean db =DBBean.createInstance();
	db.getConnection();

//get tpmAddress ???

	getRMAInfoBean rmaBean = new getRMAInfoBean();
	rmaBean.setRmaBatchSysId(rmaId);
	Hashtable<String, Object>[] aRmaInfo = rmaBean.getRMAInfo(db);
	if(aRmaInfo==null){
		out.println("Unable to find RMA:"+rmaId);
		return  ;
	}
	String depotAddressId = (String)aRmaInfo[0].get("DEPOT_SYS_ID");
	Map<String, Object> recipientAddr = new RMAQueryBean().getOrgDefaultAddress(depotAddressId, "1", db);
	form.setTpmAddress(recipientAddr);
//m3340CreateRMAForm.country

	Map<String, Object> rmaAddr=new RMAQueryBean().getRMAShippingAddress( rmaId, db, AddressType.ORG_SHIPPING_ADDRESS);
	if(null!=rmaAddr){
		form.setCompanyName(NullTranslator.avoidNull(rmaAddr.get("COMPANY_NAME")));
		form.setAddress1(NullTranslator.avoidNull(rmaAddr.get("ADDRL1")));
		form.setAddress2(NullTranslator.avoidNull(rmaAddr.get("ADDRL2")));
		form.setCity(NullTranslator.avoidNull(rmaAddr.get("CITY")));
		form.setPostalcode(NullTranslator.avoidNull(rmaAddr.get("POSTCODE")));
		form.setStateName(NullTranslator.avoidNull(rmaAddr.get("STATE")));
		form.setCountry(NullTranslator.avoidNull(rmaAddr.get("COUNTRY")));
		
		form.setContactName(NullTranslator.avoidNull(rmaAddr.get("CONTACT_FIRNAME")));
		form.setPhone(NullTranslator.avoidNull(rmaAddr.get("TELEPHONE")));
		form.setEmail(NullTranslator.avoidNull(rmaAddr.get("E_MAIL")));
		
	}
//	${m3340CreateRMAForm.sn}
	String sql = "SELECT    rm.apply_date,  rd.serial_number,  "
		+ "     mss_util.code2name(rd.part_sys_id,'partnumber') pn, mss_util.code2name(rd.model_sys_id, 'model') model,  "
		+ "     mss_util.get_codename('Warranty', rd.approve_iow ) warranty , "
		+"	rd.UPGRADE_ITEMS, rsi.symptom_code, rsi.symptom_desc,   rd.approve_iow, rd.SHIP_SERVICE   "
		+ "  FROM rma_detail rd,  rma_main rm,  rma_sym_info rsi    "
		+ "  WHERE rm.rma_batch_sys_id = rd.rma_batch_sys_id  "
		+ "  AND rd.rma_line_sys_id = rsi.rma_line_sys_id(+)    "
		+ "     AND rd.rma_line_sys_id=:RMA_ID ";
	Map<String, Object> params = JavaLangUtil.buildMap("RMA_ID",rmaId);
	Map<String, Object> rmaInfo = db.queryFirstRecord(sql, params);
 
//${m3340CreateRMAForm.problemDescription}
//m3340CreateRMAForm.accList
 
	form.setSn(NullTranslator.avoidNull(rmaInfo.get("SERIAL_NUMBER")));
	form.setModel(NullTranslator.avoidNull(rmaInfo.get("MODEL")));
	form.setPn(NullTranslator.avoidNull(rmaInfo.get("PN")));
	form.setWarranty(NullTranslator.avoidNull(rmaInfo.get("WARRANTY")));
	form.setProblemCode(NullTranslator.avoidNull(rmaInfo.get("SYMPTOM_CODE")));
	form.setProblemNotes(NullTranslator.avoidNull(rmaInfo.get("SYMPTOM_DESC")));
	form.setWarrantyId(NullTranslator.avoidNull(rmaInfo.get("APPROVE_IOW")));
	String upgradeItems = NullTranslator.avoidNull(rmaInfo.get("UPGRADE_ITEMS"));
	
	
	
	//get quote info
	sql = "select mss_util.get_codename('currency',qo.currency) currency_name,qo.currency, qo.total_cost from QUOTATION_OOW qo, QUOTATION_DETAIL qd "+ 		
		" where qo.quotation_sys_id =qd.quotation_sys_id "+
			" and qo.rma_No=:RMA_ID ";
	rmaInfo = db.queryFirstRecord(sql, params);
	form.setCurrencyName(NullTranslator.avoidNull(rmaInfo.get("CURRENCY_NAME")));
	form.setCurrency(NullTranslator.avoidNull(rmaInfo.get("CURRENCY")));

	String shipService =  NullTranslator.avoidNull(rmaInfo.get("SHIP_SERVICE"));
	String shipPrice = "0";
	String currencyId = form.getCurrency();
	Pair<String,Double> shipServiceInfo =
		new RMAQueryBean().getShipServiceInfo(db, shipService,shipPrice,currencyId, "com0002884");
	if(shipServiceInfo!=null)
		shipService=shipServiceInfo.getLeft();
	form.setShipServiceInfo( shipService);
	
	//set quoteInfo
	double nTotal = getQuoteInfo(form, "com0002884", db);
	form.setTotalFee(String.format("%.2f", nTotal));
	
	if(!upgradeItems.isEmpty()){
		sql = "SELECT   upgrade_item||'-'||price||'-'||UPGRADE_ID price_id   "
			+ " FROM GUSA_UPGRADE_PRICE    "
			+ "   WHERE  status='1' AND gro_id=:GRO_ID and currency_id=:CURRENCY_ID   "
			+ "   and :UPGRADE_IDS like '%'||UPGRADE_ID||'%'   "
			+ "ORDER BY upgrade_item  ";
		params = JavaLangUtil.buildMap("UPGRADE_IDS",upgradeItems,
			"GRO_ID", "com0002884",
			"CURRENCY_ID",currencyId);
		List<Map<String,Object>>result = db.getQueryByNamedParam(sql, params);
		if(null!=result){
			List<String> upgradeList=ListTool.getList(result, "PRICE_ID");
			form.setUpgradeOption(upgradeList.toArray(new String[0]));			
		}
	}
		
//search m3340CreateRMAForm

	db.closeConnection();
	request.setAttribute("m3340CreateRMAForm", form);
	ServletContext otherCtx  = request.getServletContext();
	RequestDispatcher dispatcher = otherCtx.getRequestDispatcher("/GUSAWeb/web/pages/M3340CreateRMASuccess.jsp?RMA_ID=U1812A43580");
	dispatcher.forward(request, response);
	//response.sendRedirect("M3340CreateRMASuccess.jsp");
%>
