package com.getac.gss.service.rma;

import java.sql.SQLException;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

import com.mitac.db.DBBean;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.NullTranslator;

public class PostCustomizationBean {
	final String DEFAULT_PC_OWNER = "emp0022154";	
	private DBBean db;
	public PostCustomizationBean(DBBean db) {
		this.db = db;
	}
	
	/**
	 * get post customization detail by its id
	 * @param pcId : post customization id
	 * @return detail
	 * @throws SQLException 
	 * @created on Jan 25, 2019
	 */
	public Map<String,Object> getPCDetail(String pcId) throws SQLException{
		String sql = "SELECT p.*, mss_util.code2name (P.COM_MODEL_ID, 'MODEL') model,   "
			+ "    MSS_UTIL.CODE2NAME (p.NEW_PN_SYS_ID, 'partnumber') NEW_PN, "
			+ "		MSS_UTIL.CODE2NAME (p.OLD_PN_SYS_ID, 'partnumber') OLD_PN,  "
			+ " mss_util.get_emp_name (p.OWNER) ownername, mss_util.get_emp_name (p.create_BY) createBY,   "
			+ "    bf.FILE_NAME b_FILE_NAME, rf.FILE_NAME r_FILE_NAME, rp.FILE_NAME RP_FILE_NAME,   "
			+ "    mss_util.get_codename ('POST_CUSTOMIZATION_STATUS', p.status) STATUSNAME  "
			+ " FROM Post_Customization_project p, UPLOAD_FILE bf, UPLOAD_FILE rf, UPLOAD_FILE rp  "
			+ "   WHERE  p.Bios_file_id = bf.file_id(+)  "
			+ "   AND p.remark_instruction_file_id = rf.file_id(+)  "
			+ "   AND p.rework_parts_file_id = rp.file_id(+)  "
			+ "   AND p.pc_project_id = :PC_PROJECT_ID ";
		Map<String, Object> params = JavaLangUtil.buildMap("PC_PROJECT_ID", pcId);
		return db.queryFirstRecord(sql, params);
	}
	/**
	 * create a new Post customization
	 * @param upgradeItems
	 * @param customerName
	 * @param upgradeNotes
	 * @param partSysId
	 * @param modelId
	 * @param empSysId
	 * @return new pcId
	 * @throws SQLException
	 * @created on Jan 25, 2019
	 */
	public String createPC(String upgradeItems, String customerName, String upgradeNotes,
		String partSysId, String modelId, String empSysId) throws SQLException {
		//create new pc_project_id
		String pcId = db.getSequence("PC", "POST_CUSTOMIZATION_SEQ", 7);
		 
		
		//convert upgrade items from id to name
		String sql = "select substr(string_agg(upgrade_item),1,500) items from GUSA_UPGRADE_PRICE where instr(:UPGRADE_IDS,upgrade_id)>0";
		Map<String, Object> params = JavaLangUtil.buildMap("UPGRADE_IDS",upgradeItems);
		String reason = (String)db.queryColumnOfFirstRecord(sql, params, "ITEMS");
		
		//insert record in POST_CUSTOMIZATION_PROJECT
		sql = "insert into POST_CUSTOMIZATION_PROJECT (PC_PROJECT_ID, CUSTOMER_NAME,"
			+ " REASON,MODIFY_ITEMS,OLD_PN_SYS_ID,COM_MODEL_ID,ITEM_QTY,OWNER,CREATE_BY,CREATE_DATE,STATUS) "
			+ " VALUES(:PROJECT_ID,:CUSTOMER_NAME,"
			+ "	:REASON,:MODIFY_ITEMS,:OLD_PN_SYS_ID,:COM_MODEL_ID,:ITEM_QTY,:OWNER,:CREATE_BY,sysdate,'1') ";
		String pcOwner = calcPCOwner(modelId);
		if(StringUtils.isEmpty(pcOwner))
			pcOwner = DEFAULT_PC_OWNER;
		params = JavaLangUtil.buildMap("PROJECT_ID",pcId,
			"CUSTOMER_NAME", customerName,
			"REASON", reason, 
			"MODIFY_ITEMS", reason +upgradeNotes,
			"OLD_PN_SYS_ID", partSysId,
			"COM_MODEL_ID", modelId,
			"ITEM_QTY",1,
			"OWNER", pcOwner ,
			"CREATE_BY",empSysId);
		db.executeDMLByNamedParam(sql, params);
		
		return pcId;
	}
	
	//get pc onwer id
	private String calcPCOwner(String modelId) throws SQLException {
		String sql = "select std.select_code,std.select_id, std.select_name from select_type st,select_type_detail std  "
			+ "where st.type_id=std.type_id and st.type_name='TSD_MODEL_MAP'  "
			+ "and std.status='1'  "
			+ "and mss_util.code2name(:modelId,'model') like select_id ||'%'  "
			+ "order by std.select_name ";
		Map<String, Object> params = JavaLangUtil.buildMap("modelId", modelId);
		return NullTranslator.avoidNull(db.queryColumnOfFirstRecord(sql, params, "SELECT_CODE"));
	}

	//add sn
	public void addSN(String pcId, String empSysId, String sn, String rmaId) throws SQLException {
		String pc_sn_id = db.getSequence("PCS", "POST_CUSTOMIZATION_SN_SEQ", 7);
		String sql = "insert into POST_CUSTOMIZATION_SN (pc_sn_id,pc_proJect_id,sn,create_date,create_by) "
				+ " select :PC_SN_ID,:PROJECT_ID,:SN,sysdate,:CREATE_BY "
				+ "  from   dual where not exists(  " 
				+" 		select sn from POST_CUSTOMIZATION_SN     "  
				+" 		where pc_proJect_id=:PROJECT_ID and sn=:SN )";
		Map<String, Object> params = JavaLangUtil.buildMap("PROJECT_ID",pcId,
			"PC_SN_ID", pc_sn_id,
			"SN", sn, 
			"CREATE_BY",empSysId);
		int iRec=db.executeDMLByNamedParam(sql, params);
		
		//then update item_qty
		if(iRec>0) {
			sql=" update POST_CUSTOMIZATION_PROJECT "
				+ " set   Item_qty =(select count(*) from POST_CUSTOMIZATION_SN where pc_project_id=:PROJECT_ID), "
				+ "		remark=remark||'," +rmaId +"' " 
				+" where pc_project_id=:PROJECT_ID";
			params = JavaLangUtil.buildMap("PROJECT_ID",pcId);
			db.executeDMLByNamedParam(sql, params);
		}
	}
}
