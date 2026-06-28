package MSS.M3000.M3300;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import com.mitac.mail.DownPage;
import com.mitac.utils.ListTool;
import com.mitac.utils.NullTranslator;
import com.mitac.utils.ConfigSet;
import com.mitac.db.DBBean;

import java.util.Vector;
import java.sql.*;

import com.mitac.utils.Translator;
import com.mitac.utils.WebUtil;

import MSS.Query.RMAApplyBean;
import MSS.Query.selListBean;
import MSS.Update.WHTranslate;

import javax.servlet.http.HttpServletRequest;

import java.net.MalformedURLException;
import java.net.URL;

import org.apache.struts.util.LabelValueBean;

/**
 * <p>
 * Title:
 * </p>
 *
 * <p>
 * Description:
 * </p>
 *
 * <p>
 * Copyright: Copyright (c) 2004
 * </p>
 *
 * <p>
 * Company:
 * </p>
 *
 * @author not attributable
 * @version 1.0
 */
public class M3345Bean {

    DBBean oDB;
    M3345ActionForm form;
    //constructor of M3345Bean
    String strBmwBufferStockSicProperty = new ConfigSet().getConfig("BMW_BUFFER_STOCK_SIC_PROPERTY");

    public M3345Bean(DBBean db) {
        oDB = db;
    }

    public M3345Bean(DBBean db, M3345ActionForm oform) {
        oDB = db;
        form = oform;
    }

    public void setRmailDetail(String rma_line_sys_id) throws Exception {  
        
        String sql="select MSS_UTIL.GET_CODENAME('BMW_CATEGORY',rd.CATEGORY_SYS_ID) BMW_CATEGORY,od.TELEPHONE,od.E_MAIL,rd.RMA_LINE_SYS_ID,rd.SERIAL_NUMBER ,"
        		+ "mss_util.get_codename('RMA_SYMPTOM',rs.SYMPTOM_CODE) SYMPTOM_CODE ,SYMPTOM_DESC "
        		+ "from rma_detail rd , rma_main r, organization o, org_address od, rma_sym_info rs "
        		+ "where rd.rma_line_sys_id = '"+rma_line_sys_id+"' and r.rma_batch_sys_id = rd.RMA_BATCH_SYS_ID and rd.RMA_LINE_SYS_ID = rs.RMA_LINE_SYS_ID "
        		+ "and o.org_id = r.DEPOT_SYS_ID and o.ORG_ID = od.ORG_ID and od.primary_flag = 'Y' and od.addr_type ='1'"; 
        Vector<Hashtable<String, Object>> tableRMAInfo = oDB.getQuery(sql,null); 
        Hashtable<String, Object> hRmaDetail =  tableRMAInfo.get(0);  
        form.setPhone(hRmaDetail.get("TELEPHONE").toString()); 
        form.setEmail(hRmaDetail.get("E_MAIL").toString()); 
        form.setRma_line_sys_id(hRmaDetail.get("RMA_LINE_SYS_ID").toString());
        form.setUserCategoryName(hRmaDetail.get("BMW_CATEGORY").toString());
        form.setTableRMAInfo(hRmaDetail);

        
    }

   /**
     * get shipping address List by customer id
     *
     * @param com_id : customer Id
     * @param emp_sys_id: login user empSysid
     * @return: shipping address list (with addr_type='1')
     * @throws Exception
     */
    public void setShipAddressDetail(String com_id, String emp_sys_id) throws Exception {
    	//get default shipping address by login user
		String sql = " select oa.* from employee e, org_address oa "
			+ " where oa.addr_sys_id=e.DEFAULT_SHIP_ADDRESS_ID and e.emp_sys_id= ? ";
		String[] aParam1 = {
			emp_sys_id
		};
		Vector<Hashtable<String, Object>> hash = oDB.getQuery(sql, aParam1);
		
    	if(null==hash)
    	{
	        sql="SELECT * FROM org_address WHERE  org_id='"+com_id
	   			 +"' AND addr_type ='1' AND primary_flag = 'Y' ORDER BY ADDR_SYS_ID "; 
	        hash = oDB.getQuery(sql,null);
    	}
        Hashtable<String, Object> hShipAddressDetail =   hash.get(0);  
        form.setAddress(hShipAddressDetail.get("ADDRL1").toString()); 
        form.setAddress2(hShipAddressDetail.get("ADDRL2").toString()); 
        form.setEmail(hShipAddressDetail.get("E_MAIL").toString());
        form.setCity(hShipAddressDetail.get("CITY").toString()); 
        form.setCountry(hShipAddressDetail.get("COUNTRY").toString());
        form.setZip(hShipAddressDetail.get("POSTCODE").toString());
        form.setPhone(hShipAddressDetail.get("CELL_PHONE").toString());
        form.setShip_address_id(hShipAddressDetail.get("ADDR_SYS_ID").toString());
        
    }

    /**
     * get default ship and bill address by login user id
     *
     * @param emp_sys_id: login use id
     * @return: list of hashtables with BILL and SHIP addresses pair
     * @throws SQLException
     */
    public Vector<Hashtable<String, Object>> getDefaultAddress(String emp_sys_id) throws SQLException {
        String sql = " select DEFAULT_SHIP_ADDRESS_ID,DEFAULT_BILL_ADDRESS_ID from employee where emp_sys_id =  ? ";
        String[] aParam1 = {
            emp_sys_id
        };
        Vector<Hashtable<String, Object>> hash = oDB.getQuery(sql, aParam1);

        return hash;
    }
    /**
     * get  
     *
     * @param typeName: type name like 'Product_Type'
     * @return: select type items list
     * @throws Exception
     */
	public List<String> getShowMessageCategoryId (String typeName) throws Exception {
    	 String sql = " select std.* from select_type_detail std, select_type st where lower(type_code)=? and st.TYPE_ID = std.type_id and SELECT_CODE = '1' ";
         String[] aParam1 = {
        		 typeName.toLowerCase()
         };
         Vector<Hashtable<String,Object>> vQueryResult = oDB.getQuery(sql, aParam1);
         ArrayList<String> list = null;
         if(vQueryResult != null)
 		{
        	 list = new ArrayList<String>();
 			for (int iPtr = 0; iPtr < vQueryResult.size(); iPtr++) 
 			{
 				Hashtable<String,Object> hItem =   vQueryResult.get(iPtr);
 				String item =  (String) hItem.get("SELECT_ID") ;
 				list.add(item);
 			}
 		}
        return list;
    }


    /**
     * get a select type items by type name , using LabelAndValue as item
     *
     * @param typeName: type name like 'Product_Type'
     * @return: select type items list
     * @throws Exception
     */
	public List<LabelValueBean> getSelectType(String typeName) throws Exception {
        selListBean list = new selListBean();
        list.setListcode(typeName);
        Vector<Hashtable<String, Object>> hash = list.selectList(oDB);
        return ListTool.convert2LabelValueList(hash, "SELECT_NAME", "SELECT_ID", false);
    }

    /**
     * change a column of a list Hash tables to arrayList
     *
     * @param aHash Hashtable[]
     * @param colName String
     * @param ret ArrayList
     */
//    @SuppressWarnings("unchecked")
//    public void Hash2ArrayList(Vector<Hashtable<String, Object>> aHash, String colName, ArrayList ret) {
//        if (null == aHash) {
//            return;
//        }
//        for (int iPtr = 0; iPtr < aHash.size(); iPtr++) {
//            ret.add(( aHash.get(iPtr)).get(colName));
//        }
//    }

    /**
     * if duplicated RMA applied by a customer, return the old RMA info
     *
     * @param db: DB
     * @param tagNo: Asset Tag NO
     * @param sn: unit serial number
     * @param categorySysId: category Sys Id
     * @return: return old RMA info if exists, else null
     * @throws SQLException
     */
    public Vector<Hashtable<String,Object>> isDuplicatedRMAApply(DBBean db, String tagNo, String sn, String categorySysId,String comSysId) throws SQLException { 
        String sql = "";
        Vector<Hashtable<String,Object>> duplicatedRMA = null;
        if(!tagNo.equals("")){
        	sql = " SELECT rd.SERIAL_NUMBER, rd.RMA_LINE_SYS_ID , rd.ASSET_TAG ,MSS_UTIL.GET_CODENAME('BMW_CATEGORY',rd.CATEGORY_SYS_ID) BMW_CATEGORY"
                    + "   FROM rma_main rm, rma_detail rd"
                    + "  WHERE rm.rma_batch_sys_id = rd.rma_batch_sys_id "
                    + "        AND rd.rma_live = '1' "
                    + "        AND rd.LEG_ONE_END_TIME is null"
                    + "        AND upper(rd.ASSET_TAG) = upper(?)"
                    + "        AND upper(rd.CATEGORY_SYS_ID) = upper(?)"
                    + "        AND rm.customer_sys_id=?";
            Object[] params = {
            		tagNo, categorySysId,comSysId
            };
            duplicatedRMA = db.getQuery(sql, params);
        }
        if(duplicatedRMA==null && !sn.equals("")){
        	sql = " SELECT rd.SERIAL_NUMBER, rd.RMA_LINE_SYS_ID , rd.ASSET_TAG ,MSS_UTIL.GET_CODENAME('BMW_CATEGORY',rd.CATEGORY_SYS_ID) BMW_CATEGORY"
                    + "   FROM rma_main rm, rma_detail rd"
                    + "  WHERE rm.rma_batch_sys_id = rd.rma_batch_sys_id "
                    + "        AND rd.rma_live = '1' "
                    + "        AND rd.RMA_CLOSE_DATE is null" 
                    + "        AND upper(rd.serial_number) = upper(?)"
                    + "        AND upper(rd.CATEGORY_SYS_ID) = upper(?)"
                    + "        AND rm.customer_sys_id=?";;
            Object[] params = {
            		sn, categorySysId,comSysId
            };
            duplicatedRMA = db.getQuery(sql, params);
        }
        
        return duplicatedRMA;

    }

   /**
     * create rma in DB
     *
     * @param form M3343ActionForm
     * @param comid String
     * @param emp_sys_id String
     * @param depot_com_id String
     * @param user_sys_id String
     * @param request HttpServletRequest
     * @return String: return the RMA LINE SYS ID if successful, esle return
     * null
     */
    public String applyRMA(M3345ActionForm form, String comid,
            String emp_sys_id, HttpServletRequest request, String tpm_id)
            throws SQLException {
        String RMA_APPROVE = "1";
        return applyRMA(form, comid, emp_sys_id, request, tpm_id, RMA_APPROVE);
    }

    /**
     * create rma in DB
     *
     * @param form M3343ActionForm
     * @param comid String
     * @param emp_sys_id String
     * @param depot_com_id String
     * @param user_sys_id String
     * @param request HttpServletRequest
     * @return String: return the RMA LINE SYS ID if successful, esle return
     * null
     */
    public String applyRMA(M3345ActionForm form, String comid,
            String emp_sys_id, HttpServletRequest request, String tpm_id,
            String rmaStatus) throws SQLException {
        String customer_Code = form.getTracking_number();
        String asset_tag = NullTranslator.avoidNull(form.getTagNo()).trim().toUpperCase(); 
        String category = form.getUserCategory(); 
        String shipping_address_id = form.getShip_address_id();
        String newUnitSN = form.getNewBufferSN().toUpperCase();
        
        //get bill address id by org_id
        String sql="SELECT * FROM org_address WHERE  org_id='"+comid
        		+"' AND addr_type ='2' AND primary_flag = 'Y' ORDER BY ADDR_SYS_ID "; 
        Vector<Hashtable<String, Object>> hash = oDB.getQuery(sql,null); 
        String billing_address =  (hash.get(0)).get("ADDR_SYS_ID").toString(); 
        
        // get sn
        String sn = NullTranslator.avoidNull(form.getSerialnumber());
        if (!sn.equalsIgnoreCase("")) {
            sn = sn.trim().toUpperCase();
        }
        String Description = Translator.signToAscii2(form.getDescription());
        String symptom = Translator.signToAscii2(form.getSymptom());
//        String newBufferSN = NullTranslator.avoidNull(form.getNewBufferSN());
//        if (!newBufferSN.equalsIgnoreCase("")) {
//        	newBufferSN = newBufferSN.toUpperCase();
//        }
        // properties.properties
        // get customer org name
        sql = "select to_char(sysdate,'yyyy-mm-dd'),org_eng_name from organization where org_id='"
                + comid + "'";
        Vector<Hashtable<String, Object>> hashOrg = oDB.getQuery(sql, null);
        String comname = ( hashOrg.get(0)).get("ORG_ENG_NAME")
                .toString();
 
        String strReturnBy = null;
        String returnBy = "";
        //RMA is system, when category = RUGGED NB(R00035) or DOCK(pc00000049),
        if(category.equals("pc00000049") || category.equals("R00035") )
        {
        	strReturnBy="A";
        	returnBy = "1";
        }
        else {
        	strReturnBy="C";
        	returnBy = "2";
        }
        
        String req_type = "4";
 
        
        
        String rma_batch_sys_id = new RMAApplyBean().getRmaSeq(oDB, strReturnBy);
        String rma_Line_sys_id = rma_batch_sys_id; 

        String part_sys_id = "";
        String nb_part_sys_id = "";
        
        //get part sys id and nb part sys id
        HashMap<String,String> hPartInfo = null;
        if(!asset_tag.equals("")){
	        hPartInfo = getPartSysId(category,asset_tag);
	        if(hPartInfo==null)
	        	return null;
	        if(hPartInfo!=null && hPartInfo.size()>0){
	        	nb_part_sys_id =hPartInfo.get("NB_PART_SYS_ID");
	    		part_sys_id =hPartInfo.get("PART_SYS_ID");
	        }    	
        }
        if(hPartInfo==null && !sn.equals("")){
        	Vector<Hashtable<String,Object>> vPartInfo = getPartInfoBySN(sn,category);
	        if(vPartInfo==null)
	        	return null;
	        if(vPartInfo!=null && vPartInfo.size()>0){
	        	nb_part_sys_id =vPartInfo.get(0).get("COM_PART_SYS_ID").toString();
	    		part_sys_id =vPartInfo.get(0).get("COM_PART_SYS_ID").toString();
	        }    	
        }
       
        
        //change buffer stock
        String     stockTransactionsId="BMW";
        String bufferUsed = "0";
        if(form.getIsUsedBuffer()!=null && !part_sys_id.equals("")){
        	stockTransactionsId = bufferStockChange(part_sys_id,comid,strBmwBufferStockSicProperty,emp_sys_id,rma_Line_sys_id);
        	bufferUsed="1";
        	
        }
        
        
        // create rma_main record
        sql = "INSERT INTO rma_main (rma_batch_sys_id,customer_sys_id,customer_track_num,"
                + "apply_date,APP_STATUS,TOTAL_QTY,DEPOT_SYS_ID,info_source,bat_id_non"
                + ") VALUES (?,?,?,sysdate,'1',1,?,'2','1'" + ")";
        String[] aParam1 = {
            rma_batch_sys_id, comid, customer_Code, tpm_id
        };
        oDB.executeDML(sql, aParam1);
        // add in rma_detail
        request.setAttribute("rmaid", rma_Line_sys_id);
        if (tpm_id.equals(""))// no tmp site found, just Register RMA.
        {
            sql = "INSERT INTO RMA_DETAIL ( APPR_REQ_TYPE,RMA_LINE_SYS_ID,RMA_BATCH_SYS_ID,CATEGORY_SYS_ID,"
                    + "MODEL_SYS_ID, PART_SYS_ID, SERIAL_NUMBER,INVOICE#, "
                    + "REMARK,DEALER_NAME, RMA_STATUS, "
                    + "APPR_STATUS,req_type,billto_sys_id,shipto_sys_id,RMA_LIVE,LEG_TWO_NUM,CUSTOMER_DEF_RMA,CUSTOMER_PN,CUSTOMER_SN,"
                    + "APPLY_IOW, APPROVE_IOW,CUSTOMER_CATEGORY,CUSTOMER_MODEL,RETURN_BY,BU,return_times,system_sn,WINDOWS_LOGIN_ID,WINDOWS_LOGIN_PW,"
                    + "ASSET_TAG,good_system_sn,customer_def_rma2,BMW_BUFFER_USED )"
                    + " VALUES (?,?,?,?,mss_util.code2name(?,'PART2MODELID'),?,?,?,'',"
                    + "?,'0','0',?,?,?"
                    + ",'1','',?,?,?,?,?,"
                    + "?,?,?,?,'',?,?,?,?,?,?,?)";
        }else {
            sql = "INSERT INTO RMA_DETAIL ( APPR_REQ_TYPE,RMA_LINE_SYS_ID,RMA_BATCH_SYS_ID,CATEGORY_SYS_ID,"
                    + "MODEL_SYS_ID, PART_SYS_ID, SERIAL_NUMBER,INVOICE#, "
                    + "REMARK,DEALER_NAME, RMA_STATUS, "
                    + "APPR_STATUS,req_type,billto_sys_id,shipto_sys_id,RMA_LIVE,LEG_TWO_NUM,CUSTOMER_DEF_RMA,CUSTOMER_PN,CUSTOMER_SN,"
                    + "APPLY_IOW, APPROVE_IOW,CUSTOMER_CATEGORY,CUSTOMER_MODEL,RETURN_BY,BU,return_times,system_sn,WINDOWS_LOGIN_ID,WINDOWS_LOGIN_PW,APPROVE_DATE,"
                    + "ASSET_TAG,good_system_sn,customer_def_rma2,BMW_BUFFER_USED )"
                    + " VALUES (?,?,?,?,mss_util.code2name(?,'PART2MODELID'),?,?,?,'',"
                    + "?,'" + rmaStatus + "','1',?,?,?"
                    + ",'1','',?,?,?,?,?,"
                    + "?,?,?,?,'',?,?,?,sysdate,?,?,?,?)"; // rma is approved directly
        }
        String[] aParam1_d = {
            req_type, rma_batch_sys_id, rma_batch_sys_id,
            category, nb_part_sys_id, part_sys_id, sn, "", comname, req_type,
            billing_address, shipping_address_id, customer_Code,
            "",
            "", "0", "0",
            "",
            "", returnBy, "IBU", sn,
            "",
            "",asset_tag,newUnitSN,stockTransactionsId,bufferUsed
        };
        oDB.executeDML(sql, aParam1_d);
        // add in rma_sym_info
        String sym_info_sys_id = oDB.getSequence("SYM", "SYM_INFO_SEQ", 10);
        sql = "insert into rma_sym_info (sym_info_sys_id,symptom_code,rma_line_sys_id,symptom_desc)"
                + " values (?,?,?,?)";
        String[] aParam1_i = {
            sym_info_sys_id, symptom, rma_Line_sys_id, Description
        };
        oDB.executeDML(sql, aParam1_i);
        

        
        return rma_Line_sys_id;

    }
    
    private String getSicName(String sic_property, String tpm_sys_id) throws SQLException
    {
        String sql = "select * from sic where tpm_sys_id =? and sic_property = ?";//get SIC NAME by  tpm_sys_id and sic_property
        String[] aParam = {tpm_sys_id,sic_property};
        Vector<Hashtable<String,Object>> vSic = oDB.getQuery(sql, aParam);
        String sicName = "";
        if(vSic != null){
        	 sicName = (vSic.get(0)).get("SIC_NAME").toString();
        }
        return sicName;
    }

    /**
     * get part sys id name by category and tagId
     *
     * @param category
     * @param tagId
     * @return String, part sys id
     */
    HashMap<String,String> getPartSysId(String category, String tagId) throws SQLException
    {
    	// get flag part out/in NB
        String sql = "select std.*  from  select_type st, select_type_detail std "
        		+ "where st.TYPE_ID = std.TYPE_ID and st.TYPE_DESC = 'BMW_CATEGORY' and std.SELECT_ID=?";

        String[] aParam = {category};
        Vector<Hashtable<String,Object>> vSelectType = oDB.getQuery(sql, aParam);
       
        
        HashMap<String,String> param = new HashMap<String,String>();
        if(vSelectType==null)
        	return null;
        String withInNB = (vSelectType.get(0)).get("SELECT_CODE").toString();//0: parts out NB, 1: parts in NB
        
        String partSysId="";
        	
            
        // parts out of NB:NB, Dock, Monitor,KB,Mouse 
        if(withInNB.equals("0")){
        		
                sql = "select b.*,'' NB_PART_SYS_ID from BMW_ORDER_PACK_ITEM b where CATEGORY_SYS_ID = '" + category+ "' and ASSET_TAG = '" + tagId.trim().toUpperCase() + "'";
                Vector<Hashtable<String,Object>> vBMWOrder =  oDB.getQuery(sql,null);
                if(vBMWOrder==null){   

                sql = "select bt.*,b.ITEM_PN_SYS_ID NB_PART_SYS_ID "
                		+ "  from ( select * from BMW_ORDER_PACK_ITEM where CATEGORY_SYS_ID = 'R00035' and ASSET_TAG = ?)  b,BMW_ORDER_PACK_ITEM bt where "//R00035= NB
                		+ "  b.BOX_ID = bt.BOX_ID and bt.CATEGORY_SYS_ID = ?";

                String[] aParam_o = {tagId.trim().toUpperCase(),category};
                vBMWOrder = oDB.getQuery(sql, aParam_o);
                }
                if(vBMWOrder != null){
                	partSysId= (vBMWOrder.get(0)).get("ITEM_PN_SYS_ID").toString();
                	String nbPartSysId= NullTranslator.avoidNull((vBMWOrder.get(0)).get("NB_PART_SYS_ID")).toString();
                    param.put("PART_SYS_ID", partSysId);
                    param.put("NB_PART_SYS_ID", nbPartSysId);
                }
                else
                	param=null;
        }
        else//hdd battery ac adaptor
        {
        		//get nb part sys id
                sql = "select b.*  from BMW_ORDER_PACK_ITEM b where b.ASSET_TAG = ? and b.CATEGORY_SYS_ID = 'R00035' ";

                String[] aParam_o = {tagId.trim().toUpperCase()};
                Vector<Hashtable<String,Object>> vNBOrder = oDB.getQuery(sql, aParam_o);
                if(vNBOrder != null){
                	String nbPartSysId= (vNBOrder.get(0)).get("ITEM_PN_SYS_ID").toString();
                    param.put("NB_PART_SYS_ID", nbPartSysId);
                	sql = "select cpd.*  from RSPL_MAIN rm,RSPL_DETAIL rd,com_part cp,com_part cpd where cp.com_part_id = rm.SYSTEM_PN "
                			+ "  and rm.RSPL_MAIN_ID = rd.RSPL_MAIN_ID and cp.com_part_sys_id =? and rd.SUB_PART_PN = cpd.com_part_id";
                	//separator AC adaptor and car charger
                	if(category.equals("R00001"))//get AC ADAPTER 
                		sql+=" and cpd.pm_part_category_sys_id='R00001' and cpd.com_part_desc not like '%CAR%'";
                	else if(category.equals("pc00000097"))//get car charger
                		sql+=" and cpd.pm_part_category_sys_id='R00001' and cpd.com_part_desc like '%CAR%' ";
                	else//other
                		sql+=" and cpd.pm_part_category_sys_id='"+category+"'";
                	
                    String[] aParam_r = {nbPartSysId};
                    Vector<Hashtable<String,Object>> vRspl = oDB.getQuery(sql, aParam_r);
                    if(vRspl != null){
                    	partSysId= (vRspl.get(0)).get("COM_PART_SYS_ID").toString();
                        param.put("PART_SYS_ID", partSysId);
                    }
                	
                }
                else
                	param=null;
        }
        return param;
    }
    
    //get an item stock qty
    public int getStkQty(String PN_SYS_ID, String sicProperty, String tpm_sys_id) throws SQLException
    {
        String szSQL = "SELECT STK_QTY FROM WH_STOCK WHERE COM_PART_SYS_ID = '" + PN_SYS_ID + "' "
            + " and sic in (select sic from sic where sic_name = '" + getSicName(sicProperty, tpm_sys_id) + "')";
        int iOldQty = 0;
        Vector<Hashtable<String, Object>> vRet = oDB.getQuery(szSQL, null);
        if (null != vRet)
        {
            Hashtable<String, Object> hash =  vRet.get(0);
            iOldQty = Integer.parseInt((String) hash.get("STK_QTY"));
        }
        return iOldQty;
    }

    public String bufferStockChange(String PN_SYS_ID, String org_sys_id, String sic_property,String emp_sys_id,String rmaNo) throws SQLException
        {
            //get old qty
            int iOldQty = getStkQty( PN_SYS_ID, sic_property, org_sys_id);

            //update both qty and location in M7421
            //get sequence
            String szNextSeq = oDB.getSequence(null, "STOCK_TRANSACTIONS_SEQ", 0);
            WHTranslate whTransfer = new WHTranslate();
            whTransfer.WHChangeStock(oDB, PN_SYS_ID, rmaNo, org_sys_id, "-1",sic_property);//????part_rep_sys_id

            String szSQL = "INSERT INTO Stock_Transactions(TRANSACTION_ID,COM_PART_SYS_ID,SIC,DELTAQTY,REASON,COMMENTS,UPDATEDATE,UPDATEBY, ORIGINQTY)VALUES("
                + szNextSeq + ", '" + PN_SYS_ID
                + "',(select sic from sic where sic_name = '" + getSicName(sic_property, org_sys_id) + "'),"
                + (iOldQty-1) + ",'4','customer local buffer stock change',sysdate,'" + emp_sys_id + "'," + iOldQty + ")";
            oDB.executeDML(szSQL, null);

            return szNextSeq;
        }
    
    /**
     * Send BMW RMA Apply message(Email) to customer and TPM
     *
     * @param rma_line_sys_id String
     * @param comid String
     * @param email String
     * @return boolean
     * @throws MalformedURLException 
     */
    public boolean sendApplyMail(HttpServletRequest request,
            String rma_line_sys_id,String tpm_id, String lang) throws MalformedURLException 
    {
    	final String BMW_RMA_APPLY_MAIL_ID="M3345";
		String url = "/MSS/sendMailAction.do?method=sendMail&funcId=" + BMW_RMA_APPLY_MAIL_ID 
			+ "&lang=" + lang 
			+ "&RMA_LINE_SYS_ID="+ rma_line_sys_id;
 

		String moduleURL = WebUtil.getRootUrl(request);


		// send auto mail to SAM
		DownPage downPage = new DownPage();

		URL oUrl = new URL(moduleURL + url);
		downPage.setUrl(oUrl);
		// send mail by invoking web url
		downPage.download();
		
		
 
        return true;
    }

    /**
     * get RMA shipping address email by RMA Id
     *
     * @param db: DB
     * @param rma_sys_id: RMA ID
     * @return: shipping address email if exists, else empty string
     * @throws SQLException
     */
    public String getShipingEmail(DBBean db, String rma_sys_id) throws SQLException {
        String emailAdd = "";
        String sql = " SELECT ad.e_mail"
                + "   FROM rma_main m, org_address ad, rma_detail d"
                + "  WHERE m.RMA_BATCH_SYS_ID = d.RMA_BATCH_SYS_ID "
                + "  and m.CUSTOMER_SYS_ID  = ad.org_id"
                + "    AND ad.addr_type = '1'"
                + "    AND d.RMA_LINE_SYS_ID = '" + rma_sys_id + "'";

        Vector<Hashtable<String, Object>> temp = db.getQuery(sql, null);
        if (null != temp) {
            emailAdd = ( temp.get(0)).get("E_MAIL").toString();
            if (null == emailAdd) {
                emailAdd = "";
            }
        }
        return emailAdd;
    }

    /**
     * get TPM window mail by RMA ID
     *
     * @param db: db
     * @param rma_Line_sys_id: RMA ID
     * @return: window mail if exists
     * @throws SQLException
     */
    public String getTPMWindowEmail(DBBean db, String rma_Line_sys_id) throws SQLException {
        String emailAdd = "";
        String sql = " SELECT org_window_mail E_MAIL "
                + "   FROM organization o "
                + "  WHERE o.org_id =(select depot_sys_id "
                + " from rma_detail rd , rma_main rm "
                + " where rm.rma_batch_sys_id = rd.rma_batch_sys_id and rd.rma_line_sys_id ='" + rma_Line_sys_id + "')";

        Vector<Hashtable<String, Object>> temp = db.getQuery(sql, null);
        if (null != temp) {
            emailAdd = ( temp.get(0)).get("E_MAIL").toString();
            if (null == emailAdd) {
                emailAdd = "";
            }
        }
        return emailAdd;
    }

    /**
     * get cc mail by function ID
     *
     * @param db: db
     * @param rma_Line_sys_id: RMA ID
     * @return: window mail if exists
     * @throws SQLException
     */
    public String getCCEmail() throws SQLException {
        String emailAdd = "";
        String sql = " SELECT * from AUTO_EMAIL_SETUP where FUNC_ID = 'M3345'";

        Vector<Hashtable<String, Object>> temp = oDB.getQuery(sql, null);
        if (null != temp) {
            emailAdd = ( temp.get(0)).get("CC_TO").toString();
            if (null == emailAdd) {
                emailAdd = "";
            }
        }
        return emailAdd;
    }

     /**
     * get TPM window mail by RMA ID
     *
     * @param db: db
     * @param rma_Line_sys_id: RMA ID
     * @return: window mail if exists
     * @throws SQLException
     */
    public Vector<Hashtable<String, Object>> getAnthonyEmail(DBBean db) throws SQLException { 
        String sql = " SELECT EMAIL from AUTO_EMAIL_SETUP where func_id = 'M3345'";

        Vector<Hashtable<String, Object>> antonyEmailList = db.getQuery(sql, null);

        return antonyEmailList;
    }
 
 

    /**
     * get RMA Department wording.
     *
     * @param db
     * @param lang
     * @return
     * @throws SQLException
     */
    public String getRMADepartment(DBBean db, String lang) throws SQLException {
        String sql = "select TAG_VALUE from msg_tag_list where TAG_KEY = 'WEB.SERVICEDEPARTMENT' and lang = '" + lang + "'";
        Vector<Hashtable<String, Object>> result = db.getQuery(sql, null);
        return (String) ( result.get(0)).get("TAG_VALUE");
    }
    
    /**
     * get part number by SN
     *
     * @param sn String
     */
    public  Vector<Hashtable<String,Object>> getPartInfoBySN(String sn,String category) throws SQLException 
    { 
    	String sql = "  select ITEM_PN_SYS_ID com_part_sys_id from BMW_ORDER_PACK_ITEM where ITEM_SN ='" + sn.trim().toUpperCase() + "' and CATEGORY_SYS_ID = '"+category+"'";
    	
    	Vector<Hashtable<String,Object>> vList =  oDB.getQuery(sql,null); 
    	if(vList==null){
    		sql = "   select  c.com_part_sys_id, c.com_model_id, c.com_part_id, to_char(g.ship_date, 'yyyy-mm-dd') ship_date,"
                + "        mss_util.code2name (c.com_model_id, 'model') com_model_name,g.WARRANTY_EXPIRED_DATE"
                + "        ,case when g.WARRANTY_EXPIRED_DATE>sysdate then '0' else '1' end warranty"
                + "         from GS_DW_WARRANTY_DETAILS  g, com_part c where serial_number='" + sn + "' AND g.ITEM_NUMBER = c.com_part_id"
                + "         order by WARRANTY_EXPIRED_DATE desc";
    		vList = oDB.getQuery(sql, null);
    	}
    	return vList; 
    }

    public void getImagesList(String userCategory) throws Exception {  
        
        String sql="  select r.FILE_ID,r.REFERENCE_ID, MSS_UTIL.GET_CODENAME('BMW_CATEGORY','"+userCategory.trim()+"') BMW_CATEGORY , "
        	+ "	replace(replace(reference_id,'BMW_HELP_"+userCategory.trim()+"',''),'_','') model_name "
    		+ "   from upload_file r where reference_id like 'BMW_HELP_"+userCategory.trim()+"%' order by model_name,File_ID"; 
        List<Map<String, Object>> imagesList = oDB.getQueryByNamedParam(sql, null);
        
        
        sql = "  select distinct replace(replace(reference_id,'BMW_HELP_"+userCategory.trim()+"',''),'_','') model_name "
        		+ "   from upload_file r where reference_id like 'BMW_HELP_"+userCategory.trim()+"%' order by model_name"; 
        List<?> modelNameList = oDB.getQueryByNamedParam(sql, null);  
    
        if(imagesList!=null){
	        Map<String, Object> hImagesDetail = imagesList.get(0);   
	        form.setUserCategoryName(hImagesDetail.get("BMW_CATEGORY").toString());
	        form.setImagesList(imagesList);
	        form.setFieldNames(modelNameList);
        }
    }

    
    
}
