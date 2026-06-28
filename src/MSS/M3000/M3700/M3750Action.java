package MSS.M3000.M3700;

import org.apache.struts.action.*;

import java.util.*;
import javax.servlet.http.*;
import MSS.Query.M3750Select;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.mitac.struts.MSSAction;
import com.mitac.db.DBBean;

public class M3750Action
	extends MSSAction
{
	public ActionForward processAction(ActionMapping mapping, ActionForm actionForm, HttpServletRequest request,
									   HttpServletResponse response,DBBean oDB) throws Exception
	{

		HttpSession session = request.getSession(true);
		String com_id = (String) session.getAttribute("com_sys_id");
		M3750ActionForm form = (M3750ActionForm) actionForm;
		M3750Select select = new M3750Select();
		String sub = form.getSub();
		String nextPage=null;
		if("SERACH_RMA".equals(sub))
		{
			String rmano = form.getRmano();
			select.setRmano(rmano);
			select.setCom(com_id);
			Vector<Hashtable<String,Object>> vRMAInfo = select.getSelect(oDB);
			form.setRmaList(vRMAInfo);
			nextPage = "m3750query";
		}
		else if("LAYOUT_ADDRESS_FORM".equals(sub))
		{
			select.setRmano(form.getRmano());
			select.setCom(com_id);
			Hashtable<String,Object> hAddr=select.getSelectAddrinfo(oDB);
			form.setShipAddr(hAddr);
			form.setCountryList(select.getCountryList(oDB));

			String strSQL = "select * from select_type_detail where type_id = 'CL0000159' order by select_id";

			Vector<Hashtable<String,Object>> vResult = oDB.getQuery(strSQL, null);
			ArrayList<String> arrVal =  new ArrayList<String>();
			ArrayList<String> arrLabel = new ArrayList<String>();
			arrVal.add("");
			arrLabel.add( "==Select==");
			if (vResult != null)
			{
				for (int i = 0; i < vResult.size(); i++)
				{
					arrVal.add( (String) (  vResult.get(i)).get("SELECT_ID"));
					arrLabel.add( (String) (  vResult.get(i)).get("SELECT_NAME"));
				}
				form.setShipByValues(arrVal);
				form.setShipByLabels(arrLabel);
			}


			if(null!=hAddr) {
				if (hAddr.get("COUNTRY") != null && ! ( (String) hAddr.get("COUNTRY")).equals(""))
					form.setCountry( (String) hAddr.get("COUNTRY"));
				if (hAddr.get("SHIP_BY") != null && ! ( (String) hAddr.get("SHIP_BY")).equals(""))
					form.setShipBy( (String) hAddr.get("SHIP_BY"));

			}
			nextPage = "m3750Modify";
		}
		else if("UPDATE_SHIP_ADDRESS".equals(sub))
		{
			select.updateShipAddress(oDB, form);
			nextPage = "m3750Success";
		}
		return mapping.findForward(nextPage);
	}
}
