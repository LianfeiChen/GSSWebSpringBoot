package com.getac.gss.web.misc;

 

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;


/**
 * Create Common Mail Page Action. It is used for auot email to getMailContent
 * Ex: select  content from auto_email_setup r where func_id='M3347_APPROVED_CAR_TPM_MAIL'
 * its content is:
 * 	URL:/WEB/commonMailPageAction.do?lang_code=${lang}&RMA_LINE_SYS_ID=${RMA_LINE_SYS_ID}
 * 		&method=getMailContent&funcId=M3347_APPROVED_CAR_TPM_MAIL
 * 		&nextPage=/M3000/M3300/M3347RenaultCollectionMail.jsp
 * 		&pickupInfoSQL=select%20oa.*%20from%20rma_detail%20rd%2C%20org_address%20oa%20where%20oa.addr_sys_id%3Drd.pickup_address_id%20AND%20rd.rma_line_sys_id%3D%3ARMA_LINE_SYS_ID
 * 		&rmaInfoSQL=SELECT%20mss_util.get_codename%20(%27Warranty%27%2C%20rd.approve_iow)%20APPROVEIOW%2C%20rd.customer_sn%2C%0A%09%20%20%20rd.customer_def_rma%20CUSTOMER_TRACK_NUM%2C%20
 * 		DECODE%20(rm.depot_sys_id%2C%20%27com0021967%27%2C%20%27Y%27%2C%20%27N%27)%20IS_RLOGIC%2C%0A%09%20%20%20mss_util.code2name%20(RD.CATEGORY_SYS_ID%2C%20%27category%27)%20mitac_category%2C%0A%09%20%20%20
 * 		mss_util.code2name%20(RD.model_SYS_ID%2C%20%27model%27)%20mitac_model%2C%0A%09%20%20%20mss_util.code2name%20(RD.part_sys_id%2C%20%27partnumber%27)%20mitac_pn%2C%20
 * 		RD.RE_IMAGE%2C%20rd.rma_line_sys_id%2C%20rd.serial_number%2C%0A%09%20%20%20ORG_UTIL.GETADDRESS%20(rd.shipto_sys_id)%20SHIP_TO_ADDRESS%2C%0A%09%20%20%20
 * 		mss_util.translate_selecttype%20(%27GENERAL_CATEGORY%27%2C%20rd.return_by%2C%20%27en%27)%20returnby%2C%0A%09%20%20%20MSS_UTIL.GET_SYM_FULL_INFO%20(rd.rma_line_sys_id)%20
 * 		symptom_desc%0A%20%20FROM%20rma_detail%20rd%2C%20rma_main%20rm%0A%20WHERE%20rm.rma_batch_sys_id%20%3D%20rd.rma_batch_sys_id%20AND%20rd.rma_line_sys_id%20%3D%20%3ARMA_LINE_SYS_ID
 *  inside URL, it has lang_code, method=getMailContent, funcId, nextPage and the parameter SQL
 * @author LianFei
 */

public class CommonMailPageAction extends MSSAction
{
	/**
	 * for send Email, we don't need to check login
	 */
	@Override
	public boolean checkLogin(ActionForm form)
	{
		CommonMailPageForm m3340Form = (CommonMailPageForm)form;
		String method = m3340Form.getMethod();
		if("getMailContent".equalsIgnoreCase(method))
			return false;
		return true;
	}


	/**
	 *action process, main entrance of the Action, process SQLs and get page 
	 * @throws SQLException 
	 */
	@Override
	public ActionForward processAction(ActionMapping mapping, ActionForm form, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException  
	{
		String nextPage = null;

		CommonMailPageForm actionForm = (CommonMailPageForm) form;
		String method = actionForm.getMethod();
		if("getMailContent".equals(method))
		{
 			//get next page from url
			nextPage = request.getParameter("nextPage");
			
			//iterate all other parameters
			Map<String, String[]> paramMap = request.getParameterMap();
			
			if(null!=paramMap) {
				//convert map to Map<String,String> valueMap
				Map<String,String> valueMap= new HashMap<String,String>();
				for(Entry<String, String[]> entry:paramMap.entrySet()) {
					String paramName = entry.getKey();
					String[] paramVal = entry.getValue();
					if(!paramName.endsWith("SQL")) {
						valueMap.put(paramName, paramVal[0]);
						request.setAttribute(paramName, paramVal);
					}
				}
				
				for(Entry<String, String[]> entry:paramMap.entrySet()) {
					String paramName = entry.getKey();
					String[] paramVal = entry.getValue();
					if(paramName.endsWith("SQL")) {
						//this is a SQL
						String sql = paramVal[0];
						//clone the map
						HashMap<String, String> params = new HashMap<String,String>(valueMap);
						db.filterUselessParams(sql,params);
						List<Map<String, Object>> result = db.getQueryByNamedParam(sql, params);
						request.setAttribute(paramName, result);
					}
				}
			}
			
			return new ActionForward(nextPage);
		}
		 
		return null;
	}
}
