package MSS.M8000.M8130;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;





import com.mitac.db.DBBean;
import com.mitac.utils.ConfigSet;

public class M8136Bean {
	private M8136ActionForm m8136Form;

	public M8136Bean(M8136ActionForm form) {
		this.m8136Form = form;
	}

	/**
	 * 查詢所有的SN或者查詢某個SN
	 * @param oDB
	 * @return
	 * @throws SQLException
	 */
	public List<Map<String, Object>> getADTList(DBBean oDB,String sn) throws SQLException {
		Map<String, Object> param =new HashMap<String,Object>();
		final String ADT_ORG_ID=new ConfigSet().getConfig("ADT_ORG_ID");
		String sql = " select serial_number, warranty_expired_date, update_warranty.getExpiryDate (serial_number, 'BATTERY') BATTERY_EXPIRY_DATE "
						+ " from GS_DW_WARRANTY_DETAILS"
				+	" where order_number in ( "
						+ " select column_value from table(select so_numbers from enterprise_customers_info where org_id='"+ADT_ORG_ID+"')) ";	
	 if(m8136Form.getSub().equals("search")){
			sql=sql+" and serial_number=:serial_number";
			param.put("serial_number",sn);
		}
		return oDB.getQueryByNamedParam(sql, param);

	}

}
