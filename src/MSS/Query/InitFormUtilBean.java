package MSS.Query;

import java.util.Vector;
 
import com.mitac.db.DBBean;

import java.util.ArrayList;
import java.util.Hashtable;

import com.mitac.utils.ConfigSet;
import com.mitac.utils.JavaLangUtil;

import java.sql.SQLException;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.struts.util.LabelValueBean;

import java.util.List;
import java.util.Map;

import com.mitac.utils.ListTool;

import org.apache.struts.action.ActionForm;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class InitFormUtilBean
{
	//flag to fetch countries, if false, only show service countries, otherwise, show all countries
	private boolean fAllCountries = false;
	
    public InitFormUtilBean()
    {
    }
    public InitFormUtilBean(boolean isAllCountries){
    	fAllCountries=isAllCountries;
    }
    public Vector<Hashtable<String, Object>> getEmpIdByComId(DBBean db, String customer_id) throws SQLException
    {
        String sql = "select distinct o.*,ea.EMP_SYS_ID  from organization o, emp_agent ea where  o.org_id =  '"
            + customer_id + "'  and o.org_id = ea.org_id ";
        return db.getQuery(sql, null);
    }
    
    /*
     * Select_TYPE functions
     */

    public  ArrayList<String> getSelectTypeLabelByTypeCode(DBBean db, String type_code) throws SQLException
    {
        return getSelectTypeLabelByTypeCode(db, type_code, true);
    }

    public ArrayList<String> getSelectTypeValuesByTypeCode(DBBean db, String type_code) throws SQLException
    {
        return getSelectTypeValuesByTypeCode(db, type_code, true);
    }

    public ArrayList<String> getSelectTypeLabelByTypeCode(DBBean db, String type_code, boolean needPleaseSelect) throws SQLException
    {
        String sql = "select std.SELECT_ID,std.select_name,st.type_code from select_type_detail std,select_type st "
            + " where st.type_id=std.type_id and st.type_code=? and std.status<>'0' order by SELECT_CODE";
        String[] aParam =
        {
            type_code
        };
        Vector<Hashtable<String, Object>> selectTypeList = db.getQuery(sql, aParam);
        ArrayList<String>selectTypeLabel = new ArrayList<>();
        if (needPleaseSelect)
            selectTypeLabel.add("Please Select");
        if (selectTypeList != null)
        {
            for (Hashtable<String, Object> selectItem : selectTypeList) {
                selectTypeLabel.add((String) selectItem.get("SELECT_NAME"));
            }
        }
        return selectTypeLabel;
    }

    public ArrayList<String> getSelectTypeValuesByTypeCode(DBBean db, String type_code, boolean needPleaseSelect) throws SQLException
    {
        String sql = "select std.SELECT_ID,std.select_name,st.type_code from select_type_detail std,select_type st "
            + " where st.type_id=std.type_id and st.type_code=? and std.status<>'0' order by SELECT_CODE";
        String[] aParam =
        {
            type_code
        };
        Vector<Hashtable<String, Object>> selectTypeList = db.getQuery(sql, aParam);
        ArrayList<String> selectTypeVal = new ArrayList<>();
        if (needPleaseSelect)
            selectTypeVal.add("");
        if (selectTypeList != null)
        {
            for (Hashtable<String, Object> selectItem : selectTypeList) {
                selectTypeVal.add((String) selectItem.get("SELECT_ID"));
            }
        }
        return selectTypeVal;
    }
    
    /**
	 * get the select_type_detail  by typeName and select_id
	 * @param typeName: type_name in select_type_detail
	 * @param selectId: the select_type_detail.select_id , if it is null then search by select name
	 * @param selectName: select_type_detail.select_name
	 * @return Map of selcttypedetail if found; else return null
     * @throws SQLException 
	 */
	public  static Map<String,Object>  getSelectTypeItem(DBBean db,String typeName, String selectId, String selectName) throws SQLException
	{
		//get SelectTypeDetail list by typeId
		String sql = "SELECT   std.select_id, std.select_name, std.select_code  " 
				+"    FROM select_type st, select_type_detail std  " 
				+ "   WHERE st.type_id = std.type_id AND st.type_name = :SELECT_TYPE_NAME "
				+ "		and std.status = '1'  ";
		Map<String,Object> param = JavaLangUtil.buildMap("SELECT_TYPE_NAME",typeName);
		if(StringUtils.isNotEmpty(selectId))
		{		
			sql+= "	AND std.select_id=:SELECT_ID ";
			param.put("SELECT_ID", selectId);
		}
		else
		{
			sql+= "	AND std.select_name=:SELECT_NAME ";
			param.put("SELECT_NAME", selectName);
			
		}
		return db.queryFirstRecord(sql, param);
	}
    
	public static List<Map<String,Object>> getSelectTypeDetailList(DBBean db, String typeName) 
		throws SQLException
	{
		
		String sql = " SELECT std.select_id, std.select_name, std.select_code "
			+ "	 FROM select_type st, select_type_detail std"
			+ "  WHERE st.status = '1' AND std.status = '1' AND st.type_id = std.type_id AND st.type_name = :TYPE_NAME"
			+ "		ORDER by std.select_name";
		Map<String, Object> params = JavaLangUtil.buildMap("TYPE_NAME",typeName);
		return db.getQueryByNamedParam(sql, params);		
	}    
 
	
	public static List<LabelValueBean> getSelectTypeDetail(DBBean db, String typeName, boolean withPleaseSelect) throws
    SQLException
	{
		List<Map<String, Object>> detailList = getSelectTypeDetailList(db, typeName);
		return ListTool.convert2LabelValueList(detailList, "SELECT_NAME", "SELECT_ID", withPleaseSelect);
	     
	}
	
	/**
	 * 
	 * get the select_type_detail  by typeName and select_id
	 * @param db
	 * @param typeName: type_name in select_type_detail
	 * @param lang : language , like 'cn','tw','en'
	 * @param withSelect
	 * @return Map of select_id and different language label
	 * @throws SQLException
	 */
	public static List<LabelValueBean> getSelectTypeDetailList(DBBean db, String typeName, String lang, boolean withSelect) 
		throws SQLException
	{
		
		String sql =  
		"SELECT std.select_id, mss_util.translate_category(std.select_id, 'SELECT.' || st.type_name, :LANG) select_name"
		+ " FROM select_type st, select_type_detail std  "
		+ "   WHERE st.status = '1' AND std.status = '1' AND st.type_id = std.type_id AND st.type_name = :TYPE_NAME  "
		+ "ORDER BY std.select_name     ";

		Map<String, Object> params = JavaLangUtil.buildMap("TYPE_NAME",typeName, "LANG",lang);
		List<Map<String, Object>> list= db.getQueryByNamedParam(sql, params);
		if(null!=list)
			return ListTool.convert2LabelValueList(list, "SELECT_NAME", "SELECT_ID", withSelect);
		else
			return null;
	}	
 
 

    public String getTpmNameByCustomerId(DBBean oDB, String com_sys_id) throws SQLException
    {
        String sql = "select ORG_ENG_NAME from organization where ORG_ID = '" + com_sys_id + "'";
        return (String)oDB.queryColumnOfFirstRecord(sql, null, "ORG_ENG_NAME");
    }

    /**
     * get organization info by its Id
     * @param oDB
     * @param com_sys_id : org_id
     * @return
     * @throws SQLException
     */
    public Map<String, Object> getOrgInfoByOrgId(DBBean oDB, String com_sys_id) throws SQLException
    {
        String sql = "select * from organization where ORG_ID = :ORG_ID ";//'" + com_sys_id + "'";"
        Map<String, Object> params = JavaLangUtil.buildMap("ORG_ID",com_sys_id);
        return oDB.queryFirstRecord(sql, params);
    }

 
    public void setErrorCodeType(DBBean db, HttpServletRequest servletRequest) throws SQLException
    {
        String strSQL = "select distinct dcc.code_class from defect_code_class dcc";
        Vector<Hashtable<String, Object>> vResult = db.getQuery(strSQL, null);
        List<String> arrVal = defaults("");
        List<String> arrLabel = defaults("==Select==");

        for (Hashtable<String, Object> selectItem : vResult) {
            arrVal.add((String) selectItem.get("CODE_CLASS"));
            arrLabel.add((String) selectItem.get("CODE_CLASS"));
        }
        servletRequest.setAttribute("valErrorCodeType", arrVal);
        servletRequest.setAttribute("labErrorCodeType", arrLabel);

    }
    
    private ArrayList<String> defaults(String item)
    {
    	ArrayList<String> alist = new ArrayList<String>();
        alist.add(item);
        return alist;
    }

 

    private Vector<Hashtable<String, Object>> getCountryList(DBBean db) throws SQLException
    {
        //get service excluding countries
        String excludingCountries="";
        if(!fAllCountries){
	        excludingCountries=new ConfigSet().getConfig("SERVICE_EXCLUDING_COUNTRIES");
	        if(StringUtils.isNotEmpty(excludingCountries)) excludingCountries = " and area_en_name not in  ("+excludingCountries+")";
        }
        String sql = " select * from area where AREA_TYPE_ID = 1  "
        	+ excludingCountries+" order by AREA_EN_NAME";
        return db.getQuery(sql, null);
    }

    public void getCountry(ArrayList<String> valueList, ArrayList<String> labelList, DBBean db) throws SQLException
    {
        Vector<Hashtable<String, Object>> hash = getCountryList(db);
        Hash2ArrayList(hash, "AREA_EN_NAME", valueList);
        Hash2ArrayList(hash, "AREA_EN_NAME", labelList);
    }
    public Vector<Hashtable<String, Object>> getCountryList(String lang, DBBean db, String selectedCountry) throws SQLException
    {
		// get please select by lang
		String sql = "select mss_util.translate_category('PLEASESELECT','WEB', ?) Please from dual";
		String []aParam = {lang};
		Vector<Hashtable<String, Object>> vecSelect = db.getQuery(sql, aParam);

        //get service excluding countries
		String excludingCountries="";
        if(!fAllCountries){

	        excludingCountries=new ConfigSet().getConfig("SERVICE_EXCLUDING_COUNTRIES");
	        if(null!=selectedCountry)
	        {
	        	//remove selectedCountry from excludingCountries
	        	excludingCountries = StringUtils.remove(excludingCountries, "'"+selectedCountry+"'");
	        	//trim ,
	        	excludingCountries = StringUtils.strip(excludingCountries,",");
	        }
	        if(StringUtils.isNotEmpty(excludingCountries)) excludingCountries = " and area_en_name not in  ("+excludingCountries+")";
        }
		
		sql = "select AREA_EN_NAME value, mss_util.translate_category(AREA_EN_NAME,'AREA',? ) label "
			+ " from area "
			+ " where AREA_TYPE_ID='1' "+excludingCountries
			//+ " union select '', mss_util.translate_category('PLEASESELECT','WEB','" + lang + "') from dual "
			+ " order by label";
		// System.out.print(sql);
		Vector<Hashtable<String, Object>> vData = db.getQuery(sql, aParam);
		vData.addAll(0, vecSelect);
		return vData;
		
    }
    
    /**
     * get country list by group name
     * @param db DBBean
     * @param groupName : group name
     * @return list of the countries
     * @throws SQLException
     */
    public List<String> getGroupCountryList(DBBean db, String groupName) throws SQLException
    {
    	String sql = "select a.area_en_name   "
    		+ " from country_group cg, area a   "
    		+ " where cg.group_name = :GROUP_NAME   "
    		+ " and a.area_abbr_name = cg.country_abbr_name   "
    		+ " order by area_en_name ";
    	Map<String, ?> params = JavaLangUtil.buildMap("GROUP_NAME", groupName);
		List<Map<String, Object>> countryList = db.getQueryByNamedParam(sql, params );
		if(CollectionUtils.isEmpty(countryList))
			return null;
		return ListTool.getList(countryList, "AREA_EN_NAME");
    }
    /**
     * get USA State List
     * @param db DBBean
     * @return US State List
     * @throws SQLException
     */
    public List<Map<String,Object>> getUSAStateList(DBBean db) throws SQLException
    {
    	String sql   = "SELECT std.select_id, std.SELECT_NAME "
    		+ "	FROM SELECT_TYPE_DETAIL std " 
			+ " WHERE  SELECT_ID IS NOT NULL AND STATUS='1' "
			+ " AND TYPE_ID IN(SELECT TYPE_ID FROM  SELECT_TYPE WHERE TYPE_CODE='USA State')"
			+ " ORDER BY SELECT_NAME";
    	return db.getQueryByNamedParam(sql, null);
    }
    private Vector<Hashtable<String, Object>> getCategoryList(DBBean db, boolean isEshopPart) throws SQLException
    {
        String sql = "    SELECT PM_PART_CATEGORY_SYS_ID,PM_PART_CATEGORY_NAME"
            + "    FROM PM_PART_CATEGORY  WHERE STATUS='1' "
        	+(isEshopPart?" AND eshop_part_flag='Y' ":"")
            + " order by PM_PART_CATEGORY_NAME";
        return db.getQuery(sql, null);
    }

    public void setCategoryList(ArrayList<String> valueList, ArrayList<String> labelList, DBBean db, boolean isEshopPart) throws SQLException
    {
        Vector<Hashtable<String, Object>> hash = getCategoryList(db, isEshopPart);
        Hash2ArrayList(hash, "PM_PART_CATEGORY_SYS_ID", valueList);
        Hash2ArrayList(hash, "PM_PART_CATEGORY_NAME", labelList);
    }

    private Vector<Hashtable<String, Object>> getRuggedModelList(DBBean db) throws SQLException
    {
        String sql = "     select COM_MODEL_ID,COM_MODEL_NAME from com_model where PM_PART_CATEGORY_SYS_ID = 'R00035' and STATUS='1' order by COM_MODEL_NAME";
        return db.getQuery(sql, null);
    }

    public void setRuggedModelList(ArrayList<String> valueList, ArrayList<String> labelList, DBBean db) throws SQLException
    {
        Vector<Hashtable<String, Object>> hash = getRuggedModelList(db);
        Hash2ArrayList(hash, "COM_MODEL_ID", valueList);
        Hash2ArrayList(hash, "COM_MODEL_NAME", labelList);
    }

    public void Hash2ArrayList(Vector<Hashtable<String, Object>> aHash, String colName, ArrayList<String> ret)
    {
        if (null == aHash)
        {
            return;
        }
        for (Hashtable<String, Object> hash : aHash) {
            ret.add((String) hash.get(colName));
        }
    }
   
    public Vector<Hashtable<String, Object>> getTpmList(DBBean db, String depotComId) throws SQLException
    {
        String sql = " SELECT     ex_org_id ID, mss_util.get_forwarder (ex_org_id) NAME"
            + "       FROM (SELECT *    FROM org_relation  WHERE relation_id = '1')"
            + " START WITH org_id = '" + depotComId + "'"
            + " CONNECT BY PRIOR ex_org_id = org_id" + //its TPM and TPM's TPM, etc
            " UNION"
            + " SELECT   org_id, org_eng_name"
            + "     FROM ORGANIZATION"
            + "    WHERE org_id = '" + depotComId + "'" + //its self
            " ORDER BY NAME";


        return db.getQuery(sql, null);
    }
    private List<String> tpmValue;
    private List<String> tpmLabel;

    public List<String> getTpmValue()
    {
        return tpmValue;
    }

    public List<String> getTpmLabel()
    {
        return tpmLabel;
    }

    public void setTpmList(DBBean db, String comid) throws SQLException
    {
        tpmValue = new ArrayList<>();
        tpmLabel = new ArrayList<>();
        //get TPM by its org_id
        Vector<Hashtable<String, Object>> ht = 
        	db.getQuery("SELECT org_id,org_eng_name FROM organization WHERE org_id='" + comid + "'", null);
        if (ht == null)
        {
            tpmValue.add("Not TPM");
            tpmLabel.add("Not TPM");
        }
        else
        {
            Vector<Hashtable<String, Object>> hash = getTpmList(db, comid);
            if (hash != null)
            {
                if (hash.size() >= 2)
                {
                    //if it has more than 2 TPM(including itself), show Please Select option
                    tpmValue.add("");
                    tpmLabel.add("==Select==");
                }
                for (int i = 0; i <= hash.size() - 1; i++)
                {
                    tpmValue.add((String) ( hash.get(i)).get("ID"));
                    tpmLabel.add((String) ( hash.get(i)).get("NAME"));
                }
            }
        }
    }

    public static void setSelectCollection(DBBean db, String collectionName, String list_code, ActionForm oForm) throws
    SQLException, NoSuchMethodException, SecurityException, IllegalAccessException, IllegalArgumentException, InvocationTargetException
    {
        selListBean selBean = new selListBean();
        selBean.setListcode(list_code);
		Vector<Hashtable<String, Object>> vRet = selBean.selectList(db);
        ArrayList<LabelValueBean> list = ListTool.convert2LabelValueList(vRet, "SELECT_NAME", "SELECT_ID", false);
        Class<? extends ActionForm> formClass = oForm.getClass();
        @SuppressWarnings("rawtypes")
		Class[] aParam =
        {
            List.class
        };
        Method m = formClass.getMethod("set" + collectionName.substring(0, 1).toUpperCase()
            + collectionName.substring(1), aParam);
        Object[] objParam =
        {
            list
        };
        m.invoke(oForm, objParam);
    }
 
    
    //get currency list
	public List<LabelValueBean> getCurrencyList(DBBean db,String sLang) throws SQLException
	{

		Vector<Hashtable<String, Object>> plselcet = db.getQuery("select TAG_VALUE from msg_tag_list "
			+ "where tag_key = 'WEB.PLEASESELECT' and lang = '" + sLang + "'",null);
		Vector<Hashtable<String, Object>> hashList = db.getQuery(
			" SELECT std.select_id, mss_util.translate_selecttype('currency', std.select_id,'" + sLang + "')  select_name " +
				"   FROM select_type st, select_type_detail std" +
				"  WHERE st.type_id = std.type_id AND std.type_id = 'CL0000911' AND std.status = '1' and std.select_id <> 99",
				null);
		if (hashList != null)
		{
			hashList.addAll(0, plselcet);
		}
		return ListTool.convert2LabelValueList(hashList, "SELECT_NAME", "SELECT_ID", false);
	}

    /**
     * get map item value from table common_map
     * @param db : DBBean
     * @param mapItemName : MAP name
     * @param itemKey : item key
     * @return item value if found, else null
     */
	public static String getCommonMapItemValue(DBBean db, String mapItemName, String itemKey) throws SQLException {
        String sql = "SELECT value FROM  common_map where MAP_ITEM_NAME =:MAP_NAME and key=:MAP_KEY";
        Map<String, Object> params = JavaLangUtil.buildMap("MAP_NAME", mapItemName, "MAP_KEY", itemKey);
        Object itemValue = db.queryColumnOfFirstRecord(sql, params,"VALUE");
        return null==itemValue?null:itemValue.toString();
    }
    
}
