package com.getac.gss.dao.kasp_dao;

import java.net.MalformedURLException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.mitac.db.DBBean;
import com.mitac.mail.DownPage;
import com.mitac.utils.JavaLangUtil;

public class BiosDriverDao {

	/**
	 * get model list by product type and customer name
	 * @param productTypeName
	 * @param customerName
	 * @param db
	 * @return
	 * @throws SQLException
	 */
	public List<Map<String, Object>> getModelList(String productTypeName,String customerName, DBBean db) throws SQLException {

		//try ESEP first
		String sql = "SELECT DISTINCT PRODUCT_CATEGORY_NAME PRODUCTCATEGORYNAME  "
			+ "  FROM ESP_BIOS_DRIVER_LIST v,   "
			+ "    (SELECT DISTINCT '%' || SUBSTR (item_number, 1, 8) || '%' pn_pref  "
			+ "          FROM GS_DW_SHIPPING_LINES  "
			+ "         WHERE so_header_id IN (SELECT link_id FROM mv_ka_orders WHERE customer_id = :customerName )  "
			+ "               AND SUBSTR (item_description, 1, 2) IN ('LT', 'NB', 'HH', 'VR')) pref  "
			+ " WHERE v.product_type_name = :productTypeName  "
			+ "    AND (   v.FILE_CATE_NAME = 'BIOS & EC KBC BIOS'  "
			+ "   OR v.FILE_CATE_NAME = 'BIOS & EC System BIOS'  "
			+ "   OR v.FILE_CATE_NAME LIKE '%Driver%')  "
			+ "    AND v.PRODUCT_CATEGORY_NAME LIKE pref.pn_pref ";
		Map<String, Object> params = new HashMap<>();
		params.put("productTypeName", productTypeName);
		params.put("customerName", customerName);
		List<Map<String, Object>> modelList = db.getQueryByNamedParam(sql, params);
		if(null!=modelList)
			return modelList;
		//then G-WEB
		sql = "select /*+no_merge(pref) driving_site(v)*/ distinct PRODUCTCATEGORYNAME from V_File@ONLINEQA_AWS v," +
            " ( SELECT    distinct '%'||substr(item_number,1,8) ||'%' pn_pref "
		+ "FROM GS_DW_SHIPPING_LINES WHERE so_header_id IN ( select link_id from   mv_ka_orders    where customer_id= :customerName ) "
		+ "AND substr(item_description,1,2) in ('LT','NB','HH','VR') ) pref where v.producttypename= :productTypeName and "
		+ "(v.FILECATENAME ='BIOS & EC KBC BIOS' or v.FILECATENAME='BIOS & EC System BIOS' or v.FILECATENAME like '%Driver%') "
		+ "and v.PRODUCTCATEGORYNAME like pref.pn_pref";
		modelList = db.getQueryByNamedParam(sql, params);
		return modelList;
	}
	
	public List<Map<String,Object>> getFilesByCatalog(String productTypeName,String productCategoryName,DBBean db)throws SQLException{
		//try esep first
		String sql = "select DESCRIPTION,LAST_UPDATE_TIME LASTUPDATETIME,FILE_SIZE FILESIZE,FILE_NAME FILENAME,"
			+ "	FILE_ID FILEID,PRODUCT_CATEGORY_ID PRODUCTCATEGORYID,PRODUCT_CATEGORY_NAME  PRODUCTCATEGORYNAME "
			+ "	from ESP_BIOS_DRIVER_LIST   "
			+ "    where product_type_name= :productTypeName   "
			+ "    and  PRODUCT_CATEGORY_NAME= :productCategoryName  "
			+ "    and (FILE_CATE_NAME ='BIOS & EC KBC BIOS' or FILE_CATE_NAME='BIOS & EC System BIOS' or FILE_CATE_NAME like '%Driver%')  "
			+ "    order by file_id    ";
		Map<String,Object> params= new HashMap<>();
		params.put("productTypeName", productTypeName);
		params.put("productCategoryName", productCategoryName);
		List<Map<String,Object>> fileList=db.getQueryByNamedParam(sql, params);
		if(null!=fileList)
			return fileList;
		//then G-WEB
		sql="select * from V_File@ONLINEQA_AWS where producttypename= :productTypeName and  PRODUCTCATEGORYNAME= :productCategoryName"
		+ " and (FILECATENAME ='BIOS & EC KBC BIOS' or FILECATENAME='BIOS & EC System BIOS' or FILECATENAME like '%Driver%')";
		fileList=db.getQueryByNamedParam(sql, params);
		return fileList;
	}
	
	/**
	 * get BIOS/Driver files by unit sn
	 * @param serial_number: unit sn
	 * @param db
	 * @return files list
	 * @throws SQLException
	 * @throws MalformedURLException 
	 */
	public List<Map<String,Object>> getFilesBySn(String unitSn,DBBean db) throws SQLException
	{
		//get unit PN prefix by SN
		String sql="select distinct substr(item_number,1,8) item_number_prefix "
			+ "	from GS_DW_WARRANTY_DETAILS where serial_number = :serial_number "
			+ " and substr(item_number,1,4) in ('5262','7919')";
		Map<String,Object> params=JavaLangUtil.buildMap( "serial_number", unitSn);
		Object pnPrefix=db.queryColumnOfFirstRecord(sql, params, "ITEM_NUMBER_PREFIX");
		if(pnPrefix==null){
			return null;
		}
		//check from ESP first
		sql="select DESCRIPTION,LAST_UPDATE_TIME LASTUPDATETIME,FILE_SIZE FILESIZE,FILE_NAME FILENAME,"
			+ "	FILE_ID FILEID,PRODUCT_CATEGORY_ID PRODUCTCATEGORYID,PRODUCT_CATEGORY_NAME  PRODUCTCATEGORYNAME, 'ESEP' FROM_SITE "
			+ " from ESP_BIOS_DRIVER_LIST where PRODUCT_CATEGORY_NAME like '%("+pnPrefix+"XXXX)%' "
			+ "     and (FILE_CATE_NAME ='BIOS & EC KBC BIOS' or FILE_CATE_NAME='BIOS & EC System BIOS' or FILE_CATE_NAME like '%Driver%')  "
			+ " order by file_id";
        //		if(null!=fileList)
		return db.getQueryByNamedParam(sql, null);

        /*
		//then use ESEP url to get items
		//get sn model and revison
		sql="SELECT m.model, m.begin_pn, m.end_pn, s.revision_no  "
		+ "  FROM cob.mic_wo@gtk_sfcs w, cob.mic_model@gtk_sfcs m, cob.mic_runcard@gtk_sfcs s  "
		+ " WHERE m.model_key = w.model_key  "
		+ "     AND w.wo_key = s.wo_key   "
		+ "     AND s.sn = :SN";
		params=JavaLangUtil.buildMap( "SN", unitSn);
		Map<String, Object> snRec = db.queryFirstRecord(sql, params);
		if(null==snRec)
			return null;
		String model = NullTranslator.avoidNull(snRec.get("MODEL"));
		String rev = NullTranslator.avoidNull(snRec.get("REVISION_NO"));
		if(model.isEmpty())
			return null;
		String [] aRev = rev.split("-");
		if(aRev.length<2)
			return null;
		
		String esepSite = new ConfigSet().getConfig("ESEP_SITE");
		//For Example download BIOS, please use below – BIOS and PN
		//http://esep.getac.com.tw/GetacESEPWeb/ESEPFWManagement/ESEPSystemBIOSandEC.aspx?BIOS=R1.01.070520&PN=B300G6
		//		For Example download KBC, please use below – KBC and PN
		//		http://esep.getac.com.tw/GetacESEPWeb/ESEPFWManagement/ESEPSystemBIOSandEC.aspx?KBC=R1.01&PN=B300G6
		//		For Example download Driver, please use below – 
		//		http://esep.getac.com.tw/GetacESEPWeb/ESEPFWManagement/ESEPSystemBIOSandEC.aspx?LIST=DRIVER&PN=S410
		fileList = new ArrayList<>();
		//get system bios
		String baseUrl = new ConfigSet().getConfig("ESEP_BIOS_API_URL");	
//				String url = esepSite+"/GetacESEPWeb/ESEPFWManagement/ESEPSystemBIOSandEC.aspx?SN="+unitSn+"&FW=BIOS&New=";
		String url = baseUrl.replace(":sn", unitSn).replace(":biosType", "BIOS");
		DownPage downPage = new DownPage();
		downPage.setUrl(new URL(url));
		String pageText = downPage.download();
		String [] aItem=pageText.split(",");
		if(aItem.length>=3)
		{
			Map<String, Object> fileItem = JavaLangUtil.buildMap("DESCRIPTION", aItem[0]+" System BIOS "
				+StringUtils.strip(aItem[1]," -"), "URL", aItem[2],"PRODUCTCATEGORYNAME",model);
			fileList.add(fileItem);
		}
		
		
//		url = esepSite+"/GetacESEPWeb/ESEPFWManagement/ESEPSystemBIOSandEC.aspx?SN="+unitSn+"&FW=KBC&New=";
		url = baseUrl.replace(":sn", unitSn).replace(":biosType", "KBC");
		downPage.setUrl(new URL(url));
		pageText = downPage.download();
		aItem=pageText.split(",");
		if(aItem.length>=3)
		{
			Map<String, Object> fileItem = JavaLangUtil.buildMap("DESCRIPTION", aItem[0]+" KBC BIOS "
				+StringUtils.strip(aItem[1]," -"), "URL", aItem[2],"PRODUCTCATEGORYNAME",model);
			fileList.add(fileItem);
		}

		url = esepSite+"/GetacESEPWeb/ESEPFWManagement/ESEPSystemBIOSandEC.aspx?LIST=DRIVER&PN="+model;
		List<Map<String, Object>> driverList = readDriverList(url);
		fileList.addAll(driverList);
		//then G-WEB
//		sql="select v.*, 'G-WEB' FROM_SITE from V_File@ONLINEQA v where PRODUCTCATEGORYNAME like '%("+pnPrefix+"XXXX)%'";
//		fileList=db.getQueryByNamedParam(sql, null);
		return fileList;
		*/
	}
	
	/**
	 * read driver list from an url
	 * @param url
	 * @return
	 * @throws MalformedURLException 
	 */
	private List<Map<String,Object>>  readDriverList(String url) throws MalformedURLException
	{
		//	DESCRIPTION,LAST_UPDATE_TIME LASTUPDATETIME,FILE_SIZE FILESIZE,FILE_NAME FILENAME,
		// FILE_ID FILEID,PRODUCT_CATEGORY_ID PRODUCTCATEGORYID,PRODUCT_CATEGORY_NAME  PRODUCTCATEGORYNAME, 
		//'ESEP' FROM_SITE 
		//var description = data[i].DESCRIPTION; 		//URL
		List<Map<String,Object>> fileList = new ArrayList<>();
		
		//download page to a text
		DownPage downPage = new DownPage();
		downPage.setUrl(new URL(url));
		String pageText = downPage.download();
		
		//split by <br>,
		String[] aText = pageText.split("<br>,");
		for(String strText:aText)
		{
			String description=JavaLangUtil.findRegEx(strText, "[^<]+",1,0,true);
			String itemUrl=JavaLangUtil.findRegEx(strText, "href=('[^']+)'",1,1,true);
			if(null==itemUrl || null==description)
				continue;
			Map<String, Object> fileItem = JavaLangUtil.buildMap("DESCRIPTION", StringUtils.strip(description," -") ,
				"URL", itemUrl);
			
			fileList.add(fileItem);
		}
		return fileList;		
	}
}
