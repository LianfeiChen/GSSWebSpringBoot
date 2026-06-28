package com.mitac.utils;

import com.mitac.db.DBBean;

import java.sql.SQLException;
import java.util.*;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.struts.util.LabelValueBean;

/**
 * <p>Title: </p>
 *
 * <p>Description: used for <html:options></p>
 *
 * <p>Copyright: Copyright (c) 2004</p>
 *
 * <p>Company: </p>
 *
 * @author not attributable
 * @version 1.0
 */
public class ListTool
{

    public ListTool()
    {
    }
	/**
	 * convert a hashtable list to hashtable array
	 * @param vQueryResult
	 * @return Hashtable array 
	 */
	@SuppressWarnings("unchecked")
	public static Map<String,Object> [] list2Array(List<? extends Map<String,Object>> vQueryResult)
	{
		if(null==vQueryResult) return null;
		return  vQueryResult.toArray(new Map[0]);
	}

    /**
     * get a list of a column by a sql query result (it is a vector of
     * Hashtable)
     *
     * @param vQueryResult List
     * @param columnName String
     * @return ArrayList
     */
	public static List<String> getList(List<? extends Map<String,Object>> vQueryResult, String columnName)
	{
		ArrayList<String> list = new ArrayList<String>();
		for (int iPtr = 0; iPtr < vQueryResult.size(); iPtr++)
		{
			Map<String, Object> hItem =   vQueryResult.get(iPtr);
			list.add((String)hItem.get(columnName));
		}
		return list;
	}

    /**
     * convert a sql result vector to a list of LabelValueBean
     *
     * @param vQueryResult Vector
     * @param labelColName String
     * @param valueColName String
     * @return ArrayList
     */
	public static ArrayList<LabelValueBean> convert2LabelValueList(List<? extends Map<String,Object>> vQueryResult, 
					String labelColName, String valueColName, boolean addDefault)
	{
		ArrayList<LabelValueBean> list = new ArrayList<LabelValueBean>();
		LabelValueBean item;
		if(addDefault)
			list.add(new LabelValueBean("Please Select",""));
		if(vQueryResult != null)
		{
			for (int iPtr = 0; iPtr < vQueryResult.size(); iPtr++) 
			{
				Map<String,Object> hItem =   vQueryResult.get(iPtr);
				item = new LabelValueBean((String) hItem.get(labelColName), (String) hItem.get(valueColName));
				list.add(item);
			}
		}
		return list;
	}

    /**
     * input  this method will initalize struts controller html:select according  to select_type.typeCode,
     * @param db
     * @param typeCode
     * @param addDefault is boolean type which present current list whether need "Please select" option. 
     * @return select type list
     * @throws SQLException 
     */
    public static ArrayList<LabelValueBean> htmlOptionsCollectionBySelectType(DBBean db,  String typeCode, boolean addDefault) throws SQLException
    {
          String sqlForSelect = "select std.SELECT_ID,std.select_name,st.type_code from select_type_detail std,select_type st "
            + " where st.type_id=std.type_id and st.type_code='"+typeCode+"' and std.status<>'0' order by SELECT_CODE";
        Vector<Hashtable<String, Object>> result = db.getQuery(sqlForSelect, null);
        if (null == result)
            return null;
        else
            return convert2LabelValueList(result, "SELECT_NAME", "SELECT_ID", addDefault);
    }
    
    /**
     * convert a list to an array
     * @param list
     * @return
     */
	@SuppressWarnings("unchecked")
	public static Hashtable<String,Object>[] convertList2Array(List<Hashtable<String,Object>> list)
	{
		if(list==null)return null;
		return list.toArray(new Hashtable[0]);
	}
	/**
	 * try to find a map item from a map list using specified item key to compare 
	 * @param list
	 * @param keyName
	 * @param keyValue
	 * @return Map Item if found, else return null
	 */
	public static Map<String, Object> findMapItem(List<Map<String, Object>> list, String keyName, Object keyValue) {
		if(CollectionUtils.isEmpty(list))
			return null;
		 
		//iterate list
		for(Map<String,Object> item:list)
		{
			try
			{
				//invoke the method and compare the result with itemPropertyValue
				// if match return this item
				if(keyValue.equals(item.get(keyName)))
					return item;
			}
			catch (Exception e)
			{
				return null;
			}
		}
		return null;
	}
	
	/**
	 * convert a map list to html table
	 * @param dataList : map list data
	 * @param columnNameList : map list column names
	 * @return html table
	 */
	public static String convert2HTMLTable(List<Map<String, Object>> dataList, List<String> columnNameList)
	{
		//check input
		if(null==dataList || null==columnNameList)
			return null;
		
		StringBuilder sb = new StringBuilder();
		sb.append("<table class='table table-bordered'>\r\n");
		//output column name
		sb.append("<tr class='active'>");
		for(String colName: columnNameList)
		{
			sb.append("<td>"+colName+ "</td>");
		}
		sb.append("</tr>\r\n");
		//output data
		for(Map<String, Object> row: dataList)
		{
			sb.append("<tr>");
			for(String colName: columnNameList)
			{
				sb.append("<td>"+row.get(colName)+ "</td>");
			}
			sb.append("</tr>\r\n");
		}
		sb.append("</table>");
		return sb.toString();
	}
	
	
}
