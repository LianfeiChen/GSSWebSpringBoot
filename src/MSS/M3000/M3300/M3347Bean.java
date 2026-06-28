package MSS.M3000.M3300;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;

import com.getac.gss.constants.ServiceType;
import com.getac.gss.service.utils.SelectTypeUtil;
import com.ups.service.pickup.UPSPickupRESTResponse;
import com.ups.service.pickup.UPSRestAPI;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.apache.struts.util.LabelValueBean;

import com.dhl.da.elpprocess.TypeElpProcessResponse;
import com.dhl.service.DHLELPService;
import com.mitac.db.DBBean;
import com.mitac.mail.DownPage;
import com.mitac.utils.Calendar;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.ListTool;
import com.mitac.utils.MSSException;
import static com.mitac.utils.NullTranslator.avoidNull;
import com.mitac.utils.Translator;
import com.mitac.utils.WebUtil;
import com.ups.service.pickup.UPSCollectService;

import MSS.Query.InitFormUtilBean;
import MSS.Query.RMAApplyBean;
import MSS.Query.UnitWarrantyInfoBean;
import MSS.Query.selListBean;
import MSS.Query.M3300.getShippingaddressBean;

/**
 * Title:
 * Description:
 * Copyright: Copyright (c) 2004
 * Company:
 *
 * @author not attributable
 * @version 1.0
 */
public class M3347Bean {
	//rma status
    final String WAITING_FOR_CAR_CONFIRMATION = "82";
    final String WAITING_FOR_BANK_TRANSFER_CONFIRMATION = "89";
    final String RMA_APPROVED = "1";
    final String RMA_REGISTERED = "0";
    
    //service type
    public static final String REPAIR="1";
    public static final String SWAP="2";
    //public static final String SWAP_REPAIR="3";
    public static final String ADVANCE_EXCHANGE_REPAIR="4";
    public static final String ADVANCE_EXCHANGE_SWAP="5"; //this is used by FTC Quote and QSL
    //public static final String ADVANCE_EXCHANGE_RTV="6";
    public static final String LOAN_UNIT_SWAP_REPAIR="7";
    public static final String DOA_UPGRADE="8";
    public static final String SELF_MAINTAIN_PARTS_ORDER="9";
    
    DBBean oDB;
    M3347ActionForm form;
    //constructor of M3347Bean

    public M3347Bean(DBBean db) {
        oDB = db;
    }

    public M3347Bean(DBBean db, M3347ActionForm oform) {
        oDB = db;
        form = oform;
    }

    /**
     * get shipping address List by customer id
     *
     * @param com_id : customer ID
     * @return : shipping address list (with addr_type='1')
     * @throws SQLException sql exception sql exception
     */
    public List<LabelValueBean> getShipAddress(String com_id) throws SQLException {
        getShippingaddressBean ship = new getShippingaddressBean();
        ship.setAddressType("ship");
		Vector<Hashtable<String, Object>> hash = getShippingaddressBean.getShippingHash(com_id, oDB);
        return ListTool.convert2LabelValueList(hash, "LOCATION_NAME", "ADDR_SYS_ID", false);
    }



    /**
     * get a select type items by type name , using LabelAndValue as item
     *
     * @param typeName: type name like 'Product_Type'
     * @return : select type items list
     * @throws SQLException sql exception sql exception
     */
    public List<LabelValueBean> getSelectType(String typeName) throws SQLException {
        selListBean list = new selListBean();
        list.setListcode(typeName);
		Vector<Hashtable<String, Object>> hash = list.selectList(oDB);
        return ListTool.convert2LabelValueList(hash, "SELECT_NAME", "SELECT_ID", false);
    }

 

    /**
     * if duplicated RMA applied of an SN by a customer, return the old rma info
     *
     * @param db: DB
     * @param com_id: customer id
     * @param sn: unit serial number
     * @return : return old RMA info if exists, else null
     * @throws SQLException sql exception
     */
    public Vector<Hashtable<String, Object>> isDuplicatedRMAApply(DBBean db, String com_id, String sn) throws SQLException{
        return isDuplicatedRMAApply(db, com_id,sn, null);
    }
    public Vector<Hashtable<String, Object>> isDuplicatedRMAApply(DBBean db, String com_id, String sn, Boolean isSM) throws SQLException {
        String rmaTypeClause="";
        if(null!=isSM){
            if(isSM){
                // check SM requests only
                rmaTypeClause = " AND rd.req_type ='"+ ServiceType.SELF_MAINTAIN_PARTS_ORDER +"' ";
            }
            else {
                // check non-SM requests only
                rmaTypeClause = " AND rd.req_type !='"+ ServiceType.SELF_MAINTAIN_PARTS_ORDER +"' ";
            }
        }
        String [] aPendingStatus ={RMA_REGISTERED,RMA_APPROVED,WAITING_FOR_CAR_CONFIRMATION, WAITING_FOR_BANK_TRANSFER_CONFIRMATION};
        String sql = " SELECT rd.SERIAL_NUMBER, rd.RMA_LINE_SYS_ID "
                + "   FROM rma_main rm, rma_detail rd"
                + "  WHERE rm.rma_batch_sys_id = rd.rma_batch_sys_id "
                + "        AND rd.rma_live = '1' "
                + "        AND rd.rma_status in('" + StringUtils.join(aPendingStatus,"','") + "')"
                + "        AND upper(rm.customer_sys_id) = upper(?)"
                + rmaTypeClause
                + "        AND upper(rd.serial_number) = upper(?)";
        Object[] params = {
            com_id, sn
        };
        return db.getQuery(sql, params);

    }

    /**
     * create rma in DB
     *
     * @param form M3343ActionForm
     * @param comid String
     * @param emp_sys_id String
     * @param request HttpServletRequest
     * @return String: return the RMA LINE SYS ID if successful, esle return
     * null
     */
    public String applyRMA(M3347ActionForm form, String comid,
            String emp_sys_id, HttpServletRequest request, String tpm_id)
            throws SQLException {
        return applyRMA(form, comid, emp_sys_id, request, tpm_id, "", RMA_APPROVED);
    }

 
    /**
     * 
     * @param form
     * @param comid
     * @param emp_sys_id
     * @param request
     * @param tpm_id : for Self Maintainer, it is null
     * @param billing_address
     * @param rmaStatus : for self maintain parts order, it is '0'
     * @return return the RMA LINE SYS ID/or RMA_BATCH_SYS_ID if successful, else return null
     * @throws SQLException sql exception
     */
    public String applyRMA(M3347ActionForm form, String comid,
            String emp_sys_id, HttpServletRequest request, String tpm_id,
            String billing_address, String rmaStatus) throws SQLException {
        String phone = avoidNull(form.getPhone());
        String attention1 = avoidNull(form.getAttention1());
        String fax = avoidNull(form.getFax());
        String address = avoidNull(form.getAddress());
        String address2 = avoidNull(form.getAddress2());
        String city = avoidNull(form.getCity());
        String state = avoidNull(form.getState());
        String zip = avoidNull(form.getZip());
        String companyName = avoidNull(form.getCompanyName());
        String email = avoidNull(form.getEmail());
        String country = avoidNull(form.getCountry());
        String Customer_Code = avoidNull(form.getTracking_number());
        String rmagroup = avoidNull(form.getRma_group());
        String model = avoidNull(form.getModel());
        String category = avoidNull(form.getCategory());
        String windowsLoginId = avoidNull(form.getWindowsLoginId());
        String windowsLoginPw = avoidNull(form.getWindowsLoginPw());
        String customerComment = avoidNull(form.getComment());
        String  reImage=String.valueOf(form.getReImage());
        String  reBios=String.valueOf(form.getReBios());

        String sql;


        // get part number
        String partnumber = StringUtils.isEmpty(form.getPartnumber())?"":form.getPartnumber().trim().toUpperCase();

        // get sn
        String sn = avoidNull(form.getSerialnumber()).toUpperCase();
        String systemSn = avoidNull(form.getWholeSystemSn()).toUpperCase();
        if(systemSn.isEmpty())
        	systemSn = sn;
        String invoiceid =  avoidNull(form.getInvoice());
        String sym_description = Translator.signToAscii2(avoidNull(form.getDescription()));
        String symptom = avoidNull(form.getSymptom());
        String secondSymptom = avoidNull(form.getSecondSymptom());
        String[] returnitem =   form.getItem();
        String customerCategory =  avoidNull(form.getCustomerCategory());
        String customerModel =  avoidNull(form.getCustomerModel());
        String customerPN =  avoidNull(form.getCustomerPN());
        String customerSN = avoidNull(form.getCustomerSN()).toUpperCase();
        String warranty =  avoidNull(form.getWarranty());
        // warranty = warranty.equals("Y")?"0":"1";
        // String rma_type = "1";
        String itemOther =  avoidNull(form.getItemOther());
        String upgradeItems = avoidNull(form.getUpgradeIds());
        // end

        String bu = "";
        String userCategory = avoidNull(form.getUserCategory());
        if (userCategory.equals("R00029")) {
            bu = "PBU";
        } else if (userCategory.equals("R00035")) {
            bu = "IBU";
        }

        RMAApplyBean applyBean = new RMAApplyBean();
        // get customer org name
        String comname = new InitFormUtilBean().getTpmNameByCustomerId(oDB, comid);
        
        // get bill to sys id
        if (StringUtils.isEmpty(billing_address)) {

            if (emp_sys_id != null && !emp_sys_id.isEmpty()) {
                Map<String, Object> hash = applyBean.getDefaultAddress(oDB,emp_sys_id);
                if (hash != null) {
                    billing_address = hash.get("DEFAULT_BILL_ADDRESS_ID").toString();
                }
            }
            if (billing_address.isEmpty()) {
            	billing_address = avoidNull(applyBean.getDefaultAddressByCustomerId(oDB, comid, "2"));
            }
        }
      
        String shipping_address_id = avoidNull(form.getShipto_sys_id());

        // create address
        if (shipping_address_id.isEmpty()) {
            shipping_address_id = oDB.getSequence("ADDR", "addr_sys_id", 10);
            sql = "insert into ORG_address(addr_sys_id,org_id,addr_type,addrl1,ADDRL2,telephone,"
                    + "cell_phone,fax,e_mail,contact_firname,contact_surname,city,state,country,location_name,POSTCODE,COMPANY_NAME) "
                    + "values(?,?,'3',?,?,?,'',?,?,?,'',?,?,?,?,?,?)";

            String[] aParam1 = {
                shipping_address_id, comid, address, address2, phone, fax, email, attention1, city, state, country, attention1, zip, companyName
            };

            oDB.executeDML(sql, aParam1);
        }

        String SERVICE_TYPE = "RTB";
        String pickup_address_id = "";
        if ("YES".equals(form.getIsSelectedCarService())) {
            pickup_address_id = form.getPickup_address_sys_id();
            if (StringUtils.isEmpty(pickup_address_id)) {
            	if(StringUtils.isEmpty(form.getpCountry())) {
            		//no designated pickup address,use shipping address
            		pickup_address_id=shipping_address_id;
            	}
            	else {
	                String PICK_UP_ADDRESS_TYPE = "5";
	                pickup_address_id = oDB.getSequence("ADDR", "addr_sys_id", 10);
	                sql = "insert into ORG_address(addr_sys_id,org_id,addr_type,addrl1,ADDRL2,telephone,"
	                        + "cell_phone, e_mail,contact_firname,contact_surname,city,state,country,location_name,POSTCODE,COMPANY_NAME) "
	                        + "values(?,?,?,?,?,?,?,?,?,'',?,?,?,?,?,?)";
	
	                String[] aParam1 = {
	                    pickup_address_id, comid, PICK_UP_ADDRESS_TYPE, form.getpAddress(), form.getpAddress2(), form.getpPhone(),
	                    form.getpMobile(), form.getpEmail(), form.getpAttention1(), form.getpCity(), form.getpState(), form.getpCountry(),
	                    form.getpAttention1(), form.getpZip(), form.getpCompanyName()
	                };
	
	                oDB.executeDML(sql, aParam1);
            	}
            }
            SERVICE_TYPE = "CAR";
        }
        


        String strReturnBy;
        String req_type = REPAIR;
        switch (rmagroup) {
            case "1":
                strReturnBy = "A";
                break;
            case "2":
                strReturnBy = "C";
                req_type = SWAP;
                break;
            case "3":
                strReturnBy = "B";
                req_type = SWAP;
                break;
            default:
                rmagroup = "1";
                strReturnBy = "A";
                break;
        }
        //for AES
        String rmaNoPrefix="R";//Normal RMA
        if("AES".equals(form.getRmaType()))
        {
        	String aesLus=checkAESLUSWarranty(form.getSerialnumber(),oDB);
        	if("LUS".equals(aesLus))
        		req_type = LOAN_UNIT_SWAP_REPAIR;//Loan Unit Swap and Repair
        	else
        		req_type = ADVANCE_EXCHANGE_REPAIR;//Advanced Exchange and Repair
        }
        else if("DOA".equals(form.getRmaType()))
        {
        	req_type=DOA_UPGRADE; //DOA
        	rmaNoPrefix = "U";//for upgrade
        }
        else if("SELF_MAINTAIN".equals(form.getRmaType()))
        {
        	req_type = SELF_MAINTAIN_PARTS_ORDER;//self maintain part order
        	strReturnBy = "C";
        }
        else if("AES_SWAP".equals(form.getRmaType()))
        {
        	req_type = ADVANCE_EXCHANGE_SWAP;//advance exchange swap
        	strReturnBy ="A";// "A";
            HttpSession session = request.getSession();
            if("true".equals(avoidNull(session.getAttribute("isVideo")))) {
                strReturnBy ="";
                rmaNoPrefix = "V";//for veretos
            }
        }
        else if("VIDEO_SWAP".equals(form.getRmaType()))
        {
        	req_type = SWAP;// normal swap
        	strReturnBy ="";// "A";
        	rmaNoPrefix = "V";//for veretos
        }
        else if("VIDEO_REPAIR".equals(form.getRmaType()))
        {
        	req_type = REPAIR;//normal
        	strReturnBy ="";// "A";
            rmaNoPrefix = "V";//for veretos
        }
        String rma_batch_sys_id = new RMAApplyBean().getRmaSeq(oDB, strReturnBy,rmaNoPrefix);
        String isUrgent = "";
        if (form.getIsUrgent() != null && form.getIsUrgent().equals("1")) {
            isUrgent = form.getIsUrgent();
        }
        // create rma_main record
        sql = "INSERT INTO rma_main (rma_batch_sys_id,customer_sys_id,customer_track_num,"
                + "apply_date,APP_STATUS,TOTAL_QTY,DEPOT_SYS_ID,info_source,bat_id_non, RMA_APPLY_BY "
                + ") VALUES (?,?,?,sysdate,'1',1,?,'2','1',?)";
        String[] aParam1 = {
            rma_batch_sys_id, comid, Customer_Code, tpm_id, avoidNull(emp_sys_id)
        };
        oDB.executeDML(sql, aParam1);
        // add in rma_detail
        request.setAttribute("rmaid", rma_batch_sys_id);
        String apprStatus = "1";
        String approveDate = "null";
        String appointTime = "null";
        if (tpm_id.isEmpty())// no tmp site found, just Register RMA.
        {
            rmaStatus = RMA_REGISTERED;
            apprStatus="0";
           
        } else if (WAITING_FOR_CAR_CONFIRMATION.equals(rmaStatus)) {
            // do nothing
        } else {
        	 approveDate="sysdate";
        	 String strAppointDate=avoidNull(form.getAppointedLeg1DeliveryDate());
        	 String strAppointTime = avoidNull(form.getAppointedLeg1DeliveryTime());
        	 if(!strAppointDate.isEmpty() && !strAppointTime.isEmpty())
        	 {
        		 //add apoint time
        		 appointTime = "to_date('"+strAppointDate +" " + strAppointTime+"','dd-mm-yyyy hh24')";
        	 }
        }
        sql  = "INSERT INTO RMA_DETAIL ( APPR_REQ_TYPE,RMA_LINE_SYS_ID,RMA_BATCH_SYS_ID,CATEGORY_SYS_ID,"
            + "MODEL_SYS_ID, PART_SYS_ID, SERIAL_NUMBER,INVOICE#,  REMARK,DEALER_NAME, RMA_STATUS, "
            + "APPR_STATUS,req_type,billto_sys_id,shipto_sys_id,RMA_LIVE, CUSTOMER_DEF_RMA,"
            + " CUSTOMER_PN,CUSTOMER_SN,APPLY_IOW, APPROVE_IOW,CUSTOMER_CATEGORY,CUSTOMER_MODEL,RETURN_BY,BU,"
            + " system_sn,WINDOWS_LOGIN_ID,WINDOWS_LOGIN_PW,APPROVE_DATE,isUrgent, "
            + " PICKUP_ADDRESS_ID, NEC_SERVICE_TYPE,RE_IMAGE, LEG1_APPOINT_TIME, UPGRADE_ITEMS, re_driver, RE_BIOS)"
            + " VALUES (:REQ_TYPE,:RMA_NO,:RMA_NO,:CATEGORY_ID,"
            + " :MODEL_ID,mss_util.name2code(:PN,'PARTNUMBER'),:SN,:INVOICE,:CUSTOMER_REMARK,:CUSTOMER_NAME, :RMA_STATUS,"
            + " :APPR_STATUS,:REQ_TYPE,:BILL_ADDR_ID,:SHIP_ADDR_ID, '1', :CUSTOMER_REF,"
            + "	:CUSTOMER_PN,:CUSTOMER_SN,:IOW,:IOW, :CUSTOMER_CATEGORY,:CUSTOMER_MODEL,:RMA_GROUP,:BU,"
            + "	:SYSTEM_SN,:WINDOWS_LOG_ID,:WINDOWS_LOG_PWD, "+approveDate+", :ISURGENT,"
            + "	:PICKUP_ADDRESS, :SERVICE_TYPE, :REIMAGE, "+appointTime+", :UPGRADE_ITEMS, :RE_DRIVER, :RE_BIOS)";
        
		Map<String,Object> params = JavaLangUtil.buildMap(
        	"APPR_STATUS",apprStatus,
        	"BILL_ADDR_ID",billing_address,
        	"BU",bu,
        	"CATEGORY_ID",category,
        	"CUSTOMER_CATEGORY",avoidNull(customerCategory),
        	"CUSTOMER_MODEL",avoidNull(customerModel),
        	"CUSTOMER_NAME",comname,
        	"CUSTOMER_PN",avoidNull(customerPN),
        	"CUSTOMER_REF",Customer_Code,
        	"CUSTOMER_SN",avoidNull(customerSN),
        	"INVOICE",invoiceid,
        	"IOW",warranty,
        	"ISURGENT",isUrgent,
        	"MODEL_ID",model,
        	"PICKUP_ADDRESS",pickup_address_id,
        	"PN",partnumber,
        	"REIMAGE",reImage,
        	"REQ_TYPE",req_type,
        	"RMA_GROUP",rmagroup,
        	"RMA_NO",rma_batch_sys_id,
        	"RMA_STATUS",rmaStatus,
        	"SERVICE_TYPE",SERVICE_TYPE,
        	"SHIP_ADDR_ID",shipping_address_id,
        	"SN",sn,
        	"SYSTEM_SN",systemSn,
        	"WINDOWS_LOG_ID",avoidNull(windowsLoginId),
        	"WINDOWS_LOG_PWD",avoidNull(windowsLoginPw),
        	"UPGRADE_ITEMS",avoidNull(upgradeItems),
        	"CUSTOMER_REMARK",customerComment,
        	"RE_DRIVER", reBios,
            "RE_BIOS", reBios
        	);
        oDB.executeDMLByNamedParam(sql, params);
        // add in rma_sym_info
        if(StringUtils.isEmpty(symptom))
        	symptom = "SM100";//default symptom
        String sym_info_sys_id = oDB.getSequence("SYM", "SYM_INFO_SEQ", 10);
        sql = "insert into rma_sym_info (sym_info_sys_id,symptom_code,second_symptom_code,rma_line_sys_id,symptom_desc)"
                + " values (?,?,?,?,?)";
        String[] aParam1_i = {
            sym_info_sys_id, symptom, secondSymptom,rma_batch_sys_id, sym_description
        };
        oDB.executeDML(sql, aParam1_i);
        // add KC config info
        if(null!=returnitem) {
            for (String retItem : returnitem) {
                String kc_line_sys_id = oDB.getSequence("KC", "kc_line_seq", 10);
                sql = "INSERT INTO RMA_KC_INFO ( KC_LINE_SYS_ID, RMA_LINE_SYS_ID, "
                    + " KC_PN, KC_DESC, ADD_BY,KC_QTY )VALUES (?,?,?,'','1',1)";
                String[] aParam1_k = {
                    kc_line_sys_id, rma_batch_sys_id,retItem
                };
                oDB.executeDML(sql, aParam1_k);
            }
        }
        if ( itemOther.compareTo("") != 0) {
            String kc_line_sys_id = oDB.getSequence("KC", "kc_line_seq", 10);
            sql = "INSERT INTO RMA_KC_INFO ( KC_LINE_SYS_ID, RMA_LINE_SYS_ID, KC_PN, KC_DESC, ADD_BY,KC_QTY )"
                    + " VALUES (?,?," + "'other',?,'1',1)";
            String[] aParam1_k = {
                kc_line_sys_id, rma_batch_sys_id, itemOther
            };
            oDB.executeDML(sql, aParam1_k);
        }

        return rma_batch_sys_id;
    }
 
    /**
     * send out lost unit email
     * @param request
     * @param rma_Line_sys_id
     * @throws SQLException sql exception
     * @throws MalformedURLException
     */
    public void sendLostUnitEmail(HttpServletRequest request, String rma_Line_sys_id)throws SQLException, MalformedURLException
    {
		
    	String sn = this.form.getSerialnumber();
    	String sql=" SELECT RD.RMA_LINE_SYS_ID,  "
    			+ "         MSS_UTIL.GET_FORWARDER (RM.CUSTOMER_SYS_ID) CUSTOMER_NAME,  "
    			+ "         MSS_UTIL.CODE2NAME (RD.MODEL_SYS_ID, 'model') MODEL,  "
    			+ "         MSS_UTIL.CODE2NAME (RD.PART_SYS_ID, 'partnumber') PN,  "
    			+ "         SL.SERIAL_NUMBER SN  "
    			+ "    FROM STOLEN_LIST SL, RMA_DETAIL RD, RMA_MAIN RM  "
    			+ "   WHERE     RD.SERIAL_NUMBER = SL.SERIAL_NUMBER  "
    			+ "         AND RM.RMA_BATCH_SYS_ID = RD.RMA_BATCH_SYS_ID  "
    			+ "         AND RD.RMA_LINE_SYS_ID = :RMA_LINE_SYS_ID  "
    			+ "         AND SL.STATUS = '1'  "
    			+ "ORDER BY SL.CREATE_DATE DESC ";
    	
    	Map<String,Object> params = new HashMap<>();
    	params.put("RMA_LINE_SYS_ID", rma_Line_sys_id);
    	//params.put("serial_number", sn);
		
    	List<Map<String, Object>> listData = oDB.getQueryByNamedParam(sql, params);
    	if(CollectionUtils.isEmpty(listData))	return;
    	
    	String url =  "/MSS/sendMailAction.do?method=sendMail&funcId=M3347_LOST_UNIT&lang=en"
        		+ "&RMA_LINE_SYS_ID="+ rma_Line_sys_id
        		+ "&SN="+ sn
        		+ "&CUSTOMER_NAME="+ listData.get(0).get("CUSTOMER_NAME")
        		+ "&MODEL="+ listData.get(0).get("MODEL")
        		+ "&PN="+ listData.get(0).get("PN");

        url = url.replace(" ", "%20");
        String moduleURL = WebUtil.getRootUrl(request);


        //send auto mail to SAM
        DownPage downPage = new DownPage();

        URL oUrl = new URL(moduleURL + url);
        downPage.setUrl(oUrl);
        String mailcontent = downPage.download();
        System.out.println(mailcontent);
    }
    

    

    /**
     * get model list by product type
     *
     * @param category
     * @return
     * @throws SQLException sql exception
     */
    public List<LabelValueBean> getModelList(String category,String sLang) throws SQLException {
        String sql = " select COM_MODEL_ID,COM_MODEL_NAME  from com_model where PM_PART_CATEGORY_SYS_ID ='"
                + category + "' and STATUS = 1 order by COM_MODEL_NAME ";
        Vector<Hashtable<String, Object>> hash = oDB.getQuery(sql, null);
        sql = "select '' COM_MODEL_ID,mss_util.translate_category('PLEASESELECT','WEB','" + sLang + "') COM_MODEL_NAME from dual";
        Vector<Hashtable<String, Object>> vecSelect = oDB.getQuery(sql, null);
//        hash.add(vecSelect.get(0));
        // add please select at first element
        hash.insertElementAt(vecSelect.get(0), 0);
        return ListTool.convert2LabelValueList(hash, "COM_MODEL_NAME", "COM_MODEL_ID", false);
    }

    /**
     * check if a PN exists and active in com_part
     *
     * @param db: DB
     * @param pn: 12 digits PN
     * @return : if exists, return com_part detail, else return null
     * @throws SQLException sql exception
     */
    public Vector<Hashtable<String, Object>> checkPN(DBBean db, String pn) throws SQLException {
        String sql = "select * from com_part where COM_PART_ID = ?";// and STATUS = '1'";
        String[] aParam = {
            pn
        };
        return db.getQuery(sql, aParam);
    }

    /**
     * get accessory list from select type
     *
     * @return : accessory list except "Other"
     * @throws SQLException sql exception
     */
    public Vector<Hashtable<String, Object>>getAccessoryList() throws SQLException {
        String strSQL = " select SELECT_ID,SELECT_NAME,SELECT_CODE from select_type_detail where status='1' and type_id in "
                + " (select type_id from select_type where type_code='accessory') and select_id <> 'other' "
                + " order by decode(select_code,'8',9999,to_number(select_code)) ";
        return oDB.getQuery(strSQL, null);
    }

    /**
     * get country list
     *
     * @param db: DB
     * @return country list order by country name
     * @throws SQLException sql exception
     */
    public Vector<Hashtable<String, Object>>getCountryList(DBBean db) throws SQLException {
        //get service excluding countries
        String excludingCountries=new ConfigSet().getConfig("SERVICE_EXCLUDING_COUNTRIES");
        if(StringUtils.isNotEmpty(excludingCountries)) excludingCountries = " and area_en_name not in  ("+excludingCountries+")";
    	
        String sql = " select * from area where AREA_TYPE_ID = 1  "
        	+ excludingCountries+ " order by AREA_EN_NAME";
        return db.getQuery(sql, null);
    }
 


    /**
     * calculate RMA Category by returned products category
     *
     * @param category
     * @param group
     * @return
     */
    public String getRmaCategory(String category, String group) {
    	if(null==category)
    		category = "R00035";
    	if(null==group)
    		group ="1";
        if (category.equals("R00029")) {
            if (group.equals("1")) {
                return "NB";
            } else if (group.equals("2")) {
                return "KC_COM";
            } else {
                return "MB_COM";
            }
        } else {
            if (group.equals("1")) {
                return "RUG";
            } else if (group.equals("2")) {
                return "KC_RUG";
            } else {
                return "MB_RUG";
            }
        }
    }
 

    /**
     * Get TPM ship address
     *
     * @param db db bean
     * @param comId
     * @return
     * @throws SQLException sql exception
     */
    public Hashtable<String, Object> getTPMInfo(DBBean db, String comId) throws SQLException {
        String sql = " SELECT o_a.country,o_a.COMPANY_NAME, o_a.ADDRL1,o_a.ADDRL2, o_a.CITY,o_a.COUNTY,o_a.POSTCODE,"
                + "  o_a.CONTACT_FIRNAME,o_a.TELEPHONE, a.AREA_ABBR_NAME country_code"
                + "   From org_address o_a , area a  "
                + "  WHERE    o_a.country=a.area_en_name and   o_a.primary_flag = 'Y' AND o_a.addr_type = '1'"
                + "  and o_a.org_id = '" + comId + "'";
        Vector<Hashtable<String, Object>>vResult = db.getQuery(sql, null);
        if (vResult != null) {
            return  vResult.get(0);
        } else {
            return null;
        }
    }
     
    
    //UPS phone number should <=15 letter/digits
    //UPS Zipcode should <=9 letter/digits
	final int MAX_PHONE_SIZE=15;
	final int MAX_POSTCODE_SIZE=9;
    private String adjustUPSField(String value, int maxSize)
    {
    	value = value.trim();
    	if(value.length()>maxSize)
    		value = value.replaceAll("\\s", "");//strip all white spaces
    	if(value.length()>maxSize)
    		value = value.substring(0,maxSize);//get first maxsize digits
    	return value;
    }
    
    //convert country name to country code
    private String getCountryCode(DBBean db,String country) throws SQLException
    {
    	String sql = "select area_abbr_name country_code from area where area_en_name=:COUNTRY_NAME";
    	Map<String,Object> params =new HashMap<>();
    	params.put("COUNTRY_NAME", country);
    	return avoidNull(db.queryColumnOfFirstRecord(sql,params,"COUNTRY_CODE"));
    }


    /**
     * call UPS pickup/collection web service, and get web service response for
     * an RMA
     *
     * @param db: DB
     * @param form: form
     * @param rma_line_sys_id: RMA ID
     * @return UPS Web service feedback data (with tracking number) if success,
     * else null
     * @throws SQLException sql exception
     * @throws JAXBException 
     * @throws IOException
     */
    public UPSPickupRESTResponse applyUPS_Pickup_Service(DBBean db, M3347ActionForm form, String rma_line_sys_id, String tpm_id) throws SQLException {
        UPSCollectService puService = new UPSCollectService();

        String UPS_URL = new ConfigSet().getConfig("UPS_URL");
        String UPS_ACCESSKEY = new ConfigSet().getConfig("UPS_ACCESSKEY");
        String UPS_USERNAME = new ConfigSet().getConfig("UPS_USERNAME");
        String UPS_PASSWORD = new ConfigSet().getConfig("UPS_PASSWORD");
        //String UPS_SERVICE_CODE = new ConfigSet().getConfig("UPS_SERVICE_CODE");
        //String UPS_RETURN_SERVICE_CODE = new ConfigSet().getConfig("UPS_RETURN_SERVICE_CODE");
        String UPS_DOMESTIC_SERVICE_CODE = new ConfigSet().getConfig("UPS_DOMESTIC_SERVICE_CODE");
        String UPS_INTERNATIONAL_SERVICE_CODE= new ConfigSet().getConfig("UPS_INTERNATIONAL_SERVICE_CODE");
        
        String ACCOUNT_NUMBER = new ConfigSet().getConfig("ACCOUNT_NUMBER");

        Hashtable<String, Object> tpmInfo = this.getTPMInfo(db, tpm_id);
        String tpmCountry = avoidNull(tpmInfo.get("COUNTRY"));
        
//        String rmaDepartment = this.getRMADepartment(db, lang);
        String telForGro = avoidNull(tpmInfo.get("TELEPHONE"));

        if (telForGro.length() >= 16) {
            telForGro = telForGro.replace(" ", "");
        }

        puService.ups_url = avoidNull(UPS_URL);
        puService.ups_username = avoidNull(UPS_USERNAME);
        puService.ups_password = avoidNull(UPS_PASSWORD);
        puService.ups_accesskey = avoidNull(UPS_ACCESSKEY);
//        puService.serviceCode = avoidNull(UPS_SERVICE_CODE);
//        puService.returnServiceCode = avoidNull(UPS_RETURN_SERVICE_CODE);
        //shipper
        puService.shipperName = "Getac";
        puService.shipperAttentionName = avoidNull(tpmInfo.get("CONTACT_FIRNAME"));
        puService.shipperTel = telForGro;
        puService.shipperNumber = avoidNull(ACCOUNT_NUMBER);
        puService.shipperAddrLine1 = avoidNull(tpmInfo.get("ADDRL1"));
        puService.shipperAddrLine2 = avoidNull(tpmInfo.get("ADDRL2"));
        puService.shipperCity = avoidNull(tpmInfo.get("CITY"));
        puService.shipperPostalCode = avoidNull(tpmInfo.get("POSTCODE"));
        puService.shipperCountryCode = "GB";
        //shipTo
        puService.shipToName = avoidNull(tpmInfo.get("COMPANY_NAME"));
        puService.shipToAttentionName = avoidNull(tpmInfo.get("CONTACT_FIRNAME"));
        puService.shipToTel = telForGro;
        puService.shipToAddrLine1 = avoidNull(tpmInfo.get("ADDRL1"));
        puService.shipToAddrLine2 = avoidNull(tpmInfo.get("ADDRL2"));
        puService.shipToCity = avoidNull(tpmInfo.get("CITY"));
        puService.shipToPostalCode = avoidNull(tpmInfo.get("POSTCODE"));
        puService.shipToCountryCode = avoidNull(tpmInfo.get("COUNTRY_CODE"));
        //shipFrom
        puService.shipFromName = avoidNull(form.getpCompanyName());
        puService.shipFromAttentionName = avoidNull(form.getpAttention1());
        puService.shipFromTel =adjustUPSField(avoidNull(form.getpPhone()),MAX_PHONE_SIZE);
        puService.shipFromAddrLine1 = avoidNull(form.getpAddress());
        puService.shipFromAddrLine2 = avoidNull(form.getpAddress2());
        puService.shipFromCity = avoidNull(form.getpCity());
        puService.shipFromPostalCode = adjustUPSField(avoidNull(form.getpZip()),MAX_POSTCODE_SIZE) ;
        String country = avoidNull(form.getpCountry());
        //convert country to its country code
        country=getCountryCode(db,country);
        puService.shipFromCountryCode = country;

        //payment Type
        puService.paymentType = "01";
        //service
        if(tpmCountry.equals(country)){ //tpm and customer are in same country
        	//domestic code
	        puService.serviceCode = avoidNull(UPS_DOMESTIC_SERVICE_CODE);//11
        }
        else
        {
        	//different country
	        puService.serviceCode = avoidNull(UPS_INTERNATIONAL_SERVICE_CODE);//65
	    }

//        String modelUpsBox = getModelBox(form.getModel());
        String returnService = new SelectTypeUtil(db).getSelectNameById("UPS_COUNTRY_RETURN_SERVICE_MAP", country);
        if(null==returnService) returnService = "5";// attemps without box
        puService.returnServiceCode = returnService;

        //packing
        puService.packingCode = "02";
        //weight
        String weight = this.getModelWeight(form.getModel());
        puService.weight = avoidNull(weight);
        puService.MeasurementCode = "KGS";
        //reference Number
        puService.referenceNumber = new ConfigSet().getConfig("UPS_REF_PREFIX") +" "+ avoidNull(rma_line_sys_id);

        //Pre Alert
//        puService.alertPhoneNumber =  adjustUPSField(avoidNull(form.getpMobile()),MAX_PHONE_SIZE);
//        puService.alertEmailAdress = avoidNull(form.getpEmail());

        puService.adjustFields();

        UPSPickupRESTResponse returnValue =new UPSPickupRESTResponse();
        returnValue.status = "FAILURE";


        UPSRestAPI api = new UPSRestAPI();
        String token = api.getToken();
        if(null!=token) {
            System.out.println(token);
            returnValue = api.ship(puService, token);
            System.out.println("response =" + returnValue);
        }


        //dump error message
        if(!"SUCCESS".equals(returnValue.status))
        {
	        System.out.println(returnValue.status);
	        System.out.println(returnValue.request);
        }
        return returnValue;
    }

    /**
     * To get weight of model for UPS Pickup Service
     *
     * @param com_model_id refer to com_model
     * @return empty means did not find match model. return positive integer
     * mean
     * @throws SQLException sql exception
     */
    public String getModelWeight(String com_model_id) throws SQLException {
        String sql = "select  WEIGHT from model_weight mw  where  "
                + "instr((select COM_MODEL_NAME from com_model cm where cm.COM_MODEL_id = '" + com_model_id + "'), model)=1";
        Vector<Hashtable<String, Object>>result = oDB.getQuery(sql, null);

        if (null == result) {
            return "";
        }

        return (String) ( result.get(0)).get("WEIGHT");
    }

    /**
     * get UPS box size according model id
     *
     * @param com_model_id: model id
     * @return box size
     * @throws SQLException sql exception
     */
    /*
    public String getModelBox(String com_model_id) throws SQLException {
        String sql = "select  UPS_BOX  from model_weight mw  where  "
                + "instr((select COM_MODEL_NAME from com_model cm where cm.COM_MODEL_id = '" + com_model_id + "'), model)=1";
        Vector<Hashtable<String, Object>>result = oDB.getQuery(sql, null);

        if (null == result) {
            return "";
        }

        return (String) ( result.get(0)).get("UPS_BOX");
    }
     */

    /**
     * Update UPS Tracking number by RMA ID
     *
     * @param db: DB
     * @param rmaNo: RMA ID
     * @param upsPrn: UPS Tracking number
     * @throws SQLException sql exception
     */
    public void upadteUPS_PRNByRMA_NO(DBBean db, String rmaNo, String upsPrn, Integer logFileID) throws SQLException {
        String sql = "update rma_detail set UPS_PRN = ?,LEG_TWO_NUM = ?, CAR_LOG_ID = ?,LEG_TWO_BEGIN_TIME = sysdate where rma_line_sys_id = ?";
        Object[] parmas = {
            upsPrn, upsPrn, logFileID, rmaNo
        };
        db.executeDML(sql, parmas);
    }
    
	public void updateDepotIdByRMANo(DBBean db, String rmaNo, String depotSysId) throws SQLException {
		String sql = " update rma_main set depot_sys_id = :DEPOT_SYS_ID where rma_batch_sys_id = :RMA_NO ";
		Map<String, Object> params = JavaLangUtil.buildMap("DEPOT_SYS_ID", depotSysId, "RMA_NO", rmaNo);
		db.executeDMLByNamedParam(sql, params);
	}
    
    /**
	 * Update UPS/DHL Tracking number by RMA ID
	 * 
	 * @param db: DB
	 * @param rmaNo: RMA ID
	 * @param trackNum: UPS/DHL Tracking number
	 * @param pickupDate
	 * @param logFileID
	 * @throws SQLException sql exception
	 */
    public void upadteTrackingInfoByRMA_NO(DBBean db, String rmaNo, String trackNum,String pickupDate, Integer logFileID) 
    	throws SQLException 
    {
    	String xsdDateFormat = new ConfigSet().getConfig("XSD_JAVA_DATE_FORMAT");
    	String sql = "update rma_detail set UPS_PRN = :TRACKING_NUM, "
        	+ " LEG_TWO_NUM = :TRACKING_NUM, CAR_LOG_ID = :FILE_ID ";
        Map<String,Object> params = JavaLangUtil.buildMap(
        	"TRACKING_NUM",trackNum,
        	"FILE_ID",logFileID,
        	"RMA_NO",rmaNo
        	);
    	//convert pickupdate to date object
    	try
		{
        	//convert pickupDate to date
			Date picDate=DateUtils.parseDate(pickupDate, new String[]{xsdDateFormat});
			Timestamp tmPicDate = new Timestamp(picDate.getTime());
			//this is a valid date
			sql += " , LEG2_APPOINT_TIME_MSM=:APPOINT_PICKUPDATE ";
			params.put( "APPOINT_PICKUPDATE",tmPicDate);
		}
		catch (ParseException e)
		{
		    e.printStackTrace();
		}
    	
        sql+= "	where rma_line_sys_id = :RMA_NO ";
        db.executeDMLByNamedParam(sql, params);
    }

    
    /**
     * check pickup address validity
     *
     * @return : if failure return failure message, else retur null, checked for
     * CAR RMA
     * @throws SQLException sql exception
     */
    public String checkPickUpAddress() throws SQLException {
        String returnValue = "";
        String shipFromName = avoidNull(form.getpCompanyName());
        if (StringUtils.isEmpty(shipFromName)) {
            returnValue += "Please input Pick up Company Name before Apply<br/>";
        }
        String shipFromAttentionName = avoidNull(form.getpAttention1());
        if (StringUtils.isEmpty(shipFromAttentionName)) {
            returnValue += "Please input Pick up Attention To before Apply<br/>";
        }
        String shipFromTel = avoidNull(form.getpPhone());
        if (StringUtils.isEmpty(shipFromTel)) {
            returnValue += "Please input Pick up Phone Number before Apply<br/>";
        }
        String shipFromAddrLine1 = avoidNull(form.getpAddress());
        if (StringUtils.isEmpty(shipFromAddrLine1)) {
            returnValue += "Please input Pick up Address Line 1 before Apply<br/>";
        }
        String shipFromCity = avoidNull(form.getpCity());
        if (StringUtils.isEmpty(shipFromCity)) {
            returnValue += "Please input Pick up City before Apply<br/>";
        }
        String shipFromPostalCode = avoidNull(form.getpZip());
        if (StringUtils.isEmpty(shipFromPostalCode)) {
            returnValue += "Please input Pick up Post code before Apply<br/>";
        }

        //check current model whether it has car service.
        String weight = this.getModelWeight(form.getModel());
        weight = avoidNull(weight);
        if (StringUtils.isEmpty(weight)) {
            returnValue += "Current model  does not provide Collect and Return Service (CAR)<br/>";
        }
        return returnValue;
    }

    /**
     * convert an object to xml file as InputStream
     *
     * @param obj
     * @return
     * @throws JAXBException
     * @throws IOException
     */
    public ByteArrayOutputStream convertToXML(Object obj) throws JAXBException  {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        JAXBContext jaxbContext = JAXBContext.newInstance(obj.getClass());
        Marshaller jaxbMarshaller = jaxbContext.createMarshaller();

        // output pretty printed
        jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

        jaxbMarshaller.marshal(obj, bos);
//        ByteArrayInputStream inFile = new ByteArrayInputStream(bos.toByteArray());

        return bos;

    }

    /**
     * confirm if an SN is in AES (Advance Exchange) warranty or LUS (Loan Unit Swap Service ) warranty
     * @param sn
     * @return "AES" if it is in AES, else return "LUS"
     * @throws SQLException sql exception 
     */
	public String checkAESLUSWarranty(String sn, DBBean db) throws SQLException
	{
		 UnitWarrantyInfoBean uwib = new UnitWarrantyInfoBean();

		 String strRet = null;
         String pssServiceType="22";//loan unit swap
         Date pssExpiryDate = uwib.getPremiumExpiryDate(sn.toUpperCase().trim(), pssServiceType, db,null);
         if (null != pssExpiryDate)
         {
         	Date now = new Date();
         	if(pssExpiryDate.after(now))
         		strRet = "LUS";
         }
         if(null==strRet)
         {
        	 pssServiceType="21";//advance exchange swap
        	 pssExpiryDate = uwib.getPremiumExpiryDate(sn.toUpperCase().trim(), pssServiceType, db,null);
             if (null != pssExpiryDate)
             {
             	Date now = new Date();
             	if(pssExpiryDate.after(now))
             		strRet = "AES";
             }
         }
         return strRet;
	}
	
    /**
     * get leg 1 delivery time slot list
     * @return time slot list
     */
    public List<LabelValueBean> getLeg1DeliveryTimeSlotList()
    {
    	//collection start time
    	final int START_HOUR = 7;
    	final int END_HOUR = 19;//inclusive
    	final int SLOT_GAP=2;//2 hours
    	List<LabelValueBean> list =new ArrayList<>();
    	for(int iH=START_HOUR;iH<=END_HOUR;iH+=SLOT_GAP)
    	{
    		String label = iH+":00 - "+(iH+SLOT_GAP)+":00";
    		String value = iH+"";
    		list.add(new LabelValueBean(label,value));
    	}
    	return list;
    }

    /**
     * request DHL ELP WS
     * @param db db bean
     * @param form
     * @param rmaNo
     * @param tpmId
     * @return
     * @throws SQLException sql exception
     * @throws MSSException
     * @throws IOException
     * @throws JAXBException
     */
	public TypeElpProcessResponse applyDHL_ELP_Pickup_Service(DBBean db, M3347ActionForm form,
		String rmaNo, String tpmId) throws SQLException, MSSException, IOException, JAXBException
	{
        //weight
        String weight = avoidNull(this.getModelWeight(form.getModel()));
        //get pickup address from db by RMA no
		String sql = "SELECT area.area_abbr_name, oa.*  "
			+ "  FROM rma_detail rd, org_address oa, area  "
			+ " WHERE rd.PICKUP_ADDRESS_ID = oa.addr_sys_id  "
			+ "   AND oa.country = area.AREA_EN_NAME  "
			//+ "   AND rd.rma_live = '1'  "
			+ "   AND rd.rma_line_sys_id = :RMA_NO ";
		Map<String, Object> params = JavaLangUtil.buildMap("RMA_NO", rmaNo);
		List<Map<String, Object>> list = db.getQueryByNamedParam(sql, params);
		if (null == list)
			throw new MSSException("Unable to find pickup Address by RMA No");
		Map<String, Object> pickUpAddr = list.get(0);
		
		//get tpm country
		Map<String, Object> tpmInfo = new InitFormUtilBean().getOrgInfoByOrgId(db, tpmId);
		String tpmCountry = (String) tpmInfo.get("COUNTRY_SYS_ID");
		
        //get default pick update
        String xsdDateFormat = new ConfigSet().getConfig("XSD_JAVA_DATE_FORMAT");
        String pickupDate = Calendar.getNextBusinessDay(xsdDateFormat);

        //raise request to DHL ELP Service
        DHLELPService dhlService = new DHLELPService();
        TypeElpProcessResponse response=dhlService.createCollection(tpmId,tpmCountry,
        	rmaNo, pickupDate, weight, pickUpAddr);
        
        return response;
	}

	/**
	 * get CAR logistics companies if the pickup address of RMA is entitled CAR service
	 * @param db db bean
	 * @param rma_line_sys_id
	 * @return null if not entitled, otherwise return  "DHL" or "UPS"
	 * @throws SQLException sql exception
	 */
	public String getCARLogistics(DBBean db, String rma_line_sys_id) 
		throws SQLException
	{
		/*String dhlCarCountries = new ConfigSet().getConfig("DHL_CAR_SERVICE_COUNTRIES");*/
		//get rma pickup address country
		String sql ="  SELECT oa.country, oa.postcode, rm.depot_sys_id\n" +
            "    FROM   rma_detail rd, org_address oa, rma_main rm\n" +
            "    WHERE    oa.addr_sys_id = rd.pickup_address_id\n" +
            "    AND rd.rma_batch_sys_id = rm.rma_batch_sys_id\n" +
			"    AND rd.rma_line_sys_id = '"+rma_line_sys_id+"'";

		List<? extends Map<String, Object>> sqlResult = db.getQuery(sql, null);
		Object logistics = null;
		if (null != sqlResult) {
            String tpmId = (String) sqlResult.get(0).get("DEPOT_SYS_ID");
			String pickupCountry = (String) sqlResult.get(0).get("COUNTRY");
            String pickupPostCode = (String) sqlResult.get(0).get("POSTCODE");
			sql = " select rma_util.calc_car_logistics(:SHIP_COUNTRY,:SHIP_POSTCODE, :TPM_ID) LOGISTICS from dual ";
			Map<String, Object> params = JavaLangUtil.buildMap("SHIP_COUNTRY", pickupCountry,
                "SHIP_POSTCODE",pickupPostCode,
                "TPM_ID",tpmId);
			logistics = db.queryColumnOfFirstRecord(sql, params, "LOGISTICS");
		}
		return avoidNull(logistics);
	}

	//crom 2017/10/25 12:46
	private final String upload_type = "1";
	private final int LENGTH = 10;
	/**
	 * And add a record in RMA_PIC_DETAIL
	 * @param oDB
	 * @param emp_sys_id
	 * @param rma_Line_sys_id
	 * @param fileName : The name of the file uploaded by the user
	 * @param fileId : The ID of the file in DB
	 * @throws SQLException sql exception 
	 */
	public boolean addRecordRMAPic(DBBean oDB, String emp_sys_id, String rma_Line_sys_id, String fileName,String fileId) throws SQLException {
		String file_seq = oDB.getSequence("PIC", "picfile_seq", LENGTH);
        if(fileName.length()>100) fileName = fileName.substring(0,100);
		String file_url = "/MSS/downloadFileAction.do?ID="+fileId;
		String sql = "insert into rma_pic_detail(picfile_sys_id,rma_line_sys_id,picfile_name,picfile_url,issue_date,category,UPLOAD_PPL)"
				+ " values('" + file_seq + "','" + rma_Line_sys_id + "','" +fileName + "','" +file_url +"',sysdate,'"+upload_type+"','"+emp_sys_id+"')";
		int flag = oDB.executeDML(sql, null);
        return flag > 0;
	}
	
	/**
	 * check input country is EEA Country or Not
	 * @param oDB
	 * @param country
	 * @return true if it is NOT, else false
	 * @throws SQLException sql exception
	 */
	public boolean isNotEEACountry(DBBean oDB,String country) throws SQLException{
		String sql = "select a.area_en_name "
				+ " from country_group cg, area a "
				+ " where cg.group_name = 'EEA' "
				+ " and a.area_abbr_name = cg.country_abbr_name "
				+ " and a.area_en_name=:COUNTRY";
		Map<String, ?> params = JavaLangUtil.buildMap("COUNTRY",country);
		Map<String, Object> rec = oDB.queryFirstRecord(sql, params );
		return rec==null;
//		List <Map<String,Object>> list = oDB.getQueryByNamedParam(sql, null);
//		for(int x=0;x<list.size();x++){
//			if(country.equals(list.get(x).get("AREA_EN_NAME").toString())){
//				return false;
//			}
//		}
//		return true;
	}

	/**
	 * Check if Car Service RMA already exists
	 * @param sn
	 * @return
	 * @throws SQLException sql exception 
	 */
	public List<Map<String, Object>> checkIsAlreadyCarRMA(DBBean oDB,String sn) throws SQLException {
		final String CUSTOMER_DEF_RMA_PREFIX = "SMS_%";
		String sql = " SELECT RD.RMA_LINE_SYS_ID, RD.CUSTOMER_DEF_RMA  "
				+ "      FROM RMA_DETAIL RD "
				+ "     WHERE RD.RMA_LIVE = '1' "
				+ "       AND RD.CUSTOMER_DEF_RMA LIKE :CUSTOMER_DEF_RMA "
				+ "       AND RD.LEG_THR_BEGIN_TIME IS NULL"
				+ "       AND SERIAL_NUMBER = :SERIAL_NUMBER ";
		Map<String, Object> params = JavaLangUtil.buildMap("CUSTOMER_DEF_RMA", CUSTOMER_DEF_RMA_PREFIX,
            "SERIAL_NUMBER",sn);
        return oDB.getQueryByNamedParam(sql, params);
	}
	
}