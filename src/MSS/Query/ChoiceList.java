package MSS.Query;

import java.sql.SQLException;
import java.util.*;

import com.mitac.db.DBBean;
import com.mitac.utils.ListTool;


public class ChoiceList
{
 

	public ChoiceList(DBBean db)
	{
 		this.dbBean = db;
	}

	public List<String> getCurrencyLabels() throws SQLException
	{
		List<String> list = new ArrayList<String>();
		list.add(DEFAULT_LABEL_SELECT);
		Vector<Hashtable<String, Object>> hashList = dbBean.getQuery(
			" SELECT std.select_id, std.select_name" +
				"   FROM select_type st, select_type_detail std" +
				"  WHERE st.type_id = std.type_id AND std.type_id = 'CL0000911' AND std.status = '1' and std.select_id <> 99",null);
		if (hashList != null)
		{
			list.addAll(ListTool.getList(hashList, "SELECT_NAME"));
		}
		return list;
	}

	public List<String> getCurrencyLabels(String sLang) throws SQLException
	{
		List<String> list = new ArrayList<String>();

		Vector<Hashtable<String, Object>> plselcet = dbBean.getQuery("select TAG_VALUE from msg_tag_list "
			+ "where tag_key = 'WEB.PLEASESELECT' and lang = '" + sLang + "'",null);
		list.add(plselcet.get(0).get("TAG_VALUE").toString());
		Vector<Hashtable<String, Object>> hashList = dbBean.getQuery(
			" SELECT std.select_id, mss_util.translate_selecttype('currency', std.select_id,'" + sLang + "')  select_name " +
				"   FROM select_type st, select_type_detail std" +
				"  WHERE st.type_id = std.type_id AND std.type_id = 'CL0000911' AND std.status = '1' and std.select_id <> 99",
				null);
		if (hashList != null)
		{
			list.addAll(ListTool.getList(hashList, "SELECT_NAME"));
		}
		return list;
	}

	public List<String> getCurrencyValues() throws SQLException
	{
		List<String> list = new ArrayList<String>();
		list.add(DEFAULT_VALUE);
		Vector<Hashtable<String, Object>> hashList = dbBean.getQuery(
			" SELECT std.select_id, std.select_name" +
				"   FROM select_type st, select_type_detail std" +
				"  WHERE st.type_id = std.type_id AND std.type_id = 'CL0000911' AND std.status = '1' and std.select_id <> 99",null);
		if (hashList != null)
		{
			list.addAll(ListTool.getList(hashList, "SELECT_ID"));
		}
		return list;
	}

     

	public static String DEFAULT_NULL = null;

	public static String DEFAULT_VALUE = "";

	public static String DEFAULT_LABEL_ALL = "==All==";

	public static String DEFAULT_LABEL_SELECT = "==Select==";

	private DBBean dbBean;
}
