package com.getac.gss.web.m6000.m6100;

 
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import MSS.Query.InitFormUtilBean;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.ActionForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.getac.gss.service.pss.PromotionCodeBean;
import com.getac.gss.service.utils.CommonUtil;
import com.getac.gss.web.GSSBaseController;
import com.mitac.db.DBBean;
import com.mitac.struts.GSSActionForm;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.DateUtils;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.NullTranslator;
import com.mitac.utils.WebUtil;

import MSS.Query.UnitWarrantyInfoBean;
import org.apache.struts.upload.FormFile;

@Controller
public class M6115ActivatePSSAction extends GSSBaseController {
	private final Map<String, Object> m6115Map = JavaLangUtil.buildMap(
			"m6115LayoutSearchSerialNumber", "/GUSAWeb/web/pages/M6115ActivatePromotionCodeProduct",
			"m6115LayoutUpload", "/GUSAWeb/web/pages/M6115ActivatePromotionCodeUpload",
			"m6115ActivatePromotionCode", "/GUSAWeb/web/pages/M6115ActivatePromotionCode",
			"m6115ActivatePromotionCodeSuccess", "/GUSAWeb/web/pages/M6115ActivatePromotionSuccess",
			"m6115LayoutUploadResult", "/GUSAWeb/web/pages/M6115ActivatePromotionUploadResult"
	);

	private final List<String> MULTI_LANG_LIST = new ArrayList<>(
			Arrays.asList(NullTranslator.avoidNull(new ConfigSet().getConfig("M6115_MULTIPLE_LANGUAGE")).split(",")));

	@RequestMapping(value = {"/activatePSS", "/activatePSS.do"}, method = { RequestMethod.POST, RequestMethod.GET })
	public String execute(@ModelAttribute("m6115ActivatePSSActionForm") M6115ActivatePSSActionForm form,
			HttpServletRequest request, HttpServletResponse response, Model model) {
		String fw = super.execute(form, request, response);
		model.addAttribute("m6115ActivatePSSActionForm", form);
		Object mapFw = m6115Map.get(fw);
		return null != mapFw ? mapFw.toString() : fw;
	}

	@Override
	public String processAction(ActionForm form, HttpServletRequest request,
			HttpServletResponse response, DBBean oDB) throws Exception {
		final String DEFAULT_LANG = "en";
		HttpSession session = request.getSession(true);
		
		String lang = request.getParameter("lang");
		if (StringUtils.isEmpty(lang)) {
			lang = (String) session.getAttribute("TAG_LANG");
			if (StringUtils.isEmpty(lang)) {
				lang = DEFAULT_LANG;
			}
		} else {
			session.setAttribute("TAG_LANG", lang);
		}
		if(!MULTI_LANG_LIST.contains(lang)){
			lang = DEFAULT_LANG;
		}
		M6115ActivatePSSActionForm oForm = (M6115ActivatePSSActionForm) form;
		String method = oForm.getMethod();
		String serialNumber = oForm.getSerialNumber();
		String nextPage = null;
		UnitWarrantyInfoBean warrantyBean = new UnitWarrantyInfoBean();
		PromotionCodeBean promotionCodeBean = new PromotionCodeBean();
		if (StringUtils.isEmpty(method) || "initializationPage".equalsIgnoreCase(method)
				|| "activateAnotherPromotionCode".equalsIgnoreCase(method)) {
			nextPage = "m6115LayoutSearchSerialNumber";
		} else if ("searchSerialNumber".equalsIgnoreCase(method)) {
			// get shipping record
			List<Map<String, Object>> warrantyList = warrantyBean.getWarrantyInfoList(serialNumber, oDB);
			if (CollectionUtils.isEmpty(warrantyList)) {
				nextPage = "m6115LayoutSearchSerialNumber";
				oForm.setMessage(CommonUtil.getMultiLanguageMsgTag("WEB.M6115.SerialNumberNotFound", lang, oDB),
						GSSActionForm.ERROR_MESSAGE);
			} else {
				// get warranty date
				Object oDate = warrantyList.get(0).get("WARRANTY_EXPIRED_DATE");
				Date expiryDate = (oDate instanceof Date) ? (Date) oDate : null;
				if (expiryDate != null && expiryDate.after(new Date())) {
					String model = getProductModel(oDB,serialNumber, oForm.getCustomerId());
					if (StringUtils.isEmpty(model)) {
						nextPage = "m6115LayoutSearchSerialNumber";
						oForm.setMessage(CommonUtil.getMultiLanguageMsgTag("WEB.M6115.ModelNotFound", lang, oDB),
								GSSActionForm.ERROR_MESSAGE);
					}
					else {
						oForm.setModel(model);
						// in warranty
						nextPage = "m6115ActivatePromotionCode";
					}
				} else {
					// out of warranty
					nextPage = "m6115LayoutSearchSerialNumber";
					oForm.setMessage(CommonUtil.getMultiLanguageMsgTag("WEB.M6115.SerialNumberOutOfWarranty", lang, oDB),
							GSSActionForm.ERROR_MESSAGE);
				}
			}
		} else if ("activatePromotionCode".equalsIgnoreCase(method)) {
			String promotionCode = oForm.getPromotionCode();
			Map<String, Object> promotionMap = promotionCodeBean.queryPromotionCode(promotionCode, oDB);
			//get getac model
			String model = this.getProductModel(oDB, serialNumber, null);
			if (promotionMap == null) {
				nextPage = "m6115ActivatePromotionCode";
				oForm.setMessage(CommonUtil.getMultiLanguageMsgTag("WEB.WrongPromotionCode", lang, oDB),
						GSSActionForm.ERROR_MESSAGE);
			} else if (StringUtils.isNotEmpty("" + promotionMap.get("REGISTERED_DATE"))) {
				nextPage = "m6115ActivatePromotionCode";
				oForm.setMessage(CommonUtil.getMultiLanguageMsgTag("WEB.PromotionCodeAlreadyUsed", lang, oDB),
						GSSActionForm.ERROR_MESSAGE);
			} else if(!promotionCode.substring(0,1).equals(StringUtils.substring(model,0,1))) {
				nextPage = "m6115ActivatePromotionCode";
				oForm.setMessage(CommonUtil.getMultiLanguageMsgTag("WEB.M6115.MODEL_CODE_NOT_MATCH", lang, oDB),
						GSSActionForm.ERROR_MESSAGE);
			}
			else{
				oForm.setPromotionInfo(promotionMap);
				promotionCodeBean.registrationSerialNumber(promotionCode, serialNumber, oForm.getCompanyName(),
						oForm.getContactEmail(), oDB);
				nextPage = "m6115ActivatePromotionCodeSuccess";
				oForm.setMessage(
						promotionCode + " "
								+ CommonUtil.getMultiLanguageMsgTag("WEB.M6115.ActivatePSSSuccess", lang, oDB),
						GSSActionForm.SUCCESS_MESSAGE);
				oDB.commit();
				UnitWarrantyInfoBean uwi = new UnitWarrantyInfoBean();
				Date warEndDate = uwi.getExpiryDate(serialNumber, oDB);
				if(null!=warEndDate) {
					String dateFmt = new ConfigSet().getConfig("JAVA_LANG_DATE_FORMAT");//"dd-MMM-yyyy"
					promotionMap.put("WARRANTY_END_DATE", DateUtils.formatDate(warEndDate, dateFmt));
				}
				String mailFuncId = "M6115_ACTIVATE_PROMOTION_CODE";
				Map<String, Object> params=JavaLangUtil.buildMap(
						"promotionCode", promotionCode,
						"customerId", oForm.getCustomerId()
				);
				WebUtil.sendMail(mailFuncId, "en", params, request);
			}
		}  else if ("layoutUploadSNs".equalsIgnoreCase(method)) {
			nextPage = "m6115LayoutUpload";
		} else if ("uploadSNs".equalsIgnoreCase(method)) {
			nextPage = "m6115LayoutUploadResult";
			FormFile snFile = oForm.getSnFile();
			if(snFile==null || snFile.getFileSize()<=0) {
				oForm.setMessage(CommonUtil.getMultiLanguageMsgTag("WEB.M6115.SerialNumberNotFound", lang, oDB),
						GSSActionForm.ERROR_MESSAGE);
				return nextPage;
			}
			ArrayList<String> resultList = new ArrayList<>();
			String msg = promotionCodeBean.uploadFile(oForm.getCompanyName(),oForm.getContactEmail(),snFile, oDB, lang, resultList);
			if(null!=msg){
				oDB.rollback();
				oForm.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
			}
			else {
				oDB.commit();
				msg = "Successfully registered below serial numbers.<br>"+ StringUtils.join(resultList, "<br>");
				oForm.setMessage(msg, GSSActionForm.SUCCESS_MESSAGE);
			}
        } else if ("getEmailContent".equalsIgnoreCase(method)) {
			String promotionCode = oForm.getPromotionCode();
			Map<String, Object> promotionMap = promotionCodeBean.queryPromotionCode(promotionCode, oDB);
			if (promotionMap != null) {
				UnitWarrantyInfoBean uwi = new UnitWarrantyInfoBean();
				serialNumber = NullTranslator.avoidNull(promotionMap.get("REGISTERED_SN"));
				Date warEndDate = uwi.getExpiryDate(serialNumber, oDB);
				if(null!=warEndDate) {
					String dateFmt = new ConfigSet().getConfig("JAVA_LANG_DATE_FORMAT");//"dd-MMM-yyyy"
					promotionMap.put("WARRANTY_END_DATE", DateUtils.formatDate(warEndDate, dateFmt));
				}
				oForm.setPromotionInfo(promotionMap);
				oForm.setSerialNumber(serialNumber);
				oForm.setContactEmail(NullTranslator.avoidNull(promotionMap.get("CONTACT_EMAIL")));
				oForm.setCompanyName(NullTranslator.avoidNull(promotionMap.get("COMPANY_NAME")));
			}
			String model = getProductModel(oDB,serialNumber, oForm.getCustomerId());
			if (StringUtils.isNotEmpty(model)) {
				oForm.setModel(model);
			}
			oForm.setMessage(
					promotionCode + " "
							+ CommonUtil.getMultiLanguageMsgTag("WEB.M6115.ActivatePSSSuccess", lang, oDB),
					GSSActionForm.SUCCESS_MESSAGE);
			nextPage = "m6115ActivatePromotionCodeSuccess";
		}
		return nextPage;
	}

	/**
	 * get product model by SN and customer Id
	 * @param db DBBean
	 * @param serialNumber sn
	 * @param customerId customer id, it is optional, can be null
	 * @return Getac Model or Customer Model
	 * @throws SQLException sql exception
	 */
	private String getProductModel(DBBean db, String serialNumber, String customerId) throws SQLException {
		final String VW_CUSTOMER_ID="698";
		final String VW_MODEL_MAP="VW_MODEL";
        UnitWarrantyInfoBean warrantyBean = new UnitWarrantyInfoBean();
        List<Map<String, Object>> productList = warrantyBean.getProductInfoList(serialNumber, db);
        if (!CollectionUtils.isEmpty(productList)) {
            String model=NullTranslator.avoidNull(productList.get(0).get("MODEL"));
            if(VW_CUSTOMER_ID.equals(customerId)){
            	//use customer model
	            String mapValue = InitFormUtilBean.getCommonMapItemValue(db, VW_MODEL_MAP, model);
	            if(null!=mapValue)
	            	model = mapValue;
            }
            return model;
        }
        else
            return null;
    }
	/**
	 * No login required
	 */
	@Override
	public boolean checkLogin() {
		return false;
	}

}
