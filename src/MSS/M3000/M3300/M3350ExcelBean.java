package MSS.M3000.M3300;

import java.net.MalformedURLException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import MSS.Query.RMAApplyBean;

import com.mitac.db.DBBean;
import com.mitac.mail.DownPage;
import com.mitac.pub.EAException;
import com.mitac.pub.EAFormatDate;
import com.mitac.pub.EAFunc;
import com.mitac.pub.vo.RmaDetailVO;
import com.mitac.struts.CommonAjaxServiceBean;
import com.mitac.struts.MSSAction;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.MSSException;
import com.mitac.utils.NullTranslator;
import com.mitac.utils.WebUtil;
import org.apache.poi.ss.usermodel.CellType;

public class M3350ExcelBean {

	M3350ActionForm m3350form = null;
	private String strResult = null;

	public M3350ExcelBean(M3350ActionForm form) {
		m3350form = form;
	}

	public List<Object> applyRmaByExcel(Hashtable<String, Object>[] excelData, DBBean db, String customerComId,
					HttpServletRequest request, HttpSession session, String emp_sys_id) throws MSSException,
					SQLException, MalformedURLException {
		// if (null == excelData)
		// return null;
		List<Object> rmaList = new ArrayList<Object>();

//		// check if this file has already been uploaded
//		String query = "select * from rma_main where INFO_SOURCE='" + m3350form.getFileExcel().getFileName() + "'";
//		Vector<Hashtable<String, Object>> hash = db.getQuery(query, null);
//		if (null != hash)
//			throw new MSSException("The file has already been uploaded before.Please change another file!");
		for (int iRow = 1; iRow < excelData.length-1; iRow++) {
			// copy data from from to m3347Form
			// ...
			M3347ActionForm m3347Form = new M3347ActionForm();
			M3347Bean m3347Bean = new M3347Bean(db, m3347Form);
			 
			final String SERILA_NUMBER_INDEX="1";
			final String TRACKING_NUMBER_INDEX="2";
			final String SYMPTOM_INDEX="3";
			final String DESCRIPTION_INDEX="4";
			final String WINDOWSLOGINID_INDEX="5";
			final String WINDOWSLOGINPW_INDEX="6";
			final String REIMAGE_INDEX="7";
			final String WARRANTY_INDEX="8";
			
			m3347Form.setSerialnumber((String) excelData[iRow].get(SERILA_NUMBER_INDEX));
			m3347Form.setTracking_number((String) excelData[iRow].get(TRACKING_NUMBER_INDEX));
			//設置symptom
			String symptomName=(String)excelData[iRow].get(SYMPTOM_INDEX);
			final String SYMPTOM_TYPE_ID="CL0003845";
			String sql=" select select_id from select_type_detail where select_name=:select_name"
							+ " and type_id=:type_id ";
			Map<String,Object> param=new HashMap<String,Object>();
			param.put("select_name", symptomName);
			param.put("type_id", SYMPTOM_TYPE_ID);
			List<Map<String,Object>> result=db.getQueryByNamedParam(sql, param);
			if(CollectionUtils.isNotEmpty(result)) {
                m3347Form.setSymptom((String) result.get(0).get("SELECT_ID"));
            }
			m3347Form.setSymptomName(symptomName);
			
			m3347Form.setDescription((String) excelData[iRow].get(DESCRIPTION_INDEX));
			m3347Form.setWindowsLoginId((String) excelData[iRow].get(WINDOWSLOGINID_INDEX));
			m3347Form.setWindowsLoginPw((String) excelData[iRow].get(WINDOWSLOGINPW_INDEX));
			String warranty = (String) excelData[iRow].get(WARRANTY_INDEX);
			String warrantyInt ="1";
			if (NullTranslator.avoidNull(warranty).equals("IW"))
				warrantyInt = "0";
			m3347Form.setWarranty(warrantyInt);
			m3347Form.setCountry( m3350form.getCountry());
			int reImage = 0;
			if (excelData[iRow].get(REIMAGE_INDEX).equals("Y"))
				reImage = 1;
			m3347Form.setReImage(reImage);
			m3347Form.setRmaType(m3350form.getRmaType());
			String tpm_id = "";	
			final String USER_CATEGORY="R00035";
			final String RMA_GROUP="1";
			m3347Form.setCategory(USER_CATEGORY);
			m3347Form.setUserCategory(USER_CATEGORY);
			m3347Form.setRma_group(RMA_GROUP);
			m3347Form.setShipto_sys_id(m3350form.getShipto_sys_id());
			String rmaCategory = m3347Bean.getRmaCategory(USER_CATEGORY,RMA_GROUP);
			tpm_id = new RMAApplyBean().calcTPM(db, m3347Form.getCountry(), customerComId, rmaCategory,
							m3347Form.getSerialnumber(), m3347Form.getRmaType());
			CommonAjaxServiceBean ajaxBean = new CommonAjaxServiceBean(db);
			// 查詢PN
			Map<String,Object> partNumber =ajaxBean.getUnitInfoBySn(m3347Form.getSerialnumber());
			if(null!=partNumber)
				m3347Form.setPartnumber(NullTranslator.avoidNull(partNumber.get("COM_PART_ID")));
			else 
				m3347Form.setPartnumber("");
			
			// check if RMA is duplicated by its SN
			String sn = NullTranslator.avoidNull(m3347Form.getSerialnumber()).toUpperCase();
			Vector<Hashtable<String, Object>> duplicatedRMA = m3347Bean.isDuplicatedRMAApply(db, customerComId, sn,false);
			if (null != duplicatedRMA) {
				String rmaNo = (String) (duplicatedRMA.get(0)).get("RMA_LINE_SYS_ID");

				String msg = "<font color=red size=+1> Your RMA Application is not successful. <br>"
								+ "Because the SERIAL NUMBER[" + sn + "] has been applied on RMA[" + rmaNo + "]</font>";
				rmaList.add(msg);
				continue;
				//throw new MSSException(msg);
			}

			// check car service whether is clicked or not.
			String rma_Line_sys_id;

			// normal RMA Apply, Because customer did not select car service.
			rma_Line_sys_id = m3347Bean.applyRMA(m3347Form, customerComId, emp_sys_id, request, tpm_id);
			//db.commit();
			m3347Form.setRma_line_sys_id(rma_Line_sys_id);

			// send email for Normal RMA
			sendApplyEmail(m3347Bean, db, m3347Form, tpm_id, request, session, rma_Line_sys_id);
			db.commit();

			// check if SN is in STOLEN_LIST
			m3347Bean.sendLostUnitEmail(request, rma_Line_sys_id);
			
			rmaList.add(m3347Form);
			
		}
		return rmaList;

	}
	// send rma apply email
	private void sendApplyEmail(M3347Bean oBean, DBBean oDB, M3347ActionForm form, String tpm_id,
					HttpServletRequest request, HttpSession session, String rma_Line_sys_id) throws SQLException,
					MalformedURLException {
		// this TAG_LANG is for WEB RMA Registration auto-email
		String lang = MSSAction.getLang(request, session);

		request.setAttribute("rma_batch_sys_id", rma_Line_sys_id);
		request.setAttribute("account_name", "Customer");
		request.setAttribute("tpm_id", tpm_id);

		String funcId = "";

		if (tpm_id.equals("")) {
			funcId = "M3347_REGISTERED_RTB_RMA";// not approved yet
			request.setAttribute("approval_status", "0");
		} else {
			funcId = "M3347_APPROVED_RTB_RMA";// approved
			request.setAttribute("approval_status", "1");
		}

		String url = "/MSS/sendMailAction.do?method=sendMail&funcId=" + funcId + "&lang=" + lang + "&RMA_LINE_SYS_ID="
						+ rma_Line_sys_id + "&TPM_ID=" + tpm_id;
		String customerSupporter = NullTranslator.avoidNull(new ConfigSet().getConfig("customerSupporter"));
		if ("M3347_REGISTERED_RTB_RMA".equals(funcId))
			url = url + "&CUSTOMER_SUPPORTERS=" + customerSupporter;

		String moduleURL = WebUtil.getRootUrl(request);

		// send auto mail to SAM
		DownPage downPage = new DownPage();

		URL oUrl = new URL(moduleURL + url);
		downPage.setUrl(oUrl);
		// send mail by invoking web url
		downPage.download();
	}

	@SuppressWarnings("deprecation")
	public void checkExcelData(Hashtable<String, Object>[] excelData) throws EAException, Exception {
		// if(null==excelData)
		// return null;

		String cell_str = "";
		// check first row (excel head)
		String[] aHead = { "Item No.*", "Getac SN*", "Customer Ref No", "Symptom*", "Symptom Description",
						"Faulty Unit Windows Login", "Windows Password", "Reimage*", "Warranty (IW/OOW)*" };
		for (int iCol = 0; iCol < aHead.length; iCol++) {
			if (!aHead[iCol].equals(excelData[0].get("" + iCol)))
				throw new MSSException("Wrong excel file, Head Column " + iCol + " Should be " + aHead[iCol] + ", NOT "
								+ excelData[0].get("" + iCol));
		}

		// iterate all rows
		for (int iRow = 1; iRow < excelData.length; iRow++) {

			RmaDetailVO objRmaDetailVO = new RmaDetailVO();
			objRmaDetailVO.setLineNumber("" + (iRow + 1));
			/* 将xls表格的每一行的数据写入值对象 */
			// 比利时修改
			HSSFWorkbook workBook = new HSSFWorkbook();
			HSSFSheet sheet = workBook.getSheetAt(0);
			HSSFRow row = sheet.getRow(iRow);
			HSSFCell cell = null;

			for (int j = 1; j < 10; j++) {
				cell = row.getCell((short) j);
				// RmaDetailVO objRmaDetailVO = new RmaDetailVO();
				if (j == 1) {
					objRmaDetailVO.setCustomer_def_rma(this.parseCellToStr(cell));
				} else if (j == 2) {
					objRmaDetailVO.setCustomerCategory(this.parseCellToStr(cell));
				} else if (j == 3) {
					objRmaDetailVO.setCustomer_model(this.parseCellToStr(cell));
				} else if (j == 4) {
					objRmaDetailVO.setCustomer_sn(this.parseCellToStr(cell));
				} else if (j == 5) {
					objRmaDetailVO.setSerial_number(this.parseCellToStr(cell));
				} else if (j == 6) {
					objRmaDetailVO.setDate_code(this.parseCellToStr(cell));
				} else if (j == 7) {
					objRmaDetailVO.setSymptomDesc(this.parseCellToStr(cell));
				} else if (j == 8) {
					cell_str = this.parseCellToStr(cell);
					if (cell_str.equalsIgnoreCase("iw")) {
						objRmaDetailVO.setApply_iow("0");
					} else if (cell_str.equalsIgnoreCase("oow")) {
						objRmaDetailVO.setApply_iow("1");
					} else {
						throw new EAException("No." + objRmaDetailVO.getLineNumber()
										+ "Warranty is available using \"iw\" or \"oow\"!");
					}
				} else if (j == 9) {
					objRmaDetailVO.setCountry(this.parseCellToStr(cell));
				}
			}
			/* 验证表体的各行不能为空 */
			if ((objRmaDetailVO.getCustomerCategory() == null || objRmaDetailVO.getCustomerCategory().equals(""))
							|| (objRmaDetailVO.getCustomer_model() == null || objRmaDetailVO.getCustomer_model()
											.equals(""))
							|| (objRmaDetailVO.getSerial_number() == null || objRmaDetailVO.getSerial_number().equals(
											""))
							|| (objRmaDetailVO.getSymptomDesc() == null || objRmaDetailVO.getSymptomDesc().equals(""))
							|| (objRmaDetailVO.getApply_iow() == null || objRmaDetailVO.getApply_iow().equals(""))) {
				throw new EAException("No." + objRmaDetailVO.getLineNumber() + " Line: All field are request!");
			}
		}

	}

	public String parseCellToStr(HSSFCell cell) {
		if (cell != null) {
			if (cell.getCellType() == CellType.BOOLEAN) {
				strResult = String.valueOf(cell.getBooleanCellValue());
			} else if (cell.getCellType() == CellType.NUMERIC) {
				try {
					strResult = EAFunc.formatDouble(cell.getNumericCellValue(), 0);
				} catch (Exception ex) {
					// ex.printStackTrace();
					strResult = EAFormatDate.DateToStr(cell.getDateCellValue(), "yyyy-MM-dd HH:mm:ss");
				}
			} else if (cell.getCellType() == CellType.STRING) {
				strResult = cell.getStringCellValue();
			} else {
				strResult = "";
			}
		} else {
			strResult = "";
		}
		return strResult.trim();
	}

}
