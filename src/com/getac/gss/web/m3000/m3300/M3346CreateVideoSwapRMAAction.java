package com.getac.gss.web.m3000.m3300;

import java.io.IOException;
import java.sql.SQLException;
import java.util.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.getac.gss.constants.RmaStatus;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.util.LabelValueBean;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.getac.gss.constants.USARMAShipPackage;
import com.getac.gss.service.rma.RMACreationBean;
import com.getac.gss.service.rma.RMAQueryBean;
import com.getac.gss.web.GSSBaseController;

import com.mitac.db.DBBean;
import com.mitac.struts.ActionFormEncoder;
import com.mitac.struts.GSSActionForm;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.ListTool;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;
import com.mitac.utils.WebUtil;

import MSS.M3000.M3300.M3347Bean;
import MSS.Query.UnitWarrantyInfoBean;

/**
 * Create Video RMA (swap rma)
 * @author LianFei
 *
 */
@Controller
public class M3346CreateVideoSwapRMAAction extends GSSBaseController
{
	private final Map<String, Object> m3346Map = JavaLangUtil.buildMap(
			"m3346CreateVideoSwapRMAProduct", "/GUSAWeb/web/pages/M3346CreateVideoSwapRMAProduct.jsp",
			"m3346CreateVideoSwapRMAAddress", "/GUSAWeb/web/pages/M3346CreateVideoSwapRMAAddress.jsp",
			"m3346CreateVideoSwapRMAConfirmation", "/GUSAWeb/web/pages/M3346CreateVideoSwapRMAConfirmation.jsp",
			"m3346CreateVideoSwapRMASuccess", "/GUSAWeb/web/pages/M3346CreateVideoSwapRMASuccess.jsp",
			"m3346CreateVideoSwapRMASuccessMail", "/M3000/M3300/M3346CreateVideoSwapRMASuccessMail.jsp"
	);

	/**
	 * Controller entry point for M3346 Create Video Swap RMA Action
	 */
	@RequestMapping(value = {"/m3346CreateVideoSwapRMAAction", "/m3346CreateVideoSwapRMAAction.do"}, method = { RequestMethod.POST, RequestMethod.GET })
	public String execute(@ModelAttribute("m3344CreateAESRMAForm") M3344CreateAESRMAActionForm form, HttpServletRequest request,
						  HttpServletResponse response, Model model) {
		String fw = super.execute(form, request, response);
		model.addAttribute("m3344CreateAESRMAForm", form);
		Object mapFw = m3346Map.get(fw);
		return null != mapFw ? mapFw.toString() : fw;
	}
	/**
	 * for send Email, we don't need to check login
	 */
	@Override
	public boolean checkLogin(ActionForm form)
	{
		M3344CreateAESRMAActionForm m3340Form = (M3344CreateAESRMAActionForm)form;
        return !"getEmailContent".equalsIgnoreCase(m3340Form.getMethod());
    }

	/**
	 * throw error message when sn was not found
	 * @param actionForm
	 * @param nextPage
	 * @param session
	 * @return
	 */
	private String throwError(M3344CreateAESRMAActionForm actionForm, String nextPage, HttpSession session)
	{
		actionForm.setMessage("<span>The serial number you entered was not found.</span><br/>"
			+ "<span>Please contact Getac Help Desk at "+session.getAttribute("gro_service_contact")+"  to submit the RMA.</span>",
			GSSActionForm.ERROR_MESSAGE);
		return nextPage;
	}
	
	/**
	 * prepare confirmation page information 
	 * @param actionForm
	 * @param db
	 * @throws SQLException
	 */
	private void prepareConfirmInfo(M3344CreateAESRMAActionForm actionForm, DBBean db) throws SQLException
	{
		//get item name
		String vrItemId = actionForm.getChosenVRItemId();
		String sql = "select item_name from  VERETOS_ITEM_CATEGORIES  where VERETOS_ITEM_ID=:VR_ITEM_ID";
		Map<String, Object> params = JavaLangUtil.buildMap("VR_ITEM_ID", vrItemId);
		List<Map<String, Object>> list = db.getQueryByNamedParam(sql, params);
		if(CollectionUtils.isNotEmpty(list))
			actionForm.setItemName(NullTranslator.avoidNull(list.get(0).get("ITEM_NAME")));
	
	}
 
 
	/**
	 *action process, main entrance of the Action 
	 */
	@Override
	public String processAction(ActionForm oform, HttpServletRequest request,
		HttpServletResponse response, DBBean db) throws SQLException, MSSException, IOException
	{
		M3344CreateAESRMAActionForm form = (M3344CreateAESRMAActionForm) oform;
		String method = form.getMethod();
		String nextPage = "m3346CreateVideoSwapRMAProduct";
		RMAQueryBean queryBean = new RMAQueryBean();
		HttpSession session = request.getSession(true);
		String emp_sys_id = (String) session.getAttribute("emp_sys_id");
		String com_sys_id = (String) session.getAttribute("com_sys_id");
		//decode action form, don't overwrite not empty fields
		new ActionFormEncoder().decodeActionForm(form, form.getFormEncode(), false);
		
		if ("layoutProduct".equals(method))
		{
			//Layout Product page
			// init problem list
			List<LabelValueBean> lvProblemList = new ArrayList<>();
			form.setProblemList(lvProblemList);
			//get SN
			String sn = NullTranslator.avoidNull(form.getSn()).toUpperCase().trim();
			if(!sn.isEmpty())
			{
				//check if it is already applied RMA
				M3347Bean m3347Bean = new M3347Bean(db);
	            Vector<Hashtable<String, Object>> duplicatedRMA = m3347Bean.isDuplicatedRMAApply(db, com_sys_id, sn);
	            if (null != duplicatedRMA) {
	                String rmaNo = (String) ( duplicatedRMA.get(0)).get("RMA_LINE_SYS_ID");

	                String msg="<font color=red size=+1> Error: <br> CANNOT create RMA again "
	                        + "because RMA [" + rmaNo + "] was already created for SERIAL NUMBER [" + sn + "]</font>";
	                form.setMessage(msg);
	            }
	            else
	            {
					//search SN
	            	//get swap original sn
	    			UnitWarrantyInfoBean warrantyBean = new UnitWarrantyInfoBean();
                    sn = warrantyBean.getOriginSn(db,sn); // get original sn
	    			String shipSn = warrantyBean.getVideoShippedSN(sn, db);
	    			if(null!=shipSn)
	    				sn = shipSn;
					warrantyBean.setIsVideo(true);
					Date expiryDate=warrantyBean.getExpiryDate(sn, db,"VIDEO");
					
					if(null==expiryDate)
					{
						//search by system_sn if it is BWC
						return throwError(  form,   nextPage, session );
					}
					if(expiryDate.before(new Date()))
					{
						//out of warranty
						String msg="Error: <br> CANNOT create Video RMA for "
							+ "	this SERIAL NUMBER [" + sn + "] "
	                        + "because it is out of warranty. Please contact Getac Video Solutions sales team to place order.";
		                form.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
					}
					else
					{
						//in warranty, search its items
						//check product_type
						Map<String, Object> itemInfo = queryBean.getSoldVRItems(db,sn);
						if(null!=itemInfo)
							form.setAvailableItems(Collections.singletonList(itemInfo));
						if(null==itemInfo)
						{
							String msg = "Error: This Serial Number is not Getac Video Item, "
								+ "	CANNOT Video RMA for it";
							form.setMessage(msg, GSSActionForm.ERROR_MESSAGE);
						}
						else {
							form.setChosenVRItemId((String)itemInfo.get("VERETOS_ITEM_ID"));
							form.setChosenItem((String)itemInfo.get("ITEM_NUMBER"));
							String lang = getLang(  request,   session);
							List<Map<String, Object>> problemList = queryBean.getVideoProblemList(db, form.getChosenVRItemId(), lang);
							lvProblemList = ListTool.convert2LabelValueList(problemList, "SYMPTOM_NAME", "SYMPTOM_CODE", true);
							form.setProblemList(lvProblemList);
						}
					}
	            }
			}
		}
		else if ("layoutAddress".equals(method))
		{
			//show default ship address of the customer
			Map<String, Object> shipAddr = queryBean.getDefaultAddress(emp_sys_id, com_sys_id, "1", db);
			String country = NullTranslator.avoidNull((String) shipAddr.get("COUNTRY"));
			form.setContactName((String) shipAddr.get("CONTACT_FIRNAME"));
			form.setCompanyName((String) shipAddr.get("COMPANY_NAME"));
			form.setCountry(country);
			form.setAddress1((String) shipAddr.get("ADDRL1"));
			form.setAddress2((String) shipAddr.get("ADDRL2"));
			form.setCity((String) shipAddr.get("CITY"));
			form.setState((String) shipAddr.get("STATE"));
			form.setPostalcode((String) shipAddr.get("POSTCODE"));
			form.setShipAddressId((String) shipAddr.get("ADDR_SYS_ID"));
			form.setPhone((String) shipAddr.get("TELEPHONE"));
			form.setEmail((String) shipAddr.get("E_MAIL"));
			//init country and state list
			List<Map<String, Object>> countryList = queryBean.getGRORMACountry(db,country);
			List<LabelValueBean> lvCountryList = ListTool.convert2LabelValueList(countryList, 
				"COUNTRY", "COUNTRY", false);
			form.setCountryList(lvCountryList);
			nextPage = "m3346CreateVideoSwapRMAAddress";
		}
		 
		else if("layoutConfirmation".equals(method))
		{
			prepareConfirmInfo(form,db );
			nextPage = "m3346CreateVideoSwapRMAConfirmation";
		}
		else if("finishRMA".equals(method))
		{
			//create an RMA if not created yet
			RMACreationBean createBean=new RMACreationBean();
			String rmaId  = createBean.createVideoRMA(db, form, com_sys_id, emp_sys_id, request,"VIDEO_SWAP");
			createBean.toggleRMAStatus(db, rmaId, true, "",0,
				"", USARMAShipPackage.NO_OWN_PACKAGE, RmaStatus.RMA_APPROVED.toString(), form.getUkIMS());
			form.setRmaId(rmaId);
			//commit db, then send mail
			db.commit();
			//send autoemail
			sendRMAMail(form,request);
			
			//init tpm address
			Map<String, Object> rmaInfo = queryBean.getRmaInfo(db,rmaId);
			if(null!=rmaInfo) {
				String tpmId = NullTranslator.avoidNull(rmaInfo.get("DEPOT_SYS_ID"));
				Map<String, Object> tpmAddr = queryBean.getOrgDefaultAddress(tpmId, "1", db);
				form.setTpmAddress(tpmAddr);
			}
			nextPage="m3346CreateVideoSwapRMASuccess";
		}
		else if("getEmailContent".equals(method))
		{
			String rmaId=form.getRmaId();
			Map<String, Object> rmaInfo = queryBean.getRmaInfo(db,rmaId);
			if(null!=rmaInfo) {
				form.setSn((String) rmaInfo.get("SERIAL_NUMBER"));
			}
			nextPage = "m3346CreateVideoSwapRMASuccessMail";
			return nextPage;
		}
		 
		//encode
		String msg = form.getMessage();
		form.setMessage(null);//not encode message
		String encode=new ActionFormEncoder().encodeActionForm(form,"formEncode");
		form.setFormEncode(encode);
		form.setMessage(msg);
		return nextPage;
	}
	
	  
	
	/**
	 * send auto email to customer and TPM Admin 
	 * @param actionForm
	 * @param request
	 */
	private void sendRMAMail( M3344CreateAESRMAActionForm actionForm, HttpServletRequest request)
	{
        String rma_Line_sys_id=actionForm.getRmaId();
        String funcId = "M3346_APPROVED_VIDEO_SWAP_RMA";
		Map<String, Object> params = JavaLangUtil.buildMap("RMA_LINE_SYS_ID", rma_Line_sys_id,
				"SN", actionForm.getSn());
		WebUtil.sendMail(funcId,"en", params, request);
	}
}
