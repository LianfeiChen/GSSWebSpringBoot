/**
 * @author Ivan.xie
 * @version 1.0
 */

package MSS.M8000.M8130;
 
import com.mitac.utils.CharsetTranslator;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.NullTranslator;

public class M8130Select
{
	private M8130ActionForm m8130;
	 
	private String weLongComID;
	public void setWebLoginComID(String strComID)
	{
		this.weLongComID =strComID;
	}



	public void setM8130(M8130ActionForm m8130)
	{
		this.m8130 = m8130;
	}

 

	//get the sql by date type
	public String getSQL(String szDateType)
	{
		return  this.getSQL(szDateType, "en");
	}
        //get the sql by date type
	public String getSQL(String szDateType, String sLang)//for multi language
	{
		szDateType = NullTranslator.avoidNull(szDateType);//avoid null
		String strShortDateFormat = new ConfigSet().getConfig("shortdateformat");//dd-MON-yyyy
		String strTimeType =  strShortDateFormat;


		String szSQL = " SELECT /*+choose */ "
			+" m.rma_batch_sys_id RMA_NO,q.quotation_sys_id quot_no, "
			+" decode(d.rma_level,'1','High',null,'Normal') RMA_LEVEL, "
			+" d.rma_line_sys_id RMA_LINE_NO, "
			+" mss_util.TRANSLATE_SELECTTYPE('Warranty',NVL (NVL (d.engineer_iow, r.receive_iow), d.approve_iow),'"+sLang+"') Warranty,"
			+" d.CUSTOMER_DEF_RMA customer_ref, "
			+" mss_util.TRANSLATE_SELECTTYPE('status',d.rma_status,'"+sLang+"')  rma_status, d.rma_status rma_status_id, "
			+" MSS_UTIL.get_codename('rma life',d.rma_live) rma_live, "
			+" o.org_eng_name Customer_Name,"
			+" d.LEG_TWO_NUM Leg_Two_Tracking_No, "
			+" mss_util.get_forwarder(d.leg_two_com) as Leg_Two_Company,"
			+" to_char(d.LEG_TWO_BEGIN_TIME,'"+strTimeType+"') Leg_Two_BEGIN_TIME,"
			+" to_char(d.LEG_TWO_END_TIME,'"+strTimeType+"') RMA_RECEIVE_DATE,"
			+" to_char(d.LEG2_APPOINT_TIME_MSM,'"+strTimeType+"') Leg_Two_APPOINT_TIME_MSM,"
			+" d.LEG_THR_NUM Leg_Thr_Tracking_No,"
			+" to_char(d.LEG_THR_BEGIN_TIME,'"+strTimeType+"') RMA_SHIP_DATE,"
			+" to_char(d.LEG_THR_END_TIME,'"+strTimeType+"') LEG_THR_END_TIME,"
			+" mss_util.TRANSLATE_SELECTTYPE('GENERAL_CATEGORY',d.return_by,'"+sLang+"')return_by,"
			+" mss_util.code2name (r.model_sys_id, 'MODEL') RECEIVED_model_name, "
			+" MSS_UTIL.code2name(r.COM_PART_SYS_ID,'PARTNUMBER') RECEIVED_PN,"
			+" r.sn RECEIVED_SN,"
			+" MSS_UTIL.code2name(d.PART_SYS_ID,'PARTNUMBER') APPLY_PN,"
			+" d.serial_number APPLY_SN,"
			+" mss_util.code2name (d.model_sys_id, 'MODEL') apply_model_name, "
			+" d.customer_category,"
			+" d.customer_model,"
			+" d.customer_sn,rs.SYMPTOM_DESC,"
			+" to_char(m.apply_date,'"+strShortDateFormat+"') Generated_Date,"
			+" mss_util.GET_FORWARDER(m.depot_sys_id) TPM_Site,"
			+" d.nec_country Country,"
			+ " TAT.CALC_RMA_TAT(r.RMA_LINE_SYS_ID) tat, "
			+" rr.comments Engineer_Comments,mss_util.get_syminfo(d.rma_line_sys_id) symptom_desc,MSS_UTIL.get_emp_name(nvl(rr.engineer,d.engineer)) ENGINEER,"
			+" nvl(MSS_UTIL.get_forwarder(r.WORKSHOP_ID), MSS_UTIL.get_forwarder(e.workshop_id)) workshop,"
			+" d.bu "
			+ " FROM rma_detail d,rma_main m,receive_confirm_detail r,delivery_detail dd,rma_sym_info rs,organization o,employee e,   repair_rec rr,(select * from quotation_oow where valid_status = 1) q  "
			+ " WHERE d.rma_batch_sys_id=m.rma_batch_sys_id and e.emp_sys_id(+) = r.emp_sys_id AND d.rma_Line_sys_id=rs.rma_Line_sys_id (+) "
			+ " and d.rma_line_sys_id=r.rma_line_sys_id(+) and d.rma_line_sys_id=dd.rma_line_sys_id(+) and m.customer_sys_id=o.org_id  "
			+ " and d.rma_line_sys_id = rr.rma_line_sys_id(+) and d.rma_line_sys_id = q.rma_no(+) "
			+ this.getConditionRmaNo()
			+ this.getConditionCustomerDefNo()
			+ this.getConditionReceiveSerialNo()
			+ this.getRmaLive()
			+ this.getCustomerSN()
			+ this.getConditionWEBCustomerId()
			+ this.getConditionWEBRmaStatus()

			;
		if(szDateType.equals("0"))
		{
			//by approve date
			szSQL+=this.getConditionApplyDate();
		}
		else if(szDateType.equals("1"))
		{
			//by receive date
			szSQL+=this.getConditionReceiveDate();
		}
		else if(szDateType.equals("2"))
		{
			//by ship date
			szSQL+=this.getConditionShipDate();
		}
		return szSQL;
	}
	private String getConditionWEBCustomerId()
	{
		return " AND m.customer_sys_id='"+weLongComID+"'"; 
	}


	private String getConditionWEBRmaStatus()
	{

		if(m8130.getWebRmaStatus() != null && m8130.getWebRmaStatus().equals("Outstanding"))
		{
			return " AND d.rma_status != '8' and d.rma_live='1' ";
		}
		else if (m8130.getWebRmaStatus() != null && m8130.getWebRmaStatus().equals("Closed"))
		{
			return "AND (d.rma_status = '8' or d.rma_live='0')";
		}
		else
		{
			return "";
		}

	}



	private String getConditionApplyDate()
	{
		if (m8130.getFromDate().equals("") && m8130.getToDate().equals(""))
		{
			return "";
		}
		else if (!m8130.getFromDate().equals("") && m8130.getToDate().equals(""))
		{
			return " AND d.approve_date >= to_date('" + m8130.getFromDate() +
				"','YYYY-MM-DD')";
		}
		else if (m8130.getFromDate().equals("") && !m8130.getToDate().equals(""))
		{
			return " and trunc(d.approve_date,'dd') <= to_date('" + m8130.getToDate() +
				"','YYYY-MM-DD')";
		}
		else
		{
			return " AND d.approve_date >= to_date('" + m8130.getFromDate() +
				"','YYYY-MM-DD') AND  trunc(approve_date,'dd') <= to_date('" +
				m8130.getToDate() +
				"','YYYY-MM-DD')";
		}
	}

	private String getConditionReceiveDate()
	{
		if (m8130.getFromDate().equals("") && m8130.getToDate().equals(""))
		{
			return "";
		}
		else if (!m8130.getFromDate().equals("") && m8130.getToDate().equals(""))
		{
			return " AND r.confirm_date >= to_date('" + m8130.getFromDate() +
				"','YYYY-MM-DD')";
		}
		else if (m8130.getFromDate().equals("") && !m8130.getToDate().equals(""))
		{
			return " AND trunc(r.confirm_date,'dd') <= to_date('" + m8130.getToDate() +
				"','YYYY-MM-DD')";
		}
		else
		{
			return " AND r.confirm_date >= to_date('" + m8130.getFromDate() +
				"','YYYY-MM-DD') AND  trunc(r.confirm_date,'dd') <= to_date('" +
				m8130.getToDate() +
				"','YYYY-MM-DD')";
		}

	}

	private String getConditionShipDate()
	{
		if (m8130.getFromDate().equals("") && m8130.getToDate().equals(""))
		{
			return "";
		}
		else if (!m8130.getFromDate().equals("") && m8130.getToDate().equals(""))
		{
			return " AND d.leg_thr_begin_time >= to_date('" + m8130.getFromDate() +
				"','YYYY-MM-DD')";
		}
		else if (m8130.getFromDate().equals("") && !m8130.getToDate().equals(""))
		{
			return " and trunc(d.leg_thr_begin_time,'dd') <= to_date('" +
				m8130.getToDate() + "','YYYY-MM-DD')";
		}
		else
		{
			return " AND d.leg_thr_begin_time >= to_date('" + m8130.getFromDate() +
				"','YYYY-MM-DD') AND  trunc(d.leg_thr_begin_time,'dd') <= to_date('" +
				m8130.getToDate() +
				"','YYYY-MM-DD')";
		}
	}

	private String getConditionRmaNo()
	{
		if (m8130.getRmaNo().equals(""))
		{
			return "";
		}
		else
		{
			return " AND d.rma_line_sys_id like '" + m8130.getRmaNo() + "%'";
		}
	}

	private String getConditionCustomerDefNo()
	{
		if (m8130.getCustomerDefNo().equals(""))
		{
			return "";
		}
		else
		{
			return " AND lower(d.customer_def_rma) LIKE '" +
				CharsetTranslator.signToAscii(m8130.getCustomerDefNo().toLowerCase()) +"%'";
		}
	}

  


 

 



	private String getConditionReceiveSerialNo()
	{
		if (m8130.getSysSerialNo().equals(""))
		{
			return "";
		}
		else
		{
			return " AND lower(r.sn) like '" +CharsetTranslator.signToAscii(m8130.getSysSerialNo().toLowerCase()) +"%'";
		}
	}

	private String getRmaLive()
	{
		if (m8130.getRmaLive() == null || m8130.getRmaLive().equals(""))
		{
			return " ";
		}
		else
		{
			return " and d.rma_live = '" + m8130.getRmaLive() + "'";
		}
	}

	private String getCustomerSN()
	{
		if (m8130.getCustomerSN() == null || m8130.getCustomerSN().equals(""))
		{
			return " ";
		}
		else
		{
			return " and upper(d.CUSTOMER_SN) = '" + m8130.getCustomerSN().trim().toUpperCase() + "' ";
		}
	}

//******************* end **********************
}
