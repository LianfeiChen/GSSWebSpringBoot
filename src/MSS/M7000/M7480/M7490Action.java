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
import java.util.ArrayList;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import MSS.Query.Export2Excel;
import java.util.Hashtable;

public class M7490Action
	extends MSSAction
{
	public ActionForward processAction(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response, DBBean db) throws Exception
	{

		HttpSession session = request.getSession(true);
		String empSysId = (String) session.getAttribute("emp_sys_id");
		String com_id = (String) session.getAttribute("com_sys_id");

		M7490ActionForm m7490Form = (M7490ActionForm) form;
		String sub = "";
		String nextPage = "M7490";
		if (m7490Form.getSub() != null)
			sub = m7490Form.getSub();
		M7490Bean oBean = new M7490Bean(m7490Form, empSysId);
//		M7480Bean oBean_m7480 = new M7480Bean();
		InitFormUtilBean initBean = new InitFormUtilBean();

		ArrayList<String> valueList = new ArrayList<String>();
		ArrayList<String> labelList = new ArrayList<String>();
		valueList.add("");
		labelList.add("===Select===");
		initBean.getCountry(valueList, labelList, db);
		m7490Form.setCountryLabels(labelList);
		m7490Form.setCountryValues(valueList);


		m7490Form.setOrderStatusLabels(initBean.getSelectTypeLabelByTypeCode(db, "SP_SALE_ORDER_STATUS"));
        m7490Form.setOrderStatusValues(initBean.getSelectTypeValuesByTypeCode(db, "SP_SALE_ORDER_STATUS"));

 
		initBean.setTpmList(db,com_id);
		m7490Form.setDepotValues(initBean.getTpmValue());
		m7490Form.setDepotLabels(initBean.getTpmLabel());
 
		nextPage = "M7490";

		if (sub.equals("Web"))
		{
			m7490Form.setCustomerId(com_id);
			Vector<Hashtable<String,Object>> spOpenOrderDetailList = oBean.getSpSaleOrderList(db);
			m7490Form.setSpOrderList(spOpenOrderDetailList);
        }
		 if (sub.equals("doSearch"))
		{
			Vector<Hashtable<String,Object>> spOpenOrderDetailList = oBean.getSpSaleOrderList(db);
			m7490Form.setSpOrderList(spOpenOrderDetailList);
			nextPage = "M7490";
		} else if (sub.equals("orderDeatilInfo")) {
			Hashtable<String,Object> spOrderInfo = oBean.getSpSaleOrderInfo(db);
			Vector<Hashtable<String,Object>> spOpenOrderDetail = oBean.getSpSaleOrderDetail(db);
			Vector<Hashtable<String,Object>> spOrderShipment = oBean.getSpSaleOrderShipment(db);
			Vector<Hashtable<String,Object>> spOrderDeliveryNote = oBean.getSpSaleOrderDeliveryNote(db);
			m7490Form.setSpOrderInfo(spOrderInfo);
			m7490Form.setSpOrderDetail(spOpenOrderDetail);
			m7490Form.setSpOrderShipment(spOrderShipment);
			m7490Form.setSpOrderDeliveryNote(spOrderDeliveryNote);
			nextPage = "M7490SPOrderInfo";
		}
		else if (sub.equals("monthlyReport"))
		{
			Vector<Hashtable<String,Object>> v_currency = oBean.getCurrencyList(db);
			String[] titleName = new String[v_currency.size()];
			String[]  sql = new String[v_currency.size()];

			for(int i=0;i<v_currency.size();i++){
				titleName[i] = (  v_currency.get(i)).get("CURRENCY_NAME").toString();
				sql[i] = oBean.getMonthlyReportSql((  v_currency.get(i)).get("CURRENCY").toString());
			}
			response.addHeader("Content-Disposition", "Attachment; Filename=\"M7490SpSaleOrderReport.xls\"");
			HSSFWorkbook oWB = Export2Excel.ExportExcel(sql, titleName, db);

			oBean.changeSheetStyle(oWB,v_currency);

			oWB.write(response.getOutputStream());
			return null;
		}

		else if (sub.equals("btnDownload"))
		{
			String sql = "";
			String titleName = "Summary";

			sql = oBean.getSpSaleOrderListSql();

			response.addHeader("Content-Disposition", "Attachment; Filename=\"M7490SpSaleOrderReport.xls\"");
			HSSFWorkbook oWB = Export2Excel.ExportExcel(sql, titleName, db);
			oWB.write(response.getOutputStream());
			return null;
		}

        return mapping.findForward(nextPage);
	}
}
