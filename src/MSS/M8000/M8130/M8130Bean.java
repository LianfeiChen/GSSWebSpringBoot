package MSS.M8000.M8130;

import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFRow;

import javax.servlet.http.HttpServletResponse;

import java.util.Hashtable;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;

import MSS.Query.MsgTagBean;
import MSS.Query.getRmadetailBean;

import com.mitac.db.DBBean;
import com.mitac.excel.HandleExcel;

import java.util.Vector;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.FillPatternType;

import java.io.OutputStream;

public class M8130Bean {
	public M8130Bean() {
	}

	

	public boolean clickExport(Vector<String> vTitles, Hashtable<String,Object>[] vStockTable,
			HttpServletResponse response) throws Exception {
		boolean bFlag = false;
		Hashtable<String,Object> htStockTable = new Hashtable<String,Object>();
		Vector<Hashtable<String,Object>> vResult = new Vector<Hashtable<String,Object>>();

		if (vStockTable == null)
			return false;
		
		String[] arrTitle={"RMA_NO", "CUSTOMER_REF", "RMA_STATUS", "RECEIVED_SN", 
						"CUSTOMER_SN", "SYMPTOM_DESC", "GENERATED_DATE","RMA_RECEIVE_DATE", "RMA_SHIP_DATE","TAT"};
		htStockTable.put("SHEET_NAME", "RMAList");
		htStockTable.put("SHEET_TABLE", vStockTable);
		htStockTable.put("SHEET_TITLE", arrTitle);
		vResult.add(htStockTable);

		bFlag = this.generateExcel(vResult, response);
		return bFlag;
	}

	public boolean generateExcel(Vector<Hashtable<String,Object>> vDataResource,
			HttpServletResponse response) throws Exception {

		// output file name
		if (vDataResource == null)
			return false;
		HSSFWorkbook oWB = new HSSFWorkbook();
		// set up cell color
		HSSFCellStyle oStyle = oWB.createCellStyle();
		HSSFFont font = oWB.createFont();
		// set 1st column format
		font.setFontHeightInPoints((short) 10);
		font.setFontName("Arial");
		oStyle.setFont(font);
		oStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		oStyle.setFillForegroundColor(HSSFColor.HSSFColorPredefined.LIGHT_CORNFLOWER_BLUE.getColor());

		for (int i = 0; i < vDataResource.size(); i++) {
			String strSheetName = (String) ( vDataResource.get(i)).get("SHEET_NAME");
			@SuppressWarnings("unchecked")
			Hashtable<String,Object>[] vData = (Hashtable<String,Object>[]) (  vDataResource.get(i)).get("SHEET_TABLE");
			String[] aTitle = (String[]) (  vDataResource.get(i)).get("SHEET_TITLE");
			HSSFSheet oSheet = oWB.createSheet(strSheetName);
			HSSFRow oRow;
			HSSFCell oCell;

			// Title Row
			oRow = oSheet.createRow((short) 0);
			oCell = oRow.createCell(  0);
			// String type

			for (int iPtr = 0; iPtr < aTitle.length; iPtr++) {
				HandleExcel.setCellStringValue(oRow, iPtr, aTitle[iPtr]);
				oCell = oRow.getCell(  iPtr);
				oCell.setCellStyle(oStyle);
			}

			if (null != vData) {
				for (int iRow = 1; iRow < vData.length + 1; iRow++) {
					oRow = oSheet.createRow((short) (iRow));
					for (int iCol = 0; iCol < aTitle.length; iCol++) {
						String strCellValue = vData[iRow - 1].get(aTitle[iCol]).toString();
						HandleExcel.setCellStringValue(oRow, iCol, strCellValue);
					}
				}
			}
		}

		response.setContentType("application/vnd.ms-excel");
		response.addHeader("Content-Disposition",
				"Attachment; Filename=\"M8130_Search_Result.xls\"");
		// oWB.write(response.getOutputStream());
		OutputStream os = response.getOutputStream();

		oWB.write(os);
		os.flush();
		os.close();
		os = null;

		return true;
	}

	public Vector<Hashtable<String, Object>> getAsseccories(DBBean odb, String rma_line_sys_id,
			String tagLang, String KCaddtype) throws Exception {
		getRmadetailBean rma2 = new getRmadetailBean();
		rma2.setRma(rma_line_sys_id);
		rma2.setKCaddtype(KCaddtype);
		Vector<Hashtable<String, Object>> rmaaccessory = rma2.getAccessory(odb);

		MsgTagBean msgTagBean = new MsgTagBean(odb);
		msgTagBean.changeVectorMsgTagByLang(rmaaccessory, tagLang, "ACCESSORY",
				"SELECT_NAME");

		return rmaaccessory;

	}

	public String getAccessoriesOther(Vector<Hashtable<String,Object>> temp) {
		String retValue = "";
		for (int i = 0; i < temp.size(); i++) {
			Hashtable<String,Object> hashtable =   temp.get(i);
			if ("8".equals(hashtable.get("SELECT_CODE").toString())) {
				if (null != hashtable.get("KC_DESC").toString()) {
					retValue = hashtable.get("KC_DESC").toString();
				}
			}
		}
		return retValue;
	}


	
}
