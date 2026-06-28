package MSS.M3000.M3300;

import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionForm;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForward;
import org.apache.struts.action.Action;

import com.mitac.db.DBBean;

import javax.servlet.http.HttpSession;

import java.util.Hashtable;
import java.util.Vector;

/**
 * <p>Title: </p>
 *
 * <p>Description: </p>
 *
 * <p>Copyright: Copyright (c) 2010</p>
 *
 * <p>Company: </p>
 *
 * @author willy
 * @version 1.0
 */

public class M3342Action extends Action {
  public ActionForward execute(ActionMapping mapping, ActionForm form,
                               HttpServletRequest request,
                               HttpServletResponse response) {
    DBBean db = DBBean.createInstance();
    String nextPage = null;
    try {
      db.getConnection();
      //check login
      HttpSession session = request.getSession(true);
      String empSysId = (String) session.getAttribute("emp_sys_id");
      String com_id = (String) session.getAttribute("com_sys_id");
	  String emp_ioe_type=(String)session.getAttribute("emp_ioe_type");
      if (com_id == null) {
        throw new Exception("Please login first!");
      }
      //get Form
      M3342ActionForm m3342Form = (M3342ActionForm) form;
      String sub = "";
      if (m3342Form.getSub() != null)
        sub = m3342Form.getSub();
      M3342Bean oBean = new M3342Bean(m3342Form);
      Vector<Hashtable<String,Object>>  vList;
      if (sub.equals("INIT")) {
        if(session.getAttribute("emp_ioe_type").equals("2")) {
          String orgId = com_id;//oBean.getOrgId(db, com_id, emp_eng_name);
          oBean.contactList(db, orgId);
          nextPage = "M3342Detail";
        }
        if(session.getAttribute("emp_ioe_type").equals("1"))
          nextPage = "M3342_Window_Callcenter";
      }
      else if (sub.equals("SEARCH")) {
        vList = oBean.getCustomerinfoList(db, m3342Form.getCustomerid(), m3342Form.getCustomername());
        m3342Form.setCustomerList(vList);
        nextPage = "M3342_Window_Callcenter";
      }
      else if (sub.equals("SELECT")) {
        oBean.contactList(db, m3342Form.getOrgid());
        nextPage = "M3342Detail";
      }
      else if (sub.equals("CONTACT")) {
        oBean.contactInfo(db, m3342Form.getOrgid());
        nextPage = "M3342Detail";
      }
      else if (sub.equals("SUBMIT")) {
		  oBean.setEmp_sys_id(empSysId);
		  oBean.setEmp_ioe_type(emp_ioe_type);
		  oBean.setCom_sys_id(com_id);
        db.beginTransaction();
        oBean.submitApplication(db, m3342Form);
        db.commit();
        nextPage = "M3342_Window_info";
      }
      return mapping.findForward(nextPage);
    }
    catch (Exception ex) {
      request.setAttribute("message","<font color=red size=+1> Exception: <br>" +ex.getMessage() + "</font>");
      nextPage = "errormsg";
      ex.printStackTrace();
      db.rollback();
      return mapping.findForward(nextPage);
    }
    finally {
      db.closeConnection();
    }
  }
}
