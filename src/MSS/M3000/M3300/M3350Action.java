package MSS.M3000.M3300;


import java.sql.SQLException;
import java.util.ArrayList;

import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.upload.FormFile;
import org.apache.struts.util.LabelValueBean;
import MSS.Query.HashCategory;
import MSS.Query.MsgTagBean;
import MSS.Query.RMAApplyBean;
import MSS.Query.selListBean;
import com.mitac.db.DBBean;
import com.mitac.excel.HandleExcel;
import com.mitac.struts.MSSAction;
import com.mitac.utils.Calendar;
import com.mitac.utils.ListTool;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;

public class M3350Action extends MSSAction {
	@Override
	public ActionForward processAction(ActionMapping actionMapping, ActionForm actionForm, HttpServletRequest request,
					HttpServletResponse response, DBBean oDB) throws Exception {
		M3350ActionForm form = (M3350ActionForm) actionForm;
		HttpSession session = request.getSession();
		String sub = NullTranslator.avoidNull(form.getSub());
		String emp_sys_id = (String) session.getAttribute("emp_sys_id");
		String comid = (String) session.getAttribute("com_sys_id");
		String nextPage = "m3350";
		List<Object> rmaList=null;

		M3350ExcelBean localFile = new M3350ExcelBean(form);
		FormFile excelFile = null;
		excelFile = form.getFileExcel();
		if (sub.equals("INIT") || sub.equals("return")) {
			form.setRmaType("RTB");
			M3347Bean oBean = new M3347Bean(oDB);
			initPage(nextPage, form, oBean, oDB, session);
		}else if(sub.equals("download")){
			nextPage="m3350_excel";
		}else if (sub.equals("APPLY")) {
			nextPage = "m3350Success";
			// check if excel file is too big
			if (excelFile.getFileSize() > 1024000) {
				throw new MSSException("File Size is too big, should <1M");
			}
			HandleExcel he = new HandleExcel();
			he.createExcel(excelFile);
			Hashtable<String, Object>[] data = he.readWholeExcelSheet(0, true);
			if (data != null) {
				 rmaList = localFile.applyRmaByExcel(data, oDB, comid, request, session, emp_sys_id);
			}

			form.setRmaList(rmaList);
		}

		return actionMapping.findForward(nextPage);

	}

	private void initPage(String nextPage, M3350ActionForm form, M3347Bean oBean, DBBean oDB, HttpSession session)
					throws SQLException {
		if (nextPage.equals("m3350")) {
			String emp_sys_id = (String) session.getAttribute("emp_sys_id");
			String comid = (String) session.getAttribute("com_sys_id");
			// acquire shipping address list
			List<LabelValueBean> addrList = oBean.getShipAddress(comid);
			form.setShipaddressList(addrList);
			// set default ship address from login user default ship address
			String shipping_address_id = "";
			if (emp_sys_id != null && !emp_sys_id.equals("")) {
				Map<String, Object> hash = new RMAApplyBean().getDefaultAddress(oDB, emp_sys_id);
				if (hash != null) {
					shipping_address_id = hash.get("DEFAULT_SHIP_ADDRESS_ID").toString();
				}
			}
			if (shipping_address_id.equals("")) {
				shipping_address_id = NullTranslator.avoidNull(form.getShipping_address_id());// from
			}
			form.setShipping_address(shipping_address_id);
			// set default pickup address
			String pickupAddressId = shipping_address_id;
			if (pickupAddressId.isEmpty()) {
				pickupAddressId = NullTranslator.avoidNull(form.getPickup_address_sys_id());// from
																							// page
			}
			form.setPickup_address(pickupAddressId);

			// acquire product type (Rugged Notebook or Commercial Notebook)
			final String DEFAULT_PRODUCT_CATEGORY = "R00035";
			selListBean selBean = new selListBean();
			selBean.setListcode("Product_Type");
			Vector<Hashtable<String, Object>> vBu = selBean.selectList(oDB);
			ArrayList<LabelValueBean> lstBu = ListTool.convert2LabelValueList(vBu, "SELECT_NAME", "SELECT_ID", false);
			form.setBuList(lstBu);
			form.setUserCategory(DEFAULT_PRODUCT_CATEGORY);// default is rugged

			// acquire Model List
			String tagLang = (String) session.getAttribute("TAG_LANG");

			// form.setModelList(oBean.getModelList(DEFAULT_PRODUCT_CATEGORY,
			// tagLang));

			// acquire country list
			Vector<Hashtable<String, Object>> vCountry = oBean.getCountryList(oDB);
			ArrayList<LabelValueBean> lstCountry = ListTool.convert2LabelValueList(vCountry, "AREA_EN_NAME",
							"AREA_EN_NAME", false);
			form.setCountryList(lstCountry);
			form.setCountry("USA");// set default as USA

			// acquire usa state list
			List<LabelValueBean> lstState = oBean.getSelectType("USA State");
			form.setStateList(lstState);

			// acquire Symptom list
			List<LabelValueBean> lstSymptom = oBean.getSelectType("RMA_SYMPTOM");
			form.setSymptomList(lstSymptom);

			// acquire rmagroup
			List<LabelValueBean> lstRMAGroup = oBean.getSelectType("GENERAL_CATEGORY");
			form.setRmaGroupList(lstRMAGroup);

			// acquire category
			HashCategory hc = new HashCategory();
			Vector<Hashtable<String, Object>> vCate = hc.getCategoryList(oDB, "IBU", "1");
			ArrayList<LabelValueBean> lstCate = ListTool.convert2LabelValueList(vCate, "PM_PART_CATEGORY_NAME",
							"PM_PART_CATEGORY_SYS_ID", false);
			form.setCategoryList(lstCate);

			// acquire accessory list
			MsgTagBean msgTagBean = new MsgTagBean(oDB);
			Vector<Hashtable<String, Object>> vResult = oBean.getAccessoryList();
			msgTagBean.changeVectorMsgTagByLang(vResult, tagLang, "ACCESSORY", "SELECT_NAME");
			form.setListAccessory(vResult);

			// set leg 1 delivery time slot
			// List<LabelValueBean> timeSlotList =
			// oBean.getLeg1DeliveryTimeSlotList();
			// form.setAppointedDeliveryTimeList(timeSlotList);
			String deliveryDate = Calendar.getNextBusinessDay('-');// get next
																	// work date
			form.setAppointedLeg1DeliveryDate(deliveryDate);
		}
	}

	
	
}
