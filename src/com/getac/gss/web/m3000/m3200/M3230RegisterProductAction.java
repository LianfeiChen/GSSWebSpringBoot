package com.getac.gss.web.m3000.m3200;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.struts.action.ActionForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.getac.gss.service.rma.ProductRegistrationBean;
import com.getac.gss.web.GSSBaseController;

import com.mitac.db.DBBean;
import com.mitac.excel.HandleExcel;
import com.mitac.struts.GSSActionForm;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;

import MSS.Query.Export2Excel;

@Controller
public class M3230RegisterProductAction extends GSSBaseController
{
	private final Map<String, Object> m3230Map = JavaLangUtil.buildMap(
			"m3230RegisterProduct", "/GUSAWeb/web/pages/M3230RegisterProduct.jsp",
			"m3230RegisterProductDetail", "/GUSAWeb/web/pages/M3230RegisterProductDetail.jsp"
	);

	/**
	 * Controller entry point for M3230 Register Product Action
	 */
	@RequestMapping(value = {"/m3230RegisterProductAction", "/m3230RegisterProductAction.do"}, method = { RequestMethod.POST, RequestMethod.GET })
	public String execute(@ModelAttribute("m3230RegisterProductForm") M3230RegisterProductActionForm form, HttpServletRequest request,
						  HttpServletResponse response, Model model) {
		String fw = super.execute(form, request, response);
		model.addAttribute("m3230RegisterProductForm", form);
		Object mapFw = m3230Map.get(fw);
		return null != mapFw ? mapFw.toString() : fw;
	}
	//query limit number
	final int QUERY_LIMIT=-1;
	/**
	 *action process, main entrance of the Action 
	 */
	@Override
	public String processAction(ActionForm actionForm, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException, MSSException, IOException
	{
		M3230RegisterProductActionForm form = (M3230RegisterProductActionForm) actionForm;
		String method = form.getMethod();
		String nextPage = "m3230RegisterProduct";
		HttpSession session = request.getSession(true);
		String emp_sys_id = (String) session.getAttribute("emp_sys_id");
		String com_sys_id = (String) session.getAttribute("com_sys_id"); 
		ProductRegistrationBean prBean = new ProductRegistrationBean();
		
		if ("listSN".equals(method))
		{
			//list serial numbers
			nextPage = "m3230RegisterProductDetail";			
		}
		else if ("downloadResult".equals(method))
		{
			List<Map<String, Object>> snList = prBean.getRegisteredSNList(db, com_sys_id, 0,null,true);
			if(null==snList)
			{
				snList = new ArrayList<>();
			}
			String[]aTitle={"SERIAL_NUMBER","MODEL","REGISTERED_DATE","IN WARRANTY","WARRANTY EXPIRED DATE"};
			String[]aPrintOrder={"SN","MODEL","CREATE_DATE","IOW","WARRANTY_EXPIRED_DATE"};
			HSSFWorkbook wb = Export2Excel.ExportExcel(snList, 
				Arrays.asList(aTitle), Arrays.asList(aPrintOrder), null);
			response.setContentType(HandleExcel.HSSF_CONTENT_TYPE);
			response.addHeader("Content-Disposition", "Attachment; Filename=\"RegisteredSNList.xls\"");
			//output excel to web
	        wb.write(response.getOutputStream());
			return null;				
		}
		else if("addSN".equals(method))
		{
			String sn = NullTranslator.avoidNull(form.getSn()).toUpperCase().trim();
			//add a new sn
			if(prBean.checkSnFormat(sn))
				prBean.addSn(db, com_sys_id,sn, emp_sys_id,"");
			else
				form.setMessage("Invalid SN Format "+sn, GSSActionForm.ERROR_MESSAGE);
			nextPage = "m3230RegisterProductDetail";
		}
		else if ("deleteSN".equals(method))
		{
			String sn = NullTranslator.avoidNull(form.getSn()).toUpperCase().trim();
			//delete the selected sn
			prBean.deleteSn(db, com_sys_id,sn);
			nextPage = "m3230RegisterProductDetail";
		}
		else if ("uploadExcel".equals(method))
		{
			String msg=prBean.uploadSNs(db, form.getFileExcel(), com_sys_id, emp_sys_id);
			if(null!=msg)
				form.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
			else
				nextPage = "m3230RegisterProductDetail";
		}

		
		if("m3230RegisterProductDetail".equals(nextPage)){
			if("searchSN".equals(method))
			{
				String sn = NullTranslator.avoidNull(form.getSn()).toUpperCase().trim();
				List<Map<String, Object>> snList = prBean.getRegisteredSNList(db, com_sys_id, 0, sn,false);
				form.setRegisteredSNList(snList);
				int regCount= CollectionUtils.isEmpty(snList)?0:snList.size();
				form.setTotalSNCount(regCount);
			}
			else
			{
				//get totalSNCount, and registeredSNList
				int regCount=prBean.getTotalRegistedSNCount(db, com_sys_id);
				form.setTotalSNCount(regCount);
				List<Map<String, Object>> snList = prBean.getRegisteredSNList(db, com_sys_id, QUERY_LIMIT,null,false);
				form.setRegisteredSNList(snList); 
			}
		}
		 
		return nextPage;
	}
	
}
