package com.mitac.utils;

/*
 * Description       : To get info from Config file or Java_APP table
 * Author           : Lianfei
 * Company          : Getac
 * Begin Create Date: 2001-5-11
 * Version          : 1.0
 */

import java.io.*;
import java.util.*;

import com.mitac.db.DBBean;
import com.mitac.db.Option;
import org.hamcrest.beans.PropertyUtil;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;



public class ConfigSet
{



	//properties
	private static Map<String,Map<Object,Object>> propertyList = new HashMap<>();
	private static Map<String,String> dbProperties= new HashMap<>();
	private Map<Object,Object> prop = new HashMap<>();
	private String configFileName = "";
	private final static  String GSS_APP_NAME="GSS";
	//this ID is used to check if current server is live server
	public final static boolean IS_LIVE_SERVER = isLiveGSSServer();

	//default constructor
	public ConfigSet()
	{
		this.init();
	}
	//constructor with a config file specified
	public ConfigSet(String fileName)
	{
		configFileName = fileName;
		this.init();
	}

	//config file is located in /WEB-INF/classes/conf
//	private  String getConfigFileFullPath()
//	{
//		URL url =ConfigSet.class.getResource("/" + Option.CONFIG_SUB + "/" + configFileName);
//        return url.getPath();
//	}

	private void loadPropertyFile (String confPath) throws IOException
	{
		System.out.println("@"+ new Date() +" confPath= " + confPath);
//		FileInputStream confileStream = new FileInputStream(confPath);
		Properties newProp = new Properties();
		try (InputStream is = PropertyUtil.class.getResourceAsStream(confPath)) {
			if (is == null) {
				throw new java.io.FileNotFoundException("Resource not found on classpath");
			}
			newProp.load(is);
		}
		prop = newProp;
		System.out.println("Loading property file "+configFileName);
		//and add it to list
		propertyList.put(configFileName, prop);
	}
	/**
	 * Initialization of config file
	 * author: HuangD
	 */
	private void init()
	{
		if(dbProperties.isEmpty() && configFileName.isEmpty())
		{
			//load DB Properties
			loadPropertiesDBList();
		}
		
		 
		//check configfile name
		if (configFileName.isEmpty())
			configFileName = Option.CONFIG_FILENAME; //default config file

		//check if prop exists or not
		Map<Object,Object> p = propertyList.get(configFileName);
		
		if(null==p)
		{
			//not found it, load config file first
			String confPath = "/"+Option.CONFIG_SUB + "/" + configFileName;

			//load the file into property
			try
			{
				loadPropertyFile(confPath);
			}
			catch (IOException e)
			{
				System.out.println("Can't load config file !");
				e.printStackTrace();
			}
		}
		else
		{
			prop = p;
		}
		
		 
	}

	/**
	 * get config by name
	 * author: Lianfei
	 */
	public String getConfig(String item_name)
	{
		//search from DB first
		String config=(String) prop.get(item_name);
		if(null==config)
			config = dbProperties.get(item_name);
		return config;
	}

	@SuppressWarnings("unused")
    static public void clearList()
	{
		System.out.println("@"+ new Date() +" Clear Property List");
		propertyList = new HashMap<>();
		dbProperties= new HashMap<>();
	}
	

	/**
	 * load properties into dbProperties from DB by an appName
	 */
	private void loadPropertiesDBList()
	{
		//if db properties loaded, return
		if(!dbProperties.isEmpty())return;
		//check if DB parameters loaded
		if(ConfigSetfile.DB_URL==null ||
			ConfigSetfile.DB_UserName==null||
			ConfigSetfile.DB_PassWord==null)return;		
		
		DBBean db = DBBean.createInstance(); 
		try
		{
			db.getConnection();
			String strSQL = 
				"  select   PROPERTY_NAME,PROPERTY_VALUE from java_app ja,JAVA_APP_PROPERTY jap " +
				"  where ja.APP_ID = jap.APP_ID and  ja.VALIDITY = '1' and ja.app_name='"+GSS_APP_NAME+"' ";
			Vector<Hashtable<String,Object>> vResult = db.getQuery(strSQL, null);
			//assign results from sql to dbProperties
			if(vResult!=null)
			{
                for (Hashtable<String, Object> hash : vResult) {
                    // create a new property entry
                    String property = NullTranslator.avoidNull(hash.get("PROPERTY_NAME"));
                    String value = NullTranslator.avoidNull(hash.get("PROPERTY_VALUE"));
                    dbProperties.put(property, value);
                }
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace(); 
		}
		finally
		{
			db.closeConnection();
		}			
	}
	/**
	 * check current server if it is live GSS Server
	 * @return if its IP is LIVE GSS Server IP, return true, else false
	 * @throws SocketException
	 */
	private static  boolean isLiveGSSServer()
	{
		final String LIVE_GSS_SERVER_IP = new ConfigSet().getConfig("LIVE_GSS_SERVER_IP");

		Enumeration<NetworkInterface> e;
		try
		{
			e = NetworkInterface.getNetworkInterfaces();
			while(e.hasMoreElements())
			{
			    NetworkInterface n =  e.nextElement();
			    Enumeration<InetAddress> ee = n.getInetAddresses();
			    while (ee.hasMoreElements())
			    {
			        InetAddress i =  ee.nextElement();
//			        System.out.println(i.getHostAddress());
			        if(LIVE_GSS_SERVER_IP.equals(i.getHostAddress()))
			        	return true;
			    }
			}
		}
		catch (SocketException e1)
		{
			e1.printStackTrace();
		}
		return false;
	}	
}
