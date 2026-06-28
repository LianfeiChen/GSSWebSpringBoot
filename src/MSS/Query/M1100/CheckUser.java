/**
 * @author Abbie.Ai
 * @version 1.0
 * @Create Date: 2004/09

 * @check username whether be used
 */
package MSS.Query.M1100;

import java.sql.SQLException;
import java.util.Vector;

import com.mitac.db.DBBean;

public class CheckUser
{

	public static String username = "";
	public String com_id = "";

	private DBBean db;

	public CheckUser(DBBean db)
	{
		this.db = db;
	}

	public String checkName(String username1)
	{
		username = username1;
		return checkName();
	}

	public void setCom_id(String com_id)
	{
		this.com_id = com_id;
	}

	public String checkName()
	{
		String sql = "select ORG_PASSID from organization "
			+ "  where Lower(ORG_PASSID)=Lower('" + username + "')";
		if (com_id.compareTo("") != 0)
			sql += " and org_id!='" + com_id + "'";
		Vector<?> results = null;
		try
		{
			results = db.getQuery(sql, null);
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
		if (results != null)
			return "1";// username has existed
		return "2";// username hasn't existed
	}

	public String checkEmpName(String username)
	{
		String sql = "select emp_pid from emp_agent "
			+ "  where Lower(emp_pid)=Lower('" + username + "')";
		Vector<?> results = null;
		try
		{
			results = db.getQuery(sql, null);
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
		if (results != null)
			return "1"; // username has existed
		return "2"; // username hasn't existed

	}
}
