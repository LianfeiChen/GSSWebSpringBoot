package MSS.Update;

import MSS.Query.UploadUtilBean;
import org.apache.struts.upload.FormFile;
import com.mitac.db.DBBean;
import java.sql.SQLException;
import java.io.IOException;
import java.util.ArrayList;

/**
 * <p>
 * Title:
 * </p>
 * 
 * <p>
 * Description:
 * </p>
 * 
 * <p>
 * Copyright: Copyright (c) 2004
 * </p>
 * 
 * <p>
 * Company:
 * </p>
 * 
 * @author not attributable
 * @version 1.0
 */
public class UploadFile
{ 

	public static String uploadFile(FormFile file, DBBean db, String szRefNo, String uploadBy) throws SQLException,
		IOException, Exception
	{

		ArrayList<String> arrayList = new ArrayList<String> ();

		int intFileId = UploadUtilBean.UploadFile(file, db, szRefNo, uploadBy,
			arrayList);
		return "" + intFileId;
	}

}
