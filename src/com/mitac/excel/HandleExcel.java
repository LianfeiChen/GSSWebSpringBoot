/*
 * $Id: HandleExcel.java,v 1.4 2018/10/23 13:28:55 lianfei Exp $
 * Copyright 2005 MiTAC All rights reserved.
 */

package com.mitac.excel;

import org.apache.struts.upload.FormFile;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellUtil;
import org.apache.poi.xssf.usermodel.*;

import com.mitac.db.DBBean;
import com.mitac.utils.NullTranslator;

import java.io.*;
import java.util.*;
import java.sql.Blob;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HandleExcel
{
	//.xlsx file content type, and file extension
	static public final String XSSF_CONTENT_TYPE = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
	static public final String XSSF_FILE_EXT = ".xlsx";
	//.xls file content type, and file extension
	static public final String HSSF_CONTENT_TYPE = "application/vnd.ms-excel";
	static public final String HSSF_FILE_EXT = ".xls";

	private ArrayList<ArrayList<?>> alSheet;
	private int iDataRow = 0;
	private int iTitleRow = -1;
	private Workbook workbook;

	public HandleExcel()
	{
	}
	public void setFromBegin(int fromBegin)
	{
		//this.fromBegin = fromBegin;
	}

	public void setTitleRowIndex(int titleRow)
	{
		this.iTitleRow = titleRow;
	}

 
	/**
	 * set cell value
	 * 
	 * @param oRow
	 * @param iCol
	 * @param szValue
	 */
	public static void setCellStringValue(Row oRow, int iCol, String szValue)
	{
		Cell oCell = CellUtil.getCell(oRow, iCol);
		oCell.setCellValue(szValue);
	}
	
	//to get cell String value, use cell.toString()
	
	/**
	 * set cell value according to val type: Date, Number or other.<br/>
	 * this function is useful when you get data from Oracle using function HibernateGenericDAO.queryByJDBC
	 * @param cell : cell to set on
	 * @param val : value to be set 
	 * @bNullEmpty: if val is null, then set value of cell as empty string""
	 */
	public static void setCellValue(Cell cell, Object val, boolean bNullEmpty)
	{
		if(null==cell)return;//check null
		
		if(val instanceof Number)
			cell.setCellValue(Double.parseDouble(val.toString()));
		else if(val instanceof Date) //including Timestamp
		{
			cell.setCellValue((Date)val);
			Workbook wb = cell.getSheet().getWorkbook();
			DataFormat df = wb.createDataFormat();
			CellUtil.setCellStyleProperty(cell, CellPropertyType.DATA_FORMAT, df.getFormat("d-mmm-yyyy"));
		}
		else if(val!=null)
			cell.setCellValue(val.toString());
		else if(bNullEmpty)
			cell.setCellValue("");//clear cell		
	}
	/**
	 * read cell value by its type (Number, Date and String)
	 * @param cell
	 * @param bResolveDate: if true, read date as Date object, else as Double Object
	 * @return cell value: (Double, Date, String)
	 */
	public static Object getCellValue(Cell cell, boolean bResolveDate)
	{
		if(null==cell)return null;//check null
		
		Object cellValue=null;
		CellType type = cell.getCellType();
		if (type == CellType.FORMULA)
			type = cell.getCachedFormulaResultType();
		// get the cell value
		try
		{
    		if (type == CellType.NUMERIC)
    		{
    			double nCellVal = cell.getNumericCellValue();
    			if (bResolveDate && DateUtil.isCellDateFormatted(cell))//this is Date
    				cellValue = cell.getDateCellValue();//DateUtil.getJavaDate(nCellVal);
    			else
    				cellValue = new Double(nCellVal);//this is number
    		}
    		else //if (type == Cell.CELL_TYPE_STRING) // for all other type, use string to read
    			cellValue = cell.getStringCellValue();
		}
		catch(IllegalStateException  ex)
		{
			return null;//invalid value
		}
		return cellValue;
	}
	
	/**
	 * create a new style to fill the cell with color, set cell border width or color, set font<br>
	 * Example:
	 * 	CellStyle style  = createCellStyle(wb, null,  IndexedColors.RED.getIndex(),
	 * 		CellStyle.BORDER_THIN, IndexedColors.BLACK.getIndex(),
	 * 		null, null);
	 * @param wb : used to create a new style
	 * @param cell : if it is not null, it will clone its origin style and overwrite it 
	 * @param fillColor : the new fill color if it is not null, ex IndexedColors.RED.getIndex()
	 * @param border : the new border width if it is not null, ex CellStyle.BORDER_THIN
	 * @param borderColor : new border color if it is not null, ex   IndexedColors.BLACK.getIndex()
	 * @param font : new font if it is not null: ex to create a font<br>
	 * 		Font headerFont = wb.createFont();<br>
	 * 		headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);<br>
	 * 		headerFont.setFontHeightInPoints((short) 12);<br>
	 * @param dataFormat: data format if it is not null, 
	 * 	ex: wb.getCreationHelper().createDataFormat().getFormat("m/d/yy h:mm")
	 */
	public CellStyle createCellStyle(Workbook wb, Cell cell, IndexedColors fillColor, Short border, 
		IndexedColors borderColor, Font font, Short dataFormat )
	{
		//get clone a cell style or create a new style
		CellStyle oldStyle = null;
		if(null!=cell)
			oldStyle = cell.getCellStyle();
		CellStyle style =  wb.createCellStyle();
		if(null!=oldStyle)
			style.cloneStyleFrom(oldStyle);
		
		//set fill color first
		if(null!=fillColor)
		{
			style.setFillForegroundColor(fillColor.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		}
		//set border width
		if(null!=border)
		{
			BorderStyle borderStyle = BorderStyle.valueOf(border);
			style.setBorderTop(borderStyle);
			style.setBorderRight(borderStyle);
			style.setBorderBottom(borderStyle);
			style.setBorderLeft(borderStyle);
		}
		if(null!=borderColor)
		{
			style.setTopBorderColor(borderColor.getIndex());
			style.setRightBorderColor(borderColor.getIndex());
			style.setBottomBorderColor(borderColor.getIndex());
			style.setLeftBorderColor(borderColor.getIndex());
		}
		//set font
		if(null!=font)
		{
			style.setFont(font);
		}
		//set data format
		if(null!=dataFormat)
		{
			style.setDataFormat(dataFormat);
		}
		return style;
	}
	

	/**
	 * set all the row style
	 * @param wb : excel book
	 * @param sheet : the sheet
	 * @param startRow : the start row of to set
	 * @param data : data list map to the rows
	 * @param colorField : color field name
	 */
	public void setRowColor(Workbook wb, Sheet sheet, int startRow, List<Map<String, Object>> data, String colorField)
	{
		//highlight cells
		Map<String,CellStyle> styleSet = new HashMap<String,CellStyle>();
		
		int iRow=startRow;
		for(Map<String, Object> item:data)
		{
			String rowColor = NullTranslator.avoidNull(item.get(colorField));
			if(rowColor.isEmpty())
				continue;
			//prepare style
			CellStyle style=styleSet.get(rowColor);
			if(!rowColor.isEmpty() && style==null)
			{
				style = new HandleExcel().createCellStyle(wb, null, 
					IndexedColors.valueOf(rowColor), null, null, null, null);
			}	
			Row oRow=sheet.getRow(iRow);//.setRowStyle(style);
			for(Cell cell:oRow)
			{
				cell.setCellStyle(style);
			}
			iRow++;
		}
	}
	/**
	 * create workbook by uploaded excel file (.xlsx or .xls)
	 * @param file : uploaded excel file
	 */
	public void createExcel(FormFile file)
	{

		try
		{
			InputStream ios = file.getInputStream();
			String strFileName = file.getFileName();
			if (strFileName.endsWith(XSSF_FILE_EXT))// .xlsx
				workbook = new XSSFWorkbook(ios);
			else
				workbook = new HSSFWorkbook(ios);
		}
		catch (Exception e)
		{
			//re = e.toString();
		}
	}


	/**
	 * read an excel sheet into an Array List
	 * @param index : sheet index
	 * @param endbyBlankRow: flag if blank row is the end of sheet 
	 * @return
	 */
	public ArrayList<ArrayList<?>> readExcelSheetbyArrayList(int index, boolean endbyBlankRow)
	{
		alSheet = new ArrayList<ArrayList<?>>();
		readWholeExcelSheet(index, endbyBlankRow);
		return alSheet;
	}

	public void setDataRowIndex(int dataRow)
	{
		iDataRow = dataRow;
	}

	/**
	 * read a whole excel sheet into an array of hashtable
	 * 
	 * @param index
	 * @param endbyBlankRow
	 * @return ArrayList
	 */
	public Hashtable<String, Object>[] readWholeExcelSheet(int index, boolean endbyBlankRow)
	{
		return readWholeExcelSheet(index,endbyBlankRow,false);
	}
	/**
	 * read a whole excel sheet into an array of hashtable
	 * @param index : sheet index
	 * @param endbyBlankRow : if true it means the blank row is the end of the sheet
	 * @param bResolveDate : if true, read date as Date object, else as Double Object
	 * @return Hashtable array
	 */
	public Hashtable<String, Object>[] readWholeExcelSheet(int index, boolean endbyBlankRow, boolean bResolveDate )
	{
		List<Hashtable<String, Object>> list = null;
		try
		{
			Sheet sheet = workbook.getSheetAt(index);
			Row rowTitle = null;
			int iTitleCols = -1;
			if (iTitleRow >= 0)
			{
				rowTitle = sheet.getRow(iTitleRow);
				iTitleCols = rowTitle.getLastCellNum();
			}
			int rows = sheet.getLastRowNum() + 1;
			list = new ArrayList<Hashtable<String, Object>>();
			// DecimalFormat myFormat = new DecimalFormat("###.##");
			for (int i = 0; i < rows; i++)
			{
				Row row = sheet.getRow(i);
				Hashtable<String, Object> ht = new Hashtable<String, Object>();
				ArrayList<Object> alRow = new ArrayList<Object>();
				if (row == null)
				{
					if (endbyBlankRow)
						break;
				}
				else
				{
					int cols = row.getLastCellNum();
					if (iTitleCols != -1)
						cols = iTitleCols;
					boolean isEmptyRow = true;
					for (int j = 0; j < cols; j++)
					{
						Cell cell = row.getCell((short) j);
						Object cellValue = "";
						if (cell != null)
						{
							// get cell type, for formula type, use its cache result type
							cellValue = getCellValue(cell,bResolveDate);
							if(null==cellValue)cellValue="";
							if (!cellValue.equals(""))
								isEmptyRow = false;
						}
						ht.put(String.valueOf(j), cellValue);
						alRow.add(j, cellValue);
					}
					if (isEmptyRow && endbyBlankRow && i >= iDataRow)
						break;
					// i>=iDataRow is for M3420 FTC Upload RMA, there is two empty rows in Raw Data file.
				}
				list.add(ht);
				if (alSheet != null)// only for M3420 and M3422
					alSheet.add(alRow);
			}

		}
		catch (Exception e)
		{
			System.out.println(e.toString());
			//re = e.toString();
		}
		if(null==list)
			return null;
		@SuppressWarnings("unchecked")
		Hashtable<String, Object>[] hash=  list.toArray(new Hashtable[0]);
		return hash;
	}
 
	/**
	 * 
	 * read excel data from table UPLOAD_FILE using REFERENCE_ID to search the data
	 * via DBBean class
	 * @param db
	 * @param refNum
	 * @return The work book it got
	 * @throws SQLException
	 * @throws IOException
	 */
	public Workbook readExcelFromDB(DBBean db, String refNum) throws SQLException, IOException
	{
		Workbook oWB = null;
		String sql = "select  FILE_CONTENT,FILE_TYPE from UPLOAD_FILE where reference_id =? order by file_id desc";
		Object[] aParam = { refNum };
		ResultSet rs = db.runQuery(sql, true, true, aParam);
		if (rs.next())
		{
			Blob blob = rs.getBlob(1);
			// Open a stream to read the Blob data
			InputStream blobStream = blob.getBinaryStream();
			// Read from the Blob data input stream, and write to the file output stream
			if(XSSF_CONTENT_TYPE.equalsIgnoreCase(rs.getString("FILE_TYPE")))
				oWB = new XSSFWorkbook(blobStream);
			else
				oWB = new HSSFWorkbook(blobStream);
			// close the streams
			blobStream.close();
		}
		db.closeResultSet(rs);// close the resource
		return oWB;
	}
	
	 
	/**
	 * get sheet number of the workbook
	 * @return: sheet number
	 */
	public int getNumOfSheets()
	{
		if (workbook != null)
			return workbook.getNumberOfSheets();
		else
			return 0;
	}

	/**
	 * get sheet name
	 * @param iSheetsIndex
	 * @return
	 */
	public String getSheetName(int iSheetsIndex)
	{
		if (workbook != null)
			return workbook.getSheetName(iSheetsIndex);
		else
			return null;
	}
	
	/**
	 * get content type by workbook type
	 * @param ws
	 * @return content type string
	 */
	public static String getExcelContentType(Workbook ws)
	{
		if(ws instanceof HSSFWorkbook)
			return HandleExcel.HSSF_CONTENT_TYPE;
		else
			return HandleExcel.XSSF_CONTENT_TYPE;
	}
	/**
	 * get excel file extention by workbook type
	 * @param ws
	 * @return file extension
	 */
	public static String getExcelFileExt(Workbook ws)
	{
		if(ws instanceof HSSFWorkbook)
			return HandleExcel.HSSF_FILE_EXT;
		else
			return HandleExcel.XSSF_FILE_EXT;
	}   	
}
