package MSS.M8000.M8130;

import java.util.Hashtable;
import com.mitac.db.DBBean;
import java.util.Vector;


public class M8130Bean {
	public M8130Bean() {
	}

	


	public Vector<Hashtable<String, Object>> getAsseccories(DBBean db, String rma_line_sys_id,
			String tagLang, String kc_add_type) throws Exception {
//		getRmadetailBean rma2 = new getRmadetailBean();
//		rma2.setRma(rma_line_sys_id);
//		rma2.setKCaddtype(KCaddtype);
//		Vector<Hashtable<String, Object>> rmaaccessory = rma2.getAccessory(odb);
//
//		MsgTagBean msgTagBean = new MsgTagBean(odb);
//		msgTagBean.changeVectorMsgTagByLang(rmaaccessory, tagLang, "ACCESSORY",
//				"SELECT_NAME");
//
//		return rmaaccessory;
		String select_type_accessory = "accessory";
		String sql =
				" select distinct KC_PN,KC_DESC,select_name,SELECT_id,SELECT_CODE from rma_kc_info kc, "
		+ "(select SELECT_ID,SELECT_NAME,SELECT_CODE from select_type_detail where status='1' and type_id in "
		+ "(select type_id from select_type where type_code='" + select_type_accessory + "')) sd "
		+ "where kc.add_by(+)='" + kc_add_type + "' and kc.KC_PN(+)=sd.select_id "
		+ "and rma_line_sys_id(+)='" + rma_line_sys_id + "'"
		+ " order by decode(select_code,'8',9999,to_number(select_code)) ";
		// System.out.println("getAccessory--------"+sql);

		return db.getQuery(sql, null);

	}

	public String getAccessoriesOther(Vector<Hashtable<String,Object>> temp) {
		String retValue = "";
		if(null==temp) return retValue;
		for (int i = 0; i < temp.size(); i++) {
			Hashtable<String,Object> hashtable =   temp.get(i);
			if ("8".equals(hashtable.get("SELECT_CODE").toString())) {
				if (null != hashtable.get("KC_DESC").toString()) {
					retValue = hashtable.get("KC_DESC").toString();
				}
			}
		}
		return retValue;
	}


	
}
