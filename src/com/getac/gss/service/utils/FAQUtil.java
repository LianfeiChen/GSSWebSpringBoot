package com.getac.gss.service.utils;


import java.util.List;
 
import java.util.Map;


import com.mitac.db.DBBean;
import com.mitac.utils.JavaLangUtil;
 

import java.sql.Clob;
import java.sql.SQLException;
 
/**
 *	Service Implemented Class: FAQUtil 
 * @author lianfei.chen
 *
 */
public class FAQUtil 
{

	private final DBBean db;

	public FAQUtil(DBBean db){
		this.db = db;
	}
	
	/**
	 * find FAQ items by Model Id
	 * @param modelId : model Id
	 * @return faq items
	 * @throws SQLException
	 */
	public List<Map<String,Object>> findFAQItems(String modelId) throws SQLException{
        // check product type
        String sql = "select PM_PART_CATEGORY_SYS_ID from  com_model where status='1'  and com_model_id=:MODEL_ID";
        Map<String, ?> params = JavaLangUtil.buildMap("MODEL_ID",modelId);
        Object categoryId = db.queryColumnOfFirstRecord(sql, params, "PM_PART_CATEGORY_SYS_ID");
        final String RUGGED_NB_CATEGORY_ID="R00035";
        if(!RUGGED_NB_CATEGORY_ID.equals(categoryId)){
            return null;
        }
		sql = "SELECT fm.FAQ_GROUP_NAME, fm.faq_question,  fm.FAQ_ANSWER , fm.create_date  "
			+ " FROM faq_main fm, faq_model_map fmm  "
			+ "   WHERE fm.faq_id = fmm.faq_id AND fm.status = '1'  "
			+ "   AND (fmm.com_model_id = :MODEL_ID or fmm.com_Model_id='ALL' "
			+ "			or fmm.com_Model_id= PRODUCT_UTIL.getModelSeriesName(mss_util.code2name(:MODEL_ID,'model')))    "
			+ "ORDER BY faq_group_name, faq_question   ";

		params = JavaLangUtil.buildMap("MODEL_ID",modelId);
		List<Map<String, Object>> faqList= db.getQueryByNamedParam(sql, params );
		if(null==faqList)
			return null;
		//convert FAQ_ANSWER from Clob to String
		for(Map<String, Object> faqItem:faqList) {
			Object faqAnswer = faqItem.get("FAQ_ANSWER");
			if(faqAnswer instanceof Clob) {
				Clob clob = (Clob) faqItem.get("FAQ_ANSWER");
				String clobStr = clob.getSubString(1, (int) clob.length());
				faqItem.put("FAQ_ANSWER", clobStr);
			}
		}
		return faqList;
	}

}