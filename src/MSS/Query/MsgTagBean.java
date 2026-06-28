package MSS.Query;

import java.util.ArrayList;
import com.mitac.utils.ConfigSetfile;
import com.mitac.db.DBBean;
import java.util.Vector;
import java.util.Hashtable;

/**
 * <p>Title: </p>
 *
 * <p>Description: </p>
 *
 * <p>Copyright: Copyright (c) 2004</p>
 *
 * <p>Company: </p>
 *
 * @author not attributable
 * @version 1.0
 */
public class MsgTagBean
{

    DBBean oDB;

    public MsgTagBean(DBBean db) {
        oDB = db;
    }
    // checck tpmId

    public void changeMsgTagByLang( ArrayList<String> labelList,String sLang,String valueName)  {
		if (null == sLang || sLang.equals(""))
		{
			sLang = "en"; //default is english
		}
		for(int i=0;labelList.size()>i;i++){
			String message =   ConfigSetfile.hashMsgTagList.get(sLang + "." + valueName.toUpperCase() + "." +labelList.get(i).toString().toUpperCase());
			labelList.remove(i);
			labelList.add(i,message);
		}
    }

	public void changeVectorMsgTagByLang(Vector<Hashtable<String,Object>>  labelVector, String sLang, String valueName, String listName) 
	{
		if (null == sLang || sLang.equals(""))
		{
			sLang = "en"; //default is english
		}
		for (int i = 0; labelVector.size() > i; i++)
		{
			String message =  ConfigSetfile.hashMsgTagList.get(sLang + "." + valueName.toUpperCase() + "." +
				(labelVector.get(i)).get(listName).toString().toUpperCase());
			Hashtable<String,Object> msgItem = (labelVector.get(i));
			msgItem.put(listName,message);
			labelVector.setElementAt(msgItem,i);
		}

	}

}
