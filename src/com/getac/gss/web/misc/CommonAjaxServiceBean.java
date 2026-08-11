package com.getac.gss.web.misc;

import java.sql.SQLException;
import java.util.Date;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import com.mitac.db.DBBean;
import com.mitac.utils.JavaLangUtil;

import MSS.Query.HashCategory;

public class CommonAjaxServiceBean {
	private final DBBean db;

	// constructor
	public CommonAjaxServiceBean(DBBean db) {
		this.db = db;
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
        return oExpiryDate instanceof Date?(Date)oExpiryDate:null;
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
		Hashtable<?, ?>[] hash;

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

