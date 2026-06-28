package com.mitac.utils;

import java.util.Hashtable;
import java.sql.ResultSet;

import com.mitac.db.DBBean;


public class ConfigSetfile {
  public static String DB_ClassName="oracle.jdbc.driver.OracleDriver";
  public static String DB_UserName= new ConfigSet().getConfig("DB_UserName");
  public static String DB_PassWord=new ConfigSet().getConfig("DB_PassWord");

  public static String Depot_Inventory_site="MUK-PBU";//维修点库存表�\uFFFD

  public static String DB_URL= new ConfigSet().getConfig("DB_URL");

  public static String Depot_com_id="com0002884";//申请维修点标�\uFFFD
 
 

 

  public static Hashtable<String,String> hashMsgTagList = loadMsgTagList();

 
 
  public ConfigSetfile() {
  }
  
  public static Hashtable<String,String> loadMsgTagList()
	{
		DBBean db = DBBean.createInstance();

		try
		{
			db.getConnection();
			db.setMaxReadSize(4000);
			//create hash table
			Hashtable<String,String> hashRet = new Hashtable<String,String> ();
			//get all tag list
			String szSQL = "select lang||'.'||tag_key whole_key, tag_value from msg_tag_list where  is_onload = 'Y'";
			ResultSet rs = db.runQuery(szSQL, true, true, null);
			while(rs.next())
			{
				//add item into hashtable
				hashRet.put(rs.getString("WHOLE_KEY"),new String(rs.getBytes("TAG_VALUE"),"UTF8"));
			}
			db.closeResultSet(rs);

			return hashRet;
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			return null;
		}
		finally
		{
			db.closeConnection();
		}
	}  
   

}
