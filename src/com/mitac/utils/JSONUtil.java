package com.mitac.utils;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.lang.reflect.Field;

/**
 * util to traverse JSON Object
 * 
 * @author lianfei.chen
 * 
 */
public class JSONUtil
{
	/**
	 * find object value by key series like "series.0.type"
	 * @param json : jsonobject to search from
	 * @param jsonKey : key series like "series.0.type"
	 * @return the found object if successful, else return null
	 */
	public static Object findItemValue(JSONObject json, String jsonKey)
	{
		//split "series.0.type" to array [series, 0, type]
		String[] aKeys = jsonKey.split("\\.");
		try
		{
			Object jsonObj = json;
			//go through keys until the Penultimate key
			for (int iPtr = 0; iPtr < aKeys.length - 1; iPtr++)
			{
				if( jsonObj instanceof  JSONArray){
					jsonObj = ((JSONArray)jsonObj).get(JavaLangUtil.parseInt(aKeys[iPtr]));
				}
				else
				{
					jsonObj = ((JSONObject)jsonObj).get(aKeys[iPtr]);

				}
				if (null == jsonObj)
					return null;
			}
			//return the last entry object
			return ((JSONObject)jsonObj).get(aKeys[aKeys.length - 1]);
		}
		catch (JSONException ex)
		{
			return null;
		}
	}


	// change char " from all the string fields to \"
	public static  void escapeDoubleQuote(Object obj) {
		Field[] fields = obj.getClass().getFields();
		// iterate all the fields of this
		for(Field field:fields) {
			if(field.getType()==java.lang.String.class) {
				// only process string field, now try to find its related size field
				try {
					// get the string field value
					String fieldStr = (String) field.get(obj);
					//if the string value length > the field size, truncate it
					if(null!=fieldStr && fieldStr.contains("\"")) {
						field.set(obj, fieldStr.replace("\"", "\\\""));
					}
				} catch (SecurityException | IllegalArgumentException | IllegalAccessException e) {
//					e.printStackTrace();
				}
			}
		}
	}
}
