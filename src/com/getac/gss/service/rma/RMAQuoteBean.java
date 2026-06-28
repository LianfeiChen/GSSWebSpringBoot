package com.getac.gss.service.rma;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;


import com.getac.gss.constants.RmaStatus;
import com.mitac.db.DBBean;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;


/**
 * quote bean for pre-RMA
 * @author LianFei
 *
 */
public class RMAQuoteBean
{

	public List<Map<String, Object>> getOpenRMAQuotes(String comSysId, DBBean db) throws SQLException
	{
		String sql =  
		"SELECT quotation_sys_id, rd.rma_line_sys_id  , rcd.sn  , qo.quot_date, QO.FTC_PRICE_TYPE,  "
		+ "    mss_util.get_codename ('RMA_SYMPTOM', RSI.SYMPTOM_CODE) reported_problem, QO.TOTAL_COST, qo.customer_po,  "
		+ "    mss_util.get_codename ('currency', qo.currency) currency,  "
		+ "    mss_util.code2name (rcd.com_part_sys_id, 'PART2MODEL') product_model,  "
		+ "    mss_util.code2name (rcd.com_part_sys_id, 'PARTNUMBER') PN,  "
		+ "    mss_util.get_codename ('Warranty', NVL (rd.engineer_iow, receive_iow)) iow, NVL (pd.price, 0) paid_amount,  "
		+ "    mss_util.get_codename ('RMA_SYMPTOM', cprp.symptom_code) actual_symptom ,"
		+ "		decode(NVL (pd.price, 0),0,'OOW RMA Quote','Wrong Symptom') REASON "
		+ "  FROM rma_main rm, rma_detail rd, quotation_oow qo, receive_confirm_detail rcd, RMA_PROBLEM_PRICE cprp,  "
		+ "    rma_sym_info rsi,   "
		+ "       (SELECT price, rma_no  "
		+ "                FROM ( SELECT qoo.total_cost price , qoo.rma_No  "
		+ "                          FROM  quotation_oow qoo  "
		+ "                         WHERE   qoo.quote_paid_date IS NOT NULL  "
		+ "                      ORDER BY qoo.quotation_sys_id DESC)  "
		+ "               WHERE ROWNUM <= 1) pd  "
		+ " WHERE    rm.rma_batch_sys_id = rd.rma_batch_sys_id  "
		+ "    AND rd.rma_line_sys_id = rcd.rma_line_sys_id  "
		+ "    AND rd.rma_line_sys_id = qo.rma_no  "
		+ "    AND rd.rma_line_sys_id = rsi.rma_line_sys_id  "
		+ "    AND cprp.problem_price_id(+) = qo.ftc_price_type  "
		+ "    AND qo.rma_no = pd.rma_no(+)  "
		+ "    AND rd.rma_status = :WAITING_QUOTE_STATUS  "
		+ "    AND rm.customer_sys_id = :CUSTOMER_ID "
		+ "    AND rd.rma_live = '1'  "
		+ "    AND qo.valid_status = 1  "
		+ "ORDER BY qo.quot_date ";
		Map<String, ?> params=JavaLangUtil.buildMap("CUSTOMER_ID",comSysId, 
			"WAITING_QUOTE_STATUS", RmaStatus.QUOTATION_WAITING_FOR_CUSTOMER_APPROVAL.toString());
		return db.getQueryByNamedParam(sql, params);
	}
	
	//get quote detail info
	public  Map<String, Object>  getRMAQuoteInfo(String quoteId, DBBean db) throws SQLException
	{
		String sql = "SELECT qo.quotation_sys_id, rd.rma_line_sys_id  , rcd.sn  , qo.quot_date, QO.FTC_PRICE_TYPE,    "
			+ "    mss_util.get_codename ('RMA_SYMPTOM', RSI.SYMPTOM_CODE) reported_problem, QO.TOTAL_COST TOTAL_FEE,     "
			+ "    mss_util.get_codename ('currency', qo.currency) currency,    "
			+ "    mss_util.code2name (rcd.com_part_sys_id, 'PART2MODEL') MODEL,    "
			+ "    mss_util.get_codename ('Warranty', NVL (rd.engineer_iow, receive_iow)) iow, NVL (pd.price, 0) paid_amount,    "
			+ "    mss_util.get_codename ('RMA_SYMPTOM', cprp.symptom_code) actual_symptom ,  "
			+ "        decode(NVL (pd.price, 0),0,'OOW RMA Quote','Wrong Symptom') REASON ,"
			+ "		QO.TOTAL_COST - NVL (pd.price, 0) TOTAL_TO_PAY  "
			+ "  FROM rma_detail rd, quotation_oow qo, receive_confirm_detail rcd, RMA_PROBLEM_PRICE cprp,    "
			+ "    rma_sym_info rsi,     "
			+ "       (SELECT price, rma_no    "
			+ "                FROM ( SELECT qoo.total_cost price, qoo.rma_No    "
			+ "                          FROM  quotation_oow qoo    "
			+ "                         WHERE   qoo.quote_paid_date IS NOT NULL    "
			+ "                      ORDER BY qoo.quotation_sys_id DESC)    "
			+ "               WHERE ROWNUM <= 1) pd    "
			+ " WHERE     rd.rma_line_sys_id = rcd.rma_line_sys_id    "
			+ "    AND rd.rma_line_sys_id = qo.rma_no    "
			+ "    AND rd.rma_line_sys_id = rsi.rma_line_sys_id    "
			+ "    AND cprp.problem_price_id(+) = qo.ftc_price_type    "
			+ "    AND qo.rma_no = pd.rma_no(+)    "
			+ "    and qo.quotation_sys_id=:QUOTE_ID  "
			+ "    AND rd.rma_live = '1'    "
			+ "    AND qo.valid_status = 1  ";

		Map<String, ?> params=JavaLangUtil.buildMap("QUOTE_ID",quoteId);
		List<Map<String, Object>> quoteList = db.getQueryByNamedParam(sql, params);
		return null==quoteList?null:quoteList.get(0);
	}
	
	/**
	 * get quote price item list including VAT
	 * @param db
	 * @param quoteId : quote id
	 * @return quote price item list
	 * @throws SQLException 
	 */
	public List<Map<String,Object>> getQuotePriceList(DBBean db,String quoteId) throws SQLException
	{
		String sql = "SELECT DECODE (cost_type_id,  '3', mss_util.code2name (qd.mitac_pn, 'partnumber'), "
			+ "		mss_util.TRANSLATE_SELECTTYPE ('COST_TYPE', cost_type_id, 'en'))  item_name,  "
			+ "    DECODE (cost_type_id, '3', cp.com_part_desc, mss_util.TRANSLATE_SELECTTYPE ('COST_TYPE', cost_type_id, 'en'))  item_desc,   "
			+ "       qd.quantity,  qd.real_price, qd.sub_total  "
			+ "  FROM quotation_oow qo, QUOTATION_DETAIL qd, com_part cp  "
			+ " WHERE    qd.mitac_pn = cp.com_part_sys_id(+)  "
			+ "    AND qo.quotation_sys_id = qd.quotation_sys_id  "
			+ "    AND qo.quotation_sys_id = :QUOTE_ID  "
			+ " UNION ALL  "
			+ " SELECT 'TAX/VAT', 'TAX/VAT', 1,   round(sp_price_util.get_quotation_tax (:QUOTE_ID),2) , "
			+ "   round(sp_price_util.get_quotation_tax (:QUOTE_ID),2) FROM DUAL  "
			+ " ORDER BY item_name ";
		Map<String, ?> params=JavaLangUtil.buildMap("QUOTE_ID",quoteId);
		return db.getQueryByNamedParam(sql, params);
	}

	public void approveQuote(String quoteId, String customerPo, String transactionId,
							 String customerRemark, String empSysId, DBBean db) throws SQLException{
		approveQuote(  quoteId,   customerPo,   transactionId,
				  customerRemark,   empSysId,   db, false);
	}

	public void approveQuote(String quoteId, String customerPo, String transactionId,
		String customerRemark, String empSysId, DBBean db, boolean isBT) throws SQLException
	{
		String quoteStatus = isBT? "1":RmaStatus.QUOTATION_APPROVED_BY_CUSTOMER.toString();
		String sql = "Update quotation_oow set QUOT_STATUS = :QUOT_STATUS, "+
			" CUSTOMER_REMARK = :CUSTOMER_REMARK, "+
			" customer_po = :CUSTOMER_PO," +
			" customer_appr_date = sysdate,"
			+ " CUSTOMER_CC=:TRANSACTION_ID, "
			+ "	QUOTE_PAID_DATE=sysdate,"
			+ "	QUOTE_AUTH_DATE=sysdate,"
			+ "	QUOTE_AUTH_BY=:EMP_SYS_ID " +
			" where quotation_sys_id =:QUOTE_ID";
		Map<String, Object> params = JavaLangUtil.buildMap(
			"QUOT_STATUS",quoteStatus,
			"CUSTOMER_PO", customerPo,
			"CUSTOMER_REMARK", customerRemark,
			"TRANSACTION_ID", transactionId,
			"EMP_SYS_ID", empSysId,
			"QUOTE_ID",quoteId);
		db.executeDMLByNamedParam(sql, params);
		
		//update rma status
		String rmaStatus = isBT? RmaStatus.WAITING_FOR_BANK_TRANSFER_CONFIRMATION.toString()
				:RmaStatus.QUOTATION_APPROVED_BY_CUSTOMER.toString();
		sql = "update rma_detail set rma_status=:QUOT_STATUS where rma_line_sys_id "
			+ "	in (select rma_no from quotation_oow where quotation_sys_id=:QUOTE_ID)";
		params = JavaLangUtil.buildMap(
			"QUOT_STATUS",rmaStatus,
			"QUOTE_ID",quoteId);
		db.executeDMLByNamedParam(sql, params);		
	}
	
	public void rejectQuote(String quoteId,  
		String customerRemark,String empSysId, DBBean db) throws SQLException
	{
		String sql = "Update quotation_oow set QUOT_STATUS = :QUOT_STATUS, "
			+" CUSTOMER_REMARK = :CUSTOMER_REMARK, "
			+ "	QUOTE_AUTH_DATE=sysdate,"
			+ "	QUOTE_AUTH_BY=:EMP_SYS_ID " 
			+ " where quotation_sys_id =:QUOTE_ID";
		Map<String, Object> params = JavaLangUtil.buildMap(
			"QUOT_STATUS",RmaStatus.QUOTATION_REJECT_RETURN_BACK.toString(),
			"EMP_SYS_ID", empSysId,
			"CUSTOMER_REMARK", NullTranslator.avoidNull(customerRemark),
			"QUOTE_ID",quoteId);
		db.executeDMLByNamedParam(sql, params);
		
		//update rma status
		sql = "update rma_detail set rma_status=:QUOT_STATUS where rma_line_sys_id "
			+ "	in (select rma_no from quotation_oow where quotation_sys_id=:QUOTE_ID)";
		params = JavaLangUtil.buildMap(
			"QUOT_STATUS",RmaStatus.QUOTATION_REJECT_RETURN_BACK.toString(),
			"QUOTE_ID",quoteId);
		db.executeDMLByNamedParam(sql, params);
	}

	/**
	 * get quote gro id
	 * @param db
	 * @param quoteId
	 * @return
	 * @throws SQLException
	 * @throws MSSException
	 */
	public String getQuoteGroId(DBBean db,String quoteId) throws SQLException, MSSException
	{
		String sql = "SELECT rd.rma_line_sys_id     "
			+ "  FROM rma_detail rd, quotation_oow qo   "
			+ " WHERE      rd.rma_line_sys_id = qo.rma_no      "
			+ "    and qo.quotation_sys_id=:QUOTE_ID   ";
		Map<String, ?> params=JavaLangUtil.buildMap("QUOTE_ID",quoteId);
		Object rmaId=db.queryColumnOfFirstRecord(sql, params, "RMA_LINE_SYS_ID");
		
		if(null==rmaId)
			throw new MSSException("Unable to find RMA Info");
		
		return new RMAQueryBean().getRMAGroId(db, (String)rmaId);
	}	
}
