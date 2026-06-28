package com.getac.gss.web.kasp_action;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.commons.io.FileUtils;


import com.getac.gss.dao.kasp_dao.BiosDriverDao;
import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;
import com.mitac.utils.MSSException;

import org.json.JSONArray;

public class BiosDriverAction extends MSSAction {

	/**
	 *action process, main entrance of the Action 
	 */
	@Override
	public ActionForward processAction(ActionMapping mapping, ActionForm form, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException, MSSException, IOException {
		
		BiosDriverActionForm downloadActionForm = (BiosDriverActionForm) form;
		String method = downloadActionForm.getMethod();
		String customerName=(String)request.getSession().getAttribute("ka_customer_name");
		BiosDriverDao downloadDao=new BiosDriverDao();
		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		
		if ("getModelList".equals(method)){
			String productTypeName=downloadActionForm.getProductTypeName();
			List<Map<String, Object>> modelList = downloadDao.getModelList(productTypeName,customerName, db);
			out.println(new JSONArray(modelList).toString());
			out.flush();
		}else if("getFilesByCatalog".equals(method)){
			String productTypeName=downloadActionForm.getProductTypeName();
			String productCategoryName=downloadActionForm.getProductCategoryName();
			List<Map<String,Object>> fileList=downloadDao.getFilesByCatalog(productTypeName, productCategoryName, db);
			if(fileList!=null&&fileList.size()!=0){
				SimpleDateFormat format=new SimpleDateFormat("MM dd,yyyy");
				for(Map<String,Object> map:fileList){
					Date date=(Date)map.get("LASTUPDATETIME");
					map.put("LASTUPDATETIME", format.format(date));
					//change file size to human readable size
					double fileSize = ((Number)map.get("FILESIZE")).doubleValue();
					String sizeStr=FileUtils.byteCountToDisplaySize((long)fileSize);
					map.put("FILESIZE",sizeStr);
				}
			}
			out.println(new JSONArray(fileList).toString());
			out.flush();
		}else if("getFilesBySn".equals(method)){
			String serial_number=downloadActionForm.getSerial_number();
			List<Map<String,Object>> fileList=downloadDao.getFilesBySn(serial_number, db);
			if(fileList!=null&&fileList.size()!=0){
				SimpleDateFormat format=new SimpleDateFormat("MM dd,yyyy");
				for(Map<String,Object> map:fileList){
					Date date=(Date)map.get("LASTUPDATETIME");
					if(null!=date)
						map.put("LASTUPDATETIME", format.format(date));
					
					//change file size to human readable size
					if(null!=map.get("FILESIZE"))
					{
						double fileSize = ((Number)map.get("FILESIZE")).doubleValue();
						String sizeStr=FileUtils.byteCountToDisplaySize((long)fileSize);
						map.put("FILESIZE",sizeStr);
					}
				}
			}
			out.println(new JSONArray(fileList).toString());
			out.flush();
		}else if("init".equals(method)){
			return mapping.findForward("biosDriverPage");
		}
		else if("downloadAWS".equals(method)){
			//download ESEP item from AWS cloud
			
		}
		out.close(); 
		return null;
	}
	// let service.getac.us to access getFilesBySn
    public boolean checkLogin(ActionForm form)
    {
        BiosDriverActionForm oForm = (BiosDriverActionForm) form;
        return !"getFilesBySn".equals(oForm.getMethod());
    }
 
}
