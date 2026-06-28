package MSS.Query;

import com.mitac.db.DBBean;
import com.mitac.utils.ListTool;



import java.sql.SQLException;
import java.util.*;

public class getSelectBoxBean {

    private String list_code = "";
    private String box_name = "";
    private String selected_str = "";
    private String td_class = "";
    private String ismulti = "0";//是否多行显示
    private String dis_num = "1";//显示行数
    private String display = "";//display内容
    private String value_column = "";//显示值得对应的数据库的字段，大写字母
    private String name_column = "";//显示值得对应的数据库的字段，大写字母
    private String onchange_desc = "";
    private String select_default = "";
    private int is_disabled = 0;
    private int each_cols = 10;
    private String selected_default_text = "";
    private String neworder = "";//abbie 2004-10-08,下拉框内容by名字排序而不是by它的value排序
    private String email = "";
    private String phone = "";
    private String mobile = "";

    public String getemail() {
        return this.email;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getMobile() {
        return this.mobile;
    }

    public getSelectBoxBean() {
        super();
    }

    public void setListcode(String list_code) {
        this.list_code = list_code;
    }

    public void setBoxname(String box_name) {
        this.box_name = box_name;
    }

    public void setValuecolumn(String value_column) {
        this.value_column = value_column;
    }

    public void setNamecolumn(String name_column) {
        this.name_column = name_column;
    }

    public void setTdclass(String td_class) {
        this.td_class = td_class;
    }

    public void setDisplay(String display) {
        this.display = display;
    }

    public void setSelectstr(String selected_str) {
        this.selected_str = selected_str;
    }

    public void setSelectdefault(String selected_default) {
        this.select_default = selected_default;
    }

    public void setSelectDefaultText(String selected_default_text) {
        this.selected_default_text = selected_default_text;
    }

    public void setEachcols(int each_cols) {
        this.each_cols = each_cols;
    }

    public void setIsdisabled(int is_disabled) {
        this.is_disabled = is_disabled;
    }

    public void setOnchangedesc(String onchange_desc) {
        this.onchange_desc = onchange_desc;
    }

    public void setNeworder(String neworder) {
        this.neworder = neworder;
    }

    public String getSelectBoxPage(Hashtable<String,Object>[] hash) {
        String boxdesc = "";
        String item_value = "";
        String is_disable = "";
        if (hash != null) {
            if (ismulti.compareTo("1") == 0) {
                ismulti = "multiple";
            } else if (ismulti.compareTo("1") != 0) {
                ismulti = "";
            }
            if (is_disabled == 1) {
                is_disable = "disabled";
            }
            boxdesc = "<select class='" + td_class + "' name='" + box_name + "' size='" + dis_num + "' " + ismulti + " " + onchange_desc + " " + is_disable + ">";
            String check_str = "";
            boxdesc += "<option value='" + select_default + "'>Please Select";
            for (int i = 0; i < hash.length; i++) {
                if (selected_str.compareTo("") == 0) {
                    check_str = "";
                } else {
                    item_value = (String) hash[i].get(value_column);
                    if (selected_str.indexOf(item_value) == 0) {
                        check_str = "selected";
                    } else {
                        check_str = "";
                    }
                }
                boxdesc += "<option value='" + hash[i].get(value_column) + "' " + check_str + ">" + hash[i].get(name_column) + "<br>";
            }
            boxdesc += "</select>";
        }
        return boxdesc;
    }

    public String getCustomerTypeSelect(Hashtable<String,Object>[] hash) {
        String boxdesc = "";
        String item_value = "";
        if (hash != null) {

            boxdesc = "<select class='" + td_class + "' name='" + box_name + "'>";
            String check_str = "";
            for (int i = 0; i < hash.length; i++) {
                if (selected_str.compareTo("") == 0) {
                    if (((String) hash[i].get("ISCHECKED")).compareTo("1") == 0) {
                        check_str = "selected";
                    } else {
                        check_str = "";
                    }
                } else {
                    item_value = (String) hash[i].get("SELECT_ID");
                    if (selected_str.indexOf(item_value) == 0) {
                        check_str = "selected";
                    } else {
                        check_str = "";
                    }
                }
                boxdesc += "<option value='" + hash[i].get("SELECT_ID") + "' " + check_str + ">" + hash[i].get("SELECT_NAME");
            }
            boxdesc += "</select>";
        }
        return boxdesc;
    }

    public String getSelectBoxdesc(Hashtable<String,Object>[] hash) {
        String boxdesc = "";
        String ismulti = "";
        String item_value = "";
        String dis_num = "";
        String is_disable = "";
        if (hash != null) {
            ismulti = (String) hash[0].get("ISMULTI");
//            list_name = (String) hash[0].get("TYPE_NAME");
            dis_num = (String) hash[0].get("DISPLAY_NUMBER");
            if (ismulti.compareTo("1") == 0) {
                ismulti = "multiple";
            } else if (ismulti.compareTo("1") != 0) {
                ismulti = "";
            }
            if (is_disabled == 1) {
                is_disable = "disabled";
            }
            boxdesc = "<select class='" + td_class + "' name='" + box_name + "' " + display + " size='" + dis_num + "' " + ismulti + " " + onchange_desc + " " + is_disable + "   >";
            String check_str = "";
            for (int i = 0; i < hash.length; i++) {
                if (selected_str.compareTo("") == 0) {
                    if (((String) hash[i].get("ISCHECKED")).compareTo("1") == 0) {
                        check_str = "selected";
                    } else {
                        check_str = "";
                    }
                } else {
                    item_value = (String) hash[i].get("SELECT_ID");
                    if (selected_str.indexOf(item_value) == 0) {
                        check_str = "selected";
                    } else {
                        check_str = "";
                    }
                }
                boxdesc += "<option value='" + hash[i].get("SELECT_ID") + "' " + check_str + ">" + hash[i].get("SELECT_NAME");
            }
            boxdesc += "</select>";
        }
        return boxdesc;
    }

    public String getSelectBoxdescWithText(Hashtable<String,Object>[] hash) {
        String boxdesc = "";
        String ismulti = "";
        String item_value = "";
        String dis_num = "";
        String is_disable = "";
        if (hash != null) {
            ismulti = (String) hash[0].get("ISMULTI");
//            list_name = (String) hash[0].get("TYPE_NAME");
            dis_num = (String) hash[0].get("DISPLAY_NUMBER");
            if (ismulti.compareTo("1") == 0) {
                ismulti = "multiple";
            } else if (ismulti.compareTo("1") != 0) {
                ismulti = "";
            }
            if (is_disabled == 1) {
                is_disable = "disabled";
            }
            boxdesc = "<select class='" + td_class + "' name='" + box_name + "' " + display + " size='" + dis_num + "' " + ismulti + " " + onchange_desc + " " + is_disable + ">";
            String check_str = "";
            for (int i = 0; i < hash.length; i++) {
                if (selected_default_text.compareTo("") == 0) {
                    if (((String) hash[i].get("ISCHECKED")).compareTo("1") == 0) {
                        check_str = "selected";
                    } else {
                        check_str = "";
                    }
                } else {
                    item_value = (String) hash[i].get("SELECT_NAME");
                    if (selected_default_text.indexOf(item_value) == 0) {
                        check_str = "selected";
                    } else {
                        check_str = "";
                    }
                }
                boxdesc += "<option value='" + hash[i].get("SELECT_ID") + "' " + check_str + ">" + hash[i].get("SELECT_NAME");
            }
            boxdesc += "</select>";
        }
        return boxdesc;
    }

    public String getCheckBoxdesc(Hashtable<String,Object>[] hash) {
        String boxdesc = "";
        int temp_cols = 0;
        String item_value = "";
        if (hash != null) {
            String check_str = "";
            for (int i = 0; i < hash.length; i++) {
                if (temp_cols / each_cols != 0) {
                    boxdesc += "<br>&nbsp;&nbsp;&nbsp;";
                    temp_cols = 0;
                }
                temp_cols++;
                if (selected_str.compareTo("") == 0) {
                    if (((String) hash[i].get("ISCHECKED")).compareTo("1") == 0) {
                        check_str = "checked";
                    } else {
                        check_str = "";
                    }
                } else {
                    item_value = (String) hash[i].get("SELECT_ID");
                    if (selected_str.indexOf(item_value + "||") >= 0) {
                        check_str = "checked";
                    } else {
                        check_str = "";
                    }
                }
//        boxdesc+="<input type='checkbox' name='"+box_name+i+"' value='"+hash[i].get("CHOICE_LIST_ITEM_VALUE")+"' "+check_str+">"+hash[i].get("CHOICE_LIST_ITEM_NAME");
                boxdesc += "<input type='checkbox' name='" + box_name + "' value='" + hash[i].get("SELECT_ID") + "' " + check_str + " " + onchange_desc + ">" + hash[i].get("SELECT_NAME");
            }
            boxdesc += "<input type='hidden' name='" + box_name + "_length' value='" + hash.length + "'>";
        }
        return boxdesc;
    }

    public String getRadiodesc(Hashtable<String,Object>[] hash) {
        String boxdesc = "";
        int temp_cols = 0;
        String item_value = "";
        if (hash != null) {
            String check_str = "";
            for (int i = 0; i < hash.length; i++) {
                if (temp_cols / each_cols != 0) {
                    boxdesc += "<br>";
                    temp_cols = -1;
                }
                if (selected_str.compareTo("") == 0) {
                    if (((String) hash[i].get("ISCHECKED")).compareTo("1") == 0) {
                        check_str = "checked";
                    } else {
                        check_str = "";
                    }
                } else {
                    item_value = (String) hash[i].get("SELECT_ID");
                    if (selected_str.indexOf(item_value) == 0) {
                        check_str = "checked";
                    } else {
                        check_str = "";
                    }
                }
                boxdesc += "<input type='radio' name='" + box_name + "' value='" + hash[i].get("SELECT_ID") + "' " + check_str + ">" + hash[i].get("SELECT_NAME");
            }
        }
        return boxdesc;
    }

    public String getSelectBoxdesc() throws Exception {
        String boxdesc = "";
        selListBean list = new selListBean();
        list.setListcode(list_code);
        list.setNeworder(neworder);
        Hashtable<String,Object>[] hash = list.selectList();
        boxdesc = getSelectBoxdesc(hash);
        return boxdesc;
    }
 

    public String getSelectBoxdesc(DBBean myDB) throws Exception {
        String boxdesc = "";
        selListBean list = new selListBean();
        list.setListcode(list_code);
        list.setNeworder(neworder);
        Hashtable<String,Object>[] hash = ListTool.convertList2Array(list.selectList(myDB));
        boxdesc = getSelectBoxdesc(hash);
        return boxdesc;
    }

    public String getSelectBoxdescWithText(DBBean myDB) throws Exception {
        String boxdesc = "";
        selListBean list = new selListBean();
        list.setListcode(list_code);
        list.setNeworder(neworder);
        Hashtable<String,Object>[] hash = ListTool.convertList2Array(list.selectList(myDB));
        boxdesc = getSelectBoxdescWithText(hash);
        return boxdesc;
    }

    public String getCheckBoxdesc(DBBean myDB) throws Exception {
        String boxdesc = "";
        selListBean list = new selListBean();
        list.setListcode(list_code);
        list.setNeworder(neworder);
        Hashtable<String,Object>[] hash = ListTool.convertList2Array(list.selectList(myDB));
        boxdesc = getCheckBoxdesc(hash);
        return boxdesc;
    }

    public String getRadiodesc(DBBean myDB) throws Exception {
        String boxdesc = "";
        selListBean list = new selListBean();
        list.setListcode(list_code);
        list.setNeworder(neworder);
        Hashtable<String,Object>[] hash = ListTool.convertList2Array(list.selectList(myDB));
        boxdesc = getRadiodesc(hash);
        return boxdesc;
    }

    public String getContactsSelectBoxdesc(DBBean myDB) throws Exception {
        String boxdesc = "";
        Hashtable<String,Object>[] hash = getContactsSelectList(myDB);
        boxdesc = getSelectBoxdesc(hash);
        return boxdesc;
    }

    public Hashtable<String,Object>[] getContactsSelectList(DBBean myDB) throws Exception {
        String sql = "";
        if (list_code.length() > 1) {
            sql = "  select 'Contact' TYPE_CODE,'' ISMULTI,'Contact' TYPE_NAME,1 DISPLAY_NUMBER,CONTACT_ID SELECT_ID,"
                    + "  FIRSTNAME SELECT_NAME,0 ISCHECKED from org_Contact where ORG_ID = '" + list_code + "' order by SELECT_NAME ";
        }
        Hashtable<String,Object>[] choicehash = ListTool.convertList2Array(myDB.getQuery(sql,null));
        return choicehash;
    }

    public String getSelectrepairaction2(String boxname) {
        DBBean db = DBBean.createInstance();
        String select_str = "";
        try
		{
			db.getConnection();
		
	        String sql = "";
	        sql = "SELECT select_code,select_name FROM select_type a ,select_type_detail b "
	                + "WHERE a.type_id=b.type_id AND a.type_name='Repair Report Action'  AND B.STATUS='1' "
	                + "order by Lower(select_name)";//sunny
	        Vector<Hashtable<String, Object>> vData=db.getQuery(sql,null);
	        db.closeConnection();
	        if (null!=vData) {
	            select_str = "<select name='" + boxname + "'  size='6' multiple onchange='zhizhi(this.value)'><br>";
	
	            for (int i = 0; i < vData.size(); i++) {
	                select_str += "<option value='" + vData.get(i).get("SELECT_CODE")  + "'>"
	                        + vData.get(i).get("SELECT_NAME")+"</option>";
	            }
	            select_str += "</select>";
	        } else {
	            select_str = "<select name='" + boxname + "'  size='2' multiple ><br>"
	                    + "<option value=''>Please select";
	            select_str += "</select>";
	        }
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
        return select_str;

    }

    public String getCheckBoxWithTable() {
        DBBean db = DBBean.createInstance();;
        try {
            db.getConnection();

            String boxdesc = "";
            selListBean list = new selListBean();
            list.setListcode(list_code);
            list.setNeworder(neworder);
            Hashtable<String,Object>[] hash = ListTool.convertList2Array(list.selectList(db));
            boxdesc = getCheckBoxWithTable(hash);
            return boxdesc;
        } catch (Exception ex) {
            return null;
        } finally {
            db.closeConnection();
        }
    }

    public String getCheckBoxWithTable(Hashtable<String,Object>[] hash) {
        String boxdesc = "";
        int temp_cols = 0;
        String item_value = "";
        if (hash != null) {
            boxdesc += "<table>";
            String check_str = "";
            for (int i = 0; i < hash.length; i++) {
                if (temp_cols / each_cols != 0) {
                    if (i != 0) {
                        boxdesc += "</tr>";
                    }
                    boxdesc += "<tr>";
                    temp_cols = 0;
                }
                temp_cols++;
                if (selected_str.compareTo("") == 0) {
                    if (((String) hash[i].get("ISCHECKED")).compareTo("1") == 0) {
                        check_str = "checked";
                    } else {
                        check_str = "";
                    }
                } else {
                    item_value = (String) hash[i].get("SELECT_ID");
                    if (selected_str.indexOf(item_value + "||") >= 0) {
                        check_str = "checked";
                    } else {
                        check_str = "";
                    }
                }
//        boxdesc+="<input type='checkbox' name='"+box_name+i+"' value='"+hash[i].get("CHOICE_LIST_ITEM_VALUE")+"' "+check_str+">"+hash[i].get("CHOICE_LIST_ITEM_NAME");
                boxdesc += "<td><input type='checkbox' name='" + box_name + "' value='"
                        + hash[i].get("SELECT_ID") + "' " + check_str + ">"
                        + hash[i].get("SELECT_NAME") + "</td>";
            }
            boxdesc += "<input type='hidden' name='" + box_name + "_length' value='"
                    + hash.length + "'></tr></table>";
        }
        return boxdesc;
    }
}
