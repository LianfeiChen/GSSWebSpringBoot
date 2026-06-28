package com.mitac.struts;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.mitac.db.DBBean;
import com.mitac.utils.NullTranslator;

import MSS.M3000.M3300.M3347Bean;
import org.json.JSONObject;

/**
 * common Ajax Action
 * @author lianfei.chen
 *
 */
public class CommonAjaxAction extends MSSAction
{
	
	   /*
     * Action Process procedure
     */
	@Override
    public ActionForward processAction(ActionMapping actionMapping,
            ActionForm actionForm,HttpServletRequest request,
            HttpServletResponse response, DBBean db) throws IOException, SQLException 
	{
		CommonAjaxActionForm form = (CommonAjaxActionForm)actionForm;
		CommonAjaxServiceBean ajaxBean = new CommonAjaxServiceBean(db, form);
		String method = form.getMethod();
		Object resultData = null;
		String msg="Invalid Request!";
		if(method.equals("getAddress"))
		{
			//get address by address id
			String addressId = form.getAddressId();
			resultData = ajaxBean.getAddressById(addressId);
		}
		else if(method.equals("getUnitInfoBySn"))
		{
			//get Model, PN by Sn
			String sn = form.getSn();
			resultData = ajaxBean.getUnitInfoBySn(sn);
		}
		else if(method.equals("getCategoryList"))
		{
			//get category list
			resultData=ajaxBean.getCategory(form.getBuSite(), form.getRmaGroup(), form.getLang());
		}
		else if(method.equals("getModelList"))
		{
			//get model list by category
			resultData=ajaxBean.getModelList(form.getCategoryId());
		}
		else if(method.equals("checkAdvancedExchangeSevice"))
		{
			//get AES/LUS warranty
			//return string "AES" if it has AES, "LUS" if it has LUS, else return "" 
			String sn = form.getSn();
			resultData=NullTranslator.avoidNull(new M3347Bean(db).checkAESLUSWarranty(sn, db));
		}
		else if(method.equals("checkUsername"))
		{
			String username = form.getUsername();
			resultData = ajaxBean.checkUserName(username); 
		}
		
		JSONObject root=new JSONObject();
        if(resultData!=null){
			root.put("success", true);
			root.put("data", resultData);
        	
        } else{
			root.put("success", false);
			root.put("message", msg);
		}
		this.outputJson(root, response);
		return null;
	}
	
	/**
	 * don't check login when do ajax
	 */
	@Override
	public boolean checkLogin(ActionForm form)
	{
		return false;
	}	
 
}
