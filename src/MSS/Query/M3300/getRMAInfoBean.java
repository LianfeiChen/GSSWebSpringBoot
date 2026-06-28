package MSS.Query.M3300;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import com.mitac.db.DBBean;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.ListTool;
import com.mitac.utils.NullTranslator;

/* <p>Title:W2100 Register RMA </p>
 * <p>Description: W2100 Web RMA Apply</p>
 * <p>Copyright: Copyright (c) 2004-9-21</p>
 * <p>Company: </p>
 * @author Kelvin
 * @version 1.0
 * 餈葵Bean�銝箔��Model������
 */
public class getRMAInfoBean  
{

    private String rma_batch_sys_id = "";

    public getRMAInfoBean()
    {
    }

    public void setRmaBatchSysId(String rma_batch_sys_id)
    {
        this.rma_batch_sys_id = rma_batch_sys_id;
    }


    public getRMAInfoBean(String rma_batch_sys_id)
    {
        this.rma_batch_sys_id = rma_batch_sys_id;
    }

    public Hashtable<String,Object>[] getRMAInfo() throws SQLException
    {
        DBBean db = DBBean.createInstance();
        db.getConnection();
        Hashtable<String,Object>[] results = getRMAInfo(db);
        db.closeConnection();
        return results;
    }

    public Hashtable<String,Object>[] getRMAInfoUtil() throws SQLException
    {
        DBBean db = DBBean.createInstance();
        db.getConnection();
        Hashtable<String,Object>[] results = getRMAInfoUtil(db);
        db.closeConnection();
        return results;
    }

    public Hashtable<String,Object>[] getRMAInfo(DBBean db) throws SQLException
    {
        String stringBuffer = "select m.*,d.*,s.*,o.org_eng_name,to_char(sysdate,'yyyy-mm-dd') now_date,D.REMARK  IVAN," +
                "to_char(sysdate+30,'yyyy-mm-dd') last_date " +
                "from rma_main m,RMA_DETAIL d,rma_sym_info s,organization o " +
                "where m.rma_batch_sys_id=d.rma_batch_sys_id and d.rma_Line_sys_id=s.rma_Line_sys_id " +
                " and m.rma_batch_sys_id='" + rma_batch_sys_id + "' and o.org_id=m.CUSTOMER_SYS_ID  ";
        return ListTool.convertList2Array(db.getQuery(stringBuffer,null));
    }

    public Hashtable<String,Object>[] getRMAInfoUtil(DBBean db) throws SQLException
    {
        String stringBuffer = "select MSS_UTIL.CODE2NAME(d.CATEGORY_SYS_ID,'CATEGORY')mitac_category,decode(APPROVE_IOW,'0','IW','1','OOW','2','CID','3','Check by Arrival','4','DOA')APPROVEIOW," +
                "MSS_UTIL.CODE2NAME(d.MODEL_SYS_ID,'MODEL')mitac_model,decode(d.return_by, '1', 'System', '2', 'KC','3', 'MB') returnby,d.remark win_comment,to_char(m.apply_date,'yyyy-mm') app_date," +
                "MSS_UTIL.CODE2NAME(d.PART_SYS_ID,'PARTNUMBER')mitac_pn,(org.CONTACT_FIRNAME||' '||org.CONTACT_SURNAME)account_name," +
                " m.*,d.*,s.*,o.org_eng_name,o.ORG_MAIL,to_char(sysdate,'mm/dd/yyyy') now_date,to_char(sysdate+30,'mm/dd/yyyy') last_date " +
                "from rma_main m,RMA_DETAIL d,rma_sym_info s,organization o ,org_address org  " +
                "where m.rma_batch_sys_id=d.rma_batch_sys_id and d.rma_Line_sys_id=s.rma_Line_sys_id " +
                " and m.rma_batch_sys_id='" + rma_batch_sys_id + "' and o.org_id=m.CUSTOMER_SYS_ID and d.SHIPTO_SYS_ID=org.ADDR_SYS_ID ";

        return ListTool.convertList2Array(db.getQuery(stringBuffer,null));
    }

    public Hashtable<String,Object>[] getRMAInfoUtil(DBBean db, String dateformat) throws SQLException
    {
        String stringBuffer = "select MSS_UTIL.CODE2NAME(d.CATEGORY_SYS_ID,'CATEGORY')mitac_category,decode(APPROVE_IOW,'0','IW(In Warranty)','1','OOW(Out of Warranty)','2','CID(Customer Induce Damage)','3','Check by Arrival','4','DOA(Dead on Arrive)')APPROVEIOW," +
                "MSS_UTIL.CODE2NAME(d.MODEL_SYS_ID,'MODEL')mitac_model,decode(d.return_by, '1', 'System', '2', 'KC','3', 'MB') returnby,d.remark win_comment,to_char(m.apply_date,'yyyy-mm') app_date," +
                "MSS_UTIL.CODE2NAME(d.PART_SYS_ID,'PARTNUMBER')mitac_pn,(org.CONTACT_FIRNAME||' '||org.CONTACT_SURNAME)account_name,org.COUNTRY COUNTRYNAME, " +
                " m.*,d.*,s.*,o.org_eng_name,o.ORG_MAIL,to_char(sysdate,'" + dateformat + "') now_date,to_char(sysdate+30,'" + dateformat + "') last_date " +
                "from rma_main m,RMA_DETAIL d,rma_sym_info s,organization o ,org_address org  " +
                "where m.rma_batch_sys_id=d.rma_batch_sys_id and d.rma_Line_sys_id=s.rma_Line_sys_id " +
                " and m.rma_batch_sys_id='" + rma_batch_sys_id + "' and o.org_id=m.CUSTOMER_SYS_ID and d.SHIPTO_SYS_ID=org.ADDR_SYS_ID ";

        return ListTool.convertList2Array(db.getQuery(stringBuffer,null));
    }

    public Hashtable<String,Object>[] getRMAInfoUtil(DBBean db, String dateformat, String sLang) throws SQLException
    {
        String sql = " SELECT mss_util.translate_category(d.category_sys_id,'CATEGORY','" + sLang + "') mitac_category,RETURN_TO_TPM_ADDRESS_ID,"
            + "        mss_util.translate_selecttype('Warranty', approve_iow,'" + sLang + "') approveiow,"
            + "        mss_util.code2name (d.model_sys_id, 'MODEL') mitac_model,"
            + "        mss_util.translate_selecttype('GENERAL_CATEGORY',d.return_by,'" + sLang + "') returnby,"
            + "        d.remark win_comment, TO_CHAR (m.apply_date, 'yyyy-mm') app_date,"
            + "        mss_util.code2name (d.part_sys_id, 'PARTNUMBER') mitac_pn,"
            + "        (org.contact_firname || ' ' || org.contact_surname) account_name, mss_util.get_forwarder(m.depot_sys_id) tpm_name, "
            + "        org.country countryname, m.*, d.*, s.*, "
            + "       mss_util.get_codename('RMA_SYMPTOM',s.SYMPTOM_CODE) || nvl2(s.second_symptom_code,', '|| mss_util.get_codename('RMA_SYMPTOM',s.second_symptom_code),'')SYMPTOM_CODE_1,"
            + "    o.org_eng_name, o.org_mail,"
            + "        TO_CHAR (SYSDATE, '" + dateformat + "') now_date,"
            + "        TO_CHAR (SYSDATE + 30, '" + dateformat + "') last_date,decode(ISUrgent,'1','URGENT','') IS_Urgent,"
        	+ "	to_char(d.leg1_appoint_time,'"+dateformat+" hh24:mi') ||'-'|| to_char(d.leg1_appoint_time+2/24,'hh24:mi') LEG1_APPOINT_TIME_SLOT"
            + "   FROM rma_main m,"
            + "        rma_detail d,"
            + "        rma_sym_info s,"
            + "        ORGANIZATION o,"
            + "        org_address org"
            + "  WHERE m.rma_batch_sys_id = d.rma_batch_sys_id"
            + "    AND d.rma_line_sys_id = s.rma_line_sys_id"
            + "    AND m.rma_batch_sys_id = '" + rma_batch_sys_id + "'"
            + "    AND o.org_id = m.customer_sys_id"
            + "    AND d.shipto_sys_id = org.addr_sys_id";
        return ListTool.convertList2Array(db.getQuery(sql,null));
    }





    public Hashtable<String,Object>[] getItemHash(String rma_line_sys_id, DBBean db, String sLang) throws SQLException
    {//get accessory list by lang
        String sql = " SELECT DECODE (rma_kc.kc_pn,"
            + "                'other', rma_kc.kc_desc,"
            + "                mss_util.translate_category (d.select_sys_id, 'SELECT', '" + sLang + "')"
            + "               ) PART "
            + "   FROM rma_kc_info rma_kc,"
            + "        (SELECT *"
            + "           FROM select_type_detail"
            + "          WHERE status = '1' AND type_id IN (SELECT type_id"
            + "                                               FROM select_type"
            + "                                              WHERE type_code = 'accessory')) d"
            + "  WHERE d.select_id = rma_kc.kc_pn AND rma_kc.rma_line_sys_id = '" + rma_line_sys_id + "'";
        return ListTool.convertList2Array(db.getQuery(sql,null));
    }


    public Hashtable<String,Object>[] getM3343ApproveInfoByLang(DBBean db, String sLang) throws SQLException
    {
        String szSQL = " select mss_util.translate_category(rd.category_sys_id,'CATEGORY','" + sLang + "') GETAC_category, rm.RMA_BATCH_SYS_ID, rm.CUSTOMER_TRACK_NUM, to_char(rm.APPLY_DATE,'dd/mm/yyyy') APPLYDATE,rm.DEPOT_SYS_ID,rm.CUSTOMER_SYS_ID,o.org_eng_name,\r\n"
            + " mss_util.translate_selecttype('GENERAL_CATEGORY',rd.return_by,'" + sLang + "')  return_by,rd.CUSTOMER_MODEL,rd.CUSTOMER_PN,rd.CUSTOMER_SN,\r\n"
            + "  mss_util.code2name(rd.MODEL_SYS_ID ,'model') mitacmodel, mss_util.code2name(rd.PART_SYS_ID,'partnumber') mitacpn,\r\n"
            + " rd.SERIAL_NUMBER, rd.system_sn, mss_util.get_codename('Warranty',rd.apply_iow) applyiow,rd.remark,\r\n"
            + " toa.ADDRL1 TADDRL1,toa.ADDRL2 TADDRL2, toa.CITY TCITY,toa.COUNTY TCOUNTY,toa.COUNTRY TCOUNTRY,\r\n"
            + " toa.POSTCODE TPOSTCODE,toa.TELEPHONE TTELEPHONE,toa.CONTACT_FIRNAME TCONTACT_FIRNAME,\r\n"
            + " rs.SYMPTOM_DESC, coa.*\r\n"
            + " from rma_main rm,RMA_DETAIL rd,rma_sym_info rs,organization o , org_address coa, org_address toa\r\n"
            + " where rm.rma_batch_sys_id=rd.rma_batch_sys_id\r\n"
            + " and rd.rma_Line_sys_id=rs.rma_Line_sys_id (+)\r\n"
            + " and o.org_id(+)=rm.CUSTOMER_SYS_ID  \r\n"
            + " and rd.SHIPTO_SYS_ID = coa.ADDR_SYS_ID(+)\r\n"
            + " and toa.ORG_ID(+)=rm.depot_sys_id and toa.ADDR_TYPE='1'\r\n"
            + " and rm.rma_batch_sys_id='" + rma_batch_sys_id + "' ";

        return ListTool.convertList2Array(db.getQuery(szSQL,null));
    }

    public Hashtable<String,Object>[] getM3343ApproveInfo(DBBean db, String rma_line_sys_id) throws SQLException
    {
        String szSQL = " select rm.RMA_BATCH_SYS_ID, rm.CUSTOMER_TRACK_NUM, to_char(rm.APPLY_DATE,'dd/mm/yyyy') APPLYDATE,rm.DEPOT_SYS_ID,rm.CUSTOMER_SYS_ID,o.org_eng_name,\r\n"
            + " decode(rd.return_by, '1', 'System', '2', 'KC','3', 'MB') return_by,rd.CUSTOMER_MODEL,rd.CUSTOMER_PN,rd.CUSTOMER_SN,\r\n"
            + "  mss_util.code2name(rd.MODEL_SYS_ID ,'model') mitacmodel, mss_util.code2name(rd.PART_SYS_ID,'partnumber') mitacpn,\r\n"
            + " rd.SERIAL_NUMBER, rd.system_sn, mss_util.get_codename('Warranty',rd.apply_iow) applyiow,rd.remark,\r\n"
            + " toa.ADDRL1 TADDRL1,toa.ADDRL2 TADDRL2, toa.CITY TCITY,toa.COUNTY TCOUNTY,toa.COUNTRY TCOUNTRY,\r\n"
            + " toa.POSTCODE TPOSTCODE,toa.TELEPHONE TTELEPHONE,toa.CONTACT_FIRNAME TCONTACT_FIRNAME,\r\n"
            + " rs.SYMPTOM_DESC, coa.*\r\n"
            + " from rma_main rm,RMA_DETAIL rd,rma_sym_info rs,organization o , org_address coa, org_address toa\r\n"
            + " where rm.rma_batch_sys_id=rd.rma_batch_sys_id\r\n"
            + " and rd.rma_Line_sys_id=rs.rma_Line_sys_id (+)\r\n"
            + " and o.org_id(+)=rm.CUSTOMER_SYS_ID  \r\n"
            + " and rd.SHIPTO_SYS_ID = coa.ADDR_SYS_ID(+)\r\n"
            + " and toa.ORG_ID(+)=rm.depot_sys_id and toa.ADDR_TYPE='1'\r\n"
            + " and rd.rma_line_sys_id='" + rma_line_sys_id + "' ";

        return ListTool.convertList2Array(db.getQuery(szSQL,null));
    }

    public Hashtable<String,Object>  getTPMInfo(DBBean db, String comId) throws Exception
    {
        String sql = "select * from organization o, org_address o_a where o.org_id = '" + comId + "' and o.org_id = o_a.org_id and PRIMARY_FLAG='Y' and addr_type='1'";
        Hashtable<String,Object>[] vResult = ListTool.convertList2Array(db.getQuery(sql,null));
        if (vResult != null)
            return vResult[0];
        else
            return null;
    }

    public Hashtable<String,Object>  getTPMInfo(DBBean db, String comId, String sLang) throws SQLException
    {
        String sql = "select mss_util.translate_category(country,'AREA','" + sLang + "') country ,o.*,o_a.*  from organization o, org_address o_a where o.org_id = '" + comId + "' and o.org_id = o_a.org_id and PRIMARY_FLAG='Y' and addr_type='1'";
        Hashtable<String,Object>[] vResult = ListTool.convertList2Array(db.getQuery(sql,null));
        if (vResult != null)
            return vResult[0];
        else
            return null;
    }

    public Hashtable<String,Object>  getReturnToTpmAddress(DBBean db, String addrSysId, String sLang) throws SQLException
    {
        String sql = "select mss_util.translate_category(country,'AREA','" + sLang + "') country ,o.*,o_a.*  from organization o, org_address o_a where o_a.addr_sys_id = '" + addrSysId + "' and o.org_id = o_a.org_id ";
        Hashtable<String,Object>[] vResult = ListTool.convertList2Array(db.getQuery(sql,null));
        if (vResult != null)
            return vResult[0];
        else
            return null;
    }

    public void updateReturnToAddress(DBBean db, String comId, String sLang,String rmaBatchSysId) throws SQLException
    {
    	if(StringUtils.isNotEmpty(comId)){
    		Map <String,Object> params = new HashMap<>();
    		params.put("RMA_BATCH_SYS_ID", rmaBatchSysId);
    		// get ship to address id.
			String sql = " SELECT SHIPTO_SYS_ID FROM RMA_DETAIL WHERE RMA_BATCH_SYS_ID = :RMA_BATCH_SYS_ID ";
			String shipToAddressId = NullTranslator.avoidNull(db.queryColumnOfFirstRecord(sql, params, "SHIPTO_SYS_ID"));
    		if(StringUtils.isNotEmpty(shipToAddressId)){
    	        Hashtable<String, Object> vResult = getTPMInfo(db, comId, sLang);
    	        // Get the country in the ship to address information.
    	        params = JavaLangUtil.buildMap("ADDR_SYS_ID", shipToAddressId);
    	        sql = " SELECT COUNTRY FROM org_address oa,organization o where addr_sys_id = :ADDR_SYS_ID and o.org_id = oa.org_id ";
    	        String shipToAddressCountry = NullTranslator.avoidNull(db.queryColumnOfFirstRecord(sql, params,"COUNTRY"));
    	        // Get the country in the tpm address information.
    	        params = JavaLangUtil.buildMap("ORG_ID", comId);
    	        sql = " select country_sys_id FROM organization where org_id = :ORG_ID ";
    	        String tpmCountry = NullTranslator.avoidNull(db.queryColumnOfFirstRecord(sql, params,"COUNTRY_SYS_ID"));
    	        // Check whether the countries in the above two addresses are consistent.
    	        if(!shipToAddressCountry.equalsIgnoreCase(tpmCountry)){
    	        	// If 'org_international_ship_address' is maintained, use it.
    	        	// else use 'TPM_SHIP_TO_ADDRESS'.
        	        params.put("LANG", sLang);
    	        	sql = "select mss_util.translate_category(country,'AREA',:LANG) country ,o.*,o_a.*  from organization o, org_address o_a"
    	        			+ " where o.org_id = :ORG_ID and o.org_id = o_a.org_id and addr_type='0'";
    				List<Map<String, Object>> internationalAddressList = db.getQueryByNamedParam(sql, params);
    				if (CollectionUtils.isNotEmpty(internationalAddressList)) {
    					updateReturnToAddress(db, rmaBatchSysId,
    							NullTranslator.avoidNull(internationalAddressList.get(0).get("ADDR_SYS_ID")));
    				} else {
    					if (vResult != null) {
    						updateReturnToAddress(db, rmaBatchSysId, NullTranslator.avoidNull(vResult.get("ADDR_SYS_ID")));
    					}
    				}
    	        }
    		}
    	}
    }
    
    private void updateReturnToAddress(DBBean db, String rmaBaychSysId,String tpmShiptoAddr) throws SQLException{
    	String sql = " UPDATE RMA_DETAIL SET RETURN_TO_TPM_ADDRESS_ID= :INTERNATIONAL_SHIP_ID WHERE RMA_BATCH_SYS_ID = :RMA_BATCH_SYS_ID ";
    	Map <String,Object> params = JavaLangUtil.buildMap("RMA_BATCH_SYS_ID",rmaBaychSysId,"INTERNATIONAL_SHIP_ID",tpmShiptoAddr);
    	db.executeDMLByNamedParam(sql, params);
    }

    public Hashtable<String,Object>  getAddressByAddrID(DBBean db, String addressID) throws SQLException
    {
        String sql = " select * from  ORG_address where addr_sys_id   = '" + addressID + "'";
        Hashtable<String,Object>[] vResult = ListTool.convertList2Array(db.getQuery(sql,null));
        if (vResult != null)
            return vResult[0];
        else
            return null;
    }
}
