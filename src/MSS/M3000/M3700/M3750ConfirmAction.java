package MSS.M3000.M3700;

import java.sql.SQLException;

import org.apache.struts.action.*;

import com.mitac.db.DBBean;
import com.mitac.struts.MSSAction;

import javax.servlet.http.*;



public class M3750ConfirmAction extends MSSAction
{
	@Override
	public ActionForward processAction(ActionMapping mapping, ActionForm form, HttpServletRequest request,
		HttpServletResponse httpServletResponse, DBBean db) throws SQLException
	{

		M3750ActionForm m3750Form = (M3750ActionForm) form;
		M3750Update update = new M3750Update();

		update.setM3750(m3750Form);
		boolean flag = update.getModify();
		if (flag)
		{
			return mapping.findForward("m3750modify");
		}
		else
		{
			return mapping.findForward("m3750modifyfaild");
		}

	}
}