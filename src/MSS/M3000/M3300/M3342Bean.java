package MSS.M3000.M3300;

import java.sql.*;
import java.util.*;

import com.mitac.db.*;
import com.mitac.utils.*;

import MSS.Query.RMAApplyBean;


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

public class M3342Bean {
  M3342ActionForm m3342Form = null;
  private String com_sys_id = "";
  private String emp_ioe_type = "";
  private String emp_sys_id = "";

  public void setCom_sys_id(String com_sys_id)
  {
	  this.com_sys_id = com_sys_id;
  }

  public void setEmp_sys_id(String emp_sys_id)
  {
	  this.emp_sys_id = emp_sys_id;
  }

  public void setEmp_ioe_type(String emp_ioe_type)
  {
	  this.emp_ioe_type = emp_ioe_type;
  }
  public M3342Bean(M3342ActionForm oForm) {
    m3342Form = oForm;
  }

  /**
   * get customer name and id
   *
   * @param db DBBean
   * @throws SQLException
   * @return Vector
   */
  public Vector<Hashtable<String,Object>> getCustomerinfoList(DBBean db, String customerId, String customerName) throws SQLException {
	  String gtkOrgID = M3342Bean.getDepotSysId(db);
    String sql = " SELECT o.ORG_ID, o.ORG_REG_ID, o.ORG_ENG_NAME FROM ORGANIZATION o, org_relation r"+
		" WHERE o.org_id=r.ex_org_id and r.org_id='"+ gtkOrgID+"' ";
    if (!customerId.equals("")) {
      sql = sql + " AND UPPER(o.ORG_REG_ID) LIKE '" + customerId.toUpperCase() + "%'";
    }
    if (!customerName.equals("")) {
      sql = sql + " AND UPPER(o.ORG_ENG_NAME) LIKE '" + customerName.toUpperCase() + "%'";
    }
    return db.getQuery(sql, null);
  }

  public String getOrgId(DBBean db, String comId, String emp_eng_name) throws SQLException {
    String sql = " select a.org_id from employee c,ep.emp_agent a,organization b "
        + " where a.org_id=b.org_id "
        + " and c.status='1' "
        + " and c.emp_sys_id=a.emp_sys_id "
        + " and a.com_id = '" + comId + "'"
        + " and c.emp_eng_name = '" + emp_eng_name + "'"
        + " and rownum = 1 ";
    Vector<Hashtable<String,Object>> vList = db.getQuery(sql, null);
    Hashtable<String, Object> hItem =  vList.get(0);
    String orgId = (String) hItem.get("ORG_ID");
    return orgId;
  }

  /**
   * get contact list
   *
   * @param db DBBean
   * @throws SQLException
   * @return Vector
   */
  public void contactList(DBBean db, String orgId) throws SQLException {
    String sql = " SELECT ORG_ID, CONTACT_PERSON_NAME FROM ORGANIZATION WHERE ORG_ID='" + orgId + "'";
    Vector<Hashtable<String,Object>> vList = db.getQuery(sql, null);
    ArrayList<String> label = new ArrayList<String>();
    ArrayList<String> value = new ArrayList<String>();
    for(int i=0; i<vList.size(); i++) {
      Hashtable<String, Object> hItem = vList.get(i);
      if (i == 0) {
        m3342Form.setContact( (String) hItem.get("CONTACT_PERSON_NAME"));

        contactInfo(db, orgId);
      }
      value.add((String)hItem.get("ORG_ID"));
      label.add((String)hItem.get("CONTACT_PERSON_NAME"));
    }
    m3342Form.setContactListLabels(label);
    m3342Form.setContactListValues(value);
  }
  /**
   * contact info
   *
   * @param db DBBean
   * @throws SQLException
   * @return Vector
   */
  public void contactInfo(DBBean db, String orgId) throws SQLException {
    String sql = " SELECT ADDR_SYS_ID, ADDRL1, ADDRL2, DISTRICT, CITY, POSTCODE, STATE, PROVINCE, COUNTY, COUNTRY "
        + "FROM ORG_ADDRESS WHERE ADDR_TYPE = 1 "
        + "AND ORG_ID = '" + orgId + "'";
    Vector<Hashtable<String,Object>> vList = db.getQuery(sql, null);
    String city = null, zip = null, state = null,   county = null, country = null;
    for (int i = 0; i < vList.size(); i++) {
      Hashtable<String, Object> hItem = vList.get(i);
      m3342Form.setAddrSysId((String) hItem.get("ADDR_SYS_ID"));
      m3342Form.setAddressLine1((String) hItem.get("ADDRL1"));
      m3342Form.setAddressLine2((String) hItem.get("ADDRL2"));
      m3342Form.setDistrict((String) hItem.get("DISTRICT"));
      city = (String) hItem.get("CITY");
      zip = (String) hItem.get("POSTCODE");
      state = (String) hItem.get("STATE");
//      province = (String) hItem.get("PROVINCE");
      county = (String) hItem.get("COUNTY");
      country = (String) hItem.get("COUNTRY");
    }
    m3342Form.setCityZip(city + "/" + zip);
    m3342Form.setStateProvince(state);
    m3342Form.setCountyCountry(county + "/" + country);
  }

  /**
   * get bill info
   *
   * @param db DBBean
   * @throws SQLException
   * @return Vector
   */
  public String getBilltoSysId(DBBean db, String orgId) throws SQLException {
    String sql = " SELECT ADDR_SYS_ID "
        + "FROM ORG_ADDRESS WHERE ADDR_TYPE = 2 "
        + "AND ORG_ID = '" + orgId + "'";
    Vector<Hashtable<String,Object>> vList = db.getQuery(sql, null);
	String billto_sys_id ="";
	if(vList!=null){
		Hashtable<String, Object> hItem =  vList.get(0);
		billto_sys_id = (String) hItem.get("ADDR_SYS_ID");
	}
    return billto_sys_id;
  }

  /**
   * submit application
   *
   * @param db DBBean
   * @throws SQLException
   * @return Vector
   */
  public void submitApplication(DBBean db, M3342ActionForm m3342Form) throws SQLException {
    String return_by = "1";
    String[] acc = m3342Form.getAcc();
    String customer_sys_id = m3342Form.getContact();
    String shipto_sys_id = m3342Form.getAddrSysId();
    String billto_sys_id = getBilltoSysId(db, customer_sys_id);
    String nbRadio = m3342Form.getNbRadio();
    String category_sys_id = getCategory(db, nbRadio);
    String remark = m3342Form.getRemark();
    String serialNumber = m3342Form.getSerialNumber();
    String partNumber = m3342Form.getPartNo();
    String model_sys_id = m3342Form.getModel();
    String customerRef = m3342Form.getTrackingNumber();
    String symptomDesc = m3342Form.getSymptomDesc();
    String depot_sys_id = getDepotSysId(db);

	String gtk_window_id = "";

	if (emp_ioe_type.equals("1"))
	{
		customer_sys_id = m3342Form.getOrgid();
		gtk_window_id = emp_sys_id;
	}
	else if (emp_ioe_type.equals("2"))
		customer_sys_id = com_sys_id;

    String bu = getBu(db, nbRadio);

	String rma_batch_sys_id = new RMAApplyBean().getRmaSeq(db, "A");
	//A: Notebook -- change by Jaty
    m3342Form.setRmaNo(rma_batch_sys_id);
    String rma_line_sys_id = rma_batch_sys_id + "-" + 1;
    String sym_info_sys_id = db.getSequence("SYM", "SYM_INFO_SEQ", 10);

    if (acc == null || acc.length < 0) {
      String insertMain = insertRMAMain(rma_batch_sys_id, customerRef,
                                        customer_sys_id, depot_sys_id, gtk_window_id);
      db.executeDML(insertMain, null);

      String insertDetail = insertRMADetail(rma_line_sys_id, rma_batch_sys_id,
                                            model_sys_id, partNumber,
                                            serialNumber, remark,
                                            billto_sys_id, shipto_sys_id,
                                            return_by, category_sys_id,
                                            customerRef, bu);
      db.executeDML(insertDetail, null);

      String insertSym = insertRMASymInfo(sym_info_sys_id, rma_line_sys_id,
                                          symptomDesc);
	  Object[] oParams = {symptomDesc};
      db.executeDML(insertSym, oParams);
    }
    else {
      int size = acc.length;

      String insertMain = insertRMAMain(rma_batch_sys_id, customerRef,
                                        customer_sys_id, depot_sys_id, gtk_window_id);
      db.executeDML(insertMain, null);

      String insertDetail = insertRMADetail(rma_line_sys_id, rma_batch_sys_id,
                                            model_sys_id, partNumber,
                                            serialNumber, remark,
                                            billto_sys_id, shipto_sys_id,
                                            return_by, category_sys_id,
                                            customerRef, bu);
      db.executeDML(insertDetail, null);

      String insertSym = insertRMASymInfo(sym_info_sys_id, rma_line_sys_id,
                                          symptomDesc);
	  Object[] oParams = {symptomDesc};
      db.executeDML(insertSym, oParams);

      for (int i = 0; i < size; i++) {
        String kc_pn = acc[i];

        String kc_line_sys_id = db.getSequence("KC", "kc_line_seq", 10);

        String insertKc = insertRMAKcInfo(kc_line_sys_id, rma_line_sys_id,
                                          kc_pn, null);
        db.executeDML(insertKc, null);
      }
      boolean other = m3342Form.getOther();
      if (other) {
        String textOther = m3342Form.getTextOther();
        String kc_line_sys_id = db.getSequence("KC", "kc_line_seq", 10);

        String insertKc = insertRMAKcInfo(kc_line_sys_id, rma_line_sys_id,
                                          "other", textOther);
        db.executeDML(insertKc, null);
      }
    }
  }

 

  public static String getDepotSysId(DBBean db) throws SQLException {
    String sql = " SELECT ORG_ID FROM ORGANIZATION WHERE ORG_REG_ID = 'GTK'";
    Vector<Hashtable<String,Object>> vList = db.getQuery(sql, null);
    Hashtable<String, Object> hItem =  vList.get(0);
    String depot_sys_id = (String) hItem.get("ORG_ID");
    return depot_sys_id;
  }

  public static String getCategory(DBBean db, String category) throws SQLException {
    String category_sys_id = "";
	  if (category == null || "".equals(category)) {
      return null;
    }
    if ("commercial".equals(category)) {
      category = "NOTEBOOK";
    }
    else if ("rugged".equals(category)) {
     // category = "RUGGIZED NB";
	 category = "RUGGED NB";
    }
    String sql = " SELECT PM_PART_CATEGORY_SYS_ID FROM PM_PART_CATEGORY "
        + " WHERE PM_PART_CATEGORY_NAME ='" + category + "'";
    Vector<Hashtable<String,Object>> vList = db.getQuery(sql, null);
	if(vList == null)
			return category_sys_id;
    Hashtable<String, Object> hItem =  vList.get(0);
    category_sys_id = (String) hItem.get("PM_PART_CATEGORY_SYS_ID");
    return category_sys_id;
  }

  public static String getBu(DBBean db, String category) throws SQLException {
    if (category == null) {
      return null;
    }
    String bu = "";
    if ("commercial".equals(category)) {
      bu = "PBU";
    }
    else if ("rugged".equals(category)) {
      bu = "IBU";
    }
    return bu;
  }

  private String insertRMAMain(String rma_batch_sys_id, String customer_ref_rma,
                               String customer_sys_id, String depot_sys_id, String gtk_window_id) {
    String sql= "INSERT INTO rma_main (rma_batch_sys_id,customer_track_num, customer_sys_id,depot_sys_id,apply_date,APP_STATUS,TOTAL_QTY,bat_id_non,gtk_window_id)"
           +" VALUES ("
           +"'"+ rma_batch_sys_id + "',"
           +"'"+ customer_ref_rma + "',"
           +"'"+ customer_sys_id + "',"
           +"'"+ depot_sys_id + "',"
           +"sysdate,"
           +"'0',"
		   +"'1',"
		   +"'1',"
		   + "'" + gtk_window_id + "')";

       return sql;
  }

  private String insertRMADetail(String rma_line_sys_id, String rma_batch_sys_id,
                                 String model_sys_id, String partNumber,
                                 String serial_number, String remark,
                                 String billto_sys_id, String shipto_sys_id,
                                 String return_by, String category_sys_id,
                                 String customer_def_rma, String bu) {
    String sql = "INSERT INTO RMA_DETAIL ( RMA_LINE_SYS_ID,RMA_BATCH_SYS_ID,"
        + "MODEL_SYS_ID, PART_SYS_ID, SERIAL_NUMBER, APPLY_IOW, REMARK, SYSTEM_SN, REQ_TYPE, APPR_STATUS, RMA_STATUS,"
        + "billto_sys_id, shipto_sys_id, RMA_LIVE, return_by, CATEGORY_SYS_ID,"
        + "CUSTOMER_DEF_RMA, BU)"
        + " VALUES ("
        + "'" + rma_line_sys_id + "',"
        + "'" + rma_batch_sys_id + "',"
        + "'" + model_sys_id + "',"
        + "'" + partNumber + "',"
        + "'" + serial_number + "',"
        + "'3',"
        + "'" + Translator.signToAscii(remark) + "',"
        + "'" + serial_number + "',"
        + "'1',"
        + "'0',"
        + "'0',"
        + "'" + billto_sys_id + "',"
        + "'" + shipto_sys_id + "',"
        + "'1',"
        + "'" + return_by + "',"
        + "'" + category_sys_id + "',"
        + "'" + Translator.signToAscii(customer_def_rma) + "',"
        + "'" + bu + "')";
  return sql;
  }

  public String insertRMASymInfo(String sym_info_sys_id, String rma_line_sys_id,
                                 String symptom_desc) {
    String sql="insert into rma_sym_info (sym_info_sys_id,symptom_code,rma_line_sys_id,symptom_desc)"
        +" values"
        +"("
        +"'" + sym_info_sys_id + "',"
        +"'0',"
        +"'" + rma_line_sys_id + "',"
//        +"'" + symptom_desc + "'"
		+"?"
        +")";
    return sql;
  }

  private String insertRMAKcInfo(String kc_line_sys_id, String rma_line_sys_id,
                                 String kc_pn, String kc_desc) {
    String sql="INSERT INTO RMA_KC_INFO ( KC_LINE_SYS_ID, RMA_LINE_SYS_ID, KC_PN, KC_DESC, ADD_BY,KC_QTY )"
        +" VALUES "
        +"("
        +"'" + kc_line_sys_id + "',"
        +"'" + rma_line_sys_id + "',"
        +"'" + kc_pn + "',"
        +"'" + kc_desc + "',"
        +"'1',"
        +"1"
        +")";
    return sql;
  }
}
