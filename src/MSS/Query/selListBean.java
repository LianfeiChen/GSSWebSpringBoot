package MSS.Query;

import java.sql.SQLException;
import java.util.*;

import com.mitac.db.DBBean;
import com.mitac.utils.ListTool;

public class selListBean
{
	private String list_code = "";

	// private String neworder="";//abbie 2004-10-08,ä¸‹æ‹‰æ¡†å†…å®¹byå��å­—æŽ’åº�è€Œä¸�æ˜¯byå®ƒçš„valueæŽ’åº�

	public selListBean()
	{
		super();
	}

	public void setListcode(String list_code)
	{
		this.list_code = list_code;
	}

	public void setNeworder(String neworder)
	{
		// this.neworder=neworder;
	}

	public Hashtable<String, Object>[] selectList() throws SQLException
	{
		DBBean myDB = DBBean.createInstance();
		myDB.getConnection();
		Hashtable<String, Object>[] choicehash = ListTool.convertList2Array(selectList(myDB));
		myDB.closeConnection();
		return choicehash;
	}

	public Vector<Hashtable<String, Object>> selectList(DBBean myDB) throws SQLException
	{
		String sql = "";
		if (list_code.length() > 1)
		{
			// sql="select st.TYPE_CODE,st.ismulti,st.TYPE_NAME,st.DISPLAY_NUMBER,std.* from select_type st,select_type_detail std where lower(type_code)='"+list_code.toLowerCase()+"' and std.type_id(+)=st.type_id  and std.status='1' and st.status='1' order by nvl(length(std.select_id),0),std.select_id";
			sql = "select st.TYPE_CODE,st.ismulti,st.TYPE_NAME,st.DISPLAY_NUMBER,SELECT_ID,SELECT_NAME,ISCHECKED "
				+ " from select_type st,select_type_detail std where lower(type_code)='" + list_code
				.toLowerCase() + "' and std.type_id(+)=st.type_id  and std.status='1' and st.status='1' order by std.SELECT_NAME";
		}
		Vector<Hashtable<String, Object>> choicehash = myDB.getQuery(sql, null);
		return choicehash;
	}

	public String getSelectName(DBBean db, String type_code, String id) throws SQLException
	{
		if (type_code.compareTo("") != 0 && id.compareTo("") != 0)
		{
			String sql = "select SELECT_NAME from select_type t,select_type_detail d where t.type_id=d.type_id and Lower(t.type_code)='" +
				type_code.toLowerCase() + "' and d.select_id='" + id + "'";
			Vector<Hashtable<String, Object>> result = db.getQuery(sql, null);
			if (result != null)
			{
				return result.get(0).get("SELECT_NAME").toString();
			}
			else
			{
				return "--";
			}
		}
		else
		{
			return "--";
		}
	}

}
