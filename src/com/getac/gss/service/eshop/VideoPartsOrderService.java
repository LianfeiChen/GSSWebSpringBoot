package com.getac.gss.service.eshop;

import MSS.Query.RMAApplyBean;
import com.getac.gss.constants.RmaStatus;
import com.getac.gss.web.m3000.m3200.M3260CreateVideoPartsOrderActionForm;
import com.mitac.db.DBBean;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.ListTool;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.struts.util.LabelValueBean;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class VideoPartsOrderService {
    private final DBBean hDao;
    /**
     * get vedio parts list
     */
    public VideoPartsOrderService(DBBean db){
        hDao = db;
    }
    public List<Map<String, Object>> getVideoPartsList(String comId, String pn) throws SQLException {
        String sql = "SELECT ws.stk_qty qty,   "
                + " ws.com_part_sys_id pn_sys_id,   "
                + " cp.com_part_id pn,   "
                + " cp.com_part_desc pn_desc,   "
                + " mss_util.code2name(ws.com_part_sys_id, 'part2cate') category,  "
                + " cp.pm_part_category_sys_id category_id   "
                + " FROM wh_stock ws, sic , com_part cp  "
                + " WHERE ws.sic = sic.sic   "
                + " AND sic.tpm_sys_id = :comId   "
                + " and ws.com_part_sys_id=cp.com_part_sys_id  "
                + " AND sic.sic_property = '1'" +
                " AND ws.stk_qty>0 " ;
        Map<String, Object> params = JavaLangUtil.buildMap("comId", comId);
        if(!StringUtils.isEmpty(pn)){
            sql += " AND ws.com_part_sys_id = mss_util.name2code(:PN, 'partnumber')";
            params.put("PN", pn);
        }
        //TODO: debug
//        sql +=" AND ROWNUM<=100";
        List<Map<String, Object>> list = hDao.getQueryByNamedParam(sql, params);

        if(CollectionUtils.isNotEmpty(list)){
            return list;
        }
        return null;
    }

    /**
     * Gets the list of orders that have been created by rma_batch_sys_id.
     */
    
    public List<Map<String, Object>> getOrderList(String rmaBatchSysId) throws SQLException {
        String sql = "SELECT mss_util.code2name(part_sys_id,'partnumber') PN, "
                + " mss_util.code2name(part_sys_id,'partname')  PN_SPEC, "
                + " apply_qty QTY, "
                + " mss_util.code2name(part_sys_id, 'part2cate') category "
                + " FROM rma_detail rd, rma_main rm "
                + " where rd.rma_batch_sys_id = rm.rma_batch_sys_id "
                + " and rm.rma_batch_sys_id = :RMA_BATCH_ID ";
        Map<String, Object> params = JavaLangUtil.buildMap("RMA_BATCH_ID", rmaBatchSysId);
        return hDao.getQueryByNamedParam(sql, params);
    }

    /**
     * update rma_main/rma_detail by rma_batch_sys_id
     */
    
    public void updateRma(String rmaId, String com_sys_id, String empSysId) throws SQLException {
        Map<String, Object> params;
        String sqlModifyRmaDetail = "update rma_detail "
                + " 				set approve_date=sysdate, "
                + "					rma_status=:NEW_STATUS, "
                + "					appr_status=:NEW_STATUS "
                + "				where approve_date is null and rma_live='1' "
                + "				AND rma_batch_sys_id   =:RMA_BATCH_SYS_ID ";
        params = JavaLangUtil.buildMap("RMA_BATCH_SYS_ID", rmaId,
                "NEW_STATUS", RmaStatus.RMA_APPROVED.toString());
        hDao.executeDMLByNamedParam(sqlModifyRmaDetail, params);
        String sqlModifyRmaMain = "update rma_main set depot_sys_id=:DEPOT_SYS_ID,"
                + " 					AUTHORIZE_ORDER_BY=:AUTH_BY , "
                + "						AUTHORIZE_ORDER_DATE=current_date "
                + "					where rma_batch_sys_id=:RMA_BATCH_ID ";
        params = JavaLangUtil.buildMap("RMA_BATCH_ID", rmaId,
                "AUTH_BY",empSysId,
                "DEPOT_SYS_ID",com_sys_id );
        hDao.executeDMLByNamedParam(sqlModifyRmaMain, params);
    }

    /**
     * get BillTo Address Id By Rma
     */
    
    public String getBillToAddressIdByRma(String rmaId) throws SQLException {
        String sql = "SELECT shipto_sys_id FROM rma_detail where rma_batch_sys_id = :RMA_BATCH_SYS_ID ";
        Map<String, Object> params = JavaLangUtil.buildMap("RMA_BATCH_SYS_ID", rmaId);
        List <Map<String,Object>> list = hDao.getQueryByNamedParam(sql, params);
        return list.get(0).get("shipto_sys_id").toString();
    }
    public String createPartsOrder(String shipAddressId, M3260CreateVideoPartsOrderActionForm form, String billAddressId, String rmaNoPrefix, List<Map<String, Object>> orderItemList,
                                   String customerOrgId, String tpmId, String emp_sys_id ) throws MSSException, SQLException {
        //check validity of form
        if(CollectionUtils.isEmpty(orderItemList)){
            throw new MSSException("No item ordered!");
        }

        String sql ;
        // get bill to sys id
        RMAApplyBean applyBean = new RMAApplyBean();
        if (StringUtils.isEmpty(billAddressId)) {
            billAddressId = NullTranslator.avoidNull(applyBean.getDefaultAddressByCustomerId(hDao, customerOrgId, "2"));
        }

        String shipping_address_id = NullTranslator.avoidNull(shipAddressId);
        // create address
        if (shipping_address_id.equals("")) {
            //create shipping address
            shipping_address_id = hDao.getSequence("ADDR", "addr_sys_id", 10);
            sql = "insert into ORG_address(addr_sys_id,org_id,addr_type,addrl1,ADDRL2,telephone,"
                    + "cell_phone,fax,e_mail,contact_firname,contact_surname,"
                    + "	city,state,country,location_name,POSTCODE,COMPANY_NAME) "
                    + "values(:ADDR_SYS_ID,:CUSTOMER_SYS_ID,'3',:ADDRESS1,:ADDRESS2,:TEL,'',:CELL_PHONE,"
                    + " :EMAIL,:CONTACT_NAME,null,:CITY,:STATE,:COUNTRY,substr(:CITY,1,50),:POSTCODE,:COMPANY_NAME)";

            String phone = NullTranslator.avoidNull(form.getPhone());
            String contactName = NullTranslator.avoidNull(form.getContactName() );
            String address1 = NullTranslator.avoidNull(form.getAddress1());
            String address2 = NullTranslator.avoidNull(form.getAddress2());
            String city = NullTranslator.avoidNull(form.getCity());
            String state = NullTranslator.avoidNull(form.getState());
            String zip = NullTranslator.avoidNull(form.getPostalcode());
            String companyName = NullTranslator.avoidNull(form.getCompanyName());
            String email = NullTranslator.avoidNull(form.getEmail());
            String country = NullTranslator.avoidNull(form.getCountry());

            Map<String, Object> params = JavaLangUtil.buildMap("ADDR_SYS_ID",shipping_address_id,
                    "CUSTOMER_SYS_ID",customerOrgId,
                    "ADDRESS1",address1,
                    "ADDRESS2",address2,
                    "TEL",phone,
                    "CELL_PHONE",phone,
                    "EMAIL",email,
                    "CONTACT_NAME",contactName,
                    "CITY",city,
                    "STATE",state,
                    "COUNTRY",country,
                    "POSTCODE",zip,
                    "COMPANY_NAME",companyName
            );
            hDao.executeDMLByNamedParam(sql, params);
        }

        final String SELF_MAINTAIN_PARTS_ORDER_ID="9";
        final String RMA_APPROVED =  "1";
        final String RMA_REGISTERED = "0";
        String SERVICE_TYPE = "RTB";
        String strReturnBy = "C";
//        String rmaNoPrefix=rmaPrefix;//"P";//parts order
        String rma_batch_sys_id = applyBean.getRmaSeq(hDao, strReturnBy,rmaNoPrefix);

        // create rma_main record
        sql = "INSERT INTO rma_main (rma_batch_sys_id,customer_sys_id, "
                + "apply_date,APP_STATUS,TOTAL_QTY,DEPOT_SYS_ID,info_source,bat_id_non, RMA_APPLY_BY "
                + ") VALUES (:RMA_BATCH_SYS_ID,:CUSTOMER_SYS_ID, sysdate,'1',1,:TPM_ID,'2','1',:APPLY_BY)";
        Map<String, Object> params = JavaLangUtil.buildMap("RMA_BATCH_SYS_ID",rma_batch_sys_id,
                "CUSTOMER_SYS_ID",customerOrgId,
                "APPLY_BY",NullTranslator.avoidNull(emp_sys_id) ,
                "TPM_ID",NullTranslator.avoidNull(tpmId)
        );
        hDao.executeDMLByNamedParam(sql, params);

        // add in rma_detail
        String apprStatus = "0";
        String rmaStatus = RMA_REGISTERED;
        String apprDate ="null";
        if(StringUtils.isNotEmpty(tpmId)) {
            rmaStatus = RMA_APPROVED;
            apprDate ="sysdate";
        }

        String rmagroup = "2";// KC
        String warranty ="0";//always in warranty for self maintain order
        String bu = "IBU";
        for(int item=0;item<orderItemList.size();item++)
        {

            String model = NullTranslator.avoidNull(orderItemList.get(item).get("COM_MODEL_ID"));
            String category = NullTranslator.avoidNull(orderItemList.get(item).get("CATEGORY_ID"));
            // get part number
            String pnSysId =NullTranslator.avoidNull(orderItemList.get(item).get("COM_PART_SYS_ID"));
            String pn =NullTranslator.avoidNull(orderItemList.get(item).get("PN"));
//            String pnDesc =NullTranslator.avoidNull(orderItemList.get(item).get("PN_DESC"));
            String qty =NullTranslator.avoidNull(orderItemList.get(item).get("QTY"));
            // get sn
            String sn = NullTranslator.avoidNull(orderItemList.get(item).get("SN")).toUpperCase();
            String sfPartId =NullTranslator.avoidNull(orderItemList.get(item).get("SELF_MAINTAIN_PART_ID"));
            String needReturnFlag =NullTranslator.avoidNull(orderItemList.get(item).get("NEED_RETURN_FLAG"));

            sql  = "INSERT INTO RMA_DETAIL ( APPR_REQ_TYPE,RMA_LINE_SYS_ID,RMA_BATCH_SYS_ID,CATEGORY_SYS_ID,"
                    + "MODEL_SYS_ID, PART_SYS_ID, SERIAL_NUMBER,  REMARK,DEALER_NAME, RMA_STATUS, "
                    + "APPR_STATUS,req_type,billto_sys_id,shipto_sys_id,RMA_LIVE, CUSTOMER_DEF_RMA,"
                    + " CUSTOMER_PN,CUSTOMER_PART_DESC,APPLY_QTY,CUSTOMER_SN,APPLY_IOW, APPROVE_IOW,CUSTOMER_CATEGORY,CUSTOMER_MODEL,RETURN_BY,BU,"
                    + " system_sn,WINDOWS_LOGIN_ID,WINDOWS_LOGIN_PW,APPROVE_DATE,isUrgent, "
                    + " PICKUP_ADDRESS_ID, NEC_SERVICE_TYPE,RE_IMAGE , SELF_MAINTAIN_PART_ID, NEED_RETURN_FLAG)"
                    + " VALUES (:REQ_TYPE,:RMA_LINE_ID,:RMA_BATCH_ID,:CATEGORY_ID,"
                    + " :MODEL_ID,:PN_SYS_ID,:SN, '',mss_util.get_forwarder(:CUSTOMER_ORG_ID), :RMA_STATUS,"
                    + " :APPR_STATUS,:REQ_TYPE,:BILL_ADDR_ID,:SHIP_ADDR_ID, '1',null,"
                    + "	:PN,null,:APPLY_QTY,null,:IOW,:IOW, null,null,:RMA_GROUP,:BU,"
                    + "	:SN,null,null, "+apprDate+", '',"
                    + "	null, :SERVICE_TYPE,null,:SELF_MAINTAIN_PART_ID,:NEED_RETURN_FLAG)";

            params = JavaLangUtil.buildMap(
                    "APPR_STATUS",apprStatus,
                    "BILL_ADDR_ID",billAddressId,
                    "BU",bu,
                    "CATEGORY_ID",category,
                    "CUSTOMER_ORG_ID",customerOrgId,
                    "IOW",warranty,
                    "MODEL_ID",model,
                    "PN_SYS_ID",pnSysId,
                    "REQ_TYPE", SELF_MAINTAIN_PARTS_ORDER_ID,
                    "RMA_GROUP",rmagroup,
                    "RMA_BATCH_ID",rma_batch_sys_id,
                    "RMA_LINE_ID", rma_batch_sys_id+"-"+(item+1),
                    "RMA_STATUS",rmaStatus,
                    "PN",pn,
                    //"CUSTOMER_PART_DESC",pnDesc,
                    "APPLY_QTY",qty,
                    "SERVICE_TYPE",SERVICE_TYPE,
                    "SHIP_ADDR_ID",shipping_address_id,
                    "SN",sn ,
                    "SELF_MAINTAIN_PART_ID", sfPartId,
                    "NEED_RETURN_FLAG", needReturnFlag
            );

            hDao.executeDMLByNamedParam(sql, params);
            // add in rma_sym_info, no symptom

            // add KC config info, no kc

        }
        return rma_batch_sys_id;
    }

    // get supply list by their org_ids
    public List<LabelValueBean> getSupplySiteList(String[] aTpmId) throws SQLException {
        String sql = "SELECT   org_id, org_eng_name " +
                "FROM     organization " +
                "WHERE    org_id IN ('"+StringUtils.join(aTpmId,"','")+"') " +
                "ORDER BY 1 ";
        List<Map<String, Object>> list = hDao.getQueryByNamedParam(sql, null);
        return ListTool.convert2LabelValueList(list,"ORG_ENG_NAME", "ORG_ID",false);
    }


}
