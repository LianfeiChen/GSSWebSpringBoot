package com.getac.gss.dao;

/**
 * Document   : ORMTable.java
 * Description: 
 * Created	  : Feb 4, 2016
 * @author    : lianfei.chen
 * 
 */

import java.sql.Connection;
import java.sql.SQLException;
/**
 * Class      : ORMTable
 * Description: 
 * Created	  : Feb 4, 2016
 * @author    : lianfei.chen
 *
 */
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import com.mitac.db.DBBean;
import com.mitac.utils.ListTool;

import oracle.sql.TIMESTAMPTZ;


/**
 * Class      : ORMTable
 * Description: an ORM Table used to insert/update/select a specified db table
 * Example:
 * 				ORMTable sff = new ORMTable("SFF_SERVICE_UNITS", new String[]{"SN"});
 * 				//to insert a new record
 * 				sff.setColumnValue("LOCATION", "dock store 3");
 * 				...
 * 				sff.saveDB(hDao);
 * 
 *   			//to update a record
 *   			String errMsg = sff.getRecord(hDao, new String[]{"RB912S1202"});
 *   			if(null==errMsg)
 *   			{
 *   				sff.setColumValue("...",...);
 *   				...
 *   				sff.saveDB(hDao);
 *   			}
 *   			else
 *   			{
 *   				//process error message
 *   			}
 * Created	  : Feb 4, 2016
 * @author    : lianfei.chen
 * 
 */
public class ORMTable
{
	private String tableName;
	private String schema=null;
	//primary or unique key columns, but this is used 
	private String [] aKeyColumns;
	
	//record info
	private boolean isNewRecord=true;
	private Map<String,Object> record=null;

	/**
	 * constructor of ORMTable; Note aKeyColumns should not be null
	 * @param tableName : the specified db table name
	 * @param aKeyColumns: primary/unique key column names 
	 */
	public ORMTable(String tableName, String [] aKeyColumns) 
	{
		this(null, tableName, aKeyColumns);
	}
	public ORMTable(String schema, String tableName, String [] aKeyColumns) 
	{
		super();
		this.schema = schema;
		this.tableName = tableName;
		this.aKeyColumns = aKeyColumns;
		isNewRecord = true;
		record = new HashMap<String,Object>();
//		if(null==aKeyColumns)
//			throw new MSSException("key columns shouldn't be null");
	}
	
	/**
	 * reset key columns
	 * @param aKeyColumns
	 */
	public void setKeyColumns(String []aKeyColumns)
	{
		this.aKeyColumns = aKeyColumns;
	}
	
	/**
	 * set a column value by column name
	 * @param columnName : column name
	 * @param columnVal : for varchar2 -> String, Integer -> int, Number -> double,
	 * 			Date -> Timestamp, or Date 
	 * 			Timestamp with timezone->oracle.sql.TIMESTAMPTZ or Calendar	
	 * @return true set successfully, else false
	 */
	public boolean setColumnValue(String columnName, Object columnVal)
	{
		if(!isNewRecord)
		{
			//key columns can't be updated
			List<String> keyColumnList = Arrays.asList(aKeyColumns);
			if(keyColumnList.contains(columnName))
				return false;
			//other column can be updated
		}
		record.put(columnName, columnVal);
		return true;
	}
	/**
	 * get a column value by column name
	 * @param columnName : column name
	 * @return column value
	 */
	public Object getColumnValue(String columnName)
	{
		return record.get(columnName);
	}
	//get table fields  
	/**
	 * get list of all table field name
	 * @param hDAO
	 * @return field name list
	 * @throws SQLException 
	 */
	public  List<String> getFieldNames( DBBean db) throws SQLException
	{
		String sql = "select column_name from user_tab_columns where table_name='"+tableName+"' order by column_name";
		if(schema!=null)
			sql = "select column_name from all_tab_columns "
				+ "	where table_name='"+tableName+"' and owner='"+schema+"'"
				+ " order by column_name";
		//String sql = "select * from OFD_ACTION_LOG  where rownum<=1";
		List<Map<String, Object>> columnList = db.getQueryByNamedParam(sql, null);
		if(null==columnList)
			return null;
		return ListTool.getList(columnList, "COLUMN_NAME");
	}
	
	/**
	 * update/add table record
	 * @param db
	 * @param rec
	 * @throws SQLException
	 */
	public void submitRecord(DBBean db, Map<String,Object> rec) throws SQLException
	{
		List<String> keyList = this.getFieldNames(db);
		for(Entry<String, Object> addrEntry:rec.entrySet())
		{
			String addrKey = addrEntry.getKey();
			if(keyList.contains(addrKey))
				this.setColumnValue(addrKey, addrEntry.getValue());
		}
		 
		this.saveDB(db);
	}
	 
	/**
	 * //use sql to update/insert db 
	 * @param db : db connection dao
	 * @return error message if fails
	 * @throws SQLException
	 */
	public String saveDB(DBBean db) throws SQLException 
	{
		if(null==record)
			return "Record is empty!";
		//build keyvals array
		Object [] keyVals = new Object[aKeyColumns.length];
		for(int iKey=0;iKey<aKeyColumns.length;iKey++)
		{
			keyVals[iKey] = record.get(aKeyColumns[iKey]);			
		}
		//create a copy of record
		Map<String,Object> params = new HashMap<String, Object>(record);
		
		//convert data from Calendar to TIMESTAMPTZ
		Connection conn=db.getConnection();
		for(Entry<String, Object> entry : params.entrySet())
		{
			Object columnVal = entry.getValue();
			if (columnVal instanceof Calendar)
			{
				//convert it to oracle.sql.TIMESTAMPTZ	
				 Calendar cal =(Calendar)columnVal;
				 columnVal = new TIMESTAMPTZ(conn, new java.sql.Timestamp(cal.getTimeInMillis()), cal); 
				 entry.setValue(columnVal);
			}
		}
		//conn.close();

		//String errMsg = getRecord(db, keyVals);
		String sql;
		List<String> keyColumnList = Arrays.asList(aKeyColumns);
		if(!isNewRecord)
		{
			//found a record, so just update it
			StringBuilder setClause = new StringBuilder();
			StringBuilder whereClause = new StringBuilder();
			for(String key : params.keySet())
			{
				if(keyColumnList.contains(key))
				{
					//it is key column, put it in where clause
					if(whereClause.length()>0)
						whereClause.append(" AND ");
					whereClause.append(key+"=:"+key);
				}
				else
				{
					//put it in set clause
					if(setClause.length()>0)
						setClause.append(", ");
					if(params.get(key)!=null)
						setClause.append(key+"=:"+key);
					else
						setClause.append(key+"=null");
				}
			}
			sql = " update "+tableName+" set "+ setClause
				+" where "+whereClause;
			db.executeDMLByNamedParam(sql, params);
		}
		else
		{
			//not found so insert a new cord
			String fieldRow=StringUtils.join(params.keySet(), ",");
			String valRow = ":"+StringUtils.join(params.keySet(), ",:");
			sql="insert into "+tableName+" ("+fieldRow+")"
				+ " values ("+valRow+")";
			db.executeDMLByNamedParam(sql, params);
		}
		isNewRecord = false;
		return null;
	}
	
	//delete the record
	public void deleteRecord(DBBean db) throws SQLException
	{
		//delete the record
		StringBuilder whereClause = new StringBuilder();
		Map<String,Object> params = new HashMap<String,Object>();
		for(String key: aKeyColumns)
		{
			if(whereClause.length()>0)
				whereClause.append(" AND ");
			whereClause.append(key+"=:"+key);
			params.put(key, record.get(key));
		}
		
		String sql="delete from "+tableName+ 
			" where "+whereClause;;
		db.executeDMLByNamedParam(sql, params);
	}
	
	/**
	 * get a record from table
	 * @param db
	 * @param keyVals : key columns values, every value of this array must not be null
	 * @return null if only 1 record found, else return error message
	 *    param keyVals is wrong, or no record found or more than 1 record found
	 * @throws SQLException 
	 */
	public String getRecord(DBBean db, Object [] keyVals) throws SQLException 
	{
		//validate key values
		for(Object keyVal:keyVals)
		{
			if(null==keyVal)
				return "Null key value found!";
		}
		if(keyVals.length!=aKeyColumns.length)
			return "key values array length doesn't match key columns length!";
		StringBuilder sql = new StringBuilder("select * from "+tableName+" where ");
		Map<String,Object> params = new HashMap<String,Object>();
		for(int iKey=0;iKey<aKeyColumns.length;iKey++)
		{
			if(iKey>0)
				sql.append(" AND ");
			sql.append(aKeyColumns[iKey] + "=:"+aKeyColumns[iKey]);
			params.put(aKeyColumns[iKey], keyVals[iKey]);			
		}
		List<Map<String, Object>> list=db.getQueryByNamedParam(sql.toString(), params);
		if(CollectionUtils.isEmpty(list))
			return "Unable to find a record!";
		if(list.size()>1)
			return "More than 1 record found!";
		record = list.get(0);
//		//convert data from TIMESTAMPTZ to Calendar  
//		for(Entry<String, Object> entry : record.entrySet())
//		{
//			Connection conn=db.getJdbcTemplate().getDataSource().getConnection();
//			Object columnVal = entry.getValue();
//			if (columnVal instanceof TIMESTAMPTZ)
//			{
//				//convert it Calendar
//	 			TIMESTAMPTZ ts = (TIMESTAMPTZ)columnVal;
//				columnVal = DateUtils.convert2Calendar(conn,ts);
//				entry.setValue(columnVal);
//			}
//		}
		isNewRecord = false;
		return null;
	}
	
	/**
	 * get currency record copy to read
	 * @return
	 */
	public Map<String,Object> getRecordCopy()
	{
		if(record==null)
			return null;
		return new HashMap<String,Object>(record);
	}
	
	/**
	 * override toString
	 */
	@Override
	public String toString()
	{
		return "ORMTable [tableName=" + tableName + ", aKeyColumns=" + Arrays.toString(aKeyColumns) + ", isNewRecord="
			+ isNewRecord + ", record=" + record + "]";
	}

}
