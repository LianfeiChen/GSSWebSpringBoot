package com.getac.gss.web.m1000.m1400;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.ActionForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.getac.gss.service.utils.FAQUtil;
import com.getac.gss.web.GSSBaseController;
import com.mitac.db.DBBean;
import com.mitac.struts.GSSActionForm;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.NullTranslator;

import MSS.Query.UnitWarrantyInfoBean;

@Controller
public class M1415TechSupportFAQAction extends GSSBaseController {
	private final Map<String, Object> m1415Map = JavaLangUtil.buildMap(
			"m1415TechSupportFAQ", "/GUSAWeb/web/pages/M1415TechSupportFAQ.jsp"
	);

	/**
	 * Controller entry point for M1415 Tech Support FAQ Action
	 */
	@RequestMapping(value = {"/m1415TechSupportFAQAction", "/m1415TechSupportFAQAction.do"}, method = { RequestMethod.POST, RequestMethod.GET })
	public String execute(@ModelAttribute("m1415TechSupportFAQForm") M1415TechSupportFAQActionForm form, HttpServletRequest request,
						  HttpServletResponse response, Model model) {
		String fw = super.execute(form, request, response);
		model.addAttribute("m1415TechSupportFAQForm", form);
		Object mapFw = m1415Map.get(fw);
		return null != mapFw ? mapFw.toString() : fw;
	}

	@Override
	public String processAction(ActionForm actionForm, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException
	{
		M1415TechSupportFAQActionForm form = (M1415TechSupportFAQActionForm) actionForm;
		String method = form.getMethod();
		String nextPage = "m1415TechSupportFAQ";
		 
		if ("searchSN".equals(method))
		{
			//search sn model
			//check if SN is empty
			String sn = form.getSn();
			if(StringUtils.isEmpty(sn)) {
				form.setMessage("SN is empty!", GSSActionForm.ERROR_MESSAGE);
				return nextPage;
			}
			
			//search SN from shipped product list
			UnitWarrantyInfoBean warrantyBean = new UnitWarrantyInfoBean();
			List<Map<String, Object>> productList = warrantyBean.getProductInfoList(sn, db);
			if(CollectionUtils.isEmpty(productList)) {
				form.setMessage("Unable to find SN:"+sn+"!", GSSActionForm.ERROR_MESSAGE);
				return nextPage;
			}
			
			//get model name and id
			String modelId = NullTranslator.avoidNull(productList.get(0).get("COM_MODEL_ID"));
//			String modelName = NullTranslator.avoidNull(productList.get(0).get("MODEL"));
			if(modelId.isEmpty()) {
				form.setMessage("Unable to find FAQ items!", GSSActionForm.ERROR_MESSAGE);
				return nextPage;
			}

            String categoryId = NullTranslator.avoidNull(productList.get(0).get("PM_PART_CATEGORY_SYS_ID"));
            final String RUGGED_NB_CATEGORY_ID="R00035";
            if(!RUGGED_NB_CATEGORY_ID.equals(categoryId)){
                form.setMessage("No FAQ item found!", GSSActionForm.ERROR_MESSAGE);
                return nextPage;
            }
			
			FAQUtil faqUtil = new FAQUtil(db);
			List<Map<String, Object>> faqItems = faqUtil.findFAQItems(modelId);
			if(CollectionUtils.isEmpty(faqItems)) {
				form.setMessage("No FAQ item found!", GSSActionForm.ERROR_MESSAGE);
			}
			form.setFaqItems(faqItems);
		}
		return nextPage;
	}
}
