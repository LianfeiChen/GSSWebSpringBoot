package com.getac.gss.service.utils;

import java.sql.SQLException;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.mitac.db.DBBean;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.NullTranslator;

public class CommonUtil
{ 
	
	/**
	 * add a common message
	 * @param empSysId
	 * @param msg
	 * @param logType
	 * @param logRefId
	 * @param db
	 * @return
	 * @throws SQLException
	 * @created on Jun 11, 2018
	 */
	public static String addCommonMessageLog(String empSysId, String msg, String logType, String logRefId, DBBean db) throws SQLException
	{	
		
		msg = StringUtils.left(msg, 1000);
		String logId=null;
		String sql = "INSERT INTO common_message_log(log_id, log_message, log_by, log_date, LOG_TYPE, LOG_REF_ID )  "
			+ "     VALUES (:LOG_ID, :MSG, :EMP_SYS_ID, CURRENT_DATE, :LOG_TYPE, :LOG_REF_ID ) ";
		Map<String, Object> params = JavaLangUtil.buildMap( 
			"EMP_SYS_ID", empSysId, "MSG", msg,
			"LOG_TYPE", StringUtils.left(NullTranslator.avoidNull(logType),20), 
			"LOG_REF_ID", StringUtils.left(NullTranslator.avoidNull(logRefId),30));
		
		logId=db.getSequence(null, "LOG_ID_SEQ", 0);
		params.put("LOG_ID", logId);
		db.executeDMLByNamedParam(sql, params);
		 
		return logId;
	}	
	
	/**
	 * get multi-language message
	 * @param tagKey
	 * @param tagLang
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	public static String getMultiLanguageMsgTag(String tagKey, String tagLang, DBBean db) throws SQLException {
		String sql = " SELECT TAG_VALUE FROM MSG_TAG_LIST WHERE TAG_KEY = :TAG_KEY AND LANG = :TAG_LANG ";
		Map<String, Object> params = JavaLangUtil.buildMap("TAG_KEY", tagKey, "TAG_LANG", tagLang);
		String tagValue = NullTranslator.avoidNull(db.queryColumnOfFirstRecord(sql, params, "TAG_VALUE"));
		return tagValue;
	}

}
