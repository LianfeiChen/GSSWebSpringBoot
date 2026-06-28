package com.getac.gss.service.rma;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import com.getac.gss.constants.AddressType;
import com.getac.gss.dao.ORMTable;
//import com.getac.gss.vo.org.Map<String,Object>;
import com.mitac.db.DBBean;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.NullTranslator;

import MSS.Query.RMAApplyBean;
 
/**
 * Address Bean
 * 
 * @author LianFei
 *
 */
public class AddressBean
{
	private DBBean db;

	public AddressBean(DBBean db)
	{
		this.db = db;
	}

	/**
	 * get Address Info by Address Sys Id
	 * 
	 * @param addressSysId:
	 * @return Map<String,Object>: Address Info
	 * @throws SQLException 
	 * @throws Exception
	 */
	public Map<String, Object> getAddressByAddressSysId(String addressSysId) throws SQLException
	{
		String sql = "SELECT   oa.company_name, oa.addrl1, oa.addrl2, oa.city, oa.county, oa.province, oa.state, oa.postcode, oa.country, "
			+ " oa.telephone, oa.e_mail,  oa.contact_firname || ' ' || oa.contact_surname contact_name, oa.location_name,"
			+ " oa.ADDR_TYPE, oa.ADDR_SYS_ID, oa.PRIMARY_FLAG , oa.vat_number  "
			+ "    FROM org_address  oa "
			+ "   WHERE oa.ADDR_SYS_ID = :ADDR_ID  ";
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("ADDR_ID", addressSysId);
		List<Map<String, Object>> data = db.getQueryByNamedParam(sql, params);
		if (CollectionUtils.isEmpty(data)) return null;
		return data.get(0);
	}

	/**
	 * get address list by org_id and address type (optional)
	 * 
	 * @param orgId : org_id
	 * @param addrType: address type, if it is null, fetch all addresses
	 * @return address list (primary address will be at the top)
	 * @throws SQLException 
	 */

	public List<Map<String, Object>> getAddressByOrgId(String orgId, AddressType addrType) throws SQLException
	{
		String sql = "SELECT   oa.company_name, oa.addrl1, oa.addrl2, oa.city, oa.county, oa.province, oa.state, oa.postcode, oa.country, "
			+ " oa.telephone, oa.e_mail,  oa.contact_firname || ' ' || oa.contact_surname contact_name, oa.location_name ,"
			+ "	 oa.ADDR_TYPE, oa.ADDR_SYS_ID, oa.PRIMARY_FLAG, area.area_abbr_name "
			+ "    FROM org_address  oa, area "
			+ "   WHERE oa.ORG_ID = :ORG_ID and oa.country = area.area_en_name ";
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("ORG_ID", orgId);
		if (null != addrType)
		{
			sql += " AND addr_type=:ADDR_TYPE ";
			params.put("ADDR_TYPE", addrType.toString());
		}
		sql += "		ORDER BY nvl(primary_flag,'N') DESC ";
		List<Map<String, Object>> data = db.getQueryByNamedParam(sql, params);
		if (CollectionUtils.isEmpty(data)) return null;
		return data;
		 
	}

	/**
	 * update an address
	 * 
	 * @param addressId: address ID
	 * @param addrVo : address info
	 * @return error message if it fails
	 * @throws SQLException 
	 */
	public String updateAddress(String addressId, Map<String, Object> addrVo) throws SQLException
	{
		ORMTable addrTable= new ORMTable("EP","ORG_ADDRESS", new String[]{"ADDR_SYS_ID"});
		String errMsg = addrTable.getRecord(db, new String[] {addressId});
		if(errMsg!=null)
			return errMsg;
		addrTable.submitRecord(db, addrVo);
		return null;
	}

	/**
	 * create a new address
	 * 
	 * @param customerOrgId : customer org_id
	 * @param addrVo : address info
	 * @param empSysId: operator emp_sys_id
	 * @throws SQLException 
	 */

	public String createAddress(String customerOrgId, Map<String, Object> addrVo, String empSysId) throws SQLException
	{
		ORMTable addrTable= new ORMTable("EP","ORG_ADDRESS", new String[]{"ADDR_SYS_ID"});
		addrTable.submitRecord(db, addrVo);
		return null;
	}

	/**
	 * delete an address
	 * 
	 * @param addressId: address ID
	 * @return 
	 * @throws SQLException 
	 */
	public String deleteAddress(String addressId) throws SQLException
	{
		ORMTable addrTable= new ORMTable("EP","ORG_ADDRESS", new String[]{"ADDR_SYS_ID"});
		String errMsg = addrTable.getRecord(db, new String[] {addressId});
		if(errMsg!=null)
			return errMsg;
		addrTable.deleteRecord(db);
		return null;
	}
	/**
	 * create formatted address string by address Map (ref table: ORG_ADDRESS)
	 * Ex: 1600 Amphitheatre Parkway, Mountain View, CA 94043, USA 
	 * @param addrInfo address map
	 * @return formatted address string
	 */
	public String formatAddress(Map<String,Object> addrInfo)
	{
		//ADDRL1, ADDRL2, CITY, STATE POSTCODE, COUNTRY
		StringBuilder addrStr = new StringBuilder(); 
		addrStr.append(NullTranslator.avoidNull(addrInfo.get("ADDRL1")));
		String addrItem = NullTranslator.avoidNull(addrInfo.get("ADDRL2"));
		if(StringUtils.isNotBlank(addrItem))
			addrStr.append(", "+addrItem);
		addrStr.append(", "+NullTranslator.avoidNull(addrInfo.get("CITY")));
		addrItem = NullTranslator.avoidNull(addrInfo.get("STATE"));
		if(StringUtils.isNotBlank(addrItem))
			addrStr.append(", "+addrItem);
		addrItem = NullTranslator.avoidNull(addrInfo.get("POSTCODE"));
		if(StringUtils.isNotBlank(addrItem))
			addrStr.append(addrItem);
		addrStr.append(", "+NullTranslator.avoidNull(addrInfo.get("COUNTRY")));
		return addrStr.toString();
	}

	/**
	 * get vat number by login default bill address or company default bill ship address
	 * @param empSysId : login user id
	 * @param comSysId : company id
	 * @return vat number if exists
	 * @throws SQLException
	 * @created on Jun 18, 2018
	 */
	public String getVATNumber(String empSysId,String comSysId) throws SQLException {
		RMAApplyBean applyBean = new RMAApplyBean();
		//try to get the vat number by login user's default bill address
		String billAddrId = null;
		Map<String, Object> hash = applyBean.getDefaultAddress(db,empSysId);
		if(null!=hash) {
			billAddrId =  NullTranslator.avoidNull(hash.get("DEFAULT_BILL_ADDRESS_ID"));
		}
		if(StringUtils.isEmpty(billAddrId))
			billAddrId = applyBean.getDefaultAddressByCustomerId(db, comSysId, AddressType.ORG_BILL_ADDRESS.toString());
		if(StringUtils.isNotEmpty(billAddrId)) {
			hash = this.getAddressByAddressSysId(billAddrId);
			if(null!=hash) {
				String vatNum = NullTranslator.avoidNull(hash.get("VAT_NUMBER"));
				if(!vatNum.isEmpty())
					return vatNum;
			}
		}
		//or get vat number from the latest quote
		String sql = "SELECT qo.vat_number, rm.customer_sys_id  "
			+ " FROM quotation_oow qo, rma_main rm, rma_detail rd  "
			+ "   WHERE  rm.customer_sys_id = :customerId  "
			+ "   AND rm.rma_batch_sys_id = rd.rma_batch_sys_id  "
			+ "   AND rd.rma_line_sys_id = qo.rma_no  "
			+ "   AND qo.vat_number IS NOT NULL  "
			+ "ORDER BY qo.quot_date DESC  ";
		Map<String, Object> params = JavaLangUtil.buildMap("customerId",comSysId);
		Object vatNum = db.queryColumnOfFirstRecord(sql, params, "VAT_NUMBER");
		return NullTranslator.avoidNull(vatNum);
	}
	/**
	 * update VAT number on login default bill address or company default bill address
	 * @param empSysId : login user id
	 * @param comSysId : company id
	 * @param vatNum : new vat num
	 * @throws SQLException
	 * @created on Jun 18, 2018
	 */
	public void updateVATNumber(String empSysId,String comSysId, String vatNum) throws SQLException {
		//check input
		if(StringUtils.isEmpty(vatNum))
			return;
		RMAApplyBean applyBean = new RMAApplyBean();
		//try to get the vat number by login user's default bill address
		String billAddrId = null;
		Map<String, Object> hash = applyBean.getDefaultAddress(db,empSysId);
		if(null!=hash) {
			billAddrId =  NullTranslator.avoidNull(hash.get("DEFAULT_BILL_ADDRESS_ID"));
		}
		if(StringUtils.isEmpty(billAddrId))
			billAddrId = applyBean.getDefaultAddressByCustomerId(db, comSysId, AddressType.ORG_BILL_ADDRESS.toString());
		if(StringUtils.isNotEmpty(billAddrId)) {
			String sql = "Update org_address set vat_number=:VAT_NUM where addr_sys_id=:ADDR_ID AND vat_number is null";
			Map<String, Object> params = JavaLangUtil.buildMap("VAT_NUM",vatNum, "ADDR_ID",billAddrId);
			db.executeDMLByNamedParam(sql, params );
		}
	}
}
