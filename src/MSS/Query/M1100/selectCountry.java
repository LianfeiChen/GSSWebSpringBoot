/**
 * @author Abbie.Ai
 * @version 1.0
 * @Create Date: 2004/10
 * @get country select
 */
package MSS.Query.M1100;

import com.mitac.db.DBBean;
import com.mitac.utils.ConfigSet;

import java.sql.SQLException;
import java.util.Hashtable;
import java.util.Vector;

import org.apache.commons.lang3.StringUtils;

public class selectCountry
{
	private static String str = "";
	private static String select_name = "";
	private static String onchange_desc = "";
	private static String selectID = "";

	public void setSelectID(String selectID1)
	{
		selectID = selectID1;
	}

	public void setSelectName(String select_name1)
	{
		select_name = select_name1;
	}

	public void setOnchangedesc(String onchange_desc1)
	{
		onchange_desc = onchange_desc1;
	}

	public selectCountry()
	{
		str = "";
		select_name = "shiptocountry";
	}

	public static String getCustSeqBean(DBBean db) throws SQLException
	{
		String custrefno = (String) (db
			.getQuery("select substrb(max(org_id),4) seq from organization where org_tp='com'", null).get(0).get("SEQ"));
		return custrefno;
	}

	public static String getSelectPaymentType() throws Exception
	{
		// String str = "";
		DBBean db = DBBean.createInstance();
		db.getConnection();
		String sql = "";
		sql = "SELECT std.select_id, std.select_name FROM SELECT_TYPE_DETAIL std " +
			" WHERE  SELECT_ID IS NOT NULL AND  TYPE_ID IN(SELECT TYPE_ID FROM  SELECT_TYPE WHERE TYPE_CODE='PaymentTerm') ";
		// System.out.print(sql);
		Vector<Hashtable<String, Object>> vData = db.getQuery(sql, null);
		StringBuffer str1 = new StringBuffer();
		str1.append("<select name='payment_term'>\n");
		str1.append("<option value='' selected>Please Select</option>\n");
		for (int i = 0; i < vData.size(); i++)
		{
			str1.append("<option value='" + vData.get(i).get("SELECT_ID") + "'");
			str1.append(">" + vData.get(i).get("SELECT_NAME") + "</option>\n");
		}
		str1.append("</select>\n");
		db.closeConnection();
		// str = str1.toString();
		return str1.toString();
	}

	public static String getUSAStateBean() throws Exception
	{
		// String str = "";
		DBBean db = DBBean.createInstance();
		db.getConnection();

		String sql = "";
		sql = "SELECT std.select_id, std.select_name FROM SELECT_TYPE_DETAIL std " +
			" WHERE  SELECT_ID IS NOT NULL AND  TYPE_ID IN(SELECT TYPE_ID FROM  SELECT_TYPE WHERE TYPE_CODE='USA State') ";
		// System.out.print(sql);
		Vector<Hashtable<String, Object>> vData = db.getQuery(sql, null);
		StringBuffer str1 = new StringBuffer();
		str1.append("<select name='" + select_name + "' id='" + select_name + "' onchange=\"" + onchange_desc + "\" >\n");
		str1.append("<option value='' selected>Please Select</option>\n");
		for (int i = 0; i < vData.size(); i++)
		{
			if (vData.get(i).get("SELECT_ID").equals(selectID))
				str1.append("<option value='" + vData.get(i).get("SELECT_ID") + "' selected");
			else
				str1.append("<option value='" + vData.get(i).get("SELECT_ID") + "'");
			str1.append(">" + vData.get(i).get("SELECT_NAME") + "</option>\n");
		}
		str1.append("</select>\n");
		db.closeConnection();
		// str = str1.toString();
		return str1.toString();
	}

	public static String getCountryBean() throws Exception
	{
		DBBean db = DBBean.createInstance();
		db.getConnection();
        //get service excluding countries
        String excludingCountries=new ConfigSet().getConfig("SERVICE_EXCLUDING_COUNTRIES");
        if(StringUtils.isNotEmpty(excludingCountries)) excludingCountries = " and area_en_name not in  ("+excludingCountries+")";
    	
		String sql = "";
		sql = "select AREA_EN_NAME,AREA_EN_NAME a from area where AREA_TYPE_ID='1' "
			+ excludingCountries+"order by a";
		// System.out.print(sql);
		Vector<Hashtable<String, Object>> vData = db.getQuery(sql, null);
		StringBuffer str1 = new StringBuffer();
		str1.append("<select name='" + select_name + "' id='" + select_name + "' onchange=\"" + onchange_desc + "\">\n");
		str1.append("<option value='' selected >Please Select</option>\n");
		for (int i = 0; i < vData.size(); i++)
		{
			if (vData.get(i).get("AREA_EN_NAME").equals(selectID))
				str1.append("<option value='" + vData.get(i).get("AREA_EN_NAME") + "' selected");
			else
				str1.append("<option value='" + vData.get(i).get("AREA_EN_NAME") + "'");
			str1.append(">" + vData.get(i).get("A") + "</option>\n");
		}
		str1.append("</select>\n");
		db.closeConnection();
		str = str1.toString();
		return str;
	}

	public static String getCountryBean(String sLang) throws Exception
	{
		DBBean db = DBBean.createInstance();
		db.getConnection();

		// get please select by lang
		String sql2 = "select mss_util.translate_category('PLEASESELECT','WEB','" + sLang + "') Please from dual";
		Vector<Hashtable<String, Object>> vecSelect = db.getQuery(sql2, null);
		String pleaseSelect = vecSelect.get(0).get("PLEASE").toString();

        //get service excluding countries
        String excludingCountries=new ConfigSet().getConfig("SERVICE_EXCLUDING_COUNTRIES");
        if(StringUtils.isNotEmpty(excludingCountries)) excludingCountries = " and area_en_name not in  ("+excludingCountries+")";
		
		String sql = "";
		sql = "select AREA_EN_NAME, mss_util.translate_category(AREA_EN_NAME,'AREA','" + sLang + "') a "
			+ " from area "
			+ " where AREA_TYPE_ID='1' "
			+ excludingCountries+ " order by a";
		// System.out.print(sql);
		Vector<Hashtable<String, Object>> vData = db.getQuery(sql, null);

		StringBuffer str1 = new StringBuffer();
		str1.append("<select name='" + select_name + "' id='" + select_name + "' onchange=\"" + onchange_desc + "\">\n");
		str1.append("<option value='' selected >" + pleaseSelect + "</option>\n");
		for (int i = 0; i < vData.size(); i++)
		{
			if (vData.get(i).get("AREA_EN_NAME").equals(selectID))
				str1.append("<option value='" + vData.get(i).get("AREA_EN_NAME") + "' selected");
			else
				str1.append("<option value='" + vData.get(i).get("AREA_EN_NAME") + "'");
			str1.append(">" + vData.get(i).get("A") + "</option>\n");
		}
		str1.append("</select>\n");
		db.closeConnection();
		str = str1.toString();
		return str;
	}

}
