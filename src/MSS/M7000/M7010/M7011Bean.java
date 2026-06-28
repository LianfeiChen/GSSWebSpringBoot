package MSS.M7000.M7010;

import java.sql.*;
import java.util.*;

import com.mitac.db.*;

import org.apache.struts.upload.FormFile;

/**
 * <p>Title: </p>
 *
 * <p>Description: </p>
 *
 * <p>Copyright: Copyright (c) 2010</p>
 *
 * <p>Company: </p>
 *
 * @author willy
 * @version 1.0
 */

public class M7011Bean {
  M7011ActionForm m7011Form = null;

  public M7011Bean(M7011ActionForm oForm) {
    m7011Form = oForm;
  }

  /**
   * get RMA list
   *
   * @param db DBBean
   * @throws SQLException
   * @return Vector
   */
  public boolean getRmaList(DBBean db, String rmaNo) throws SQLException {
    String main = " SELECT main.RMA_BATCH_SYS_ID rma_no, mss_util.code2name(detail.CATEGORY_SYS_ID ,'CATEGORY') category,"
        + " main.TOTAL_QTY qty, org.ORG_ENG_NAME customer, "
        + " to_char(main.APPLY_DATE,'dd-mm-yyyy') apply_date, "
        + " detail.LEG_TWO_NUM, to_char(detail.LEG_TWO_BEGIN_TIME,'dd-mm-yyyy') ship_date "
        + " FROM RMA_MAIN main, ORGANIZATION org, RMA_DETAIL detail"
        + " WHERE org.ORG_ID(+) = main.CUSTOMER_SYS_ID"
        + " AND detail.RMA_BATCH_SYS_ID = main.RMA_BATCH_SYS_ID(+)"
        + " AND main.RMA_BATCH_SYS_ID = '" + rmaNo + "'";
    Vector<Hashtable<String,Object>> vList = db.getQuery(main, null);
    if (vList == null || vList.isEmpty()) {
      return false;
    }
    Hashtable<String, Object> hItem =   vList.get(0);
    m7011Form.setRmaNo((String) hItem.get("RMA_NO"));
    m7011Form.setCategory((String) hItem.get("CATEGORY"));
    m7011Form.setQty((String) hItem.get("QTY"));
    m7011Form.setCustomer((String) hItem.get("CUSTOMER"));
    m7011Form.setApplyDate((String) hItem.get("APPLY_DATE"));
    m7011Form.setTrackNo((String) hItem.get("LEG_TWO_NUM"));
    m7011Form.setShipDate((String) hItem.get("SHIP_DATE"));
    return true;
  }

  /**
   * upload file
   *
   * @param db DBBean
   * @throws SQLException
   * @return Vector
   */
  public void uploadFile(DBBean db, FormFile file, String referenceId, String szEmpSysId) throws SQLException {
    int fileId = Integer.parseInt(db.getSequence("", "FILE_ID_SEQ", 10));
	String strFileName = file.getFileName();
	String strExtensionName = strFileName.substring(strFileName.lastIndexOf("."), strFileName.length());
	if(strFileName.length()>50)
		strFileName = strFileName.substring(0,50)+strExtensionName;
    String sql = " INSERT INTO UPLOAD_FILE (FILE_ID,FILE_CONTENT,FILE_SIZE,FILE_TYPE,"
        + " FILE_NAME,REFERENCE_ID,UPLOAD_DATE,UPLOAD_BY)"
        + " VALUES("
        + "'" + fileId + "',"
        + " EMPTY_BLOB(), "
        + "'" + file.getFileSize() + "',"
        + "'" + file.getContentType() + "',"
        + "'" + strFileName + "',"
        + "'" + referenceId + "',"
        + " sysdate, "
        + "'" + szEmpSysId + "')";
    db.executeDML(sql,null);
  }
  /**
   * get reference id
   *
   * @param db DBBean
   * @throws SQLException
   * @return Vector
   */
  public String getReferenceId(String rmaNo) throws SQLException {
    String referenceId = "LEG2SHIP" + rmaNo;
    return referenceId;
  }

  /**
   * upload rma detail
   *
   * @param db DBBean
   * @throws SQLException
   * @return Vector
   */
  public void updateRmaDetail(DBBean db, String leg_two_num, String leg_two_begin_time, String rmaNo) throws SQLException{
    String sql = " update rma_detail set leg_two_num = '" + leg_two_num + "',"
        + " leg_two_begin_time = to_date('" + leg_two_begin_time + "','dd-mm-yyyy')"
        + " where rma_batch_sys_id = '" + rmaNo + "'";
    db.executeDML(sql, null);
  }
}
