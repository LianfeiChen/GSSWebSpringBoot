package com.mitac.struts;

import java.sql.SQLException;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

//import org.apache.commons.collections4.CollectionUtils;
//import org.apache.commons.lang3.time.DateUtils;
//
//import com.getac.gss.constants.PSServiceType;
import com.mitac.db.DBBean;
import com.mitac.utils.JavaLangUtil;

import MSS.Query.HashCategory;

public class CommonAjaxServiceBean {
	private DBBean db;
	@SuppressWarnings("unused")
	private CommonAjaxActionForm form;

	public CommonAjaxServiceBean(DBBean db) {
		this.db = db;
	}

	// constructor
	public CommonAjaxServiceBean(DBBean db, CommonAjaxActionForm form) {
		this.db = db;
		this.form = form;
	}

	/**
	 * get address info by address id
	 * 
	 * @param addressId
	 *            : address id
	 * @return address info if found, else null
	 * @throws SQLException
	 */
	public Map<String, Object> getAddressById(String addressId) throws SQLException {
		String sql = "SELECT oa.org_id,oa.COMPANY_NAME org_eng_name, oa.addrl1, oa.addrl2,oa.DISTRICT,  oa.city, "
			+ "       NVL (oa.STATE, oa.PROVINCE) state,oa.PROVINCE, oa.COUNTY, oa.POSTCODE, oa.country,   "
			+ "       oa.CONTACT_FIRNAME,oa.CONTACT_SURNAME, oa.CELL_PHONE, oa.TELEPHONE, oa.E_MAIL, oa.FAX "
			+ "  FROM org_address oa  " 
			+ " WHERE oa.ADDR_SYS_ID = :ADDRESS_ID  ";
		Map<String, Object> params = JavaLangUtil.buildMap("ADDRESS_ID", addressId);
		List<Map<String, Object>> vList = db.getQueryByNamedParam(sql, params);
		if (null == vList)
			return null;
		return vList.get(0);
	}

	/**
	 * calculate standard warranty expiry date and unit ship date logic: try in
	 * table gs_dw_warranty_details first; then try in PSS if not found in
	 * previous table
	 * 
	 * @param sn
	 * @param expiryDate
	 * @param unitShipDate
	 * @return
	 * @throws SQLException
	 */
	/*private boolean getStandardWarrantyDates(String sn, Date expiryDate, Date unitShipDate) throws SQLException {
		// get last expiry date and unit ship date in GS_DW_WARRANTY_DETAILS
		String sql = "SELECT   warranty_expired_date, Ship_date,  add_months(trunc(ship_date), warranty_month) std_expiry_date  "
						+ "    FROM gs_dw_warranty_details  "
						+ "   WHERE serial_number = :SN  "
						+ "ORDER BY warranty_expired_date DESC ";
		Map<String, Object> params = JavaLangUtil.buildMap("SN", sn);
		List<Map<String, Object>> warInfo = db.getQueryByNamedParam(sql, params);
		if (CollectionUtils.isEmpty(warInfo)) {
			// not found in standard warranty table
			// then try standard warranty in PSS
			sql = "SELECT s.serial_number, CAST (m.invoice_date AS DATE)  SHIP_DATE, "
							+ "	add_months(trunc(CAST (m.invoice_date AS DATE)), cover_month) WARRANTY_EXPIRED_DATE"
							+ "  FROM pss_quotation_main m, pss_quotation_sn s, pss_quotation_detail d,"
							+ "		 ps_list pl, ps_service_type_map psm  "
							+ " WHERE m.quotation_sys_id = s.quotation_sys_id  "
							+ "   AND d.quotation_sys_id = s.quotation_sys_id  "
							+ "   AND pl.service_pn = d.service_pn  " + "   AND pl.service_pn = psm.service_pn  "
							+ "   AND psm.service_type = '" + PSServiceType.STANDARD_WARRANTY.toString() + "'  " // 20
																													// standard
																													// warranty
							+ "   AND s.serial_number =:SN ";
			warInfo = db.getQueryByNamedParam(sql, params);

		}
		if (CollectionUtils.isEmpty(warInfo))
			return false;// not found standard warranty

		Date calcExpiryDate = (Date) warInfo.get(0).get("WARRANTY_EXPIRED_DATE");
		Date calcUnitShipDate = (Date) warInfo.get(0).get("SHIP_DATE");
		if (calcExpiryDate == null || calcUnitShipDate == null)
			return false;// no standard expiry date or ship date
		// deep copy dates
		expiryDate.setTime(calcExpiryDate.getTime());
		unitShipDate.setTime(calcUnitShipDate.getTime());
		return true;
	}
	*/

	/**
	 * calculate premium service warranty expiry date by its unit ship date
	 * 
	 * @param warInfo
	 *            : warranty info
	 * @param expiryDate
	 *            : current expiry date
	 * @param unitShipDate
	 *            : unit ship date
	 * @return new expiry date
	 */
	/*private Date calcSpecialWarrantyExpiry(List<Map<String, Object>> warInfo, Date expiryDate, Date unitShipDate) {
		Date newExpiryDate = expiryDate;
		for (Map<String, Object> warMap : warInfo) {
			// reset expiry date if the new calculated expiry date > current
			// expiry date
			Object oCoverMonth = warMap.get("COVER_MONTH");
			if (null != oCoverMonth) {
				// calculate by cover month + unitShipDate
				int nCoverMonth = ((Number) oCoverMonth).intValue();
				Date calcExpiryDate = DateUtils.addMonths(unitShipDate, nCoverMonth);
				if (calcExpiryDate.after(newExpiryDate))
					newExpiryDate = calcExpiryDate;
			}
		}
		return newExpiryDate;
	}
	*/

	/*
	 * get expiry date by SN logic: 1. check in special warranty, if found
	 * return expiry date 2. then get standard warranty (GS_DW_WARRANTY_DETAILS
	 * or Standard warranty in PSS), if not found, return null. 3. check PSS
	 * Extension: if found, return the calculated expiry date 4. check in Oracle
	 * ERP Premium Service (MOE_WARRANTY_DETAIL_V): if found return calculated
	 * expiry date else return standard expiry date
	 */
	public Date getExpiryDate(String sn) throws SQLException {
		// validate SN
		sn = sn.toUpperCase();// make it uppercase
		String sql = "select update_warranty.getExpiryDate(:SN,'SYSTEM') expiry_date from dual ";
		Map<String, Object> params = JavaLangUtil.buildMap("SN", sn);
		Object oExpiryDate = db.queryColumnOfFirstRecord(sql, params, "EXPIRY_DATE");
		Date expiryDate = oExpiryDate instanceof Date?(Date)oExpiryDate:null;
		/*
		// query it from table Warranty_Special_Info
		String sql = "SELECT   warranty_end_date  " + "    FROM warranty_special_info  " + "   WHERE sn =:SN "
						+ "ORDER BY warranty_end_date DESC";
		Map<String, Object> params = JavaLangUtil.buildMap("SN", sn);
		List<Map<String, Object>> warInfo = db.getQueryByNamedParam(sql, params);
		if (CollectionUtils.isNotEmpty(warInfo)) {
			return (Date) warInfo.get(0).get("WARRANTY_END_DATE");
		}

		// get last expiry date and unit ship date in GS_DW_WARRANTY_DETAILS or
		// standard warranty in PSS
		Date expiryDate = new Date();
		Date unitShipDate = new Date();
		if (!getStandardWarrantyDates(sn, expiryDate, unitShipDate))
			return null;// no standard expiry date or ship date

		// check by PSS (extension)+GS_DW_WARRANTY_DETAILS
		String battExt = PSServiceType.BATTERY_EXTENSION.toString();
		String unitExt = PSServiceType.UNIT_EXTENSION.toString();
		sql = "SELECT s.serial_number, CAST (m.invoice_date AS DATE) invoice_date, pl.cover_month, pl.extended_month "
						+ "  FROM pss_quotation_main m, pss_quotation_sn s, pss_quotation_detail d,"
						+ "		 ps_list pl, ps_service_type_map psm  "
						+ " WHERE m.quotation_sys_id = s.quotation_sys_id  "
						+ "   AND d.quotation_sys_id = s.quotation_sys_id  " + "   AND pl.service_pn = d.service_pn  "
						+ "   AND pl.service_pn = psm.service_pn  " + "   AND psm.service_type IN ('" + battExt
						+ "', '" + unitExt + "')  " // 1 battery extension, 5
													// unit extension
						+ "   AND s.serial_number =:SN ";
		warInfo = db.getQueryByNamedParam(sql, params);
		if (!CollectionUtils.isEmpty(warInfo)) {
			return calcSpecialWarrantyExpiry(warInfo, expiryDate, unitShipDate);
		}
		// if not found in PSS, then try MOE_WARRANTY_DETAIL_V (extension)
		// +GS_DW_WARRANTY_DETAILS
		sql = "SELECT d.serial_number, pl.cover_month, pl.extended_month, pl.description  "
						+ "  FROM MOE_WARRANTY_DETAIL_V d, ps_list pl, ps_service_type_map psm  "
						+ " WHERE  pl.service_pn = d.warranty_item  " + "   AND pl.service_pn = psm.service_pn  "
						+ "   AND psm.service_type IN ('" + battExt + "', '" + unitExt + "')  "
						+ "   AND d.serial_number =:SN ";
		warInfo = db.getQueryByNamedParam(sql, params);
		if (!CollectionUtils.isEmpty(warInfo)) {
			return calcSpecialWarrantyExpiry(warInfo, expiryDate, unitShipDate);

		}
		*/
		return expiryDate;
	}

	/**
	 * get Unit warranty, model, pn etc by sn
	 * 
	 * @param sn
	 *            : unit sn
	 * @return : unit info
	 * @throws SQLException
	 */
	public Map<String, Object> getUnitInfoBySn(String sn) throws SQLException {
		String sql = "   select  c.com_part_sys_id, c.com_model_id, c.com_part_id, g.ship_date,NVL(INSTALLBASE_UTIL.getFactoryPN(:SN),c.com_part_id) GTK_SHIP_PN, "
						+ "        mss_util.code2name (c.com_model_id, 'model') com_model_name "
						+ "			,update_warranty.getExpiryDate(:SN,'SYSTEM') WARRANTY_EXPIRED_DATE"
						+ "        ,case when update_warranty.getExpiryDate(:SN,'SYSTEM')>sysdate then '0' else '1' end warranty"
						+ "         from GS_DW_WARRANTY_DETAILS  g, com_part c "
						+ "		where serial_number=:SN AND g.ITEM_NUMBER = c.com_part_id"
						+ "         order by WARRANTY_EXPIRED_DATE desc";
		Map<String, Object> params = JavaLangUtil.buildMap("SN", sn);
		List<Map<String, Object>> vList = db.getQueryByNamedParam(sql, params);
		if (null == vList)
			return null;
//		Date expDate = getExpiryDate(sn);
//		if (null != expDate) {
//			// reset warranty expiry date
//			vList.get(0).put("WARRANTY_EXPIRED_DATE", expDate);
//			String iow = expDate.after(new Date()) ? "0" : "1";
//			vList.get(0).put("WARRANTY", iow);
//		}
		return vList.get(0);
	}

	/**
	 * get category list by rma Group with specified language
	 * 
	 * @param buSite
	 *            : rugged or commercial laptops
	 * @param rmaGroup
	 *            : rma group (KC or not KC)
	 * @param sLang
	 *            : language
	 * @return category list
	 * @throws SQLException
	 */
	public Hashtable<?, ?>[] getCategory(String buSite, String rmaGroup, String sLang) throws SQLException {
		Hashtable<?, ?>[] hash = null;

		HashCategory oHash = new HashCategory(db);
		if (null == buSite)
			buSite = "IBU";
		else {
			if (buSite.equals("R00029"))
				buSite = "PBU";
			else if (buSite.equals("R00035"))
				buSite = "IBU";
		}

		if (!rmaGroup.equals("2")) {
			hash = oHash.getCategoryList(buSite, rmaGroup, sLang);
		} else {
			hash = oHash.getCategoryPartList(rmaGroup, sLang);
		}

		return hash;

	}

	/**
	 * get model by category
	 *
	 * @param category
	 *            : category id
	 * @throws SQLException
	 */
	public List<Map<String, Object>> getModelList(String category) throws SQLException {
		// for multi language.
		String sql = "  select * from com_model where upper(PM_PART_CATEGORY_SYS_ID) ='" + category.toUpperCase() + "'"
						+ " and STATUS = 1 order by COM_MODEL_NAME";
		return db.getQueryByNamedParam(sql, null);
	}

	/**
	 * check user if it exists
	 * 
	 * @param username
	 * @return empty string if this username not used, else return the
	 *         emp_sys_id or org_id that has this username
	 * @throws SQLException
	 */
	public String checkUserName(String username) throws SQLException {
		// check in emp_agent
		String strSQL = "select emp_pid, emp_sys_id from emp_agent   where Lower(emp_pid)=Lower(:USERNAME)";
		Map<String, Object> params = JavaLangUtil.buildMap("USERNAME", username);
		List<Map<String, Object>> vResult = db.getQueryByNamedParam(strSQL, params);
		if (null != vResult) {
			return (String) vResult.get(0).get("EMP_SYS_ID");
		}
		// check in organization
		strSQL = " select ORG_ID from organization   where Lower(ORG_PASSID)=Lower(:USERNAME)";
		vResult = db.getQueryByNamedParam(strSQL, params);
		if (null != vResult) {
			return (String) vResult.get(0).get("ORG_ID");
		}
		return "";
	}

}
