package MSS.M7000;

import org.apache.struts.upload.FormFile;
import java.io.*;
import com.mitac.utils.Translator;
import org.apache.struts.action.*;
import com.mitac.db.DBBean;
import MSS.Update.UploadFile;
import java.sql.SQLException;

public class ResAttUplBean
{

	private String file_seq = "";
	private String file_name = "", file_url = "";

	public void setActionfrom(ActionForm actionForm)
	{
	}

	public ResAttUplBean()
	{
	}

	public String[] upload(FormFile file, String empSysId) throws Exception
	{
		DBBean oDB = DBBean.createInstance();

		String[] fileinfo = new String[3];
		try
		{
			file_name=file.getFileName();
			oDB.getConnection();
			oDB.beginTransaction();
			file_seq = oDB.getSequence("PIC", "picfile_seq", 10);
			String szID = UploadFile.uploadFile(file, oDB, file_seq, empSysId);
			oDB.commit();
			file_url = "/MSS/downloadFileAction.do?ID="+szID;
		}
		catch (FileNotFoundException fnfe)
		{
			oDB.rollback();
			return fileinfo;
		}
		catch (IOException ioe)
		{
			oDB.rollback();
			return fileinfo;
		}
		catch (SQLException ex)
		{
			oDB.rollback();
			ex.printStackTrace();
			return fileinfo;
		}
		finally
		{
			oDB.closeConnection();
		}

		fileinfo[0] = Translator.dealUTF2Uni(file_name);
		fileinfo[1] = file_url;
		fileinfo[2] = file_seq;
		return fileinfo;
	}

}
