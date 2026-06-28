package com.getac.gss.service.rma;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.struts.upload.FormFile;

import com.mitac.db.DBBean;
import com.mitac.excel.HandleExcel;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.NullTranslator;

import MSS.Query.UploadUtilBean;

public class ProductRegistrationBean
{
	private List<String> errList=new ArrayList<String>();
	public ProductRegistrationBean(){
		
	}
	/**
	 * query customer registered serial numbers 
	 * @param db
	 * @param comSysId: cusomter id
	 * @param nQueryLimit : query limit if it >0, else no limitation required, 
	 * 			it query all the registered serial numbers
	 * @return
	 * @throws SQLException
	 */
	public List<Map<String,Object>> getRegisteredSNList(DBBean db, String comSysId, int nQueryLimit, String sn, boolean showExactExpireDate) 
		throws SQLException
	{
//		String sql = "SELECT sn, cast (create_date as date) create_date,"
//			+ " decode(status,'1','YES','NO') status  " 
//			+ "  FROM customer_sn_registration  "
//			+ " WHERE customer_sys_id = :COM_SYS_ID"
//			+ (StringUtils.isEmpty(sn)?"":" AND SN=:SN")
//			+ (nQueryLimit>0?" AND ROWNUM <= "+nQueryLimit:"")
//			+ "	ORDER BY create_date DESC ";
		String sql="SELECT d.*, case when d.warranty_expired_date>sysdate then 'Yes' else 'No' end IOW  "
			+ "  FROM (SELECT s.sn, CAST (s.create_date AS DATE) create_date, DECODE (s.status, '1', 'YES', 'NO') status,  "
			+ (showExactExpireDate?"update_warranty.getExpiryDate(s.sn,'SYSTEM') warranty_expired_date ,":
						"      g.warranty_expired_date, ")
			+ "      g.model,  RANK () OVER (PARTITION BY g.serial_number ORDER BY g.ship_date DESC) ship_rnk  "
			+ "    FROM customer_sn_registration s, GS_DW_WARRANTY_DETAILS g  "
			+ "   WHERE s.customer_sys_id = :COM_SYS_ID and substr(g.item_number,1,1) in ('5','7')  " // ignore warranty pn
			+ "		AND g.serial_number(+) = s.sn"
			+ (StringUtils.isEmpty(sn)?"":" AND s.SN=:SN")
			+ "	) d "
			+ " WHERE ship_rnk = 1 "
			+ (nQueryLimit>0?" AND ROWNUM <= "+nQueryLimit:"")
			+ "	ORDER BY create_date DESC ";
			
		
		Map<String, Object> params = JavaLangUtil.buildMap("COM_SYS_ID",comSysId);
		if(StringUtils.isNotEmpty(sn))
			params.put("SN", sn);
		return db.getQueryByNamedParam(sql, params);
	}
	
	/**
	 * get customer total registered serial number count
	 * @param db
	 * @param comSysId : customer id
	 * @return count
	 * @throws SQLException
	 */
	public int getTotalRegistedSNCount(DBBean db, String comSysId) throws SQLException
	{
		String sql = "SELECT count(*) sn_count  "
			+ "  FROM customer_sn_registration  "
			+ " WHERE customer_sys_id = :COM_SYS_ID";
		Map<String, Object> params = JavaLangUtil.buildMap("COM_SYS_ID",comSysId);
		List<Map<String, Object>> result = db.getQueryByNamedParam(sql, params);
		return ((Number)result.get(0).get("SN_COUNT")).intValue();
	}

	/**
	 * delete a serial number from customer registerd sn list
	 * @param db
	 * @param com_sys_id
	 * @param sn : sn to be deleted
	 * @throws SQLException 
	 */
	public void deleteSn(DBBean db, String comSysId, String sn) throws SQLException
	{
		String sql = "delete from customer_sn_registration "
			+ " where sn=:SN and customer_sys_id = :COM_SYS_ID";
		Map<String, Object> params = JavaLangUtil.buildMap("COM_SYS_ID",comSysId,"SN",sn);
		db.executeDMLByNamedParam(sql, params);
	}

	/**
	 * add SN into customer_sn_registration if not exists
	 * @param db
	 * @param comSysId
	 * @param sn
	 * @param empSysId
	 * @param refId
	 * @return fail message (EMPTY SN, or SN already exists in table)
	 * @throws SQLException
	 */
	public String addSn(DBBean db, String comSysId, String sn, String empSysId, String refId) throws SQLException
	{
		sn = NullTranslator.avoidNull(sn).toUpperCase();
		if(StringUtils.isEmpty(sn))
			return "EMPTY SN";
		if (isExistedSn(db, comSysId, sn)) 
		{
			return "SN "+sn+" was already registered";
		}
		String sql =" insert into customer_sn_registration(SN, CREATE_DATE, CREATE_BY, CUSTOMER_SYS_ID,STATUS,ref_id)  "
			+ "  select  :SN, current_date, :CREATE_BY, :COM_SYS_ID, decode(count(*),0,'0','1'), :REF_ID  "
			+ "  from gs_dw_warranty_details  "
			+ " where serial_number=:SN ";
		Map<String, Object> params = JavaLangUtil.buildMap("COM_SYS_ID",comSysId,"SN",sn,
			"CREATE_BY",empSysId,
			"REF_ID", refId);
		db.executeDMLByNamedParam(sql, params);
		return null;
	}
	final String SN_FORMAT="^[R|T]\\w[1-9ABC](\\d{2}|XX)[A-Z]\\d{4}$";
	/**
	 * check the SN format. 
	 * @param sn : sn
	 * @return true if the SN matches the format, else false
	 */
	public boolean checkSnFormat(String sn){
		Pattern pattern = Pattern.compile(SN_FORMAT);
		Matcher m = pattern.matcher(sn.toUpperCase());
		return m.find();
	}
	
	//read the excel sheet into hashtable array	
	private Hashtable<String, Object>[] readUploadSNExcel(DBBean db, FormFile excelFile, String comSysId, String empSysId)
	{
		HandleExcel he = new HandleExcel();
		he.createExcel(excelFile);
		Hashtable<String, Object>[] aData = he.readWholeExcelSheet(0, true);
		
		//check excel format
		if(null==aData){
			errList.add( "No data found in the excel sheet!");
			return null;
		}
		if(!"SERIAL_NUMBER".equals(aData[0].get("0"))){
			errList.add("Invalid excel format! the first column should be 'SERIAL_NUMBER'.");
			return null;
		}

		//check validation of serial numbers
		Pattern pattern = Pattern.compile(SN_FORMAT);
		for (int iRow = 1; iRow < aData.length; iRow++) 
		{
			String sn  = UploadUtilBean.getHashItemStringValue(aData[iRow], 0).toUpperCase().trim();
			Matcher m = pattern.matcher(sn);
			if (!m.find())
			{
				errList.add("Row "+(iRow+1) +", SN=<u>"+sn+"</u> format is invalid.");
			}
		}
		if(errList.size()>0)
			return null;
		return aData;
	}
	/**
	 * check the serial numbers validation from excel sheet
	 * @param db : DBBean
	 * @param excelFile : file
	 * @param com_sys_id: customer id
	 * @param empSysId: upload by
	 * @return valid sn array, else null if fails
	 * @throws SQLException 
	 */
	public String[] checkUploadSNs(DBBean db, FormFile excelFile, String comSysId, String empSysId) throws SQLException  
	{
		
		Hashtable<String, Object>[] aData=readUploadSNExcel(db,excelFile, comSysId, empSysId);
		if(aData==null||aData.length<2)
			return null;
		String[] aSN = new String[aData.length-1];
		for (int iRow = 1; iRow < aData.length; iRow++) 
		{
			String sn  = UploadUtilBean.getHashItemStringValue(aData[iRow], 0).toUpperCase().trim();
			if (isExistedSn(db, comSysId, sn)) 
			{
				errList.add("SN "+sn+" was already registered");
			}
			aSN[iRow-1] = sn;
		}
		if(errList.isEmpty())
			return aSN;
		else 
			return null;
	}
	
	
	/**
	 * upload serial numbers using excel sheet
	 * @param db : DBBean
	 * @param excelFile : file
	 * @param com_sys_id: customer id
	 * @param empSysId: upload by
	 * @return error message if fails, else null
	 * @throws SQLException
	 */
	public String uploadSNs(DBBean db, FormFile excelFile, String comSysId, String empSysId) throws SQLException
	{
		Hashtable<String, Object>[] aData = readUploadSNExcel(db,excelFile, comSysId, empSysId);
		if(aData==null){
			if(CollectionUtils.isEmpty(this.errList))
				return null;
			else
				return errList.get(0);
		}

		for (int iRow = 1; iRow < aData.length; iRow++) 
		{
			String sn  = UploadUtilBean.getHashItemStringValue(aData[iRow], 0).toUpperCase().trim();
			addSn(  db,   comSysId,   sn,   empSysId, "");
		}
		return null;		
	}
	

	/**
	 * check if an serial number exists in a customer's serial number list
	 * @param db
	 * @param comSysId
	 * @param sn
	 * @return
	 * @throws SQLException
	 */
	public boolean isExistedSn(DBBean db,String comSysId, String sn) throws SQLException
	{
		String sql = "select sn from customer_sn_registration "
			+ "where   sn=:SN and customer_sys_id = :COM_SYS_ID";
		Map<String, Object> params = JavaLangUtil.buildMap("COM_SYS_ID",comSysId,"SN",sn);
		List<Map<String, Object>> result = db.getQueryByNamedParam(sql, params);
		return CollectionUtils.isNotEmpty(result);
	}

	/**
	 *  synchronize OTS into table REGISTERED_OTS_LIST
     	if ots_num+customer_id doesn't exists in REGISTERED_OTS_LIST, add a record
    	if the OTS has already closed in Oracle, change its status to be '1' (closed)
	 * @param db
	 * @param customerSysId
	 * @param otsNum
	 * @throws SQLException 
	 */
	public void syncOTS(DBBean db, String customerSysId, String otsNum, String empSysId) throws SQLException
	{
		//MSS_OE_EDI.synchronizeOTS(v_in_customer_id IN VARCHAR2, v_in_ots_num IN VARCHAR2, v_in_emp_sys_id IN VARCHAR2)
		String sql = "CALL MSS_OE_EDI.synchronizeOTS('" + customerSysId + "','" + otsNum + "','" + empSysId + "')";
		db.executeDMLByNamedParam(sql, null);
	}
	
	/**
	 * get error info list
	 * @return
	 */
	public List<String> getErrList()
	{
		return errList;
	}
	
}
