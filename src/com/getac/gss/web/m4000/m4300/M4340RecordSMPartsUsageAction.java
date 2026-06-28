package com.getac.gss.web.m4000.m4300;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

 
import com.getac.gss.service.rma.RMACreationBean;
import com.getac.gss.service.rma.RMAQueryBean;
import com.mitac.db.DBBean;
import com.mitac.excel.HandleExcel;
import com.mitac.struts.GSSActionForm;
import com.mitac.struts.MSSAction;
import com.mitac.utils.*;

import MSS.Query.Export2Excel;
import MSS.Query.UnitWarrantyInfoBean;

/**
 * Create USA/Canada RMA action
 * @author LianFei
 *
 */

public class M4340RecordSMPartsUsageAction extends MSSAction
{

	
	/**
	 * for send Email, we don't need to check login
	 */
	@Override
	public boolean checkLogin(ActionForm form)
	{
		M4340RecordSMPartsUsageActionForm m3210Form = (M4340RecordSMPartsUsageActionForm)form;
		if("getEmailContent".equalsIgnoreCase(m3210Form.getMethod()))
			return false;
		
		return true;
	}

	 
	
	/**
	 * throw error message when sn was not found
	 * @param actionForm
	 * @param nextPage
	 * @param mapping
	 * @return
	 */
	private ActionForward throwError(M4340RecordSMPartsUsageActionForm actionForm, String nextPage,ActionMapping mapping, 
		String message , HttpSession session)
	{
		if(message==null)
			actionForm.setMessage("<span>The serial number you entered was not found.</span><br/>"
			+ "<span>Please contact Getac Help Desk at "+session.getAttribute("gro_service_contact")+"  to create the order.</span>",
			GSSActionForm.ERROR_MESSAGE);
		else 
			actionForm.setMessage(message, GSSActionForm.ERROR_MESSAGE);
		return mapping.findForward(nextPage);
	}
 
	/**
	 *action process, main entrance of the Action 
	 */
	@Override
	public ActionForward processAction(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException, MSSException, IOException 
	{
		String nextPage = "m4340RecordSMPartsUsage";

		M4340RecordSMPartsUsageActionForm form = (M4340RecordSMPartsUsageActionForm) actionForm;
		String method = form.getMethod();
		RMAQueryBean queryBean = new RMAQueryBean();
		HttpSession session = request.getSession(true);
		String emp_sys_id = (String) session.getAttribute("emp_sys_id");
		String com_sys_id = (String) session.getAttribute("com_sys_id"); 
		
		
		if ("layoutStockItems".equals(method))
		{
			//Layout Order Parts Item page
			String sn = NullTranslator.avoidNull(form.getSn()).toUpperCase().trim();
			if(!sn.isEmpty())
			{
				UnitWarrantyInfoBean warrantyBean = new UnitWarrantyInfoBean();
				//check warranty first
				List<Map<String, Object>> standardWarrantyList = warrantyBean.getWarrantyInfoList(sn,db);
				
//				Date expiryDate = warrantyBean.getExpiryDate(sn, db);
				if(CollectionUtils.isEmpty(standardWarrantyList))
				{
					return throwError(  form,   nextPage,  mapping,null,session );
				}
				Object oDate = standardWarrantyList.get(0).get("WARRANTY_EXPIRED_DATE") ;
				Date expiryDate = (oDate instanceof Date)?(Date)oDate:null;					
				if(null==expiryDate )
				{
					return throwError(  form,   nextPage,  mapping,null,session );
				}
				if(expiryDate.before(new Date()))
				{
					//out of warranty
					String msg="Error: <br>      SERIAL NUMBER [" + sn + "] "
                        + " is out of warranty. Can't use this parts for this serial number.";
	                return throwError(  form,   nextPage,  mapping,msg,session );
				}
					
				//search parts list by sn
				List<Map<String, Object>> pnInfoList = warrantyBean.getProductInfoList(sn,db);
				if(  CollectionUtils.isEmpty(pnInfoList))
					return throwError(  form,   nextPage,  mapping,null,session );
				String modelId="";
				String modelName="";
				for(Map<String, Object> pnInfoItem : pnInfoList)
				{
					String pn = pnInfoItem.get("ITEM_NUMBER")+"";
					if(pn.length()==12){
						modelId = NullTranslator.avoidNull(pnInfoItem.get("COM_MODEL_ID"));
						modelName = NullTranslator.avoidNull(pnInfoItem.get("MODEL"));
						break;
					}
				}
				if(modelId.isEmpty())
					return throwError(  form,   nextPage,  mapping,null,session );
				form.setModelName(modelName);				
				
	 
				//set available part stock list
				boolean isBatOOW=queryBean.isOOWBattery(db,sn);
				List<Map<String, Object>> list = queryBean.getSelfMaintainStockList( db, modelId,isBatOOW, com_sys_id);
				form.setPartsStockList(list);
				if(null==list)
					return throwError(form, nextPage, mapping, "Error: No stock available for "+modelName,session);
				 
			}
		}
		 
		else if ("usePart".equals(method))
		{
			String sn = NullTranslator.avoidNull(form.getSn()).toUpperCase().trim();
			String smPartId = form.getSmPartId();
			String msg=queryBean.canUsePart(db, sn, com_sys_id, smPartId);
			if(null!=msg)
				return throwError(  form,   nextPage,  mapping, "ERROR: "+msg,session );
			msg = new RMACreationBean().usePart(db, sn, smPartId, com_sys_id,emp_sys_id);
			if(null!=msg)
				return throwError(  form,   nextPage,  mapping, "ERROR: "+msg,session );
			form.setMessage("Stock is deducted successfully!", GSSActionForm.SUCCESS_MESSAGE);
		}
		 
		else if("exportStock".equals(method))
		{
			//export customer buffer stock
			List<Map<String, Object>> list =queryBean.getSelfMaintainStockList( db, null,false, com_sys_id);
			if(null!=list)
			{
				String[]aTitle={"MODEL","CATEGORY","PART_SPEC","TOTAL_RECEIVED_QTY","TOTAL_USE_QTY","STOCK BALANCE"};
				String[]aPrintOrder={"MODEL","CATEGORY","PART_SPEC","TOTAL_RECEIVED_QTY","TOTAL_USE_QTY","STOCK_QTY"};
				HSSFWorkbook wb = Export2Excel.ExportExcel(list, 
					Arrays.asList(aTitle), Arrays.asList(aPrintOrder), null);
				response.setContentType(HandleExcel.HSSF_CONTENT_TYPE);
				response.addHeader("Content-Disposition", "Attachment; Filename=\"SMStock.xls\"");
				//output excel to web
		        wb.write(response.getOutputStream());
				return null;				
			}
			else
			{
				form.setMessage("Not Self Maintain Stock available yet!", GSSActionForm.ERROR_MESSAGE);
			}
		}
		return mapping.findForward(nextPage);
	}
	
	 
	 
}
