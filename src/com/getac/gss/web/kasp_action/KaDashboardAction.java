package com.getac.gss.web.kasp_action;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URL;
import java.net.URLEncoder;
//import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.collections4.CollectionUtils;
//import org.apache.poi.ss.usermodel.Workbook;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.util.LabelValueBean;

import com.getac.gss.dao.kasp_dao.KaDashboardDao;
import com.mitac.db.DBBean;
import com.mitac.mail.DownPage;
import com.mitac.struts.MSSAction;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.ListTool;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;

import com.getac.gss.web.m1000.m1100.M1190Bean;
//import MSS.Query.Export2Excel;
import org.json.JSONArray;
import org.json.JSONObject;

public class KaDashboardAction extends MSSAction
{

	/**
	 * action process, main entrance of the Action
	 */
	@Override
	public ActionForward processAction(ActionMapping mapping, ActionForm form, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException, MSSException, IOException
	{

		KaDashboardActionForm kaForm = (KaDashboardActionForm) form;
		PrintWriter out = response.getWriter();
		String customerName = (String) request.getSession().getAttribute("ka_customer_name");
		String kaProjectPattern = (String)request.getSession().getAttribute("ka_project_pattern");
		String method = kaForm.getMethod();
		String module = kaForm.getModule();
		KaDashboardDao kaDashboardDao = new KaDashboardDao(kaForm.getModelId(), kaForm.getCountry(), kaProjectPattern);
		
		//process common methods for all modules
		if ("getModelList".equals(method))
		{
			List<Map<String, Object>> modelList = kaDashboardDao.getModelList(customerName, db);
			out.println(new JSONArray(modelList).toString());
			out.flush();
			return null;
		}

		/*if ("srStatusList".equals(module))
		{
			return srStatusList(mapping, kaForm, request, response, db, kaDashboardDao, out,
				customerName, method);
		}
		else if ("purchasedDevices".equals(module))
		{
			return purchasedDevices(mapping, kaForm, request, response, db, kaDashboardDao, 
				customerName, method);
		}
		else if ("purchasedPssList".equals(module))
		{
			return purchasedPssList(mapping, kaForm, request, response, db, kaDashboardDao, 
				customerName, method);
		}
		else*/
		if("dashboard".equals(module))
		{
			
			return processDashboard(mapping, kaForm, request, response, db, kaDashboardDao, 
				customerName, method);
		}
		else if("GUSADashboard".equals(module))
		{
			return processGUSADashboard(mapping,kaForm,request,response,db);
		}
		else
			return null;
	}
	//dashboard process
	private ActionForward processGUSADashboard(ActionMapping mapping, KaDashboardActionForm form,
		HttpServletRequest request, HttpServletResponse response, DBBean db  ) throws IOException
	{
		String method = form.getMethod();
		//"https://gusa-dashboard.appspot.com/vPl5WA6qn5A6SBMeBnY5";
		String DASHBOARD_URL= new ConfigSet().getConfig("GUSA_DASHBOARD_URL");
		if ("showDashboard".equals(method))
		{
			String DEFAULT_ENCODE = "UTF-8";
			//build url
			HttpSession session = request.getSession();
			String customerId= (String)session .getAttribute("com_sys_id");
//			customerId="com0036944";
			String url = DASHBOARD_URL;
//			if(!url.contains("/com"))
//				url=url+"/"+customerId;
			//add customer id
			url = url +"?id="+customerId;
			//add company name
			url = url+"&companyname="+URLEncoder.encode(NullTranslator.avoidNull(session .getAttribute("org_eng_name")), DEFAULT_ENCODE);
			//add email
			String empSysId= (String)session .getAttribute("emp_sys_id");
			M1190Bean m1190Bean= new M1190Bean(null);
			String email="";
			try {
				List<? extends Map<String, Object>> vUserInfo = m1190Bean.getLoginUserById(db,empSysId);
				if(CollectionUtils.isNotEmpty(vUserInfo)) {
					email=NullTranslator.avoidNull(vUserInfo.get(0).get("E_MAIL"));
				}
			} catch (SQLException e) {
				//e.printStackTrace();
			}
			url = url+"&email="+URLEncoder.encode(email,DEFAULT_ENCODE);
			//add employee name
			url = url+"&name="+URLEncoder.encode(NullTranslator.avoidNull(session .getAttribute("emp_eng_name")), DEFAULT_ENCODE); 
			//System.out.println(url);
			
			//get data from url
			DownPage downPage = new DownPage();
			downPage.setUrl(new URL(url));
			String pageText = downPage.download();
			//remove jquery and bootstrap css
			pageText = pageText.replace("https://code.jquery.com/jquery-2.2.4.min.js","");
			pageText = pageText.replace("bootstrap.min.css","");
			
			if(pageText.contains(url))//for exception, don't show url
				pageText="";
			request.setAttribute("dashboardHtml", pageText);
		}
		return mapping.findForward("gusaDashboard");
	}
	/**
	 * SR Status Dashboard action process
	 * @param mapping
	 * @param kaDashboardActionForm
	 * @param request
	 * @param response
	 * @param db
	 * @param kaDashboardDao
	 * @param out
	 * @param customerName
	 * @param method
	 * @return
	 * @throws SQLException
	 * @throws MSSException
	 * @throws IOException
	 */
	/*private ActionForward srStatusList(ActionMapping mapping, KaDashboardActionForm kaDashboardActionForm,
		HttpServletRequest request, HttpServletResponse response,
		DBBean db, KaDashboardDao kaDashboardDao, PrintWriter out, String customerName, String method)
		throws SQLException, MSSException, IOException
	{
		if ("initSR".equals(method))
		{
			return mapping.findForward("kaDashboardSrPage");
		}
 		else if ("getChartData".equals(method))
		{
			String modelId = kaDashboardActionForm.getModelId();
			List<Map<String, Object>> iwChartList = kaDashboardDao.getChartList(customerName, modelId,true, db);
			List<Map<String, Object>> oowChartList = kaDashboardDao.getChartList(customerName, modelId,false, db);
			List<List<Map<String, Object>>> chartList = new ArrayList<List<Map<String, Object>>>();
			chartList.add(iwChartList);
			chartList.add(oowChartList);
			
			out.println(JSONArray.fromObject(chartList).toString());
			out.flush();
		}
		else if ("getInHouseSrList".equals(method))
		{
			String modelId = kaDashboardActionForm.getModelId();
			List<Map<String, Object>> inHouseSrList = kaDashboardDao.getInHouseSrList(customerName, modelId, db);
			JSONObject jsonObject = new JSONObject();
			int draw = 1;
			String[][] data = null;
			if (inHouseSrList == null || inHouseSrList.size() == 0)
			{
				jsonObject.put("draw", draw);
				jsonObject.put("recordsTotal", 0);
				jsonObject.put("recordsFiltered", 0);
				data = new String[0][7];
				jsonObject.put("data", data);
				this.outputJson(jsonObject, response);
				
				return null;
			}
			int recordsTotal = inHouseSrList.size();
			jsonObject.put("draw", draw++);
			jsonObject.put("recordsTotal", recordsTotal);
			jsonObject.put("recordsFiltered", recordsTotal);
			data = new String[recordsTotal][7];
			for (int i = 0; i < inHouseSrList.size(); i++)
			{
				data[i][0] = String.valueOf(i + 1);
				data[i][1] = (String) inHouseSrList.get(i).get("RMA_LINE_SYS_ID");
				data[i][2] = (String) inHouseSrList.get(i).get("SN");
				data[i][3] = (String) inHouseSrList.get(i).get("MODEL_NAME");
				data[i][4] = (String) inHouseSrList.get(i).get("COUNTRY");
				data[i][5] = (String) inHouseSrList.get(i).get("WARRANTY_STATUS");
				data[i][6] = (String) inHouseSrList.get(i).get("RMA_STATUS");
			}
			jsonObject.put("data", data);
			this.outputJson(jsonObject, response);
			
		}
		else if ("getHistorySrList".equals(method))
		{
			String modelId = kaDashboardActionForm.getModelId();
			String rangeTime = kaDashboardActionForm.getRangeTime();
			String startTime = rangeTime.substring(0, rangeTime.indexOf("-")).trim();
			String endTime = rangeTime.substring(rangeTime.indexOf("-") + 2);
			List<Map<String, Object>> historySrList = kaDashboardDao.getHistorySrList(customerName, modelId, startTime,
				endTime, db);
			JSONObject jsonObject = new JSONObject();
			int draw = 1;
			String[][] data = null;
			if (historySrList == null || historySrList.size() == 0)
			{
				jsonObject.put("draw", draw);
				jsonObject.put("recordsTotal", 0);
				jsonObject.put("recordsFiltered", 0);
				data = new String[0][6];
				jsonObject.put("data", data);
				this.outputJson(jsonObject, response);
				
				return null;
			}
			int recordsTotal = historySrList.size();
			jsonObject.put("draw", draw++);
			jsonObject.put("recordsTotal", recordsTotal);
			jsonObject.put("recordsFiltered", recordsTotal);
			data = new String[recordsTotal][6];
			SimpleDateFormat format = new SimpleDateFormat("MM/dd/yyyy");
			for (int i = 0; i < historySrList.size(); i++)
			{
				data[i][0] = String.valueOf(i + 1);
				data[i][1] = (String) historySrList.get(i).get("RMA_LINE_SYS_ID");
				data[i][2] = (String) historySrList.get(i).get("SN");
				data[i][3] = (String) historySrList.get(i).get("MODEL_NAME");
				data[i][4] = (String) historySrList.get(i).get("COUNTRY");
				Object obj = historySrList.get(i).get("LEG_THR_BEGIN_TIME");
				if (obj == null || obj == "")
				{
					data[i][5] = "";
				}
				else
				{
					String approveDate = format.format((Date) obj);
					data[i][5] = approveDate;
				}

			}
			jsonObject.put("data", data);
			this.outputJson(jsonObject, response);
			
		}
		else if ("exportInHouseExcel".equals(method))
		{
			String modelId = kaDashboardActionForm.getModelId();
			List<Map<String, Object>> inHouseSrList = kaDashboardDao.getInHouseSrList(customerName, modelId, db);
			List<String> aTitle = new ArrayList<String>();
			aTitle.add("SR NO");
			aTitle.add("S/N");
			aTitle.add("Model");
			aTitle.add("Country");
			aTitle.add("Warranty Status");
			aTitle.add("SR Status");
			List<String> aPrintOrder = new ArrayList<String>();
			aPrintOrder.add("RMA_LINE_SYS_ID");
			aPrintOrder.add("SN");
			aPrintOrder.add("MODEL_NAME");
			aPrintOrder.add("COUNTRY");
			aPrintOrder.add("WARRANTY_STATUS");
			aPrintOrder.add("RMA_STATUS");

			Workbook wb = Export2Excel.ExportExcel(inHouseSrList, aTitle, aPrintOrder, "In House SR List");
			response.reset();
			Export2Excel.exportExcelWorkbook(wb, "In House SR List", response);
		}
		else if ("exportHistoryExcel".equals(method))
		{
			String modelId = kaDashboardActionForm.getModelId();
			String rangeTime = kaDashboardActionForm.getRangeTime();
			String startTime = rangeTime.substring(0, rangeTime.indexOf("-")).trim();
			String endTime = rangeTime.substring(rangeTime.indexOf("-") + 2);
			List<Map<String, Object>> historySrList = kaDashboardDao.getHistorySrList(customerName, modelId, startTime,
				endTime, db);
			List<String> aTitle = new ArrayList<String>();
			aTitle.add("SR NO");
			aTitle.add("S/N");
			aTitle.add("Model");
			aTitle.add("Country");
			aTitle.add("SR Ship Date");
			List<String> aPrintOrder = new ArrayList<String>();
			aPrintOrder.add("RMA_LINE_SYS_ID");
			aPrintOrder.add("SN");
			aPrintOrder.add("MODEL_NAME");
			aPrintOrder.add("COUNTRY");
			aPrintOrder.add("LEG_THR_BEGIN_TIME");

			Workbook wb = Export2Excel.ExportExcel(historySrList, aTitle, aPrintOrder,
				"SR History List  SR Ship Date - From " + startTime + " To " + endTime);
			response.reset();
			Export2Excel.exportExcelWorkbook(wb, "HistorySRList.xls", response);
		}
		return null;
	};
	*/
	/**
	 * Purchased Devices Dashboard actions
	 * @param mapping
	 * @param kaDashboardActionForm
	 * @param request
	 * @param response
	 * @param db
	 * @param kaDashboardDao
	 * @param out
	 * @param customerName
	 * @param method
	 * @return
	 * @throws SQLException
	 * @throws MSSException
	 * @throws IOException
	 */
	/*
	private ActionForward purchasedDevices(ActionMapping mapping, KaDashboardActionForm kaDashboardActionForm,
		HttpServletRequest request, HttpServletResponse response,
		DBBean db, KaDashboardDao kaDashboardDao,   String customerName, String method)
		throws SQLException, MSSException, IOException
	{
		if ("initPurchasedDevices".equals(method))
		{
			return mapping.findForward("kaDashboardPdPage");
		}
		 
		else if ("getPurchasedDeviceList".equals(method))
		{
			String modelId = kaDashboardActionForm.getModelId();
			List<Map<String, Object>> purchasedDeviceList = kaDashboardDao.getPurchasedDevice(customerName, modelId,
				db);
			JSONObject jsonObject = new JSONObject();
			int draw = 1;
			String[][] data = null;
			if (purchasedDeviceList == null || purchasedDeviceList.size() == 0)
			{
				jsonObject.put("draw", draw);
				jsonObject.put("recordsTotal", 0);
				jsonObject.put("recordsFiltered", 0);
				data = new String[0][5];
				jsonObject.put("data", data);
				this.outputJson(jsonObject, response);
				
				return null;
			}
			int recordsTotal = purchasedDeviceList.size();
			jsonObject.put("draw", draw++);
			jsonObject.put("recordsTotal", recordsTotal);
			jsonObject.put("recordsFiltered", recordsTotal);
			data = new String[recordsTotal][5];
			for (int i = 0; i < purchasedDeviceList.size(); i++)
			{
				data[i][0] = String.valueOf(i + 1);
				Object model = purchasedDeviceList.get(i).get("MODEL");
				data[i][1] = (String) model;
				Object obj = purchasedDeviceList.get(i).get("ITEM_NUMBER");
				Object country = purchasedDeviceList.get(i).get("COUNTRY");
				data[i][2] = "<button type='button' class='btn btn-success btn-circle collapseble' onclick='getShippingDetail(\""
					+ obj + "\",\"" + model + "\",\"" + country + "\")'><i class='fa fa-folder-open-o'></i> </button>"+obj;
				data[i][3] = (String) country;
				data[i][4] = 
					"<button type=\"button\" class=\"btn btn-default btn-circle m-l-10\" onclick='exportShippingDetail(\""
					+ obj + "\",\"" + model + "\",\"" + country + "\")'><i class=\"fa fa-cloud-download\"></i></button>"
					+((Number) (purchasedDeviceList.get(i).get("SHIPPED_QUANTITY"))).intValue();
			}
			jsonObject.put("data", data);
			this.outputJson(jsonObject, response);
			
		}
		else if ("getShippedQuantityTotal".equals(method))
		{
			String modelId = kaDashboardActionForm.getModelId();
			List<Map<String, Object>> shippedQuatityTotal = kaDashboardDao.getShippedQuantityTotal(customerName,
				modelId, db);
			JSONObject jsonObject = new JSONObject();
			if (shippedQuatityTotal == null || shippedQuatityTotal.size() == 0)
			{
				this.outputJson(jsonObject, response);
				
				return null;
			}
			Object obj = shippedQuatityTotal.get(0).get("SHIPPED_QUANTITY");
			jsonObject.put("SHIPPED_QUANTITY", obj);
			this.outputJson(jsonObject, response);
			
		}
		else if ("getShippingDetailList".equals(method))
		{
			String itemNumber = kaDashboardActionForm.getItemNumber();
			String country = kaDashboardActionForm.getCountry();
			List<Map<String, Object>> shippingDetailList = kaDashboardDao.getShippingDetail(customerName, itemNumber,
				country, db);
			JSONObject jsonObject = new JSONObject();
			int draw = 1;
			Object[][] data = null;
			if (shippingDetailList == null || shippingDetailList.size() == 0)
			{
				jsonObject.put("draw", draw);
				jsonObject.put("recordsTotal", 0);
				jsonObject.put("recordsFiltered", 0);
				data = new Object[0][4];
				jsonObject.put("data", data);
				this.outputJson(jsonObject, response);
				
				return null;
			}
			int recordsTotal = shippingDetailList.size();
			jsonObject.put("draw", draw++);
			jsonObject.put("recordsTotal", recordsTotal);
			jsonObject.put("recordsFiltered", recordsTotal);
			data = new Object[recordsTotal][4];
			for (int i = 0; i < shippingDetailList.size(); i++)
			{
				data[i][0] = String.valueOf(i + 1);
				Object sn = shippingDetailList.get(i).get("SERIAL_NUMBER");
				data[i][1] = "<button type='button' class='btn btn-default btn-circle m-l-10' data-toggle='modal' "
					+ " data-target='#exampleModal02' data-whatever='@mdo' onclick='getUnitDetail(\"" + sn + "\",\"" 
					+ itemNumber+ "\")'><i class='fa fa-file-o'></i> </button>"+sn;
				

				Object obj = shippingDetailList.get(i).get("SHIP_DATE");
				if (obj == null || obj == "")
				{
					data[i][2] = "";
				}
				else
				{
					data[i][2] = obj;
				}
				obj = shippingDetailList.get(i).get("WARRANTY_EXPIRED_DATE");
				if (obj == null || obj == "")
				{
					data[i][3] = "";
				}
				else
				{
					data[i][3] = obj;
				}
			}
			jsonObject.put("data", data);
			this.outputJson(jsonObject, response);
			
		}
		else if("exportShippingDetail".equals(method))
		{
			String itemNumber = kaDashboardActionForm.getItemNumber();
			String country = kaDashboardActionForm.getCountry();
			//Model Name	System SN	System PN	Ship Date	Warranty Expired Date	Last Shipped Country	BIOS 	EC FW	MAC address	UUID	IMEI
			List<Map<String, Object>> shippingDetailList = kaDashboardDao.getShippingDetail(customerName, itemNumber,
				country, db);
			List<String> aTitle = Arrays.asList("Model Name","System SN","System PN","Ship Date",
				"Warranty Expired Date","Last Shipped Country","BIOS ","EC FW","MAC address","UUID","IMEI");
			List<String> aPrintOrder = Arrays.asList("MODEL","SERIAL_NUMBER","ITEM_NUMBER","SHIP_DATE",
				"WARRANTY_EXPIRED_DATE","COUNTRY", "BIOS","EC_FW","LANCODE","UUID","IMEI" );

			Workbook wb = Export2Excel.ExportExcel(shippingDetailList, aTitle, aPrintOrder, "Purchased Devices List");
			response.reset();
			Export2Excel.exportExcelWorkbook(wb, "Purchased Device Detail.xls", response);
		}
		else if ("exportPurchasedDeviceExcel".equals(method))
		{
			String modelId = kaDashboardActionForm.getModelId();
			List<Map<String, Object>> purchasedDeviceList = kaDashboardDao.getPurchasedDevice(customerName, modelId,
				db);
			List<String> aTitle = new ArrayList<String>();
			aTitle.add("Model Name");
			aTitle.add("Part Number");
			aTitle.add("Ship to Country");
			aTitle.add("Shipped Quantity");
			List<String> aPrintOrder = new ArrayList<String>();
			aPrintOrder.add("MODEL");
			aPrintOrder.add("ITEM_NUMBER");
			aPrintOrder.add("COUNTRY");
			aPrintOrder.add("SHIPPED_QUANTITY");

			Workbook wb = Export2Excel.ExportExcel(purchasedDeviceList, aTitle, aPrintOrder, "Purchased Device List");
			response.reset();
			Export2Excel.exportExcelWorkbook(wb, "Purchased Device List", response);
		}
		else if ("getUnitDetail".equals(method))
		{
			String serialNumber = kaDashboardActionForm.getSerialNumber();
			String itemNumber = kaDashboardActionForm.getItemNumber();
			List<Map<String, Object>> unitDetailOne = kaDashboardDao.getUnitDetailOne(customerName, itemNumber,
				serialNumber, db);
			JSONObject jsonObject = new JSONObject();
//			SimpleDateFormat format = new SimpleDateFormat("yyyy/MM/dd");
			if (unitDetailOne != null && unitDetailOne.size() != 0)
			{
				jsonObject.put("SystemSN", unitDetailOne.get(0).get("SERIAL_NUMBER"));
				jsonObject.put("SystemPN", unitDetailOne.get(0).get("ITEM_NUMBER"));
				jsonObject.put("Model", unitDetailOne.get(0).get("MODEL"));
				Object obj = unitDetailOne.get(0).get("WARRANTY_EXPIRED_DATE");
				if (obj != null)
				{
					jsonObject.put("WarrantyExpiredDate", obj);
				}
				else
				{
					jsonObject.put("WarrantyExpiredDate", "");
				}
				jsonObject.put("LastShippedCountry", unitDetailOne.get(0).get("COUNTRY"));
			}
			else
			{
				jsonObject.put("SystemSN", "");
				jsonObject.put("SystemPN", "");
				jsonObject.put("Model", "");
				jsonObject.put("WarrantyExpiredDate", "");
				jsonObject.put("LastShippedCountry", "");
			}
			List<Map<String, Object>> unitDetailTwo = kaDashboardDao.getUnitDetailTwo(serialNumber, db);
			if (unitDetailTwo != null && unitDetailTwo.size() != 0)
			{
				Object revisionNo = unitDetailTwo.get(0).get("REVISION_NO");
				if (revisionNo != null)
				{
					String[] biosEcfw = ((String) revisionNo).split("-");
					jsonObject.put("BIOS", biosEcfw[0]);
					jsonObject.put("ECFW", biosEcfw[1]);
				}
				else
				{
					jsonObject.put("BIOS", "");
					jsonObject.put("ECFW", "");
				}
				jsonObject.put("MACaddress", unitDetailTwo.get(0).get("LANCODE"));
				jsonObject.put("IMEI", unitDetailTwo.get(0).get("IMEI"));
			}
			else
			{
				jsonObject.put("BIOS", "");
				jsonObject.put("ECFW", "");
				jsonObject.put("MACaddress", "");
				jsonObject.put("IMEI", "");
			}
			List<Map<String, Object>> unitDetailThree = kaDashboardDao.getUnitDetailThree(serialNumber, db);
			if (unitDetailThree != null && unitDetailThree.size() != 0)
			{
				Object uuid = unitDetailThree.get(0).get("ITEM_VALUE");
				if (uuid != null)
				{
					jsonObject.put("UUID", uuid);
				}
				else
				{
					jsonObject.put("UUID", "");
				}
			}
			else
			{
				jsonObject.put("UUID", "");
			}
			this.outputJson(jsonObject, response);
			
		}
//		else if ("getShippingDetailBySn".equals(method))
//		{
//			String serialNumber = kaDashboardActionForm.getSerialNumber();
//			List<Map<String, Object>> shippingDetail = kaDashboardDao.getShippingDetailBySn(customerName, serialNumber,
//				db);
//			JSONObject jsonObject = new JSONObject();
//			if(CollectionUtils.isNotEmpty(shippingDetail))
//			{
//				jsonObject.put("success", true);
//				jsonObject.put("itemNumber", shippingDetail.get(0).get("ITEM_NUMBER"));
//			}
//			else{
//				jsonObject.put("success", false);
//			}
//			this.outputJson(jsonObject, response);
//			
//		}
		return null;
	}
*/
	/**
	 * PSS action process
	 * 
	 * @param mapping
	 * @param kaDashboardActionForm
	 * @param request
	 * @param response
	 * @param db
	 * @param kaDashboardDao
	 * @param out
	 * @param customerName
	 * @param method
	 * @return
	 * @throws SQLException
	 * @throws MSSException
	 * @throws IOException
	 */
	/*
	private ActionForward purchasedPssList(ActionMapping mapping, KaDashboardActionForm kaDashboardActionForm,
		HttpServletRequest request, HttpServletResponse response,
		DBBean db, KaDashboardDao kaDashboardDao,   String customerName, String method)
		throws SQLException, MSSException, IOException
	{
		if ("initPremiumService".equals(method))
		{
			return mapping.findForward("kaDashboardPssPage");
		}
		 
		else if ("getPssList".equals(method))
		{
			String modelId = kaDashboardActionForm.getModelId();
			List<Map<String, Object>> pssList = kaDashboardDao.getPssList(customerName, modelId, db);
			JSONObject jsonObject = new JSONObject();
			int draw = 1;
			String[][] data = null;
			if (pssList == null || pssList.size() == 0)
			{
				jsonObject.put("draw", draw);
				jsonObject.put("recordsTotal", 0);
				jsonObject.put("recordsFiltered", 0);
				data = new String[0][4];
				jsonObject.put("data", data);
				this.outputJson(jsonObject, response);
				
				return null;
			}
			int recordsTotal = pssList.size();
			jsonObject.put("draw", draw++);
			jsonObject.put("recordsTotal", recordsTotal);
			jsonObject.put("recordsFiltered", recordsTotal);
			data = new String[recordsTotal][4];
			for (int i = 0; i < pssList.size(); i++)
			{
				Object itemNumber = pssList.get(i).get("ITEM_NUMBER");
				String html1 = " <button type='button' class='btn btn-success btn-circle collapseble' onclick='getPssDetail(\""
					+ itemNumber + "\")'><i class='fa fa-folder-open-o'></i> </button>";
				if (itemNumber != null)
				{
					html1 = (String) itemNumber + html1;
				}
				else
				{
					html1 = "";
				}
				Object itemDescription = pssList.get(i).get("ITEM_DESCRIPTION");
				Object qty = pssList.get(i).get("QTY");
				String html2 = " <button type='button' class='btn btn-default btn-circle m-l-10' "
					+ "onclick='downloadPSSDetail(\"" + itemNumber + "\")'>"
					+ "<i class='fa fa-cloud-download'></i> </button>";
				html2 = ((BigDecimal) qty).setScale(0, BigDecimal.ROUND_HALF_UP).toString() + html2;
				data[i][0] = String.valueOf(i + 1);
				data[i][1] = html1;
				data[i][2] = (String) itemDescription;
				data[i][3] = html2;
			}
			jsonObject.put("data", data);
			this.outputJson(jsonObject, response);
			
		}
		else if ("getPssDetailList".equals(method))
		{
			String itemNumber = kaDashboardActionForm.getItemNumber();
			List<Map<String, Object>> pssDetailList = kaDashboardDao.getPssDetailList(customerName, itemNumber, db);
			JSONObject jsonObject = new JSONObject();
			int draw = 1;
			String[][] data = null;
			if (pssDetailList == null || pssDetailList.size() == 0)
			{
				jsonObject.put("draw", draw);
				jsonObject.put("recordsTotal", 0);
				jsonObject.put("recordsFiltered", 0);
				data = new String[0][5];
				jsonObject.put("data", data);
				this.outputJson(jsonObject, response);
				
				return null;
			}
			int recordsTotal = pssDetailList.size();
			jsonObject.put("draw", draw++);
			jsonObject.put("recordsTotal", recordsTotal);
			jsonObject.put("recordsFiltered", recordsTotal);
			data = new String[recordsTotal][3];
			for (int i = 0; i < pssDetailList.size(); i++)
			{
				data[i][0] = String.valueOf(i + 1);
				Object model = pssDetailList.get(i).get("MODEL");
				data[i][1] = (String) model;
				Object serialNumber = pssDetailList.get(i).get("SERIAL_NUMBER");
				data[i][2] = (String) serialNumber;
			}
			jsonObject.put("data", data);
			this.outputJson(jsonObject, response);
			
		}
		else if ("exportPssDetail".equals(method))
		{
			//export PSS Detail
			String itemNumber = kaDashboardActionForm.getItemNumber();
			List<Map<String, Object>> pssDetailList = kaDashboardDao.getPssDetailList(customerName, itemNumber, db);
			//Model,	Serial Number
			List<String> aTitle = Arrays.asList("Model",	"Serial Number");

			List<String> aPrintOrder = Arrays.asList("MODEL",	"SERIAL_NUMBER");

			Workbook wb = Export2Excel.ExportExcel(pssDetailList, aTitle, aPrintOrder,
				customerName + " PSS Info Premium Service Item");
			response.reset();
			Export2Excel.exportExcelWorkbook(wb, "Premium Service Item.xls", response);
		}
		else if ("exportPssExcel".equals(method))
		{
			String modelId=kaDashboardActionForm.getModelId();
			List<Map<String,Object>> pssList=kaDashboardDao.getPssList(customerName, modelId, db);
			List<String> aTitle = Arrays.asList("PSS SKU ID",	"Description", "QTY");
			List<String> aPrintOrder = Arrays.asList("ITEM_NUMBER",	"ITEM_DESCRIPTION","QTY");
			Workbook wb = Export2Excel.ExportExcel(pssList, aTitle, aPrintOrder,
				customerName + " PSS Info Premium Service Item");
			response.reset();
			Export2Excel.exportExcelWorkbook(wb, "Premium Service.xls", response);
		}
		return null;
	}
*/
	//dashboard process
	private ActionForward processDashboard(ActionMapping mapping, KaDashboardActionForm form,
		HttpServletRequest request, HttpServletResponse response,
		DBBean db, KaDashboardDao kaDashboardDao,   String customerName, String method)
		throws SQLException, MSSException, IOException
	{
		PrintWriter out = response.getWriter();
		if ("initOverview".equals(method))
		{
			//get model list
			List<Map<String, Object>> modelList = kaDashboardDao.getModelList(customerName, db);
			List<LabelValueBean> lvModelList = ListTool.convert2LabelValueList(modelList, "MODEL", "COM_MODEL_ID", false);
			lvModelList.add(0, new LabelValueBean("Product Model",""));
			form.setModelList(lvModelList);
			//get country list
			List<Map<String, Object>> countryList = kaDashboardDao.getCountryList(customerName, db);
			List<LabelValueBean> lvCountryList = 
				ListTool.convert2LabelValueList(countryList, "COUNTRY", "AREA_ABBR_NAME", false);
			lvCountryList.add(0, new LabelValueBean("Country",""));
			form.setCountryList(lvCountryList);
			
			return mapping.findForward("kaDashboardOverview");
		}
 		else if ("getChartData".equals(method))
		{
 			//get purchased devices chart data
			List<Map<String, Object>> deviceChartData=kaDashboardDao.getDeviceChartList(customerName,  db);
			//get SR Qty chart data
 			List<Map<String, Object>> srChartData = kaDashboardDao.getSRChartList(customerName,  db);
 			String fromMonth;
			SimpleDateFormat format = new SimpleDateFormat("yyyyMM");
			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.MONTH, -12);
			fromMonth=format.format(cal.getTime());
			//get Repair Performance Chart Data
 			List<Map<String, Object>> srPerformChartData=kaDashboardDao.getSRPerfChartList(customerName,fromMonth, 12,db);
 			//get reported failure chart data
 			List<Map<String, Object>> symptomChartData=kaDashboardDao.getSymptomChartList(customerName,db);
 			
			@SuppressWarnings("rawtypes")
			List[] aChart = { deviceChartData,srChartData,srPerformChartData,symptomChartData}; 
			out.println(new JSONArray(aChart).toString());
			out.flush(); 			
		}
 		else if("getSRData".equals(method))
 		{
 			//get RMA detail
 			List<Map<String, Object>> srData = kaDashboardDao.getSRList(customerName, form.getSrType(), db);
 			out.println(new JSONArray(srData).toString());
			out.flush();
 		}
 		else if("getDeviceData".equals(method))
 		{
 			//get purchased device detail list 
 			List<Map<String, Object>> devData = kaDashboardDao.getDeviceList(customerName, form.getModelId(), db);
 			out.println(new JSONArray(devData).toString());
			out.flush();
 		}
 		else if ("getUnitDetail".equals(method))
		{
			String serialNumber = form.getSerialNumber();
			Map<String, Object> unitDetail = kaDashboardDao.getUnitDetail(customerName, serialNumber, db);
			JSONObject jsonObject = new JSONObject();
			if (unitDetail!= null && !unitDetail.isEmpty())
			{
				jsonObject.put("SystemSN", unitDetail.get("SERIAL_NUMBER"));
				jsonObject.put("SystemPN", unitDetail.get("ITEM_NUMBER"));
				jsonObject.put("Model", unitDetail.get("MODEL"));
				Object obj = unitDetail.get("WARRANTY_EXPIRED_DATE");
				jsonObject.put("WarrantyExpiredDate", (obj==null?"":obj));
				jsonObject.put("LastShippedCountry", unitDetail.get("COUNTRY"));
				
				Object revisionNo = unitDetail.get("REVISION_NO");
				if (revisionNo != null)
				{
					String[] biosEcfw = ((String) revisionNo).split("-");
					jsonObject.put("BIOS", biosEcfw[0]);
					jsonObject.put("ECFW", biosEcfw[1]);
				}
				else
				{
					jsonObject.put("BIOS", "");
					jsonObject.put("ECFW", "");
				}
				jsonObject.put("MACaddress", unitDetail.get("LANCODE"));
				jsonObject.put("IMEI", unitDetail.get("IMEI"));
				
				Object uuid = unitDetail.get("UUID");
				jsonObject.put("UUID", (uuid==null?"":uuid));
			}
			else
			{
				jsonObject.put("SystemSN", "");
				jsonObject.put("SystemPN", "");
				jsonObject.put("Model", "");
				jsonObject.put("WarrantyExpiredDate", "");
				jsonObject.put("LastShippedCountry", "");
			}
			 
			this.outputJson(jsonObject, response);
			
		}
		return null;
	}	
 
}
