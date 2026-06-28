package MSS.Update;
 

import java.util.*;
 
import com.mitac.db.DBBean;

import java.sql.SQLException;

/**
 * <p>Title:WHTranslate </p>
 * <p>Description:add and reduce wh qty when replace and pendding part </p>
 * <p>Copyright: Copyright (c) 2005-02-28</p>
 * <p>Company:mitac </p>
 * @author :Julin.Ren
 * @Start time:2005-02-28
 * @last modify time:2005-02-28
 */
public class WHTranslate {
 
    public WHTranslate() {
        //   site = tpm_site;
    }

	/**
	 * change WH stock by pn,tpm_sys_id,sic_property
	 * @param db
	 * @param part_sys_id
	 * @param part_rep_sys_id
	 * @param tpm_sys_id
	 * @param change_qty(can use the Negative number to delete WH stock)
	 * @param sic_property
	 * @throws SQLException
	 */
    public void WHChangeStock(DBBean db, String part_sys_id, String part_rep_sys_id, String tpm_sys_id, String change_qty,String sic_property) throws SQLException { 
        String sql = "select * from sic where tpm_sys_id =? and sic_property = ?";//get SIC NAME by  tpm_sys_id and sic_property
        String[] aParam = {tpm_sys_id,sic_property};
        Vector<Hashtable<String,Object>> vSic = db.getQuery(sql, aParam);
        
        //change stock
        if(vSic != null){
        	String sicName = (vSic.get(0)).get("SIC_NAME").toString();
	        sql = "CALL MSS_UTIL.sic_change('" + sicName + "','" + part_sys_id + "'," + change_qty + ",'3','"
	                + part_rep_sys_id + "')";
	        db.executeDML(sql, null);
        }
    }
    
    /**
     * move wh stock by form sic name,to sic name,part_sys_id
     * @param db
     * @param moveFrom:form sic name
     * @param moveTo: to sic name
     * @param part_sys_id
     * @param qty
     * @param recordSysID: record id (example: RMA no,)
     * @throws SQLException
     */
    public void WHMove(DBBean db, String moveFrom, String moveTo, String part_sys_id, String qty, String recordSysID) throws SQLException {
        String sql = "call MSS_UTIL.move_stock('" + moveFrom + "','" + moveTo + "','" + part_sys_id
                + "'," + qty + ",'" + recordSysID + "')";
        db.executeDML(sql, null);


    }

}
