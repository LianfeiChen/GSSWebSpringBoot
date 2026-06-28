package com.mitac.db;
import java.sql.*;
import java.util.*;

import org.apache.commons.collections4.CollectionUtils;

import com.mitac.utils.ConfigSetfile;

import oracle.sql.STRUCT;

/**
 * <p>Title: DBBean</p>
 *
 * <p>Description: Create a DB Bean. This Beanis used to operate DB  </p>
 * <table bordercolor=green cellspacing=0 align=center border=1>
 * <tr><td>
 * <p>Ex1: to get a query:</p>
 * &nbsp;&nbsp;&nbsp;&nbsp;DBBean oBean =  DBBean.createInstance();
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;<FONT color=blue>try</FONT>
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;{
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;oBean.getConnection();<FONT color=green>//get or create connection</FONT>
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Vector vtResult= oBean.getQuery("SELECT * FROM USER_TABLES");
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;...
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;}
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;<FONT color=blue>catch</FONT>(SQLException ex)
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;{
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;System.out.println("Exception: "+oBean.getDBError());
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;}
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;<FONT color=blue>finally</FONT>
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;{
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;oBean.closeConnection();<FONT color=green>//close the connection</FONT>
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;}
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;
 * </td></tr><tr><td>
 * <BR>
 * <p> Ex2: run a series of DML statements:</p>
 * &nbsp;&nbsp;&nbsp;&nbsp;DBBean oBean =  DBBean.createInstance();
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;<FONT color=blue>try</FONT>
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;{
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;oBean.getConnection();<FONT color=green>//get or create connection</FONT>
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;oBean.beginTransaction();<FONT color=green>//start transactions</FONT>
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;oBean.executeDML("INSERT INTO RMA_DETAIL(RMA_ID,SN)VALUES('<FONT color=#ff4500>001</FONT>','0B12343')");
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Vector vtRet = oBean.getQuery("SELECT RMA_ID FROM RMA_DETAIL WHERE SN='0B12343')");
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;oBean.executeDML("UPDATE RMA_DETAIL SET user_id='emp001' WHERE RMA_ID='"+ (String) ( (Hashtable) vtRet.get(0)).get("RMA_ID"));
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;oBean.commit();&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;...
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;}
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;<FONT color=blue>catch</FONT>(SQLException ex)
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;{
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;oBean.rollback();<FONT color=green>//rollback </FONT>
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;System.out.println("Exception: "+oBean.getDBError());
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;}
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;<FONT color=blue>finally</FONT>
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;{
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;oBean.closeConnection();<FONT color=green>//close the connection</FONT>
 * <BR>&nbsp;&nbsp;&nbsp;&nbsp;}<BR>
 *
 * </td></tr>
 * </table>
 * <HR>
 * <p>Copyright: Copyright (c) 2007</p>
 *
 * <p>Company: GUK</p>
 * @author lianfei
 * @version 1.0
 */
public class DBBean
{
	int MAX_READ_SIZE=1024;
	int fetchSize=500;
	/**
	 * Connection to DB of this DB Bean
	 */
	private Connection m_oConnection;
	/**
	 * last db access error message.
	 */
	private String m_szLastDBError="";

	//DB connection string
	/**
	 * DB Classname. Ex: oracle.jdbc.driver.OracleDriver
	 */
	private String m_szDBClassName="";
	/**
	 * DB Connection URL. Ex: jdbc:oracle:thin:@10.44.0.39:1521:oraed
	 */
	private String m_szConURL="";
	/**
	 * User name of the connection
	 */
	private String m_szUser="";
	/**
	 * password of the connection
	 */
	private String	m_szPWD	="";

	/**
	 * Column Name List, used after calling getQuery
	 */
	private Vector<String> m_vtColumnNames=null;

	/**
	 * Construction of DBBean. pass into 4 parameters.
	 *
	 * @param szDBClassName The DBClass name , ref  {@link #m_szDBClassName}
	 * @param szConURL ref  {@link #m_szConURL}
	 * @param szUser username ref  {@link #m_szUser}
	 * @param szPWD password ref  {@link #m_szPWD}
	 */
	protected DBBean(String szDBClassName, String szConURL, String szUser, String szPWD )
	{
		this.m_szDBClassName =szDBClassName;
		this.m_szConURL =szConURL;
		this.m_szUser = szUser;
		this.m_szPWD = szPWD;
	}

    /**
     * create an Instance of DBBean for GTK MSS
     *
     * @return DBBean
     */
    public static DBBean createInstance()
	{
		return new DBBean(ConfigSetfile.DB_ClassName,ConfigSetfile.DB_URL,ConfigSetfile.DB_UserName, ConfigSetfile.DB_PassWord);
	}
	//Get DB Error
	/**
	 * get last access DB Error message
	 *
	 * @return the error message returned, ref {@link #m_szDBError}
	 */
	public String getLastDBError()
	{
	    return this.m_szLastDBError;
	}
	public void setMaxReadSize(int iSize)
	{
		MAX_READ_SIZE = iSize;
	}

	//connection functions
    /**
     * get the {@link #m_szConnection Connection} if it is open. Else create the connection and return it.
     *
     * @return Connection
     * @throws SQLException
     */
    public Connection getConnection()   throws SQLException
	{
		if (m_oConnection == null || (m_oConnection != null && m_oConnection.isClosed()))
			createConnection();
		return m_oConnection;
	}

    /**
     * create the db connection
     *
     * @throws SQLException
     */
    private void createConnection() throws SQLException
	{

        try
        {
            Class.forName(m_szDBClassName);
        }
        catch (ClassNotFoundException ex)
        {
			System.out.println("Class Not found:"+m_szDBClassName);
			m_szLastDBError = ex.getMessage();
			return ;
        }
		m_oConnection = DriverManager.getConnection(m_szConURL, m_szUser, m_szPWD);
	}

	/**
	 * close the db connection if it connected
	 * if exception occurs, m_szLastDBError contains the error message
	 */
	public void closeConnection()
	{
		try
		{
			m_szLastDBError = "";
			if (m_oConnection != null && !m_oConnection.isClosed())
			{
				m_oConnection.close();
			}
		}
		catch(SQLException ex)
		{
			m_szLastDBError = ex.getMessage();
			System.out.println("closeConnection SQLException:"+m_szLastDBError);
		}
	}


	//DML functions
	/**
	 * run Query and return the Resultset
	 *
	 * @param szSQL query sql statement
	 * @param isForwardOnly boolean, if true means it can't go backward
	 * @param isReadOnly boolean, if true means can't update result
	 * @param Params String[], the params of sql
	 * @return the resultset returned
	 * @throws SQLException
	 */
	public ResultSet runQuery(String szSQL, boolean isForwardOnly, boolean isReadOnly, Object [] Params) throws SQLException
	{

		int iRSType = isForwardOnly?ResultSet.TYPE_FORWARD_ONLY:ResultSet.TYPE_SCROLL_INSENSITIVE;
		int iConcurMode = isReadOnly?ResultSet.CONCUR_READ_ONLY:ResultSet.CONCUR_UPDATABLE;
		PreparedStatement ps = m_oConnection.prepareStatement(szSQL,iRSType,iConcurMode);
		ps.setMaxFieldSize(MAX_READ_SIZE);
		ps.setFetchSize(fetchSize);
		//set parameters
		int iP=1;
		if(Params!=null)
		{
			for (iP = 0; iP < Params.length; iP++)
			{
				ps.setObject(iP+1, Params[iP]);
			}
		}
		return ps.executeQuery();
	}

	/**
	 * close ResultSet and its statement
	 *
	 * @param rs ResultSet
	 * @throws SQLException
	 */
	public void closeResultSet(ResultSet rs) throws SQLException
	{
		Statement stmt = rs.getStatement();
		rs.close();
		stmt.close();
	}

	/**
	 * get Field name list, used after calling {@link #getQuery}
	 *
	 * @return the column name list
	 */
	public Vector<String> getFields()
	{
		return m_vtColumnNames;
	}

    /**
     * run the query and return the Vector for the result this function also set field name list, so you can use {@link
     * #getFields} to get the list.
     *
     * @param szSQL sql statement
     * @param Params Object[]
     * @return result with Vector if succeed, else return null
     * @throws SQLException
     */
    public Vector<Hashtable<String,Object>> getQuery(String szSQL,Object [] Params) throws SQLException
	{
		Vector<Hashtable<String,Object>> vetRet = new Vector<Hashtable<String,Object>>();
		String fieldName;
		String fieldValue;
		int cols, rows;
		if (szSQL != null && szSQL.trim().compareTo("") != 0)
		{
			PreparedStatement ps = m_oConnection.prepareStatement(szSQL);
			ps.setMaxFieldSize(MAX_READ_SIZE);
			ps.setFetchSize(fetchSize);
			//set parameters
			int iP=1;
			if(Params!=null)
			{
				for (iP = 0; iP < Params.length; iP++)
				{
					ps.setObject(iP+1, Params[iP]);
				}
			}
			ResultSet result = ps.executeQuery();

			ResultSetMetaData resultMeta = result.getMetaData();
			cols = resultMeta.getColumnCount();

			//get column names and add them into vector m_vtColumnNames
			m_vtColumnNames = new Vector<String>();
			int i = 0;
			for (i = 1; i <= cols; i++)
			{
				fieldName = new String(resultMeta.getColumnName(i));
				m_vtColumnNames.add(fieldName);
			}

			//create a record object
			rows = 0;
			while (result.next())
			{
				Hashtable<String,Object> record = new Hashtable<String,Object>();
				//record.clear();
				for (i = 1; i <= cols; i++)
				{
					fieldName = new String(resultMeta.getColumnName(i));
					fieldValue = result.getString(fieldName);
					if (fieldValue == null) fieldValue = "";
					record.put(fieldName, fieldValue);
				}
				vetRet.addElement(record);
				rows++;
			}
			result.close();
			ps.close();

			if (rows == 0)
				return null;

			return vetRet;
		}
		else
		{
			return null;
		}
	}

    //
    /**
     * query first record of the sql
     * @param sql
     * @param params
     * @return first record if exists
     * @throws SQLException
     */
    public Map<String, Object> queryFirstRecord(String sql, Map<String,?> params) throws SQLException
    {
    	List<Map<String, Object>> list = getQueryByNamedParam(sql,params);
    	if(CollectionUtils.isEmpty(list))
    		return null;
    	else
    		return list.get(0);
    }
    /**
     * query the column value of the first record
     * @param sql
     * @param params
     * @param columnName : column Name
     * @return the column value of the first record
     * @throws SQLException
     */
    public Object queryColumnOfFirstRecord(String sql, Map<String,?> params, String columnName) throws SQLException
    {
    	Map<String, Object> record = queryFirstRecord(sql, params);
    	if(null==record)
    		return null;
    	else
    		return record.get(columnName);
    }
    
    /**
     * run the query and return the Vector for the result this function also set field name list, so you can use {@link
     * #getFields} to get the list.
     *
     * @param szSQL sql statement, ex: select * from rma_detail where rma_line_sys_id=:rma_no and rma_batch_sys_id=:rma_no
     * @param Params Map<String, Object> parameters map, for above ex, it contains an entry with key = "rma_no"
     * @return result list if succeed, else return null
     * @throws SQLException
     */
    public List<Map<String,Object>> getQueryByNamedParam(String szSQL, Map<String,?> params) throws SQLException
    {
        List<Map<String, Object>> vetRet = new ArrayList<Map<String,Object>>();
        String fieldName;
        Object fieldValue;
        int cols, rows;
        if (szSQL != null && szSQL.trim().compareTo("") != 0)
        {
        	NamedParameterStatement npst = new NamedParameterStatement(m_oConnection, szSQL);
            npst.setMaxFieldSize(MAX_READ_SIZE);
            npst.getStatement().setFetchSize(fetchSize);
            //set parameters
            npst.setParameters(params);
            //execute query
            ResultSet result = npst.executeQuery();

            ResultSetMetaData resultMeta = result.getMetaData();
            cols = resultMeta.getColumnCount();

            //get column names and add them into vector m_vtColumnNames
            m_vtColumnNames = new Vector<String>();
            int i = 0;
            for (i = 1; i <= cols; i++)
            {
                fieldName = new String(resultMeta.getColumnName(i));
                m_vtColumnNames.add(fieldName);
            }

            //create a record object
            rows = 0;
            while (result.next())
            {
                Map<String,Object> record = new HashMap<String,Object>();
                record.clear();
                for (i = 1; i <= cols; i++)
                {
                    fieldName = new String(resultMeta.getColumnName(i));
                    fieldValue = result.getObject(fieldName);
                    if (fieldValue == null) fieldValue = "";
                    record.put(fieldName, fieldValue);
                }
                vetRet.add(record);
                rows++;
            }
            result.close();
            npst.close();

            if (rows == 0)
                return null;

            return vetRet;
        }
        else
        {
            return null;
        }
    }
    
	/**
	 * execute a single INSERT,UPDATE or DELETE action statement
	 *
	 * @param szSQL szSQL statement
	 * @param Params Object[]
	 * @return number of records affected, if fails, return -1
	 * @throws SQLException
	 */
	public int executeDML(String szSQL, Object [] Params) throws SQLException
	{
		//return m_oStatement.executeUpdate(szSQL);
		PreparedStatement ps = m_oConnection.prepareStatement(szSQL);
		int iP=0;
		if(Params!=null)
		{
			for (iP = 0; iP < Params.length; iP++)
			{
				ps.setObject(iP+1, Params[iP]);
			}
		}
		int iRet= ps.executeUpdate();
		ps.close();
		return iRet;
	}

    /**
     * execute a single INSERT,UPDATE or DELETE action statement using named parameters
     *
     * @param szSQL szSQL statement
     * @param Params named parameter map
     * @return number of records affected, if fails, return -1
     * @throws SQLException
     */
    public int executeDMLByNamedParam(String szSQL, Map<String,Object> params ) throws SQLException
    {
        NamedParameterStatement npst = new NamedParameterStatement(m_oConnection, szSQL);
        npst.setMaxFieldSize(MAX_READ_SIZE);
        //set parameters
        npst.setParameters(params);
        //execute sql
        int iRet = npst.executeUpdate();
        npst.close();
        return iRet ;       
    }	
	//get a sequence
	/**
	 * get Sequence and format it with the prefix and length. Ex1:
	 * getSequence('PR','rma_seq',10), result: PR0000012345
	 * <br> Ex2: getSequence('PR','rma_seq',0), result: PR12345
	 * <br> Ex3: getSequence(null,'rma_seq',0), result: 12345
	 * <br>
	 * @param seq_prefix prefix of the format
	 * @param seq sequence name
	 * @param length length of the formated string if it is length, don't need to
	 *   pad zero for the length
	 * @return the formated sequences if succeed. else return null
	 * @throws SQLException
	 */
	public String getSequence(String seq_prefix,String seq,int length) throws SQLException
	{
		String szSQL;
		if(length>0)
			szSQL="select '"+seq_prefix+"'||lpad("+seq+".nextval,'"+length+"','0') SEQ from dual";
		else if(seq_prefix!=null)
			szSQL="select '"+seq_prefix+"'||"+seq+".nextval SEQ from dual";
		else
			szSQL="select "+seq+".nextval SEQ from dual";

		String seqStr=null;
		Vector<Hashtable<String, Object>> vSeq = getQuery(szSQL,null);

		if (vSeq != null)
			seqStr = (String) (  vSeq.get(0)).get("SEQ");
		return seqStr;
	}

	/**
	 * start DB DML Transactions
	 *
	 * @throws SQLException
	 */
	public void beginTransaction() throws SQLException
	{
		m_oConnection.setAutoCommit(false);
	}

	/**
	 * commit all pending transactions
	 *
	 * @throws SQLException
	 */
	public void commit() throws SQLException
	{
		m_oConnection.commit();
	}

	/**
	 * rollback pending transactions
	 *
	 * @throws SQLException
	 */
	public void rollback()
	{
		try
		{
			m_szLastDBError="";
			if(null!=m_oConnection)
				m_oConnection.rollback();
		}
		catch (SQLException ex)
		{
			m_szLastDBError = ex.getMessage();
			System.out.println("rollback SQLException:"+ex.getMessage());
		}
	}

	//set fetch size
	public void setFetchSize(int fetchSize)
	{
		this.fetchSize = fetchSize;
	}
	
	/**
	 * filter out useless params
	 * @param sql
	 * @param params
	 * @return
	 * @created on May 29, 2018
	 */
	public Map<String,?> filterUselessParams(String sql , Map<String,?> params){
		if(null==params)
			return null;
		String[] keys = params.keySet().toArray(new String[0]);
		for(String key:keys) {
			if(!sql.contains(":"+key)) {
				params.remove(key);
			}
		}
		return params;
	}
	/**
	 * get Struct data information (oracle data type)
	 * @param struc : struct ittem
	 * @example: select veretos_util.getVideoItemInfo(:p_sn , :p_system_sn ) i from dual 
	 * @return : subitem name and value map
	 * @throws SQLException
	 * @created on Apr 30, 2019
	 */
	public Map<String,Object> getStructInfo(STRUCT struc) throws SQLException {
		try {
			ResultSetMetaData meta = struc.getDescriptor().getMetaData();
			int cnt = meta.getColumnCount();
			Object[] attr = struc.getAttributes();
			Map<String,Object> result = new HashMap<String,Object>();
			for(int iPtr=0;iPtr<cnt;iPtr++) {
				String column = meta.getColumnName(iPtr+1);
				if(iPtr<attr.length)
					result.put(column, attr[iPtr]);
			}
			return result;
		}
		catch(NullPointerException ex) {
			return null;
		}
	}	
}

