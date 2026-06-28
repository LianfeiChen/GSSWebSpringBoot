package MSS.Query.M4250;

import com.mitac.db.DBBean;

import java.sql.SQLException;
import java.util.*;

import com.mitac.utils.ListTool;
import com.mitac.utils.NullTranslator;

/* <p>Title:M8115 RMA Repair Report </p>
 * <p>Description: M8115 RMA Repair Report</p>
 * <p>Copyright: Copyright (c) 2004-10-15</p>
 * <p>Company: </p>
 * @author Kelvin
 * @version 1.0
 * 这个Bean根�\uFFFD�一个ID得到其相应的值

 */

/*
 * Update by windy.lai
 * Date:2004-12-13

 *
 *@modified:sunny 20050315
 *
 *@modified:sunny 20050405
 *<p>for showing good_part instead of bad_part</p>
 *
 @ modified sunny 20050430
 add shipby

 */
public class RmaRepairReportBean
{
	private String customername = "";// 客户的�\uFFFD\uFFFD称;
	private String shipto_id = "";// 出货地�\uFFFD�的ID
	private String billto_id = "";// �\uFFFD�\uFFFD�地�\uFFFD�的ID
	private String track_in = "";
	private String track_out = "";
	private String model = "";
	private String rma_group = "";
	private String app_date = "";
	private String mtc_pn = "";
	private String cust_pn = "";
	private String rma_type = "";
	private String datecode = "";
	private String ship_date = "";
	private String mtc_sn = "";
	private String cust_sn = "";
	private String app_iwr = "";
	private String tech = "";
	private String rma_receiv_comments = "";
	private String customer_proble_desc = "";
	private String customer_ppo_desc = "";
	private String technician_repair_comments = "";
	private String root_cause = "";
	private String error_code = "";
	private String repair_action = "";
	private String field_sympt = "";
	private String quoto = "";
	private String status = "";
	private String sysbios_in = "";
	private String sysbios_out = "";
	private String kbdbios_in = "";
	private String kdbbios_out = "";
	private Hashtable<String,Object>[] parts;
	private String cpu = "";
	private String hdd = "";
	private String lcd = "";
	private String ram = "";
	private String optical = "";
	private String os = "";
	private String quantity = "";// hours of labor fee
	private String laborFee = "";// unit price of labor fee
	private String handlingFee = "";

	private String shipBy = "";// sunny 0430 get rma_detail.shipby ,
								// then if exist(quotation_oow.shipby),replace the older
								// and get max(quotation_sys_id)

	private String engineer_sym_desc = "";// sunny

	public RmaRepairReportBean()
	{
	}

	// this cunstruction method for GSS,the English is default language.
	public RmaRepairReportBean(String rmaid) throws SQLException
	{
		this(rmaid, "en");// en means English language.
	}

	// this construction method is for WEB multi language system.
	public RmaRepairReportBean(String rmaid, String sLang) throws SQLException
	{

		DBBean db = DBBean.createInstance();
		db.getConnection();
		String sql = "";
		String rma_line_sys_id = "";
		sql = " select  oa.company_name org_eng_name from organization a ,RMA_DETAIL RD, rma_main b,org_address oa where a.org_id=b.Customer_Sys_Id "
			+ " and RD.SHIPTO_SYS_ID=OA.addr_sys_id AND B.rma_batch_sys_id = RD.rma_batch_sys_id and RD.rma_LINE_sys_id='" + rmaid + "'";

		Vector<Hashtable<String, Object>> vData = db.getQuery(sql, null);
		if (vData != null)
		{
			this.customername = NullTranslator.avoidNull(vData.get(0).get("COMPANY_NAME"));
		}
		
		sql = "select leg_two_num,shipto_sys_id,billto_sys_id,rcd.model_sys_id,return_by,"
			+ "mss_util.TRANSLATE_SELECTTYPE('GENERAL_CATEGORY',rd.return_by,'" + sLang + "') return_by_name,"
			+ " mss_util.TRANSLATE_SELECTTYPE('Service Type',rcd.req_type,'" + sLang + "') req_type_name,"
			+ "to_char(approve_date,'mm/dd/yyyy') approve_date,MSS_util.code2name(rcd.com_part_sys_id,'PARTNUMBER') com_part_id,customer_pn,rcd.req_type,"
			+ "rcd.date_code,rcd.sn,customer_sn,decode(ENGINEER_IOW,'0','Y','N') iow, "
			+ "rd.rma_line_sys_id,rma_status"
			+ ",mss_util.get_codename ('ship_by', ship_by) shipby, leg_thr_num, to_char(dd.packing_list_date,'dd-Mon-yyyy') ship_date,"
			+ " MSS_util.code2name(nvl(rcd.com_part_sys_id, rd.part_sys_id), 'PART2MODEL') model_name"
			+ " from rma_detail rd, delivery_detail dd,receive_confirm_detail rcd "
			+ "where  rd.rma_line_sys_id=dd.rma_line_sys_id(+) and rcd.rma_line_sys_id=rd.rma_line_sys_id and rd.rma_line_sys_id='" + rmaid + "'";

	 
		String rma_status = "";
		Hashtable<String,Object>[] hash = ListTool.convertList2Array(db.getQuery(sql,null));
		if (hash != null)
		{
			for (int i = 0; i < hash.length; i++)
			{
				this.track_in = NullTranslator.avoidNull(hash[i].get("LEG_TWO_NUM"));
				this.shipto_id = NullTranslator.avoidNull(hash[i].get("SHIPTO_SYS_ID"));
				this.billto_id = NullTranslator.avoidNull(hash[i].get("BILLTO_SYS_ID"));

				this.app_date = NullTranslator.avoidNull(hash[i].get("APPROVE_DATE"));
				this.mtc_pn = NullTranslator.avoidNull(hash[i].get("COM_PART_ID"));
				this.cust_pn = NullTranslator.avoidNull(hash[i].get("CUSTOMER_PN"));
				this.datecode = NullTranslator.avoidNull(hash[i].get("DATE_CODE"));
				this.mtc_sn = NullTranslator.avoidNull(hash[i].get("SN"));
				this.cust_sn = NullTranslator.avoidNull(hash[i].get("CUSTOMER_SN"));
				this.app_iwr = NullTranslator.avoidNull(hash[i].get("IOW"));
				rma_line_sys_id = NullTranslator.avoidNull(hash[i].get("RMA_LINE_SYS_ID"));
				rma_status = NullTranslator.avoidNull(hash[i].get("RMA_STATUS"));
				this.shipBy = NullTranslator.avoidNull(hash[i].get("SHIPBY"));
				this.track_out = NullTranslator.avoidNull(hash[i].get("LEG_THR_NUM"));
				this.ship_date = NullTranslator.avoidNull(hash[i].get("SHIP_DATE"));
				this.model = NullTranslator.avoidNull(hash[i].get("MODEL_NAME"));
				this.rma_group = NullTranslator.avoidNull(hash[i].get("RETURN_BY_NAME"));
				this.rma_type = NullTranslator.avoidNull(hash[i].get("REQ_TYPE_NAME"));
			}
		}

		 
		String repair_sys_id = "";
		String root_cause_id = "";
		 
		sql = " SELECT a.repair_rec_sys_id," +
			"        mss_util.get_emp_name (NVL (a.engineer, rd.engineer)) emp_eng_name," +
			"        comments, a.root_cause, repair_action, system_bios_received," +
			"        system_bios_repaired, kb_bios_received key_bios_reveived," +
			"        kb_bios_repaired key_bios_repaired," +
			"        r.symptom_desc engineer_symptom_desc" +
			"   FROM repair_rec a, rma_sym_info r, rma_detail rd" +
			"  WHERE rd.rma_line_sys_id = '" + rma_line_sys_id + "'" +
			"    AND a.rma_line_sys_id(+) = rd.rma_line_sys_id" +
			"    AND r.rma_line_sys_id(+) = a.rma_line_sys_id";

		// System.out.println("root cause id=============="+sql);
		vData = db.getQuery(sql, null);
		if (vData != null)
		{
			repair_sys_id = (String) vData.get(0).get("REPAIR_REC_SYS_ID");
			// System.out.println("&&&&&&&&&repair_sys_id====="+repair_sys_id);
			this.tech = (String) vData.get(0).get( "EMP_ENG_NAME");
			this.technician_repair_comments = (String) vData.get(0).get("COMMENTS");
			root_cause_id = (String) vData.get(0).get( "ROOT_CAUSE");

			this.repair_action = (String) vData.get(0).get( "REPAIR_ACTION");
			// this.sysbios_in=(String) vData.get(0).get(5); //modify lhy 071025
			this.sysbios_out = (String) vData.get(0).get("SYSTEM_BIOS_REPAIRED");
			// this.kbdbios_in=(String) vData.get(0).get(7);//modify lhy 071025
			this.kdbbios_out = (String) vData.get(0).get( "KEY_BIOS_REPAIRED");
			this.engineer_sym_desc = (String) vData.get(0).get( "ENGINEER_SYMPTOM_DESC");
		}

		sql = "select mss_util.TRANSLATE_CATEGORY('" + root_cause_id + "','ROOT_CAUSE', '" + sLang + "') ROOT_CAUSE from dual";

		vData = db.getQuery(sql, null);
		if (vData != null)
		{
			this.root_cause = (String) vData.get(0).get("ROOT_CAUSE");
		}

		sql = "select SYMPTOM_DESC from RMA_SYM_INFO where rma_line_sys_id='" + rma_line_sys_id + "'";

		vData = db.getQuery(sql, null);
		if (vData != null)
		{
			this.customer_proble_desc = (String) vData.get(0).get("SYMPTOM_DESC");
		}

	

		sql = "select RECEIVING_REMARK from Receive_Confirm_Detail where RMA_LINE_SYS_ID='"
			+ rma_line_sys_id + "'";
		vData = db.getQuery(sql, null);
		if (vData != null)
		{
			this.rma_receiv_comments = (String) vData.get(0).get( "RECEIVING_REMARK");
		}

		sql = "select QUOTATION_SYS_ID,QUOT_STATUS"
			+ " from QUOTATION_OOW where rma_no='" + rmaid + "' order by quotation_sys_id desc";
		vData = db.getQuery(sql, null);
		if (vData != null)
		{
			this.quoto = (String) vData.get(0).get( "QUOTATION_SYS_ID");
		}

		sql = "select SYMPTOM_CODE from unit_error_rec where REPAIR_REC_SYS_ID='" + repair_sys_id + "'";

		vData = db.getQuery(sql, null);
		if (vData != null)
		{
			this.error_code = (String) vData.get(0).get("SYMPTOM_CODE");
		}

		sql = "select mss_util.TRANSLATE_CATEGORY('" + error_code + "','ERROR_CODE', '" + sLang + "')  ERROR_DESC from dual";
		vData = db.getQuery(sql, null);
		if (vData != null)
		{
			this.field_sympt = (String) vData.get(0).get( "ERROR_DESC");
		}

		sql = "select mss_util.translate_selecttype('status'," + rma_status + ",'" + sLang + "') RMA_STATUS from dual";
		vData = db.getQuery(sql, null);
		if (vData != null)
		{
			this.status = (String) vData.get(0).get("RMA_STATUS");
		}


		sql = "select c.COM_PART_ID,b.GOOD_SN,c.COM_PART_DESC,b.good_pn_date_code," +
			" decode(b.sp_status,2,'PFP','')sp_status from  repair_repl_detail b,com_part c where " +
			" nvl(b.GOOD_PART,b.bad_part)=c.COM_PART_SYS_ID(+)" +
			" and b.REPAIR_REC_SYS_ID='" + repair_sys_id + "'";
 
		this.parts = ListTool.convertList2Array(db.getQuery(sql,null));
		// System Configuration
		sql = " SELECT   MAX (kc_desc) kc_desc, kc_pn, select_name, select_id, select_code" +
			"     FROM rma_kc_info kc," +
			"          (SELECT select_id, select_name, select_code" +
			"             FROM select_type_detail std, select_type st" +
			"            WHERE std.type_id = st.type_id" +
			"              AND std.status = '1'" +
			"              AND type_code = 'System_Configuration') sd" +
			"    WHERE kc.add_by(+) = '4' AND kc.kc_pn(+) = sd.select_id" +
			"          AND rma_line_sys_id(+) = '" + rma_line_sys_id + "'" +
			" GROUP BY  kc_pn, select_name, select_id, select_code" +
			" ORDER BY select_code";

		Hashtable<String,Object>[] hash2 = ListTool.convertList2Array(db.getQuery(sql,null));
		if (hash != null)
		{
			for (int i = 0; i < hash2.length; i++)
			{
				String strSelectID = NullTranslator.avoidNull(hash2[i].get("SELECT_ID"));
				String strKCDesc = NullTranslator.avoidNull(hash2[i].get("KC_DESC"));
				if (strSelectID != null && !strSelectID.equals(""))
				{
					if (strSelectID.equals("Accessories"))
						this.sysbios_in = strKCDesc; // modify lhy 071025 Accessories
					if (strSelectID.equals("Battery"))
						this.kbdbios_in = strKCDesc; // //modify lhy 071025 battery
					if (strSelectID.equals("CPU"))
						this.cpu = strKCDesc; // CPU
					if (strSelectID.equals("HDD"))
						this.hdd = strKCDesc; // Hard Drive
					if (strSelectID.equals("LCD"))
						this.lcd = strKCDesc; // LCD Moniter
					if (strSelectID.equals("ODD"))
						this.optical = strKCDesc; // Optical
					if (strSelectID.equals("OS"))
						this.os = strKCDesc; // OS
					if (strSelectID.equals("RAM"))
						this.ram = strKCDesc; // RAM
				}
			}
		}

		db.closeConnection();
	}

	public String getCustomername()
	{
		return this.customername;
	}

	public String getShipto_id()
	{
		return this.shipto_id;
	}

	public String getBillto_id()
	{
		return this.billto_id;
	}

	public String getTrack_in()
	{
		return this.track_in;
	}

	public String getTrack_out()
	{
		return this.track_out;
	}

	public String getModel()
	{
		return this.model;
	}

	public String getRma_group()
	{
		return this.rma_group;
	}

	public String getApp_date()
	{
		return this.app_date;
	}

	public String getMtc_pn()
	{
		return this.mtc_pn;
	}

	public String getCust_pn()
	{
		return this.cust_pn;
	}

	public String getRma_type()
	{
		return this.rma_type;
	}

	public String getDatecode()
	{
		return this.datecode;
	}

	public String getShip_date()
	{
		return this.ship_date;
	}

	public String getMtc_sn()
	{
		return this.mtc_sn;
	}

	public String getCust_sn()
	{
		return this.cust_sn;
	}

	public String getApp_iwr()
	{
		return this.app_iwr;
	}

	public String getTech()
	{
		return this.tech;
	}

	public String getRma_receiv_comments()
	{
		return this.rma_receiv_comments;
	}

	public String getCustomer_proble_desc()
	{
		return this.customer_proble_desc;
	}

	public String getCustomer_ppo_desc()
	{
		return this.customer_ppo_desc;
	}

	public String getTechnician_repair_comments()
	{
		return this.technician_repair_comments;
	}

	// sunny
	public String getEngineer_sym_desc()
	{
		return this.engineer_sym_desc;
	}

	public String getShipBy()
	{
		return this.shipBy;
	}

	public String getRoot_cause()
	{
		return this.root_cause;
	}

	public String getError_code()
	{
		return this.error_code;
	}

	public String getRepair_action()
	{
		return this.repair_action;
	}

	public String getField_sympt()
	{
		return this.field_sympt;
	}

	public String getQuoto()
	{
		return this.quoto;
	}

	public String getStatus()
	{
		return this.status;
	}

	public String getSysbios_in()
	{
		return this.sysbios_in;
	}

	public String getSysbios_out()
	{
		return this.sysbios_out;
	}

	public String getKbdbios_in()
	{
		return this.kbdbios_in;
	}

	public String getKdbbios_out()
	{
		return this.kdbbios_out;
	}

	public Hashtable<String,Object>[] getParts()
	{
		return this.parts;
	}


	public String getCpu()
	{
		return this.cpu;
	}

	public String getHdd()
	{
		return this.hdd;
	}

	public String getLcd()
	{
		return this.lcd;
	}

	public String getRam()
	{
		return this.ram;
	}

	public String getOptical()
	{
		return this.optical;
	}

	public String getOs()
	{
		return os;
	}

	public String getLaborfee()
	{
		return this.laborFee;
	}

	public String getQuantity()
	{
		return this.quantity;
	}

	public String getHandlingfee()
	{
		return this.handlingFee;
	}

}
