package com.getac.gss.web.m1000.m1100;

import java.sql.SQLException;
import java.util.Hashtable;
import java.util.Vector;

import MSS.Login.LoginBean;
import com.mitac.db.DBBean;
import com.mitac.utils.NullTranslator;
import org.apache.commons.lang3.StringUtils;


public class M1200Bean {
	final private M1200ActionForm m1200Form;

	public M1200Bean(M1200ActionForm Form) {
		this.m1200Form = Form;
	}

	public boolean modfiyUser(DBBean db) throws SQLException {
		String emp_sys_id = m1200Form.getEmp_sys_id();

        String pwd =NullTranslator.avoidNull(m1200Form.getPassword());
		LoginBean loginBean = new LoginBean();
		loginBean.changePassword(db, pwd, emp_sys_id);

		return true;
	}

	public void setLoginUserInfo(DBBean db) throws SQLException {
		 Vector<Hashtable<String,Object>>ticket ;
	        if (StringUtils.isNotEmpty(m1200Form.getEmp_sys_id())) {
	            ticket = getLoginUserById(db, m1200Form.getEmp_sys_id());
	        } else {
	            ticket = getLoginUserByOrgId(db, m1200Form.getOrg_id());
	        }
	        if (ticket != null) {
	            m1200Form.setCustomer_name(( ticket.get(0)).get("ORG_ENG_NAME").toString());

	            m1200Form.setUsername(( ticket.get(0)).get("EMP_PID").toString());
	        }
	}
    //get login user info by its empSysId
    private Vector<Hashtable<String, Object>> getLoginUserById(DBBean db, String emp_sys_id) throws SQLException {
        String sql = "select distinct o.org_eng_name,o.org_id,ea.emp_pid "
                + " from organization o, emp_agent ea "
                + " where ea.COM_ID = o.org_id  and ea.emp_sys_id = ? ";
        String[] aParam = {emp_sys_id};
        Vector<Hashtable<String, Object>> configurationList = db.getQuery(sql, aParam);
        return configurationList;
    }

    //get login user organization info by its org_id
    private Vector<Hashtable<String,Object>>getLoginUserByOrgId(DBBean db, String com_sys_id) throws SQLException {
        String sql = "select distinct o.org_eng_name,o.org_id,o.ORG_PASSID emp_pid  "
                + " from organization o where   o.org_id = ?";
        String[] aParam = {com_sys_id};
        Vector<Hashtable<String,Object>>configurationList = db.getQuery(sql, aParam);
        return configurationList;
    }
}
