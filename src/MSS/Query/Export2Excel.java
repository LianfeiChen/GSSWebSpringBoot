package MSS.Query;


import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.*;

import javax.servlet.http.*;

import java.util.*;
import java.io.IOException;
import java.sql.*;
import java.util.Date;

import com.mitac.db.DBBean;
import com.mitac.excel.HandleExcel;
import com.mitac.utils.NullTranslator;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellUtil;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
public class Export2Excel
{


    private static String[] strSheetsName;



    /**
     * export a sql result into an excel sheet
     * @param szSQL
     * @param szSheetTitle:  the titles on the first row of each sheet, if it is null, it means no title on first row
     * @param db
     * @return 
     * @throws SQLException
     */
    public static HSSFWorkbook ExportExcel(String szSQL, String szSheetTitle, DBBean db) throws SQLException
    {
        return ExportExcel(szSQL, szSheetTitle, db, null);
    }

    /**
     * Export sql into an excel sheet
     *
     * @param szSQL String
     * @param szSheetTitle String, the title on the first row of the sheet
     * @param db: DBBean
     * @return HSSFWorkbook
     */
    public static HSSFWorkbook ExportExcel(String szSQL, String szSheetTitle, DBBean db, Object[] oParams) throws SQLException
    {
        //init db control
        ResultSet result;
        ResultSetMetaData rsmd;

        //init excel sheet
        HSSFWorkbook oWB;
        Sheet oSheet;
        Row oRow;

        oWB = new HSSFWorkbook();

        //start to create sheet
        int iRow, iCol;
        //first run sql
        result = db.runQuery(szSQL, true, true, oParams);
        rsmd = result.getMetaData();

        //create sheet
        oSheet = oWB.createSheet();

        //write title
        iRow = 0;
        if (StringUtils.isNotEmpty(szSheetTitle))
        {
            setCell(oSheet, iRow, 0, szSheetTitle);
            //write column names
            iRow++;
        }
        oRow = oSheet.createRow((short) iRow);
        for (iCol = 0; iCol < rsmd.getColumnCount(); iCol++)
        {
            setCell(oRow, iCol, rsmd.getColumnName(iCol + 1));
        }
        HSSFCellStyle oDateStyle = getDateStyle(oWB);
        //start to write sql result
        while (result.next())
        {
            iRow++;
            oRow = oSheet.createRow((short) iRow);
            for (iCol = 0; iCol < rsmd.getColumnCount(); iCol++)
            {

                if (isNumericSQLType(rsmd.getColumnType(iCol + 1)))
                {
                    if (result.getObject(iCol + 1) != null)
                    {
                        setCell(oRow, iCol, result.getDouble(iCol + 1));
                    }
                }
                else if (isDateSQLType(rsmd.getColumnType(iCol + 1)))
                {
                    java.sql.Date oDate = result.getDate(iCol + 1);
                    if (oDate != null)
                    {
                        setCell(oRow, iCol, oDate, oWB, oDateStyle);
                    }
                }
                else
                {
                    setCell(oRow, iCol, result.getString(iCol + 1));
                }
            }
        }
        return oWB;
    }

    /**
     * export excel workbook to web
     * @param wb: Workbook, this should not be null
     * @param fileName : excel file name, it can be null
     * @param response
     * @throws IOException
     */
    public static void exportExcelWorkbook(Workbook wb,String fileName, HttpServletResponse response) 
    	throws IOException
    {
    	//wb should not be null
    	//Assert.notNull(wb!=null);
    	
    	//set content type
    	if(wb instanceof HSSFWorkbook)
    		response.setContentType(HandleExcel.HSSF_CONTENT_TYPE);//"application/vnd.ms-excel"
    	else
    		response.setContentType(HandleExcel.XSSF_CONTENT_TYPE);
    	
    	//show file name if it is not null
    	if(null!=fileName)
    	{
    		if(wb instanceof HSSFWorkbook && !fileName.toLowerCase().endsWith(HandleExcel.HSSF_FILE_EXT))//.xls
    			fileName = fileName+HandleExcel.HSSF_FILE_EXT;
    		else if(wb instanceof XSSFWorkbook && !fileName.toLowerCase().endsWith(HandleExcel.XSSF_FILE_EXT)) //.xlsx
    			fileName = fileName+HandleExcel.XSSF_FILE_EXT;
    		response.addHeader("Content-Disposition", "Attachment; Filename=\""+fileName+"\"");
    	}
    	//output excel to web
        wb.write(response.getOutputStream());
    }
    /** 
     * export data from a vector to an excel sheet
     * @param vData
     * @param vColumnTitle
     * @param printOrder
     * @param szSheetTitle
     * @return
     */
    @SuppressWarnings("rawtypes")
	public static HSSFWorkbook ExportExcel(Vector vData, Vector vColumnTitle, Vector printOrder, String szSheetTitle)
    {

		Vector[] vDatas = { vData };
		Vector[] vColumnTitles = { vColumnTitle };
		Vector[] printOrders = { printOrder };
		String[] szSheetTitles = { szSheetTitle };

		return ExportExcel(vDatas, vColumnTitles, printOrders, szSheetTitles);
    }
    /**
     * export data from a list of entries Maps to an excel sheet
     * @param vData : list of maps
     * @param vColumnTitle : list of column title
     * @param printOrder : field names 
     * @param szSheetTitle: sheet title
     * @return HSSFWorkbook
     */
    @SuppressWarnings("rawtypes")
	public static HSSFWorkbook ExportExcel(List vData, List vColumnTitle, List printOrder, String szSheetTitle)
    {

		List[] vDatas = { vData };
		List[] vColumnTitles = { vColumnTitle };
		List[] printOrders = { printOrder };
		String[] szSheetTitles = { szSheetTitle };
		return ExportExcel(vDatas, vColumnTitles, printOrders, szSheetTitles,null);
    }

    /**
     * export data from a Vector Array to an excel sheet
     * this is obsolete, please use ExportExcel(List[] vData, List[] vColumnTitle, List[] printOrder, String[] szSheetTitle , String[] sheetNames)
     * @param vData : vector of hashtable
     * @param vColumnTitle : list of column title
     * @param printOrder : field names 
     * @param szSheetTitle: sheet title
     * @return HSSFWorkbook
     */
    @SuppressWarnings("rawtypes")
	@Deprecated
    public static HSSFWorkbook ExportExcel(Vector[] vData, Vector[] vColumnTitle, Vector[] printOrder, String szSheetTitle[])
    {
        String[] sheetNames = null;
        return ExportExcel(vData, vColumnTitle, printOrder, szSheetTitle, sheetNames);
    }

    /**
     * export data from a Vector Array to an excel sheet
     * this is obsolete, please use ExportExcel(List[] vData, List[] vColumnTitle, List[] printOrder, String[] szSheetTitle , String[] sheetNames)
     * @param vData : vector of hashtable
     * @param vColumnTitle : list of column title
     * @param printOrder : field names 
     * @param szSheetTitle: sheet title
     * @param sheetNames: sheet name
     * @return
     */
    @SuppressWarnings("rawtypes")
	@Deprecated
    public static HSSFWorkbook ExportExcel(Vector[] vData, Vector[] vColumnTitle, Vector[] printOrder, String [] szSheetTitle, String[] sheetNames)
    {
    	return ExportExcel((List [])vData, (List []) vColumnTitle, (List [])printOrder,   szSheetTitle ,   sheetNames);
    }
    /**
     * export some lists to excel sheets
     * @param vData : array of lists which are the Map lists
     * @param vColumnTitle : array of column type lists 
     * @param printOrder : array of field names
     * @param szSheetTitle : array of sheet title
     * @param sheetNames: sheet name array
     * @return
     */
    @SuppressWarnings("rawtypes")
	public static HSSFWorkbook ExportExcel(List[] vData, List[] vColumnTitle, List[] printOrder, String[] szSheetTitle , String[] sheetNames)
    {
        if (vData == null)
        {
            return null;
        }
        //init excel sheet
        HSSFWorkbook oWB;
        Sheet oSheet;
        Row oRow;
        oWB = new HSSFWorkbook();
        HSSFCellStyle oDateStyle = getDateStyle(oWB);
        for (int sheetNum = 0; sheetNum < vData.length; sheetNum++)
        {


            //start to create sheet
            int iRow = 0, iCol = 0;

            //create sheet and write title if needed
            if (null != sheetNames && null != sheetNames[sheetNum])
                oSheet = oWB.createSheet(sheetNames[sheetNum]);
            else
                oSheet = oWB.createSheet();

            if (!NullTranslator.avoidNull(szSheetTitle[sheetNum]).equals(""))
            {
                setCell(oSheet, iRow, 0, szSheetTitle[sheetNum]);
                //write column names
                iRow++;
            }
            //write column names
            oRow = oSheet.createRow((short) iRow);
            if (null != vColumnTitle)
            {
                if (null != vColumnTitle[sheetNum])
                {

                    for (iCol = 0; iCol < vColumnTitle[sheetNum].size(); iCol++)
                    {
                        setCell(oRow, iCol, (String) vColumnTitle[sheetNum].get(iCol));
                    }
                }
            }
            //start to write sql result

            if (null != vData[sheetNum])
            {
                for (int iPtr = 0; iPtr < vData[sheetNum].size(); iPtr++)
                {
                    iRow++;
                    oRow = oSheet.createRow((short) iRow);
                    Map hash = (Map) vData[sheetNum].get(iPtr);
                    for (iCol = 0; iCol < printOrder[sheetNum].size(); iCol++)
                    {
                    	Object objItem = hash.get(printOrder[sheetNum].get(iCol));
                    	if(null==objItem) objItem="";
                        if (objItem instanceof Integer ||
                        		objItem instanceof java.math.BigDecimal)
                        {
                            setCell(oRow, iCol, Double.parseDouble("" + objItem));
                        }
                        else if(objItem instanceof Date)
                        {
                        	setCell(oRow, iCol,  (Date)objItem , oWB, oDateStyle);
                        }
                        else
                        {
                            setCell(oRow, iCol, "" + objItem);
                        }
                    }
                }
            }
            else
            {
                setCell(oRow, iCol, "No Result found");
            }
        }
        return oWB;
    }

    /**
     * Export sql array results into excel sheets, one sql to one sheet.
     *
     * @param szSQL String
     * @param szSheetTitle String, the titles on the first row of each sheet
     * @param db DBBean
     * @return HSSFWorkbook
     */
    public static HSSFWorkbook ExportExcel(String szSQL[], String szSheetTitle[], DBBean db) throws SQLException
    {
    	return ExportExcel(szSQL,szSheetTitle,szSheetTitle,db);//use title as sheetname
    }

    /**
     * Export sql array results into excel sheets, one sql to one sheet.
     *
     * @param szSQL String
     * @param szSheetTitle String, the titles on the first row of each sheet
     * @param sheetName: excel sheet name array
     * @param db DBBean     
     * @return HSSFWorkbook
     */
    public static HSSFWorkbook ExportExcel(String szSQL[], String szSheetTitle[], String[] sheetName, DBBean db) throws SQLException
    {
        //init db control
        ResultSet result;
        ResultSetMetaData rsmd;

        //init excel sheet
        HSSFWorkbook oWB;
        Sheet oSheet;
        Row oRow;

        oWB = new HSSFWorkbook();

        //start to create sheet
        int iRow, iCol;
        //first run sql
        HSSFCellStyle oDateStyle = getDateStyle(oWB);
        for (int i = 0; i < szSQL.length; i++)
        {
            result = db.runQuery(szSQL[i], true, true, null);
            rsmd = result.getMetaData();

            //create sheet
            oSheet = oWB.createSheet(sheetName[i]);

            //write title
            iRow = 0;
            setCell(oSheet, iRow, 0, szSheetTitle[i]);

            //write column names
            iRow++;
            oRow = oSheet.createRow((short) iRow);
            for (iCol = 0; iCol < rsmd.getColumnCount(); iCol++)
            {
                setCell(oRow, iCol, rsmd.getColumnName(iCol + 1));
            }
            //start to write sql result
            while (result.next())
            {
                iRow++;
                oRow = oSheet.createRow((short) iRow);
                for (iCol = 0; iCol < rsmd.getColumnCount(); iCol++)
                {
                    if (isNumericSQLType(rsmd.getColumnType(iCol + 1)))
                    {
                        setCell(oRow, iCol, result.getDouble(iCol + 1));
                    }
                    else if (isDateSQLType(rsmd.getColumnType(iCol + 1)))
                    {
                        java.sql.Date oDate = result.getDate(iCol + 1);
                        if (oDate != null && DateUtil.getExcelDate(oDate) > 0)
                        {
                            setCell(oRow, iCol, DateUtil.getJavaDate(DateUtil.getExcelDate(oDate)), oWB, oDateStyle);
                        }
                    }
                    else
                    {
                        setCell(oRow, iCol, result.getString(iCol + 1));
                    }
                }
            }
        }
        return oWB;
    }

    /**
     * internal function to check sql column type is numeric
     * @param iType
     * @return
     */
    private static boolean isNumericSQLType(int iType)
    {
        return iType == Types.DECIMAL || iType == Types.INTEGER || iType == Types.NUMERIC
            || iType == Types.FLOAT || iType == Types.DOUBLE || iType == Types.REAL || iType == Types.SMALLINT;
    }

    /**
     * internal function to check sql colmun type is date or timestamp
     * @param iType
     * @return
     */
    private static boolean isDateSQLType(int iType)
    {
        return iType == Types.DATE || iType == Types.TIMESTAMP;
    }

    public static void ExportExcel(String szSQL, String szSheetTitle, HttpServletResponse response)
    {
		String[] aSQL = { szSQL };
		String[] aTitle = { szSheetTitle };
        ExportExcel(aSQL, aTitle, response);
    }

    public static void ExportExcel(String[] aSQL, String[] aTitle, HttpServletResponse response)
    {
        //init db control
    	DBBean con = DBBean.createInstance();
        

        try
        {
        	con.getConnection();
            ResultSet result;
            ResultSetMetaData rsmd;

            //init excel sheet
            HSSFWorkbook oWB;
            Sheet oSheet;
            Row oRow;
            oWB = new HSSFWorkbook();
            
            //create/get a new cell date style
            HSSFCellStyle csDate=getDateStyle(oWB);
            //start to create sheet
            int iRow, iCol;
            for (int iSheet = 0; iSheet < aSQL.length; iSheet++)
            {
                //first run sql
                result = con.runQuery(aSQL[iSheet], true, true, null);
                rsmd = result.getMetaData();

                //create sheet
                if (strSheetsName != null && strSheetsName.length > 0)
                    oSheet = oWB.createSheet(strSheetsName[iSheet]);
                else
                    oSheet = oWB.createSheet();
                //write title
                iRow = 0;
                if (aTitle != null && aTitle[iSheet]!=null && !aTitle[iSheet].equals(""))
                {

                    setCell(oSheet, iRow, 0, aTitle[iSheet]);
                    iRow++;
                }
                //write column names
                oRow = oSheet.createRow((short) iRow);
                for (iCol = 0; iCol < rsmd.getColumnCount(); iCol++)
                {
                    setCell(oRow, iCol, rsmd.getColumnName(iCol + 1));
                }
                //start to write sql result
                while (result.next())
                {
                    iRow++;
                    oRow = oSheet.createRow((short) iRow);
                    for (iCol = 0; iCol < rsmd.getColumnCount(); iCol++)
                    {
                        if (isNumericSQLType(rsmd.getColumnType(iCol + 1)))
                        {
                            if (result.getObject(iCol + 1) != null)
                            {
                                setCell(oRow, iCol, result.getDouble(iCol + 1));
                            }
                        }
                        else if (isDateSQLType(rsmd.getColumnType(iCol + 1)))
                        {
                            java.sql.Date oDate = result.getDate(iCol + 1);
                            if (oDate != null)
                            {
                                setCell(oRow, iCol, oDate, oWB, csDate);
                            }
                        }
                        else
                            setCell(oRow, iCol, result.getString(iCol + 1));
                    }
                }
                //close resultset
                con.closeResultSet(result);
            }

            response.setContentType("application/vnd.ms-excel");
            oWB.write(response.getOutputStream());
        }
        catch (Exception ex)
        {
            String szMsg = ex.getMessage();
            try
            {
                response.getWriter().print(szMsg);
            }
            catch (Exception ex2)
            {
            }
        }
        finally
        {
            con.closeConnection();
        }

    }


 
    //set the cell value , cell is referenced by Sheet object with (iRow, iCol)
	public static void setCell(Sheet oSheet, int iRow, int iCol, String szValue)
    {
        Cell oCell = getCell(oSheet, iRow, iCol);
        oCell.setCellValue(szValue);
    }

    //set the cell value , cell is referenced by Row object with (iCol)
	public static void setCell(Row oRow, int iCol, String szValue)
    {
        Cell oCell = getCell(oRow, iCol);
        oCell.setCellValue(szValue);
    }
    //set the cell value , cell is referenced by Row object with (iCol)

    public static void setCell(Row oRow, int iCol, double nValue)
    {
        Cell oCell = getCell(oRow, iCol);
        oCell.setCellValue(nValue);
    }
    //set cell value with date, style1 is datestyle
    public static void setCell(Row oRow, int iCol, Date nValue, HSSFWorkbook oWB, HSSFCellStyle style1)
    {
        Cell oCell = getCell(oRow, iCol);
        oCell.setCellValue(nValue);
//        HSSFDataFormat df = oWB.createDataFormat();
        //HSSFHSSFCellStyle style1 = oWB.createHSSFCellStyle();
//        style1.setDataFormat(df.getFormat("m/d/yy"));
        oCell.setCellStyle(style1);
    }

    public static HSSFCellStyle getDateStyle(HSSFWorkbook oWB)
    {
        HSSFDataFormat df = oWB.createDataFormat();
        HSSFCellStyle style1 = oWB.createCellStyle();
        style1.setDataFormat(df.getFormat("m/d/yy"));
        return style1;
    }

    /**
     * get Cell by Row + iCol
     *
     * @param oRow Row
     * @param iCol int
     * @return Cell
     */
    public static Cell getCell(Row oRow, int iCol)
    {
        return CellUtil.getCell(oRow, iCol);
    }

    /**
     * getCell by Sheet+(iRow,iCol)
     *
     * @param oSheet Sheet
     * @param iRow int
     * @param iCol int
     * @return Cell
     */
    public static Cell getCell(Sheet oSheet, int iRow, int iCol)
    {
        Row oRow = CellUtil.getRow(iRow, oSheet);
        return getCell(oRow, iCol);
    }
 
}
