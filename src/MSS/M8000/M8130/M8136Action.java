package MSS.M8000.M8130;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import MSS.Query.Export2Excel;

import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;

public class M8136Action extends MSSAction {

	public ActionForward processAction(ActionMapping mapping, ActionForm form, HttpServletRequest request,
					HttpServletResponse response, DBBean oDB) throws Exception {
		M8136ActionForm m8136Form = (M8136ActionForm) form;

		String sub = m8136Form.getSub();
		List<Map<String, Object>> snList = null;
		M8136Bean m8136Bean = new M8136Bean(m8136Form);
		String nextpage = "M8136";
		if (sub != null && sub.equals("search")) {
			String sn=m8136Form.getSn().toUpperCase();
			snList = m8136Bean.getADTList(oDB,sn);
		} else if (sub != null && sub.equals("listADTSN")) {
			// list All SN
			snList = m8136Bean.getADTList(oDB,null);
			if (snList.size() > 101) {
				// clear the extra data
				snList.subList(101, snList.size()).clear();
			}
			m8136Form.setSnList(snList);
		} else if (sub != null && sub.equals("exportADTMWSN")) {
			snList = m8136Bean.getADTList(oDB,null);
			String[] aTitle = { "SERIAL_NUMBER", "Unit Warranty Expiry Date", "Battery Warranty Expiry Date" };
			String[] aColumns = { "SERIAL_NUMBER", "WARRANTY_EXPIRED_DATE", "BATTERY_EXPIRY_DATE" };
			List<String> colList = Arrays.asList(aColumns);
			List<String> titleList = Arrays.asList(aTitle);
			HSSFWorkbook wb = Export2Excel.ExportExcel(snList, titleList, colList, "ADT SN List");
			// set content type
			response.setContentType("application/vnd.ms-excel");

			// show file name if it is not null
			response.addHeader("Content-Disposition", "Attachment; Filename=\"ADTSNList.xls\"");

			// output excel to web
			wb.write(response.getOutputStream());

			return null;
		}
		m8136Form.setSnList(snList);
		return mapping.findForward(nextpage);
	}

}
