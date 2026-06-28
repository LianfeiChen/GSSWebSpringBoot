/*
 * $Id: M8135BMWOSRMAInquiryAction.java,v 1.7 2016/07/22 02:21:44 seli Exp $
 */
package MSS.M8000.M8130;

import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import javax.servlet.http.*;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.struts.action.*;

import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;

import MSS.Query.Export2Excel;

/**
 * search BMW RMA list
 *
 * @author :$Author: seli $
 * @version :$Revision: 1.7 $
 * @see MSS.M8000.M8130.M8131ActionForm
 * @since
 */
public class M8135BMWOSRMAInquiryAction extends MSSAction
{
	/**
	 *
	 * @param actionMapping
	 * @param actionForm
	 * @param httpServletRequest
	 * @param response
	 * @return
	 */
	public ActionForward processAction(ActionMapping mapping,
		ActionForm actionForm,
		HttpServletRequest request,
		HttpServletResponse response, DBBean oDB) throws Exception
	{

		M8135ActionForm m8135Form = (M8135ActionForm) actionForm;
		String method = m8135Form.getMethod();
		if (method == null)
			method = "";
		HttpSession session = request.getSession(false);
		String comid = (String) session.getAttribute("com_sys_id");
		String nextPage = "m8135";

		// only process language en,cn,tw
		String sLang = MSSAction.getSelectBoxLang((String) session.getAttribute("TAG_LANG"));// multi language from WEB
																								// RMA

		M8135Bean m8135Bean = new M8135Bean();

		if (method.equals("init"))
		{
			// search rma

			Vector<Hashtable<String, Object>> vRma = m8135Bean.getBMWOSRMAList(oDB, comid, sLang);
			m8135Form.setRmaList(vRma);
		}
		else if (method.equals("listOSBMWSN"))
		{
			// list All SN
			List<Map<String, Object>> snList = m8135Bean.getBMWOSSNList(oDB);
			if (snList.size() > 101)
			{
				// clear the extra data
				snList.subList(101, snList.size()).clear();
			}
			m8135Form.setSnList(snList);
		}
		else if (method.equals("exportOSBMWSN"))
		{
			List<Map<String, Object>> snList = m8135Bean.getBMWOSSNList(oDB);
			String[] aColumns = { "SERIAL_NUMBER", "WARRANTY_EXPIRY_DATE", "PURCHASE_LEASE" ,"COUNTRY"};
			List<String> colList = Arrays.asList(aColumns);
			HSSFWorkbook wb = Export2Excel.ExportExcel(snList, colList, colList, "BMW SN List");
			// set content type
			response.setContentType("application/vnd.ms-excel");

			// show file name if it is not null
			response.addHeader("Content-Disposition", "Attachment; Filename=\"BMWSNList.xls\"");

			// output excel to web
			wb.write(response.getOutputStream());

			return null;
		}

		return mapping.findForward(nextPage);
	}
}