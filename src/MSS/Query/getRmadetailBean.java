package MSS.Query;

import java.util.*; 

import com.mitac.db.DBBean;

public class getRmadetailBean {


    public getRmadetailBean() {
    }
    public Vector<Hashtable<String, Object>> getAccessory(DBBean db) throws Exception {
        String sql =
                " select distinct KC_PN,KC_DESC,select_name,SELECT_id,SELECT_CODE from rma_kc_info kc, "
                + "(select SELECT_ID,SELECT_NAME,SELECT_CODE from select_type_detail where status='1' and type_id in "
                + "(select type_id from select_type where type_code='" + select_type_accessory + "')) sd "
                + "where kc.add_by(+)='" + kc_add_type + "' and kc.KC_PN(+)=sd.select_id ";

        if (!strSN.equalsIgnoreCase("")) {
            sql +=
                    " and rma_line_sys_id = (select rma_line_sys_id from rma_detail where Upper(serial_number)='" + strSN.toUpperCase() + "')";
        } else {
            sql += "and rma_line_sys_id(+)='" + rma_line_sys_id + "'";
        }
        if (emp_sys_id.length() > 2) {
            sql += " and op_id(+)='" + emp_sys_id + "'";
        }
        sql += " order by decode(select_code,'8',9999,to_number(select_code)) ";
        // System.out.println("getAccessory--------"+sql);

        Vector<Hashtable<String, Object>> result = db.getQuery(sql, null);
        return result;
    }
    
    private String rma_line_sys_id = "";
//    private	String com_sys_id = "";
//    private String bat_id = "1";
//    private String rma_batch_sys_id = "";
    private String kc_add_type = "1";
    private String select_type_accessory = "accessory";
    private String emp_sys_id = "";
//    private String self_rma = "";//the same as nec workorder
//    private String customersn = "";
//    private String com_id = "";
//    private String leg2_awb = "";//页面上新添加的leg2_awb的查询
    private String strSN = "";
    
    public void setEmpsysid(String empsysid) {
        this.emp_sys_id = empsysid;
    }
    public String setRma(String rma_line_sys_id) {
        return this.rma_line_sys_id = rma_line_sys_id;
    }
    public void setSN(String strSN) {
        this.strSN = strSN;
    }    
    public String setKCaddtype(String kc_add_type) {
        return this.kc_add_type = kc_add_type;
    }
    }
