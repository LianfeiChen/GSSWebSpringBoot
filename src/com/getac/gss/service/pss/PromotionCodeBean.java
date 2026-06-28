package com.getac.gss.service.pss;

import java.sql.SQLException;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import MSS.Query.UploadUtilBean;
import com.getac.gss.service.utils.CommonUtil;
import com.mitac.excel.HandleExcel;
import org.apache.commons.collections4.CollectionUtils;

import com.mitac.db.DBBean;
import com.mitac.utils.JavaLangUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.struts.upload.FormFile;

public class PromotionCodeBean {
	private String errMsg = null;
	public Map<String, Object> queryPromotionCode(String promotionCode, DBBean db)
			throws SQLException {
		String sql = " SELECT prc.PROMOTION_CODE, prc.MODEL_NAME, prc.PRODUCT_CODE, prc.SERVICE_PN, " + 
				"        prc.REGISTERED_DATE  , prc.REGISTERED_SN, prc.COMPANY_NAME, " + 
				"		prc.CONTACT_EMAIL, pl.SERVICE_DESCRIPTION " + 
				" FROM   PS_PROMOTION_CODES prc, ps_list pl " + 
				" WHERE  PRODUCT_CODE || PROMOTION_CODE = :PROMOTION_CODE " + 
				"    AND prc.service_pn = pl.service_pn(+) ";
		Map<String, Object> params = JavaLangUtil.buildMap("PROMOTION_CODE", promotionCode);
		List<Map<String, Object>> list = db.getQueryByNamedParam(sql, params);
		return CollectionUtils.isEmpty(list) ? null : list.get(0);
	}

	public void registrationSerialNumber(String promotionCode, String serialNumber, String companyName,
			String contactEmail, DBBean db)
			throws SQLException {
		String sql = " update PS_PROMOTION_CODES "
				+ "       set REGISTERED_DATE = sysdate ,"
				+ "           REGISTERED_SN   = :REGISTERED_SN , "
				+ "           COMPANY_NAME    = :COMPANY_NAME , "
				+ "           CONTACT_EMAIL   = :CONTACT_EMAIL "
				+ "     where PRODUCT_CODE || PROMOTION_CODE  = :PROMOTION_CODE ";
		Map<String, Object> params = JavaLangUtil.buildMap("PROMOTION_CODE", promotionCode, "REGISTERED_SN",
				serialNumber, "COMPANY_NAME", companyName, "CONTACT_EMAIL", contactEmail);
		db.executeDMLByNamedParam(sql, params);
	}

	private Hashtable<String, Object>[] readUploadSNExcel(FormFile excelFile)
	{
		final String SN_FORMAT="^[R|T]\\w[1-9ABC](\\d{2}|XX)[A-Z]\\d{4}$";
		HandleExcel he = new HandleExcel();
		he.createExcel(excelFile);
		Hashtable<String, Object>[] aData = he.readWholeExcelSheet(0, true);

		//check excel format
		if(null==aData){
			errMsg = "No data found in the excel sheet!";
			return null;
		}
		if(!"Serial Number".equals(aData[0].get("0"))){
			errMsg ="Invalid excel format! the first column should be 'Serial Number'.";
			return null;
		}
		if(!"Activation Code".equals(aData[0].get("1"))){
			errMsg ="Invalid excel format! the second column should be 'Activation Code'.";
			return null;
		}
		//check validation of serial numbers
		Pattern pattern = Pattern.compile(SN_FORMAT);
		StringBuilder sbErr = new StringBuilder();
		for (int iRow = 1; iRow < aData.length; iRow++) {
			String sn  = UploadUtilBean.getHashItemStringValue(aData[iRow], 0).toUpperCase().trim();
			Matcher m = pattern.matcher(sn);
			if (!m.find()) {
				sbErr.append( "Row "+(iRow+1) +", SN=<u>"+sn+"</u> format is invalid.<br>");
			}
		}
		errMsg = sbErr.toString();
		if(null == errMsg || errMsg.isEmpty())
			return aData;
		else return null;
	}
	// upload file to register Serials
    public String uploadFile(String company, String contactEmail, FormFile snFile,DBBean db, String lang, List<String> result) throws SQLException {
		Hashtable<String, Object>[] data = readUploadSNExcel(snFile);
		if(null==data||data.length<2)
			return this.errMsg;

		StringBuilder sbErr = new StringBuilder();
		for (int iRow = 1; iRow < data.length; iRow++)
		{
			String sn  = UploadUtilBean.getHashItemStringValue(data[iRow], 0).toUpperCase().trim();
			String promotionCode  = UploadUtilBean.getHashItemStringValue(data[iRow], 1).toUpperCase().trim();
			Map<String, Object> promotionMap = this.queryPromotionCode(promotionCode, db);
			if (promotionMap == null) {
				sbErr.append(promotionCode+": "+ CommonUtil.getMultiLanguageMsgTag("WEB.WrongPromotionCode", lang, db)+"<br>");
			} else if (StringUtils.isNotEmpty("" + promotionMap.get("REGISTERED_DATE"))) {
				sbErr.append(promotionCode+": "+ CommonUtil.getMultiLanguageMsgTag("WEB.PromotionCodeAlreadyUsed", lang, db)+"<br>");
			}
			else {
				result.add("Device SN "+ sn+" has been activated with code "+promotionCode);
				this.registrationSerialNumber(promotionCode, sn, company, contactEmail, db);
			}
		}
		this.errMsg = sbErr.toString();
		return sbErr.length()<=0? null: sbErr.toString();
    }
}
