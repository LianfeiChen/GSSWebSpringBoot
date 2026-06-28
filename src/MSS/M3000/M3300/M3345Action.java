package MSS.M3000.M3300;

import org.json.JSONObject;

import org.apache.struts.action.*;
import org.apache.struts.util.LabelValueBean;

import javax.servlet.http.*;

import com.mitac.struts.MSSAction;

import MSS.Query.RMAApplyBean;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.List; 
import java.util.Vector;

import com.mitac.db.DBBean;


/**
 * <p>Title:M3345 BMW Register RMA </p>
 * <p>Description: M3345 BMW Register RMA y</p>
 * <p>Copyright: Copyright (c) 2004-9-21</p>
 * <p>Company: </p>
 *
 */
public class M3345Action
        extends MSSAction {

    @Override
    public ActionForward processAction(ActionMapping actionMapping,
            ActionForm actionForm,
            HttpServletRequest request,
            HttpServletResponse httpServletResponse, DBBean oDB) throws Exception {
        M3345ActionForm form = (M3345ActionForm) actionForm;
        String sub = form.getSub();
        if(sub == null)
        	sub="";
        HttpSession session = request.getSession(false);
        String emp_sys_id = (String) session.getAttribute("emp_sys_id");
        String comid = (String) session.getAttribute("com_sys_id"); 
        String nextPage = "index";
 

        M3345Bean oBean = new M3345Bean(oDB, form);

        if (sub.equals("INIT")) {
 
            //acquire shipping address list
            oBean.setShipAddressDetail(comid,emp_sys_id);
 
            //acquire Symptom list
            List<LabelValueBean> lstSymptom = oBean.getSelectType("RMA_SYMPTOM");
            form.setSymptomList(lstSymptom);



            //acquire BMWCategory

            List<LabelValueBean> lstCategory = oBean.getSelectType("BMW_CATEGORY");
            form.setCategoryList(lstCategory);
            form.setUserCategory("R00035");

            List<String> showMessageCategoryList = oBean.getShowMessageCategoryId("BMW_CATEGORY");
            form.setShowMessageCategoryList(showMessageCategoryList); 
 
 
        } else if (sub.endsWith("APPLY")) {
            String tpm_id = ""; 
            tpm_id = new RMAApplyBean().calcTPM(oDB,form.getCountry(), comid,null,null, "AES");
            
            
            Vector<Hashtable<String,Object>> duplicatedRMA = oBean.isDuplicatedRMAApply(oDB, form.getTagNo(), form.getSerialnumber(),form.getUserCategory(),comid);
            if (null != duplicatedRMA) {
                String sn = "";
                String rmaNo = "";
                String tagNo = (String) ( duplicatedRMA.get(0)).get("ASSET_TAG");
                sn = (String) ( duplicatedRMA.get(0)).get("SERIAL_NUMBER");
                rmaNo = (String) ( duplicatedRMA.get(0)).get("RMA_LINE_SYS_ID");
                String category = (String) ( duplicatedRMA.get(0)).get("BMW_CATEGORY");

                request.setAttribute("message",
                        "<font color=red size=+1> Your RMA Application is not successful. <br>"
                        + "Because the [Asset Tag:"+tagNo+" OR SN:"+sn+", Category:"+category+"] has been applied on RMA[" + rmaNo + "]</font>");
                nextPage = "errormsg";
                return actionMapping.findForward(nextPage);
            }

                //normal RMA Apply, Because customer did not select car service. 
                String rma_Line_sys_id = oBean.applyRMA(form, comid, emp_sys_id, request, tpm_id);

                if (rma_Line_sys_id != null) {
                    oDB.commit();
                    nextPage = "m3345success";

                    oBean.setRmailDetail(rma_Line_sys_id);
                    //this TAG_LANG is for WEB RMA Registration auto-email
                    String lang = MSSAction.getLang(request, session);
                    if(!oBean.sendApplyMail(request, rma_Line_sys_id, tpm_id, lang))
                    	form.setEmailMessage("<FONT face=Arial size=3 color='red'>Sent eMail failed!</FONT>");
                    else 
                    	form.setEmailMessage("Email notification will be sent to you upon receipt of the RMA.");

                } else {
                    request.setAttribute("message",
                            "<font color=red size=+1> "+form.getUserCategoryName()+"'s PN can not found by Asset Tag["+form.getTagNo()+"]. </font>");
                    nextPage = "errormsg";
                }
        }
        else if(sub.endsWith("checkAssetTagNo")){
        	String assetTagNo = form.getTagNo();
        	String userCategory = form.getUserCategory();
        	HashMap<String, String> vBMWOrderList = oBean.getPartSysId(userCategory.trim().toUpperCase(), assetTagNo.trim().toUpperCase() );

    		JSONObject root=new JSONObject();
            if(vBMWOrderList!=null){
//                Hashtable<String,Object> htOrderList =  oDB.getQuery(sql,null).get(0);
    			root.put("success", true);
            	
            } else{
    			root.put("success", false);
    			root.put("message", "Asset Tag No found!");
    		}
    		this.outputJson(root, httpServletResponse);
    		return null;
        }
        else if(sub.endsWith("checkGetacSN")){
        	String sn = form.getSerialnumber();
            String category = form.getUserCategory(); 
//            String sql = "  select * from BMW_ORDER_PACK_ITEM where ITEM_SN ='" + sn.trim().toUpperCase() + "'";
//            Vector<Hashtable<String,Object>> vOrderList =  oDB.getQuery(sql,null);
//            if(vOrderList==null){ 
            Vector<Hashtable<String,Object>>	vOrderList = oBean.getPartInfoBySN(sn.trim().toUpperCase(),category);
//            }
    		JSONObject root=new JSONObject();
            if(vOrderList!=null){ 
    			root.put("success", true);
            	
            } else{
    			root.put("success", false);
    			root.put("message", "Part no found by SN!");
    		}
    		this.outputJson(root, httpServletResponse);
    		return null;
        }
        else if (sub.endsWith("viewDetail")){
        	MSSAction.getLang(request, session);//reset language
            oBean.setRmailDetail(form.getRma_line_sys_id());
        	form.setEmailMessage("Email notification will be sent to you upon receipt of the RMA.");
        	   nextPage = "m3345success";
        }
        else if(sub.endsWith("help")){

            String category = form.getUserCategory(); 
            oBean.getImagesList(category); 
            nextPage = "m3345_help";
        }
        return actionMapping.findForward(nextPage);
    }
}
