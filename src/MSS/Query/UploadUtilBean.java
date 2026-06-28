package MSS.Query;

import com.mitac.db.DBBean;

import java.util.Hashtable;
import java.util.ArrayList;
import java.sql.SQLException;
import java.util.Vector;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import java.text.DecimalFormat;

import com.mitac.excel.HandleExcel;

import java.util.Enumeration;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Statement;
import java.sql.Blob;
import java.sql.ResultSet;


import java.io.OutputStream;

import org.apache.struts.upload.FormFile;


public class UploadUtilBean
{

    public UploadUtilBean()
    {
    }

    public static boolean disableExistedPartNumber(DBBean db, String tableName, String feildName) throws SQLException
    {
        String strSQL = "update " + tableName + " set " + feildName + " = '0'";
        if (db.executeDML(strSQL, null) == 0)
            return false;
        else
            return true;
    }

    public static Vector<Hashtable<String,Object>> getDisabledDataList(DBBean oDB, String tableName) throws SQLException
    {
        String strSQL = "select ITEM pn from " + tableName + " where STATUS = 0";
        Vector<Hashtable<String,Object>> vResult = oDB.getQuery(strSQL, null);
        return vResult;

    }

    /**
     * get hastable item value
     *
     * @param hash Hashtable
     * @param iPtr int
     * @return String
     */
    public static String getHashItemStringValue(Hashtable<String,Object> hash, int iPtr)
    {
        Object value = hash.get("" + iPtr);
        if (value instanceof Double)
        {
            //change it to string
            DecimalFormat myFormat = new DecimalFormat("###.##");
            return myFormat.format(((Double) value).doubleValue());
        }
        else
            return value.toString().trim();
    }

    public static int getColumnIndex(String strTarget, Hashtable<String,Object>[] htRecord, int iSchemaRow)
    {
        return getColumnIndex(strTarget, htRecord[iSchemaRow]);
    }

    public static int getColumnIndex(String strTarget, Hashtable<String,Object> htRecord)
    {
        for (int i = 0; i < htRecord.size(); i++)
        {
            String strColumnValue = getHashItemStringValue(htRecord, i).toUpperCase().trim();
            if (strColumnValue.equalsIgnoreCase(strTarget))
                return i;
        }
        return -1;
    }

    public static int getColumnIndexByTitleName(String strTarget, String[] titleName)
    {
        for (int i = 0; i < titleName.length; i++)
        {
            String strColumnValue = titleName[i].toUpperCase().trim();
            if (strColumnValue.equalsIgnoreCase(strTarget))
                return i;
        }
        return -1;
    }

    public static String getColumnXLSTitle(int columnIndex)
    {
        String[] numStr =
        {
            "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z",
            "AA", "AB", "AC", "AD", "AE", "AF", "AG", "AH", "AI", "AJ", "AK", "AL", "AM", "AN", "AO", "AP", "AQ", "AR", "AS", "AT", "AU", "AV", "AW", "AX", "AY", "AZ",
            "BA", "BB", "BC", "BD", "BE", "BF", "BG", "BH", "BI", "BJ", "BK", "BL", "BM", "BN", "BO", "BP", "BQ", "BR", "BS", "BT", "BU", "BV", "BW", "BX", "BY", "BZ",
            "CA", "CB", "CC", "CD", "CE", "CF", "CG", "CH", "CI", "CJ", "CK", "CL", "CM", "CN", "CO", "CP", "CQ", "CR", "CS", "CT", "CU", "CV", "CW", "CX", "CY", "CZ",
            "DA", "DB", "DC", "DD", "DE", "DF", "DG", "DH", "DI", "DJ", "DK", "DL", "DM", "DN", "DO", "DP", "DQ", "DR", "DS", "DT", "DU", "DV", "DW", "DX", "DY", "DZ",
            "EA", "EB", "EC", "ED", "EE", "EF", "EG", "EH", "EI", "EJ", "EK", "EL", "EM", "EN", "EO", "EP", "EQ", "ER", "ES", "ET", "EU", "EV", "EW", "EX", "EY", "EZ",
            "FA", "FB", "FC", "FD", "FE", "FF", "FG", "FH", "FI", "FJ", "FK", "FL", "FM", "FN", "FO", "FP", "FQ", "FR", "FS", "FT", "FU", "FV", "FW", "FX", "FY", "FZ",
            "GA", "GB", "GC", "GD", "GE", "GF", "GG", "GH", "GI", "GJ", "GK", "GL", "GM", "GN", "GO", "GP", "GQ", "GR", "GS", "GT", "GU", "GV", "GW", "GX", "GY", "GZ",
            "HA", "HB", "HC", "HD", "HE", "HF", "HG", "HH", "HI", "HJ", "HK", "HL", "HM", "HN", "HO", "HP", "HQ", "HR", "HS", "HT", "HU", "HV", "HW", "HX", "HY", "HZ",
            "IA", "IB", "IC", "ID", "IE", "IF", "IG", "IH", "II", "IJ", "IK", "IL", "IM", "IN", "IO", "IP", "IQ", "IR", "IS", "IT", "IU", "IV"
        };
        String columnXLS = numStr[columnIndex];
        return columnXLS;
    }

    public static String getErrorMessage(String alErrorMessage, String errorMessage)
    {
        if (alErrorMessage.equals(""))
            return errorMessage;
        else
            return alErrorMessage + ";<br>" + errorMessage;
    }

    public static boolean checkExcelFormat(HandleExcel heExcelFile, Hashtable<String,Object>[] dataHash, 
    		ArrayList<String> alErrorMessage, String[] titleList, int titleRow)
    {
        boolean bFlag = true;
        //check column name of First Sheet;

        Hashtable<String,Object> htFirstSheets = FirstSheets(titleList);

        for (int i = 0; i < dataHash[titleRow].size(); i++)
        {
            String strSchema = getHashItemStringValue(dataHash[titleRow], i).toUpperCase().trim();
            if (htFirstSheets.containsKey(strSchema))
                htFirstSheets.put(strSchema, new Boolean(true));
        }
        if (htFirstSheets.containsValue(new Boolean(false)))
        {
            Enumeration<String> eKeys = htFirstSheets.keys();
            while (eKeys.hasMoreElements())
            {
                String sKey =  eKeys.nextElement();
                if (htFirstSheets.get(sKey).equals(new Boolean(false)))
                    alErrorMessage.add(" <font color = 'red'>The column name '" + sKey + "' doesn't exist in the first Sheet '" + heExcelFile.getSheetName(0) + "'.</font><br>");
            }
            bFlag = false;
        }
        return bFlag;
    }

    public static String checkPnExist(DBBean oDB, String pn) throws Exception
    {
        String notExistPn = "";

        String strSQL = "select * FROM com_part WHERE Com_Part_ID=? and status=1";
        String[] aParam =
        {
            pn
        };
        Vector<Hashtable<String,Object>> vResult = oDB.getQuery(strSQL, aParam);
        if (vResult == null)
        {
            notExistPn = "[PN:" + pn + "] is not exist";
        }

        return notExistPn;
    }

    public static Hashtable<String,Object>  FirstSheets(String[] titleList)
    {
        Hashtable<String,Object> htFirstSheets = new Hashtable<String,Object>();
        for (int i = 0; i < titleList.length; i++)
        {
            htFirstSheets.put(titleList[i], new Boolean(false));
        }
        return htFirstSheets;
    }

    /**
     * Upload file from Jsp (FormFile)
     *
     * @param file
     * @param db
     * @param szTransID
     * @param szEmpSysID
     * @param alErrorMessage
     * @return
     * @throws IOException 
     * @throws FileNotFoundException 
     * @throws ExceptiSQLException*/
    public static int UploadFile(FormFile file, DBBean db, String szTransID, String szEmpSysID, 
    	ArrayList<String> alErrorMessage) throws
        SQLException, FileNotFoundException, IOException
    {
        return UploadFile(file, db, szTransID, szEmpSysID, alErrorMessage, null, null, null, null);
    }

    /**
     * This method is for upload file by InputSteam
     *
     * @param db
     * @param szTransID
     * @param szEmpSysID
     * @param alErrorMessage
     * @param inputFile
     * @param fileSize
     * @param contentType
     * @param fileName
     * @return
     * @throws SQLException
     * @throws IOException 
     * @throws FileNotFoundException 
     */
    public static int UploadFile(DBBean db, String szTransID, String szEmpSysID, ArrayList<String> alErrorMessage,
        InputStream inputFile, Integer fileSize, String contentType, String fileName) throws
        SQLException, FileNotFoundException, IOException
    {
        return UploadFile(null, db, szTransID, szEmpSysID, alErrorMessage,
            inputFile, fileSize, contentType, fileName);
    }

    public static int UploadFile(FormFile file, DBBean db, String szTransID, String szEmpSysID, ArrayList<String> alErrorMessage,
        InputStream inputFile, Integer fileSize, String contentType, String fileName) throws SQLException, FileNotFoundException, IOException
    {
        //get next file id
        String szSQL = "SELECT FILE_ID_SEQ.nextval as PK_KEY FROM dual";
        String szFileID = "1";
        Vector<Hashtable<String,Object>> vResult = db.getQuery(szSQL, null);
        if (vResult == null)
        {
            alErrorMessage.add("<font color= red>No File KeyID</font>");
            return -1;
        }
        else
            szFileID = (String) ( vResult.get(0)).get("PK_KEY");

        String szFileName = "";
        if (null == inputFile)
        {
            file.getFileName();
            if (szFileName.length() > 90)
                szFileName = szFileName.substring(0, 90);
        }
        else
        {
            szFileName = fileName;
            if (fileName.length() > 90)
                szFileName = fileName.substring(0, 90);
        }
        String aSQL = "";
        if (null == inputFile)
        {
            aSQL = "INSERT INTO UPLOAD_FILE (FILE_ID,FILE_CONTENT,FILE_SIZE,FILE_TYPE,FILE_NAME,REFERENCE_ID,UPLOAD_DATE,UPLOAD_BY) "
                + " VALUES(" + szFileID + ",EMPTY_BLOB()," + file.getFileSize() + ",'" + file.getContentType() + "','"
                + szFileName + "','" + szTransID + "', sysdate,'" + szEmpSysID + "')";
        }
        else
        {
            aSQL = "INSERT INTO UPLOAD_FILE (FILE_ID,FILE_CONTENT,FILE_SIZE,FILE_TYPE,FILE_NAME,REFERENCE_ID,UPLOAD_DATE,UPLOAD_BY) "
                + " VALUES(" + szFileID + ",EMPTY_BLOB()," + fileSize + ",'" + contentType + "','"
                + szFileName + "','" + szTransID + "', sysdate,'" + szEmpSysID + "')";
        }

        if (db.executeDML(aSQL, null) == 0)
        {
            alErrorMessage.add("<font color= red>No File KeyID2</font>");
            return -1;
        }
        //update blob


        //db.getConnection().setAutoCommit(false);

        szSQL = "SELECT FILE_CONTENT from UPLOAD_FILE where FILE_ID=" + szFileID + " FOR UPDATE";
        Statement stmt = db.getConnection().createStatement();
        ResultSet rs = stmt.executeQuery(szSQL);

        if (rs.next())
        {
			Blob blob = rs.getBlob(1);
			OutputStream blobOutputStream = blob.setBinaryStream(1L); //or getBinaryOutputStream()

            InputStream inFile = null;
            if (null == inputFile)
                inFile = file.getInputStream();
            else
                inFile = inputFile;
            // Buffer to hold chunks of data to being written to the Blob.
            byte[] buffer = new byte[10 * 1024];
            // Read a chunk of data from the sample file input stream, and write the
            // chunk to the Blob column output stream. Repeat till file has been
            // fully read.
            int nread = 0; // Number of bytes read
            while ((nread = inFile.read(buffer)) != -1) // Read from file
                blobOutputStream.write(buffer, 0, nread); // Write to Blob

            // Close both streams
            inFile.close();
            blobOutputStream.close();
        }

        //db.getConnection().commit();

        return Integer.parseInt(szFileID);
    }
    
    /** 
     * upload data by byte[]
     * @param db
     * @param refNo
     * @param szEmpSysID
     * @param aData : byte[] data
     * @param contentType
     * @param fileName
     * @return
     * @throws SQLException
     * @throws IOException
     */
    public static int uploadFile(DBBean db, String refNo, String szEmpSysID,  
        byte[] aData,   String contentType, String fileName) throws SQLException, IOException 
    {
        //get next file id
        String szFileID = db.getSequence(null, "FILE_ID_SEQ", 0);;

        String szFileName = fileName;
        if (fileName.length() > 90)
            szFileName = fileName.substring(0, 90);
        
        String szSQL = "";
        szSQL = "INSERT INTO UPLOAD_FILE (FILE_ID,FILE_CONTENT,FILE_SIZE,FILE_TYPE,FILE_NAME,REFERENCE_ID,UPLOAD_DATE,UPLOAD_BY) "
            + " VALUES(" + szFileID + ",EMPTY_BLOB()," + aData.length + ",'" + contentType + "','"
            + szFileName + "','" + refNo + "', sysdate,'" + szEmpSysID + "')";

        db.executeDML(szSQL, null);
        //update blob

        szSQL = "SELECT FILE_CONTENT from UPLOAD_FILE where FILE_ID=" + szFileID + " FOR UPDATE";
        Statement stmt = db.getConnection().createStatement();
        ResultSet rs = stmt.executeQuery(szSQL);

        if (rs.next())
        {
			Blob blob = rs.getBlob(1);
			OutputStream blobOutputStream = blob.setBinaryStream(1L); //or getBinaryOutputStream()
            blobOutputStream.write(aData, 0, aData.length); // Write to Blob

            // Close stream
            blobOutputStream.close();
        }
        return Integer.parseInt(szFileID);
    }
    
    /**
     * download a file from table UPLOAD_FILE
     * @param db
     * @param nReqId
     * @param response
     * @throws SQLException
     * @throws IOException
     */
    public void downloadFile(DBBean db, int nReqId, HttpServletResponse response) throws SQLException, IOException {
    	String sql = "select FILE_CONTENT, FILE_TYPE,FILE_NAME from UPLOAD_FILE where FILE_ID=?"; 
		Object[] params = {nReqId};
		ResultSet rs = db.runQuery(sql, true, true, params);
		if (rs.next())
		{
			Blob blob = rs.getBlob(1);
			String szType = rs.getString(2);
			String fileName = rs.getString(3);

			response.setContentType(szType);
			if (null != fileName && !fileName.trim().equals(""))
				response.addHeader("Content-Disposition", "Attachment; Filename=\"" + fileName + "\"");
			// Open a stream to read the Blob data
			InputStream blobStream = blob.getBinaryStream();
			ServletOutputStream oStream = response.getOutputStream();
			// Read from the Blob data input stream, and write to the file output
			// stream
			byte[] buffer = new byte[100]; // buffer holding bytes to be transferred
			int nbytes = 0; // Number of bytes read
			while ((nbytes = blobStream.read(buffer)) != -1)
				// Read from Blob stream
				oStream.write(buffer, 0, nbytes); // Write to file stream

			// close the streams
			oStream.flush();
			oStream.close();
			blobStream.close();
		}
		db.closeResultSet(rs);    	
    }
}
