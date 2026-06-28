package MSS.Query;

import java.util.Hashtable;
import com.mitac.utils.ListTool;
import com.mitac.db.DBBean;

import java.util.Vector;
import java.sql.SQLException;

public class HashCategory  {
	private DBBean db;

  public HashCategory(DBBean db) {
    this.db = db;
  }

  public HashCategory() {
  }

  public Hashtable<String,Object>[] getCategoryList(int returnBy,int iNotIn) throws SQLException {
    String sql;
    sql =" SELECT PM_PART_CATEGORY_SYS_ID,PM_PART_CATEGORY_NAME"
        +" FROM PM_PART_CATEGORY"
        +" WHERE STATUS='1' "
        +"     AND PM_PART_CATEGORY_SYS_ID IN (SELECT PM_PART_CATEGORY_SYS_ID FROM CATEGORY_SELECT A WHERE A.SYS_KC_CON='"+getReturnBy(returnBy)+"')"
        +"     AND PM_PART_CATEGORY_SYS_ID NOT IN (SELECT PM_PART_CATEGORY_SYS_ID FROM CATEGORY_SELECT A WHERE A.SYS_KC_CON='"+getReturnBy(iNotIn)+"')";
    return ListTool.convertList2Array(db.getQuery(sql,null));
  }

  public Hashtable<String,Object>[] getCategoryList(int returnBy) throws SQLException {
    String sql;
    sql = "SELECT PM_PART_CATEGORY_SYS_ID,PM_PART_CATEGORY_NAME"
        + " FROM PM_PART_CATEGORY"
        + " WHERE STATUS='1' AND PM_PART_CATEGORY_SYS_ID IN (SELECT PM_PART_CATEGORY_SYS_ID FROM CATEGORY_SELECT A WHERE A.SYS_KC_CON='"+getReturnBy(returnBy)+"')";
    return ListTool.convertList2Array(db.getQuery(sql,null));
  }
  public Hashtable<String,Object>[] getCategoryList_1(int returnBy) throws SQLException {
    String sql;
    sql = "SELECT PM_PART_CATEGORY_SYS_ID,PM_PART_CATEGORY_NAME"
        + " FROM PM_PART_CATEGORY"
        + " WHERE STATUS='1' AND PM_PART_CATEGORY_SYS_ID IN ('R00029','R00032','R00038')"
        + " ORDER BY PM_PART_CATEGORY_NAME ";
    return ListTool.convertList2Array(db.getQuery(sql,null));
  }

  public Hashtable<String,Object>[] getCategoryList(String site,String group) throws SQLException {
	String sql;
	sql = "SELECT PM_PART_CATEGORY_SYS_ID,PM_PART_CATEGORY_NAME"
		+ " FROM PM_PART_CATEGORY"
		+ " WHERE STATUS='1' AND bu_id='"+site+"' and rma_group='"+group+"'"
		+"order by PM_PART_CATEGORY_NAME desc";
   // System.out.println("====getCategoryList====="+sql);
	return ListTool.convertList2Array(db.getQuery(sql,null));
  }
  public Hashtable<String,Object>[] getCategoryList(String site,String group,String sLang) throws SQLException {
	String sql;
	sql = "SELECT PM_PART_CATEGORY_SYS_ID, mss_util.translate_category(PM_PART_CATEGORY_SYS_ID,'CATEGORY','"+sLang+"')PM_PART_CATEGORY_NAME"
		+ " FROM PM_PART_CATEGORY"
		+ " WHERE STATUS='1' AND bu_id='"+site+"' and rma_group='"+group+"'"
		+"order by pm_part_category_sys_id";
   // System.out.println("====getCategoryList====="+sql);
	return ListTool.convertList2Array(db.getQuery(sql,null));
  }

  public Vector<Hashtable<String,Object>> getCategoryList(DBBean db,String site,String group) throws SQLException
	{
   String sql;
   sql = "SELECT PM_PART_CATEGORY_SYS_ID,PM_PART_CATEGORY_NAME"
	   + " FROM PM_PART_CATEGORY"
	   + " WHERE STATUS='1' AND bu_id='"+site+"' and rma_group='"+group+"'"
	   +"order by PM_PART_CATEGORY_NAME";
  // System.out.println("====getCategoryList====="+sql);
   return db.getQuery(sql,null);
 }

 public Hashtable<String,Object>[] getCategoryList() throws SQLException {
    String sql;
    sql = "SELECT PM_PART_CATEGORY_SYS_ID,PM_PART_CATEGORY_NAME"
        + " FROM PM_PART_CATEGORY"
        + " WHERE STATUS='1'";
    return ListTool.convertList2Array(db.getQuery(sql,null));
  }

  private String getReturnBy(int returnBy){
    switch(returnBy){
      case 1:return "GENERAL_CATEGORY_1";
      case 2:return "GENERAL_CATEGORY_2";
      case 3:return "GENERAL_CATEGORY_3";
      default:return null;
    }
  }

  public Hashtable<String,Object>[] getCategoryPartList(String group) throws SQLException {
	String sql;
	sql = "SELECT PM_PART_CATEGORY_SYS_ID,PM_PART_CATEGORY_NAME"
		+ " FROM PM_PART_CATEGORY"
		+ " WHERE STATUS='1' and rma_group='"+group+"'"
		+ " order by bu_id,PM_PART_CATEGORY_NAME ";
	//System.out.println("sql="+sql);
	return ListTool.convertList2Array(db.getQuery(sql,null));
  }
  public Hashtable<String,Object>[] getCategoryPartList(String group,String sLang) throws SQLException {
	String sql;
	sql = "SELECT PM_PART_CATEGORY_SYS_ID,mss_util.translate_category(PM_PART_CATEGORY_SYS_ID,'CATEGORY','"+sLang+"')PM_PART_CATEGORY_NAME "
		+ " FROM PM_PART_CATEGORY"
		+ " WHERE STATUS='1' and rma_group='"+group+"'"
		+ " order by bu_id,PM_PART_CATEGORY_NAME ";
	//System.out.println("sql="+sql);
	return ListTool.convertList2Array(db.getQuery(sql,null));
  }

}
















  