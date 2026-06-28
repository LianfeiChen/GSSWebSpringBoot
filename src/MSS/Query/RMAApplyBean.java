package MSS.Query;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

//import org.apache.commons.collections4.CollectionUtils;

import com.mitac.db.DBBean;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.NullTranslator;

public class RMAApplyBean
{
	/**
	 * get default ship and bill address by login user id
	 *
	 * @param emp_sys_id:
	 *            login user id
	 * @return: list of hashmap with BILL and SHIP addresses pair
	 * @throws SQLException
	 */
	public Map<String, Object> getDefaultAddress(DBBean oDB, String emp_sys_id)
		throws SQLException
	{
		String sql = " select DEFAULT_SHIP_ADDRESS_ID,DEFAULT_BILL_ADDRESS_ID from employee "
			+ " where emp_sys_id =  :EMP_SYS_ID ";
		Map<String, Object> params = JavaLangUtil.buildMap("EMP_SYS_ID", emp_sys_id);
		List<Map<String, Object>> addrList = oDB.getQueryByNamedParam(sql, params);
		return null == addrList ? null : addrList.get(0);
	}

	/**
	 * get default address id by customer org id
	 * 
	 * @param oDB : DBBean
	 * @param orgId : customer org id
	 * @param addrType : address type, "1" means ship to, "2" means bill to
	 * @return address id
	 * @throws SQLException
	 */
	public String getDefaultAddressByCustomerId(DBBean oDB, String orgId, String addrType) throws SQLException
	{
		String sql = "SELECT addr_sys_id   FROM org_address "
			+ "	WHERE  org_id=:ORG_ID AND addr_type =:ADDR_TYPE "
			+ " order by  primary_flag, addr_sys_id desc";
		Map<String, Object> params = JavaLangUtil.buildMap("ORG_ID", orgId,
			"ADDR_TYPE", addrType);
		List<Map<String, Object>> addrList = oDB.getQueryByNamedParam(sql, params);
		if (addrList != null)
		{
			return addrList.get(0).get("ADDR_SYS_ID").toString();
		}
		return null;
	}
    /**
     * calculate next RMA ID
     *
     * @param db: DB
     * @param return_by: "A" means unit RMA, "B" means MB RMA, "C" means key  parts RMA
     * @return next RMA ID
     * @throws SQLException
     */
    public String getRmaSeq(DBBean db, String return_by)
            throws SQLException {
        return getRmaSeq(db, return_by,"R");
    }

    /**
     * calc next rma number
     * @param db
     * @param return_by
     * @param prefix : rma number prefix, "R" for RMA, "V" for veretos, "P" for parts order,"D" for demo
     * @return
     * @throws SQLException
     */
	public String getRmaSeq(DBBean db, String return_by, String prefix)
		throws SQLException
	{
		//RMA No last sequence digits length
		final int RMA_SEQ_LEN=5; 
		if (prefix == null)
			prefix = "R";
		String sql = " SELECT '" + prefix + "'||TO_CHAR(sysdate,'YYMM')||'" + return_by + "'"
			+ "	||decode(SIGN(length(rma_line_seq.nextval)-:RMA_SEQ_LEN), "
			+ "		1,substr(rma_line_seq.currval,-:RMA_SEQ_LEN,:RMA_SEQ_LEN),"
			+ "		LPAD(rma_line_seq.currval,:RMA_SEQ_LEN,'0')) rma_line_sys_id"
			+ "  FROM dual";
		Map<String, Object> params = JavaLangUtil.buildMap("RMA_SEQ_LEN", RMA_SEQ_LEN);
		List<Map<String, Object>> hash = db.getQueryByNamedParam(sql,params);
		return (String) (hash.get(0)).get("RMA_LINE_SYS_ID");
	}
	/**
	 * calculate TPM by customer id, shipping country and rmaCategory using
	 * table tpm_customer_link, ORACLE_CUSTOMER_MAP, tpm_rma_setup_extra
	 *
	 * @param shippingCountry: shipping country
	 * @param customer_sys_id: customer id
	 * @param rmaCategory:rma category like 'RUG','MB_RUG','KC_RUG'
	 * @param sn: rma device sn
	 * @param rmaType: rma type like 'RTB','AES',DOA','CAR'
	 * @param pickupCountry: For CAR RMA use, the pickup country
	 * @return tpm ID if found, else return empty string
	 * @throws SQLException
	 */
	public String calcTPM(DBBean oDB, String shippingCountry, String customer_sys_id,
		String rmaCategory, String sn, String rmaType, String pickupCountry) throws SQLException {
		UnitWarrantyInfoBean uwib = new UnitWarrantyInfoBean();
		List<Map<String, Object>> prodInfo = StringUtils.isNotEmpty(sn)?uwib.getProductInfoList(sn, oDB):null;
		String projectName ="";
		String sql ;
		Map<String, ?> params;
		if(CollectionUtils.isNotEmpty(prodInfo)) {
			String pn = NullTranslator.avoidNull(prodInfo.get(0).get("ITEM_NUMBER"));
			if(StringUtils.isNotEmpty(pn)) {
				sql = "select r.project from PROJECT_PN_MAP r where :PN like PN_PREFIX||'%'";
				params=JavaLangUtil.buildMap("PN",pn);
				projectName=NullTranslator.avoidNull(oDB.queryColumnOfFirstRecord(sql, params, "PROJECT"));
			}
		}
		sql = "select tpm_rma_edi.calcTpm(:COUNTRY, :CUSTOMER_ID, :RMA_CATEGORY,:SN,:RMA_TYPE,:PROJECT,:PICKUP_COUNTRY) tpm_id from dual";
		params=JavaLangUtil.buildMap("COUNTRY",shippingCountry,
			"CUSTOMER_ID", NullTranslator.avoidNull(customer_sys_id),
			"RMA_CATEGORY",NullTranslator.avoidNull(rmaCategory),
			"SN",NullTranslator.avoidNull(sn),
			"RMA_TYPE",NullTranslator.avoidNull(rmaType) ,
			"PROJECT", projectName,
			"PICKUP_COUNTRY", NullTranslator.avoidNull(pickupCountry)
			);
		return NullTranslator.avoidNull(oDB.queryColumnOfFirstRecord(sql, params, "TPM_ID"));
	}
	public String calcTPM(DBBean oDB, String shippingCountry, String customer_sys_id,
		String rmaCategory, String sn, String rmaType) throws SQLException
	{
		return calcTPM(  oDB,   shippingCountry,   customer_sys_id,
			  rmaCategory,   sn,   rmaType, "") ;
	}
	
	//get tpm list (including id, name and address)
	public List<Map<String, Object>> getTPMList(DBBean oDB, String shippingCountry, String customer_sys_id,
			String rmaCategory, String sn, String rmaType, String pickupCountry) throws SQLException {
			UnitWarrantyInfoBean uwib = new UnitWarrantyInfoBean();
			List<Map<String, Object>> prodInfo = uwib.getProductInfoList(sn, oDB);
			String projectName ="";
			String sql ;
			Map<String, ?> params;
			if(CollectionUtils.isNotEmpty(prodInfo)) {
				String pn = NullTranslator.avoidNull(prodInfo.get(0).get("ITEM_NUMBER"));
				if(StringUtils.isNotEmpty(pn)) {
					sql = "select r.project from PROJECT_PN_MAP r where :PN like PN_PREFIX||'%'";
					params=JavaLangUtil.buildMap("PN",pn);
					projectName=NullTranslator.avoidNull(oDB.queryColumnOfFirstRecord(sql, params, "PROJECT"));
				}
			}
			sql = "select tpm_rma_edi.calc_tpm_list(:COUNTRY, :CUSTOMER_ID, :RMA_CATEGORY,:SN,:RMA_TYPE,:PROJECT,:PICKUP_COUNTRY) tpm_id from dual";
			params=JavaLangUtil.buildMap("COUNTRY",shippingCountry,
				"CUSTOMER_ID", NullTranslator.avoidNull(customer_sys_id),
				"RMA_CATEGORY",NullTranslator.avoidNull(rmaCategory),
				"SN",NullTranslator.avoidNull(sn),
				"RMA_TYPE",NullTranslator.avoidNull(rmaType) ,
				"PROJECT", projectName,
				"PICKUP_COUNTRY", NullTranslator.avoidNull(pickupCountry)
				);
			String tpmIds = NullTranslator.avoidNull(oDB.queryColumnOfFirstRecord(sql, params, "TPM_ID"));
			sql = "SELECT tpm_id, mss_util.get_forwarder(tpm_id) tpm_name, " + 
					"    org_util.getAddress (org_util.getDefaultAddressId (tpm_id, '1')) ship_address " + 
					"FROM   (SELECT	   Regexp_substr ( :tpms, '[^,]+', 1, Level) tpm_id " + 
					"		FROM	   Dual " + 
					"		CONNECT BY Regexp_substr ( :tpms, '[^,]+', 1, Level) IS NOT NULL)";
			params = JavaLangUtil.buildMap("tpms", tpmIds);
			return oDB.getQueryByNamedParam(sql, params);
	}
}
