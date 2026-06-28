package MSS.M7000.M7480;

import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionForm;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.ActionForward;
import com.mitac.db.DBBean;
import javax.servlet.http.HttpSession;
import java.util.Vector;
import com.mitac.struts.MSSAction;
import MSS.Query.InitFormUtilBean;
import java.util.Hashtable;

public class M7478Action
	extends MSSAction
{
	public ActionForward processAction(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response, DBBean db) throws Exception
	{

		HttpSession session = request.getSession(true);
		String empSysId = (String) session.getAttribute("emp_sys_id");
		String com_id = (String) session.getAttribute("com_sys_id");

		M7478ActionForm m7478Form = (M7478ActionForm) form;
		String sub = "";
		String nextPage = "M7478SPQuoteAuthorizeList";
		if (m7478Form.getSub() != null)
			sub = m7478Form.getSub();
		m7478Form.setStrMessage("");
		M7478Bean oBean = new M7478Bean(m7478Form, empSysId);
		InitFormUtilBean initBean = new InitFormUtilBean();
		Vector<Hashtable<String,Object>> empInfo = null;
		if (empSysId == null)
		{
			empInfo = initBean.getEmpIdByComId(db, com_id);
			oBean.setEmpSysId((empInfo.get(0)).get("EMP_SYS_ID").toString());
		}

		if (sub.equals(""))
		{
			Vector<Hashtable<String,Object>> spOpenOrderList = oBean.getSpWaitApproveOrderList(db,com_id);//2 : SP_SALE_ORDER_STATUS is Pending for Approve
			m7478Form.setDepotName(initBean.getTpmNameByCustomerId(db,com_id));
			m7478Form.setSpApproveOrderList(spOpenOrderList);
			nextPage = "M7478SPQuoteAuthorizeList";
		}
		if (sub.equals("Web"))
		{
			Vector<Hashtable<String,Object>> spOpenOrderList = oBean.getSpWaitApproveOrderListByCustoemrID(db,com_id);//2 : SP_SALE_ORDER_STATUS is Pending for Approve
			m7478Form.setDepotName(initBean.getTpmNameByCustomerId(db,com_id));
			m7478Form.setSpApproveOrderList(spOpenOrderList);
			nextPage = "M7478SPQuoteAuthorizeList";
		}
		else if (sub.equals("doEntry"))
		{
			Vector<Hashtable<String,Object>> spOpenOrderDetailList = oBean.getSpOrderDetail(db);
			m7478Form.setSpApproveOrderDetailList(spOpenOrderDetailList);
			m7478Form.setPo_number((spOpenOrderDetailList.get(0)).get("PO_NUMBER").toString());
			m7478Form.setPoDate((spOpenOrderDetailList.get(0)).get("PO_DATE").toString());
//			m7478Form.setStrRemark((spOpenOrderDetailList.get(0)).get("REMARKS").toString());
			nextPage = "M7478SPQuoteAuthorizeDetail";
		}
		else if (sub.equals("doApprove"))
		{
			oBean.approveSPOrderLine(db,empSysId,com_id);
			String sendToEmail = oBean.sendEmail(db,"approved");
			m7478Form.setStrMessage(sendToEmail);

			nextPage = "M7478Success";
		}
		else if (sub.equals("doReject"))
		{
			oBean.rejectSPOrderLine(db);
			String sendToEmail = oBean.sendEmail(db,"rejected");
			m7478Form.setStrMessage(sendToEmail);

			nextPage = "M7478Success";
		}

        return mapping.findForward(nextPage);
	}
}
