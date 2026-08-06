package com.getac.gss.web.m1000.m1800;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.ActionForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.getac.gss.service.rma.RMAQueryBean;
import com.getac.gss.web.GSSBaseController;
//import com.getac.gss.service.rma.RMAQueryBean;
import com.mitac.db.DBBean;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.CookieUtil;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.NullTranslator;

import MSS.Query.UnitWarrantyInfoBean;

/**
 * M1801 Search SN to search unit warranty and rma history by serial number
 * @author LianFei
 *
 */
@Controller
public class M1801SearchSNAction extends GSSBaseController
{
	private final Map<String, Object> m1801Map = JavaLangUtil.buildMap(
			"m1801SearchSN", "/M1000/M1100/M1801SearchSN.jsp",
			"m1801SearchSNWithLogin", "/GUSAWeb/web/pages/M1801SearchSN.jsp",
			"m1801SearchSNNA", "/M1000/M1100/M1801SearchSNNA.jsp",
			"m1801SearchVideoSN", "/GUSAWeb/web/pages/M1801SearchVideoSN.jsp"
	);

	/**
	 * Controller entry point for M1801 Search SN Action
	 */
	@RequestMapping(value = {"/m1801SearchSNAction", "/m1801SearchSNAction.do"}, method = { RequestMethod.POST, RequestMethod.GET })
	public String execute(@ModelAttribute("m1801SearchSNForm") M1801SearchSNActionForm form, HttpServletRequest request,
						  HttpServletResponse response, Model model) {
		String fw = super.execute(form, request, response);
		model.addAttribute("m1801SearchSNForm", form);
		Object mapFw = m1801Map.get(fw);
		return null != mapFw ? mapFw.toString() : fw;
	}

	@Override
	public String processAction(ActionForm form, HttpServletRequest request,
		HttpServletResponse response, DBBean oDB) throws SQLException, IOException
	{
		M1801SearchSNActionForm m1801Form = (M1801SearchSNActionForm) form;
		String method = m1801Form.getMethod();
		String nextPage = "m1801SearchSN";
		
		//check cookie first
		CookieUtil cookieUtil  = new CookieUtil(request,response);
		Cookie cookie=cookieUtil.getCookie("NACountry");
		if(null!=cookie){
			String cookieVal =   cookie.getValue();
			if(!cookieVal.isEmpty()){
				nextPage = "m1801SearchSNNA";
			}
		}
		
		//check if user login
		HttpSession session = request.getSession(false);
		String isVideo = "false";
		if(null!=session){
            isVideo=NullTranslator.avoidNull(session.getAttribute("isVideo"));
			String com_sys_id = (String) session.getAttribute("com_sys_id");
			if(StringUtils.isNotEmpty(com_sys_id)){
//				String country = NullTranslator.avoidNull(session.getAttribute("org_country"));
				String isKA = NullTranslator.avoidNull(session.getAttribute("is_KA"));
				String isGSS2 = NullTranslator.avoidNull(session.getAttribute("isGSS2"));
				if(isGSS2.equals("true")|| isKA.equals("Y")||isVideo.equals("true"))//only open GSS 2.0 to  canada, or KA Customer
					nextPage = "m1801SearchSNWithLogin";
			}
		}
		
		
		if ("searchSN".equals(method))
		{
			String sn = NullTranslator.avoidNull(m1801Form.getSn()).trim();
			//get swap original sn
			UnitWarrantyInfoBean warrantyBean = new UnitWarrantyInfoBean();
            // sn= warrantyBean.getOriginSn(oDB,sn);

			// search sn warranty
            //check video case, if it is video component, use its system sn
			RMAQueryBean queryBean = new RMAQueryBean();
			Map<String,Object> vrItemInfo=queryBean.getVRItemInfo(oDB, sn);
        	String systemSn = sn;
        	if(null!=vrItemInfo)
        	{
        		systemSn = NullTranslator.avoidNull(vrItemInfo.get("SYSTEM_SN"));
        	}
        	else{
                List<Map<String, Object>> prodInfo = warrantyBean.getProductInfoList(sn, oDB);
                //not found shipment info, check if it is detachable KC
                if(CollectionUtils.isEmpty(prodInfo)&& warrantyBean.isDetachableKC(sn,oDB)){
                    //check key component sn
                    Map<String, Object> snInfo = warrantyBean.getSystemSNByKCSN(oDB, sn);
                    if(null!=snInfo) {
                        systemSn = (String)snInfo.get("SN");
                    }
                }
            }
        	
			warrantyBean.setIsVideo(isVideo.equals("true"));
			List<Map<String, Object>> warrantyList = warrantyBean.getWarrantyInfoList( systemSn,oDB);
			if(null!=vrItemInfo && CollectionUtils.isNotEmpty(warrantyList)) {
				warrantyList.get(0).put("SN", sn);
				warrantyList.get(0).put("MODEL", vrItemInfo.get("MODEL"));
				//warrantyList.get(0).put("BATTERY_WARRANTY_EXPIRED_DATE","");
				String batteryWarrantyModel = NullTranslator.avoidNull(new ConfigSet().getConfig("VIDEO_BATTERY_WARRANTY_MODEL"));
				// set Battery Warranty Expiration Date 
				if (StringUtils.isNotEmpty(batteryWarrantyModel)
						&& batteryWarrantyModel.contains(NullTranslator.avoidNull(vrItemInfo.get("MODEL_NAME")))) {
					Date shipDate = warrantyBean.getExpiryDate(sn, oDB, "VIDEO_BATTERY");
					warrantyList.get(0).put("BATTERY_WARRANTY_EXPIRED_DATE", shipDate);
				}
			}
			m1801Form.setStandardWarrantyList(warrantyList);
			//search sn pss
			warrantyList = warrantyBean.getPsWarrantyFromOracleList(oDB, sn);
			m1801Form.setPsWarrantyList(warrantyList);
		}
		if("m1801SearchSN".equals(nextPage) && isVideo.equals("true") )
			nextPage = "m1801SearchVideoSN";
			
		return nextPage;
	}
	
	/**
	 * override check Login. Don't restrict query SN with Login
	 */
	@Override
	public boolean checkLogin()
	{
		return false;
	}	
}
