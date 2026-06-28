package MSS.M3000.M3300;

import java.util.Hashtable;
import com.mitac.db.DBBean;
import java.util.Vector;
import MSS.Query.QuerySN;

public class M3342DWRBean {
  public M3342DWRBean() {

  }

  /**
   * get part no and model by getac serial number
   * @param sn String
   */

  public Hashtable<String,Object> getSNInfo(String sn) {
    DBBean db = DBBean.createInstance();
    try {
      db.getConnection();
      String name = sn.substring(0, 3);
      int snType = 0;
      QuerySN querySN = new QuerySN();
      if ("GTK".equals(name)) {
        snType = 2;
      }
      else {
        snType = 1;
      }
      return querySN.queryWarrantyInfobySN(db, sn, snType);
    }
    catch (Exception ex) {
      return null;
    }
    finally {
      db.closeConnection();
    }
  }

  /**
   * get model by part number
   * @param sn String
   */

  public Hashtable<String,Object> getModelInfo(String pn) {
    DBBean db = DBBean.createInstance();
    try {
      db.getConnection();
      String sql = " SELECT COM_PART_DESC, COM_MODEL_ID FROM COM_PART "
          + " WHERE COM_PART_ID = '" + pn + "'";
      Vector<Hashtable<String,Object>>  vList = db.getQuery(sql, null);
      return   vList.get(0);
    }
    catch (Exception ex) {
      return null;
    }
    finally {
      db.closeConnection();
    }
  }
}
