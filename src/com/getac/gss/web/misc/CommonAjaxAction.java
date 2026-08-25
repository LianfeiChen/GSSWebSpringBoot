package com.getac.gss.web.misc;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.getac.gss.models.CommonAjaxResult;
import com.getac.gss.web.GSSBaseController;
import org.apache.struts.action.ActionForm;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.mitac.db.DBBean;
import com.mitac.utils.NullTranslator;

import MSS.M3000.M3300.M3347Bean;
import org.json.JSONObject;

/**
 * common Ajax Action
 * @author lianfei.chen
 *
 */

@RestController
public class CommonAjaxAction extends GSSBaseController
{
	@RequestMapping(value = "/commonAjaxAction", method = { RequestMethod.POST, RequestMethod.GET }, produces = MediaType.APPLICATION_JSON_VALUE)
	public CommonAjaxResult execute(@ModelAttribute("commonAjaxForm") CommonAjaxActionForm form,
	                                HttpServletRequest request, HttpServletResponse response) {
		super.execute(form, request, response);
		return (CommonAjaxResult) form.getObjResult();
	}

   /*
     * Action Process procedure
     */
	@Override
	public String processAction(ActionForm actionForm, HttpServletRequest request,
			HttpServletResponse response, DBBean db) throws IOException, SQLException
	{
		CommonAjaxActionForm form = (CommonAjaxActionForm)actionForm;
		CommonAjaxServiceBean ajaxBean = new CommonAjaxServiceBean(db);
		String method = form.getMethod();
		Object resultData = null;
		String msg="Invalid Request!";
		if("getAddress".equals(method))
		{
			//get address by address id
			String addressId = form.getAddressId();
			resultData = ajaxBean.getAddressById(addressId);
		}
		else if("getUnitInfoBySn".equals(method))
		{
			//get Model, PN by Sn
			String sn = form.getSn();
			resultData = ajaxBean.getUnitInfoBySn(sn);
		}
		else if("getCategoryList".equals(method))
		{
			//get category list
			resultData=ajaxBean.getCategory(form.getBuSite(), form.getRmaGroup(), form.getLang());
		}
		else if("getModelList".equals(method))
		{
			//get model list by category
			resultData=ajaxBean.getModelList(form.getCategoryId());
		}
		else if("checkAdvancedExchangeSevice".equals(method))
		{
			//get AES/LUS warranty
			//return string "AES" if it has AES, "LUS" if it has LUS, else return ""
			String sn = form.getSn();
			resultData=NullTranslator.avoidNull(new M3347Bean(db).checkAESLUSWarranty(sn, db));
		}
		else if("checkUsername".equals(method))
		{
			String username = form.getUsername();
			resultData = ajaxBean.checkUserName(username);
		}

		CommonAjaxResult result = new CommonAjaxResult();
        if(resultData!=null){
			result.success = true;
			result.data = resultData;

        } else{
			result.success = false;
			result.message = msg;
		}
		form.setObjResult(result);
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

	@Override
	protected void outputJson(JSONObject jo, HttpServletResponse response) throws IOException
	{
		response.setContentType(MediaType.APPLICATION_JSON_VALUE + ";charset=UTF-8");
		response.getWriter().write(jo.toString());
		response.getWriter().flush();
	}

}

