package MSS.Query;

import com.mitac.db.DBBean;
import com.mitac.utils.ListTool;

import java.sql.SQLException;
import java.util.*;

public class DatashowBean
{
	 
	public DatashowBean()
	{
	}

	public String[] repairAction(String action, String dash)
	{
		String[] result = new String[2];
		String slash = "--";
		result[0] = "";
		result[1] = "";

		String sql = "select std.SELECT_NAME,std.SELECT_DESC "
			+ "from select_type_detail std,select_type st "
			+ "where TYPE_NAME='Repair Report Action' and std.TYPE_ID=st.TYPE_ID "
			+ "and std.STATUS='1' ";

		if (action.indexOf(dash) == -1)
		{
			sql += "and std.SELECT_ID='" + action + "'";
		}
		else
		{
			String[] temp = action.split(dash);
			String opts = "(''";
			for (int i = temp.length - 1; i >= 0; i--)
			{// sunny 0421
				opts += ",'" + temp[i] + "'";
			}
			opts += ")";
			sql += "and std.SELECT_ID in " + opts;
		}
		// System.out.println("datashowbean---------sql======"+sql);
		DBBean DB = DBBean.createInstance();
		
		Hashtable<String,Object>[] value=null;
		try
		{
			DB.getConnection();
			value = ListTool.convertList2Array(DB.getQuery(sql,null));
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
		DB.closeConnection();

		if (value != null)
		{
			if (value.length > 1)
			{
				for (int i = 0; i < value.length; i++)
				{
					if (i != value.length - 1)
					{
						result[0] += (String) value[i].get("SELECT_NAME") + slash;
						result[1] += (String) value[i].get("SELECT_DESC") + slash;
					}
					else
					{
						result[0] += (String) value[i].get("SELECT_NAME");
						result[1] += (String) value[i].get("SELECT_DESC");
					}
				}
			}
			else
			{
				result[0] = (String) value[0].get("SELECT_NAME");
				result[1] = (String) value[0].get("SELECT_DESC");
			}
		}
		return result;
	}

}
