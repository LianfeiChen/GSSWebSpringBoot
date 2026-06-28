package com.getac.gss.service.rma;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.getac.gss.constants.QuoteCostType;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import com.mitac.db.DBBean;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.JavaLangUtil;
import static com.mitac.utils.NullTranslator.avoidNull;

import MSS.Query.RMAApplyBean;
import MSS.Query.UnitWarrantyInfoBean;

/**
 * quote bean for pre-RMA
 * @author LianFei
 *
 */
public class PreRMAQuoteBean
{
	//define open quote day limitation
	final static int PRE_RMA_QUOTE_LIMIT_DAYS= JavaLangUtil.parseInt(new ConfigSet().getConfig("GUSA_PRE_RMA_QUOTE_LIMIT_DAYS"));//45
	final static int EMEA_PRE_RMA_QUOTE_LIMIT_DAYS=JavaLangUtil.parseInt(new ConfigSet().getConfig("EMEA_PRE_RMA_QUOTE_LIMIT_DAYS"));//30
	private String actionEncode;
	
	//create 2 constructors
	public PreRMAQuoteBean(String actionEncode)
	{
		super();
		this.actionEncode = actionEncode;
	}
	public PreRMAQuoteBean()
	{
		
	}
	/**
	 * check if a active quote exists for the serial number provided
	 * @param sn
	 * @param com_sys_id
	 * @param db
	 * @return quote id if exists, else null
	 * @throws SQLException 
	 */
	public String findPreRMAQuote(String sn, String com_sys_id, DBBean db) throws SQLException
	{
		String sql ="SELECT pqm.QUOTE_SYS_ID  "
			+ "  FROM prerma_quote_main pqm  "
			+ " WHERE sn = :SN AND customer_org_id = :CUSTOMER_ORG_ID AND quote_status = '1' ";
		Map<String, Object> params = JavaLangUtil.buildMap("SN",sn,
			"CUSTOMER_ORG_ID",com_sys_id);
		List<Map<String, Object>> list = db.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isEmpty(list))
			return null;
		return avoidNull(list.get(0).get("QUOTE_SYS_ID"));
	}

	/**
	 * create a new pre RMA Quote
	 * @param sn
	 * @param com_sys_id
	 * @param primaryFaultArea
	 * @param problemCode
	 * @param db
	 * @param shipCountry 
	 * @return created quote id
	 * @throws SQLException 
	 */
	public String createPreRMAQuote(String sn, String comSysId, String empSysId, String shipCountry,
		String primaryFaultArea, String problemCode,double quoteFee, String currencyId,double vatRate,DBBean db) throws SQLException{
		return createPreRMAQuote(sn, comSysId,empSysId,shipCountry,
			primaryFaultArea,problemCode,quoteFee,null, currencyId,vatRate,null, db);
	}
	public String createPreRMAQuote(String sn, String comSysId, String empSysId, String shipCountry,
		String primaryFaultArea, String problemCode,double quoteFee,Double shipFee,String currencyId,double vatRate
		,String project, DBBean db) throws SQLException
	{
		//get quote id
		String sql="select 'Q'||to_char(sysdate,'yymmdd') || substr(QUOTATION_SEQ.nextval , -3, 3)||'a' seq from dual";
		List<Map<String, Object>> list = db.getQueryByNamedParam(sql, null);
		String quoteId = avoidNull(list.get(0).get("SEQ"));
		//get tpmId
		String tpmId = new RMAApplyBean().calcTPM(db, shipCountry, comSysId, 
        	new RMACreationBean().DEFAULT_PRODUCT_CATEGORY,sn, "RTB");
		//add main record
		sql="insert into MSS.PRERMA_QUOTE_MAIN  "
			+ "   (QUOTE_SYS_ID, CURRENCY, RATE, QUOTE_STATUS, CREATE_DATE, CREATE_BY,   "
			+ "   VAT, SN, CUSTOMER_NAME, CONTACT_EMAIL, TPM_SYS_ID,  "
			+ "   customer_org_id, primary_fault_id, symptom_id,"
			+ "		action_encode, project)  "
			+ " Values  "
			+ "   (:QUOTE_ID, :CURRENCY_ID, 1, '1', current_date, :EMP_SYS_ID,   "
			+ "   :VAT, :SN, mss_util.get_forwarder(:CUSTOMER_ORG_ID),'none',   :TPM_ID,  "
			+ "   :CUSTOMER_ORG_ID, :PRIMARY_FAULT_ID, :SYMPTOM_ID ,"
			+ "		:ACTION_ENCODE, :PROJECT "
			+ "   )  ";
		if(StringUtils.isEmpty(currencyId))
			currencyId = "2";//USD
		Map<String, Object> params = JavaLangUtil.buildMap("QUOTE_ID",quoteId,
			"CURRENCY_ID",currencyId,
			"EMP_SYS_ID",empSysId,
			"SN",avoidNull(sn).toUpperCase().trim(),
			"TPM_ID",tpmId,
			"CUSTOMER_ORG_ID",comSysId,
			"PRIMARY_FAULT_ID", avoidNull(primaryFaultArea),
			"SYMPTOM_ID", avoidNull(problemCode),
			"ACTION_ENCODE",avoidNull(actionEncode),
			"PROJECT", avoidNull(project),
			"VAT",vatRate
			); 
		db.executeDMLByNamedParam(sql, params);
		
		//add quote detail record
		sql="insert into MSS.PRERMA_QUOTE_DETAIL  "
		+ "   (QUOTE_LINE_SYS_ID, QUOTE_SYS_ID, COST_TYPE_ID, MARKUP,   "
		+ "    REAL_PRICE, QUANTITY, CREATE_DATE, CREATE_BY)  "
		+ " Values  "
		+ "   ('QL'||lpad(QUO_LINE_SEQ.nextval,10,'0'), :QUOTE_ID, :SERVICE_FEE_TYPE, 0,   "
		+ "    :QUOTE_FEE, 1, current_date, :EMP_SYS_ID) ";
		params = JavaLangUtil.buildMap("QUOTE_ID",quoteId,
			"SERVICE_FEE_TYPE", QuoteCostType.SERVICE_FEE.toString(),
			"EMP_SYS_ID",empSysId,
			"QUOTE_FEE",quoteFee);
		db.executeDMLByNamedParam(sql, params);

		//add ship fee
		if(null!=shipFee){
			sql="insert into MSS.PRERMA_QUOTE_DETAIL  "
				+ "   (QUOTE_LINE_SYS_ID, QUOTE_SYS_ID, COST_TYPE_ID, MARKUP,   "
				+ "    REAL_PRICE, QUANTITY, CREATE_DATE, CREATE_BY)  "
				+ " Values  "
				+ "   ('QL'||lpad(QUO_LINE_SEQ.nextval,10,'0'), :QUOTE_ID, :FREIGHT_FEE_TYPE, 0,   "
				+ "    :SHIP_FEE, 1, current_date, :EMP_SYS_ID) ";
			params = JavaLangUtil.buildMap("QUOTE_ID",quoteId,
				"FREIGHT_FEE_TYPE", QuoteCostType.FREIGHT_FEE.toString(),
				"EMP_SYS_ID",empSysId,
				"SHIP_FEE",shipFee);
			db.executeDMLByNamedParam(sql, params);
		}
		return quoteId;
	}

	/**
	 * update existing quote
	 *
	 * @param quoteId qutoe id
	 * @param primaryFaultArea problem primay fault id
	 * @param problemCode problem code
	 * @param quoteFee quote fee
	 * @param empSysId
	 * @param comSysId
	 * @param currencId  currency id
	 * @param vatRate vat rate, 0.2 means 20%
	 * @param db DB Bean
	 * @throws SQLException
	 */
	public void updatePreRMAQuote(String quoteId,String primaryFaultArea, String problemCode,
		double quoteFee,  String empSysId,String comSysId,String currencId,double vatRate, DBBean db) throws SQLException{
		updatePreRMAQuote(quoteId, primaryFaultArea, problemCode,
			quoteFee,0.0, empSysId, comSysId, currencId, vatRate, db);
	}
	public void updatePreRMAQuote(String quoteId,String primaryFaultArea, String problemCode,
		double quoteFee,Double shipFee, String empSysId,String comSysId,String currencId,double vatRate, DBBean db) throws SQLException
	{
		if(StringUtils.isEmpty(currencId))
			currencId = "2";//USD
		String sql = "update PRERMA_QUOTE_MAIN set primary_fault_id=:PRIMARY_FAULT_ID , symptom_id=:SYMPTOM_ID ,VAT = :VAT, "
			+ "	action_encode=:ACTION_ENCODE,  CURRENCY=:CURRENCY_ID "
			+ "	where QUOTE_SYS_ID=:QUOTE_ID and quote_status='1'";
		 
		Map<String, Object> params = JavaLangUtil.buildMap("QUOTE_ID",quoteId,
			"PRIMARY_FAULT_ID", avoidNull(primaryFaultArea),
			"SYMPTOM_ID", avoidNull(problemCode),
			"ACTION_ENCODE",avoidNull(actionEncode) ,
			"CURRENCY_ID", currencId,"VAT", vatRate); 
		int nRec=db.executeDMLByNamedParam(sql, params);
		if(nRec>0)
		{
			sql = "update PRERMA_QUOTE_DETAIL set real_price=:QUOTE_FEE "
				+ " where QUOTE_SYS_ID=:QUOTE_ID and cost_type_id=:SERVICE_FEE_TYPE ";
			params = JavaLangUtil.buildMap("QUOTE_ID",quoteId,
				"SERVICE_FEE_TYPE", QuoteCostType.SERVICE_FEE.toString(),
				"QUOTE_FEE", quoteFee);
			db.executeDMLByNamedParam(sql, params);

			sql = "update PRERMA_QUOTE_DETAIL set real_price=:SHIP_FEE "
				+ " where QUOTE_SYS_ID=:QUOTE_ID and cost_type_id=:FREIGHT_FEE_TYPE ";
			params = JavaLangUtil.buildMap("QUOTE_ID",quoteId,
				"FREIGHT_FEE_TYPE", QuoteCostType.FREIGHT_FEE.toString(),
				"SHIP_FEE", (null==shipFee?0.0:shipFee));
			db.executeDMLByNamedParam(sql, params);
		}
	}

	/**
	 * get customer open preRMA quotes
	 * @param comSysId : customer org id
	 * @return its open quotes
	 * @throws SQLException 
	 */
	public List<Map<String, Object>> getOpenPreRMAQuotes(String comSysId, DBBean db) throws SQLException
	{
		String sql = "Select country_sys_id from organization where org_id=:ORG_ID";
		
    	Map<String, ?> params=JavaLangUtil.buildMap("ORG_ID",comSysId);
		String country =  avoidNull(db.queryColumnOfFirstRecord(sql, params, "COUNTRY_SYS_ID"));
    	String groId = new RMAQueryBean().getGroIdbyCountry(db, country);
    	String gusaOrgId = avoidNull(new ConfigSet().getConfig("gusa_sys_id"));
    	int preQuoteLimitDays = gusaOrgId.equals(groId)?PRE_RMA_QUOTE_LIMIT_DAYS:EMEA_PRE_RMA_QUOTE_LIMIT_DAYS;
//		sql = "SELECT m.quote_sys_id, m.sn,cast( m.create_date as date) create_date, mss_util.get_emp_name(m.create_by) create_by,  "
//			+ "   mss_util.get_codename ('RMA_SYMPTOM', m.symptom_id) symptom, round(SUM (d.real_price * quantity),2) total_fee  "
//			+ " FROM PRERMA_QUOTE_MAIN m, PRERMA_QUOTE_DETAIL d  "
//			+ "   WHERE m.quote_sys_id = d.quote_sys_id AND m.customer_org_id = :CUSTOMER_ID "
//			+ "		AND m.QUOTE_STATUS='1' "
//			+ "		AND m.create_date >=sysdate-" +preQuoteLimitDays
//			+ "GROUP BY m.quote_sys_id, m.sn, m.create_date, m.create_by, m.symptom_id  "
//			+ "ORDER BY m.quote_sys_id ";
        sql = "SELECT m.quote_sys_id, m.sn,cast( m.create_date as date) create_date, mss_util.get_emp_name(m.create_by) create_by,  " +
                "    regexp_substr(m.ACTION_ENCODE, 'problemDescription=([^'||chr(9)||']+)',1,1,'',1) symptom," +
                "    regexp_substr(m.ACTION_ENCODE, 'totalFee=([^'||chr(9)||']+)',1,1,'',1) total_fee " +
                " FROM PRERMA_QUOTE_MAIN m " +
                "   WHERE 1=1 " +
                "    AND m.customer_org_id = :CUSTOMER_ID" +
                "    AND m.QUOTE_STATUS='1' " +
                "    AND m.create_date >=sysdate-" +preQuoteLimitDays+
                " ORDER BY m.quote_sys_id ";
		params=JavaLangUtil.buildMap("CUSTOMER_ID",comSysId);
		return db.getQueryByNamedParam(sql, params);
	}

	/**
	 * cancel a pre RMA quote
	 * @param quoteId: qute Id
	 * @param empSysId: cancelled by
	 * @param db
	 * @throws SQLException 
	 */
	public void cancelPreRMAQuote(String quoteId, String empSysId, DBBean db) throws SQLException
	{
		String sql = "update PRERMA_QUOTE_MAIN m set m.QUOTE_STATUS='0', cancel_date=current_date, cancel_by=:EMP_SYS_ID "
			+ " 	where QUOTE_SYS_ID=:QUOTE_ID and m.QUOTE_STATUS='1'";
		Map<String, Object> params=JavaLangUtil.buildMap("EMP_SYS_ID", avoidNull(empSysId),
			"QUOTE_ID", quoteId);
		db.executeDMLByNamedParam(sql, params);
	}
	/**
	 * approve a quote
	 * @param quoteId
	 * @param empSysId
	 * @param db
	 * @throws SQLException
	 */
	public void approvePreRMAQuote(String sn,String customerId, String empSysId, String rmaId, DBBean db) throws SQLException
	{
		String sql = "update PRERMA_QUOTE_MAIN m set m.QUOTE_STATUS='12', LINKED_RMA_ID=:RMA_ID, " +
            "   CLOSE_DATE=sysdate, CLOSE_BY=:CLOSE_BY "
			+ " 	where SN=:SN and m.QUOTE_STATUS='1' AND m.customer_org_id = :CUSTOMER_ID  ";
		Map<String, Object> params=JavaLangUtil.buildMap(
			"CUSTOMER_ID", avoidNull(customerId),
			"SN", avoidNull(sn),
            "RMA_ID",avoidNull(rmaId),
            "CLOSE_BY", empSysId);
		db.executeDMLByNamedParam(sql, params);
	}
	/**
	 * get RMA information by Quote data
	 * @param quoteId
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	public Map<String,Object> getPreRMAQuoteDetail(String quoteId, DBBean db) throws SQLException
	{
		//get sn and symptom
		db.setMaxReadSize(4000);
		String sql = "SELECT * "+ 
			" FROM PRERMA_QUOTE_MAIN m  "+
		   "WHERE    m.quote_sys_id=:QUOTE_ID";	
		Map<String, ?> params=JavaLangUtil.buildMap("QUOTE_ID",quoteId);
		List<Map<String, Object>> list = db.getQueryByNamedParam(sql, params);
		if(null==list)
			return null;
		Map<String, Object> quoteInfo = list.get(0);
		
		String sn = avoidNull(quoteInfo.get("SN"));
		String symptomId = avoidNull(quoteInfo.get("SYMPTOM_ID"));
		//then search SN model and pn
		UnitWarrantyInfoBean warrantyBean = new UnitWarrantyInfoBean();
		List<Map<String, Object>> standardWarrantyList = warrantyBean.getWarrantyInfoList(sn,db);
		if(CollectionUtils.isEmpty(standardWarrantyList))
			return quoteInfo;
		String modelName=standardWarrantyList.get(0).get("MODEL")+"";
		quoteInfo.put("MODEL", modelName);
		//search validated pn
		String pn =standardWarrantyList.get(0).get("PN")+"";
		for(Map<String, Object> warItem : standardWarrantyList)
		{
			pn =warItem.get("PN")+"";
			if(pn.length()==12)
				break;
		}
		quoteInfo.put("PN",pn);
		
		//search primary fault
		sql="select primary_fault_category_id from RMA_PROBLEM_PRICE where symptom_code=:SYMPTOM_ID";
		params=JavaLangUtil.buildMap("SYMPTOM_ID",symptomId);
		list = db.getQueryByNamedParam(sql, params);
		if(null!=list){
			quoteInfo.put("PRIMARY_FAULT_CATEGORY_ID", list.get(0).get("PRIMARY_FAULT_CATEGORY_ID"));
		}
		return quoteInfo;
	}
	
	//close the expired quotes by sn
	public void closeExpiredQuotes(String sn, String comSysId,String empSysId, DBBean db) throws SQLException {
		// get its QUOTE LIMIT DAYS
		String sql = "Select country_sys_id from organization where org_id=:ORG_ID";
    	Map<String, Object> params=JavaLangUtil.buildMap("ORG_ID",comSysId);
		String country =  avoidNull(db.queryColumnOfFirstRecord(sql, params, "COUNTRY_SYS_ID"));
    	String groId = new RMAQueryBean().getGroIdbyCountry(db, country);
    	String gusaOrgId = avoidNull(new ConfigSet().getConfig("gusa_sys_id"));
    	int preQuoteLimitDays = gusaOrgId.equals(groId)?PRE_RMA_QUOTE_LIMIT_DAYS:EMEA_PRE_RMA_QUOTE_LIMIT_DAYS;
    	sql = " update PRERMA_QUOTE_MAIN m set m.QUOTE_STATUS='0', cancel_date=current_date, cancel_by=:EMP_SYS_ID \r\n" + 
    			" WHERE sn = :SN AND customer_org_id = :CUSTOMER_ORG_ID AND quote_status = '1' \r\n" + 
    			"    AND create_date<sysdate-:DAY_LIMIT";
    	params=JavaLangUtil.buildMap("SN",sn,
    			"CUSTOMER_ORG_ID", comSysId,
    			"DAY_LIMIT",preQuoteLimitDays,
    			"EMP_SYS_ID", empSysId);
    	db.executeDMLByNamedParam(sql, params);
	}

}
