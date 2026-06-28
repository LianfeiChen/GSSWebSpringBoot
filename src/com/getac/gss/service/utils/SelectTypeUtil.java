package com.getac.gss.service.utils;


import java.util.HashMap;
import java.util.List;
 
import java.util.Map;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.struts.util.LabelValueBean;

import com.mitac.db.DBBean;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.ListTool;

import java.sql.SQLException;
 
/**
 *	Service Implemented Class: SelectTypeUtil 
 * @author lianfei.chen
 *
 */
public class SelectTypeUtil 
{

	final private DBBean db;

	public SelectTypeUtil(DBBean db){
		this.db = db;
	}
	/**
	 * get all enabled select type list, order by type name
	 * 
	 * @return : all enabled select type list, order by type name
	 * @throws SQLException sql exception
	 */
    public List<Map<String,Object>> getSelectTypeList() throws SQLException
	{
		String sql = "select * from Select_Type where status='1' order by type_name";
        return db.getQueryByNamedParam(sql, null);
	}

    

	/**
	 * get all select_type_detail list by select_id
	 * @param typeId: type_id in select_type_detail
	 * @return list of select_type_detail by typeId
	 * @throws SQLException sql exception
	 */
 
    public List<Map<String,Object>> getSelectTypeItemList(String typeId) throws SQLException
    {
		//get SelectTypeDetail list by typeId
		String sql = "select * from Select_Type_Detail where status='1' and type_id=:TYPE_ID"
			+ " order by select_Id";
        Map<String, ?> params = JavaLangUtil.buildMap("TYPE_ID",typeId);
        return db.getQueryByNamedParam(sql, params );
	}
	/**
	 * get the select_type_detail  by typeName and select_id
	 * @param typeName: type_name in select_type_detail
	 * @param selectId: the select_type_detail.select_id
	 * @return selcttypedetail if found; else return null
	 * @throws SQLException sql exception
	 */
	public  Map<String,Object>  getSelectTypeItem(String typeName, String selectId) throws SQLException
	{
		//get SelectTypeDetail list by typeId
		String sql ="SELECT std.*\n" +
            "FROM   select_type st, select_type_detail std\n" +
            "WHERE  st.type_id = std.type_id AND st.type_name = :TYPE_NAME\n" +
            "    AND std.status = '1' \n" +
            "    AND std.select_id = :SELECT_ID";
		Map<String, ?> params = JavaLangUtil.buildMap("TYPE_NAME",typeName,
			"SELECT_ID",selectId);
		List<Map<String,Object>> stdList = db.getQueryByNamedParam(sql, params );
        if(CollectionUtils.isEmpty(stdList))return null;//not found
		return stdList.get(0);
	}
	/**
	 * get Select Type List by select type Name
	 * @param selectTypeName: select type anme
	 * @param addDefault: if add a default option
	 * @return lsit of a select box value and lable
	 * @throws SQLException sql exception
	 */
	public List<LabelValueBean> getSelectTypeList(String selectTypeName,boolean addDefault) throws SQLException
	{
		String sql = "SELECT   std.select_id, std.select_name  " +
						"    FROM select_type st, select_type_detail std  " +
						"   WHERE st.type_id = std.type_id AND st.type_name = :SELECT_TYPE_NAME AND std.status = '1'  " +
						"ORDER BY std.select_name  " ;
		Map<String, ?> params = JavaLangUtil.buildMap("SELECT_TYPE_NAME",selectTypeName);
		List<Map<String,Object>> data =db.getQueryByNamedParam(sql, params );
		return ListTool.convert2LabelValueList(data,  "SELECT_NAME","SELECT_ID", addDefault);
	}
	
	public List<Map<String,Object>> getSelectTypeList(String selectTypeName) throws SQLException
	{
		String sql = "SELECT   std.select_id, std.select_name, std.select_desc,MSS_UTIL.NAME2CODE(std.select_id,'PARTNUMBER') COM_PART_SYS_ID " +
						"    FROM select_type st, select_type_detail std  " +
						"   WHERE st.type_id = std.type_id AND st.type_name = :SELECT_TYPE_NAME AND std.status = '1'  " +
						"ORDER BY std.select_name  " ;
		Map<String, ?> params = JavaLangUtil.buildMap("SELECT_TYPE_NAME",selectTypeName);
		List<Map<String,Object>> data =db.getQueryByNamedParam(sql, params );
		return CollectionUtils.isEmpty(data)?null:data;
	}
	//get EMEA Power cord  list by US powercord pn
    public List<Map<String,Object>> getEMEAPowerCordList(String selectTypeName, String usCordPN) throws SQLException
    {
        String sql = "SELECT   std.select_id, std.select_name, std.select_desc," +
            "   MSS_UTIL.NAME2CODE(std.select_id,'PARTNUMBER') COM_PART_SYS_ID " +
            "    FROM select_type st, select_type_detail std  " +
            "   WHERE st.type_id = std.type_id AND st.type_name = :SELECT_TYPE_NAME " +
            "       AND std.select_code=:US_PN " +
            "       AND std.status = '1'  " +
            "ORDER BY std.select_name  " ;
        Map<String, ?> params = JavaLangUtil.buildMap("SELECT_TYPE_NAME",selectTypeName,
            "US_PN", usCordPN);
        return db.getQueryByNamedParam(sql, params );
    }
	/**
	 * convert select id to select name
	 * @param typeName : type name (SELECT_TYPE.TYPE_NAME)
	 * @param selectId : select Id (SELECT_TYPE_DETAIL.SELECT_ID)
	 * @return select name (SELECT_TYPE_DETAIL.SELECT_NAME)
	 * @throws SQLException sql exception
	 */
	public String getSelectNameById(String typeName, String selectId) throws SQLException
	{
 
		
		String sql = "SELECT   std.select_id, std.select_name  " +
						"    FROM select_type st, select_type_detail std  " +
						"   WHERE st.type_id = std.type_id AND st.type_name = :SELECT_TYPE_NAME"
						+ "  AND std.select_id=:SELECT_ID and std.status = '1'  " +
						"ORDER BY std.select_name  " ;
		Map<String,Object> param = new HashMap<>();
		param.put("SELECT_TYPE_NAME", typeName);
		param.put("SELECT_ID", selectId);
		List<Map<String,Object>> data = db.getQueryByNamedParam(sql, param);
		if(null==data||data.size()<=0)return null;
		return (String)data.get(0).get("SELECT_NAME");
	}
	
	/**
	 * convert select name to select id
	 * @param typeName : type name (SELECT_TYPE.TYPE_NAME)
	 * @param selectName : select name (SELECT_TYPE_DETAIL.SELECT_NAME)
	 * @return select id (SELECT_TYPE_DETAIL.SELECT_ID)
	 * @throws SQLException sql exception
	 */
	public String getSelectIdByName(String typeName, String selectName) throws SQLException
	{
		String sql = "SELECT   std.select_id, std.select_name  " +
						"    FROM select_type st, select_type_detail std  " +
						"   WHERE st.type_id = std.type_id AND st.type_name = :SELECT_TYPE_NAME "
						+ " AND std.select_name=:SELECT_ITEM_NAME and std.status = '1'  "  ;
		Map<String,Object> param = new HashMap<>();
		param.put("SELECT_TYPE_NAME", typeName);
		param.put("SELECT_ITEM_NAME", selectName);
		List<Map<String,Object>> data = db.getQueryByNamedParam(sql, param);
		if(null==data||data.size()<=0)return null;
		return (String)data.get(0).get("SELECT_ID");
	}
}