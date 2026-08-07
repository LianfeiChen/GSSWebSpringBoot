/**
 * @author Lianfei
 * @version 2.0
 */

package com.getac.gss.web.m8000.m8100;

import java.util.Hashtable;
import java.util.Map;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionForm;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.getac.gss.service.rma.RMAQueryBean;
import com.getac.gss.web.GSSBaseController;
import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;
import com.mitac.utils.JavaLangUtil;
import com.mitac.utils.MSSException;

import MSS.M8000.M8130.M8130ActionForm;
import MSS.M8000.M8130.M8130Bean;
import MSS.M8000.M8130.M8130Select;

@Controller
public class M8130SearchAction extends GSSBaseController
{
	private final Map<String, Object> m8130Map = JavaLangUtil.buildMap(
			"m8130Search", "/M8000/M8130/M8130?functionId=m8130",
			"m8120RMA_Summary", "/M8000/M8120/M8120_RMA_Summary"
	);

	@RequestMapping(value = {"/m8130SearchAction", "/m8130SearchAction.do"}, method = { RequestMethod.POST, RequestMethod.GET })
	public String execute(@ModelAttribute("m8130ActionForm") M8130ActionForm form, HttpServletRequest request,
			HttpServletResponse response, Model model) {
		String fw = super.execute(form, request, response);
		model.addAttribute("m8130ActionForm", form);
		Object mapFw = m8130Map.get(fw);
		return null != mapFw ? mapFw.toString() : fw;
	}

	@Override
	public String processAction(ActionForm actionForm,
					HttpServletRequest request,
					HttpServletResponse response, DBBean oDB) throws Exception
	{
		M8130ActionForm m8130 = (M8130ActionForm) actionForm;
		HttpSession session = request.getSession(true);
		session.removeAttribute("sql_8130");
		String functionId =  m8130.getFunctionId();
		String com_id = (String) session.getAttribute("com_sys_id");

		//only process language en,cn,tw
		String sLang = MSSAction.getLang(request, session);
		sLang = MSSAction.getSelectBoxLang(sLang);

		M8130Select m8130Select = new M8130Select();
		Hashtable<String, Object>[] hashM8130 = null;
		Vector<Hashtable<String, Object>> vM8130 = null;
		m8130Select.setM8130(m8130);

		if (functionId.equals("m8130"))
		{
			//search rma
			m8130Select.setWebLoginComID(com_id);

			String sql_8130 = "";
			sql_8130 = m8130Select.getSQL(m8130.getDatetype(), sLang);

			vM8130 = oDB.getQuery(sql_8130 + " and rownum<101", null);
			if (null != vM8130)
			{
				hashM8130 = vM8130.toArray(new Hashtable[0]);
			}
			request.setAttribute("hashM8130", hashM8130);
			request.setAttribute("sql_8130", sql_8130);
			session.setAttribute("Search_SQL", sql_8130);
			return "m8130Search";
		}
		else if (functionId.equals("m8130_download"))
		{
			String sql_8130 = "";
			if (session.getAttribute("Search_SQL") != null)
				sql_8130 = (String) session.getAttribute("Search_SQL");
			else
				sql_8130 = m8130Select.getSQL(m8130.getDatetype());

			vM8130 = oDB.getQuery(sql_8130, null);
			if (null != vM8130)
			{
				hashM8130 = vM8130.toArray(new Hashtable[0]);
			}
			Vector<String> vTitle = oDB.getFields();// .getQueryColumns();

			M8130Bean oBean = new M8130Bean();

			oBean.clickExport(vTitle, hashM8130, response);
			return null;
		}
		else if (functionId.equals("showRMASummary"))
		{
			M8130Bean oBean = new M8130Bean();
			String tagLang = (String) session.getAttribute("TAG_LANG");
			// set application accessories.
			String APPLICATIONASSECC = "1";
			Vector<Hashtable<String, Object>> appVector = oBean.getAsseccories(oDB, m8130.getRma_line_sys_id(), tagLang, APPLICATIONASSECC);
			m8130.setRmaaccessory(appVector);
			m8130.setRmaAccOther(oBean.getAccessoriesOther(appVector));

			// set received accessories.
			String RECEIVEINGASSECC = "2";
			Vector<Hashtable<String, Object>> recvAssecc = oBean.getAsseccories(oDB, m8130.getRma_line_sys_id(), tagLang, RECEIVEINGASSECC);
			m8130.setRecvAccessory(recvAssecc);
			m8130.setRecvAccOther(oBean.getAccessoriesOther(recvAssecc));

			Map<String, Object> rmaDetail = new RMAQueryBean().getRMADetail(oDB, m8130.getRma_line_sys_id());
			if (null == rmaDetail) {
				throw new MSSException ("unable to find RMA:"+m8130.getRma_line_sys_id());
			}
			m8130.setRmaDetail(rmaDetail);

			return "m8120RMA_Summary";
		}
		else if(functionId.equals("INIT"))
		{
			return "m8130Search";
		}
		else
		{
			throw new MSSException ("Unsupported Action");
		}

	}
}

