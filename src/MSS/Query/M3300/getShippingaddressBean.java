package MSS.Query.M3300;

import java.sql.SQLException;
import java.util.*;
import com.mitac.db.DBBean;
/* <p>Title:W2100 Register RMA </p>
 * <p>Description: W2100 Web RMA Apply</p>
 * <p>Copyright: Copyright (c) 2004-9-21</p>
 * <p>Company: </p>
 * @author Kelvin
 * @version 1.0
 * 这个Bean是为了得到Shippingaddress的下拉框
 */


public class getShippingaddressBean   {
	
//  private static String comid="";
//  private static String orgid="";
//  private static String select_name="shipping_address";
//  private static String shipping_address_id="";
//  private static String billing_address_id="";
//  private static String str="";
//  private static String listchange="onChange=\"newselect.location='M3343_ship_fiter.jsp?shippaddressid='+this.value;\"";
//  private static String first_address_id = "";
  private  static String addressType = "";
//  private static String addressid="";
//  private static String rmaid="";

  
  public getShippingaddressBean() {
//    this.comid="";
//    this.select_name="shipping_address";
//    this.shipping_address_id="";
//    this.str="";
//    this.listchange="onChange=\"newselect.location='M3343_ship_fiter.jsp?shippaddressid='+this.value;\"";
//    this.first_address_id = "";
     addressType = "";
  }
  public static  Vector<Hashtable<String,Object>> getShippingHash(String comid,DBBean db) throws SQLException{
	String sql="SELECT org_id,addr_type,addr_sys_id,LOCATION_NAME "
			 +" FROM org_address WHERE  org_id='"+comid
			 +"' ";
		 if (addressType.compareTo("ship")==0){
 //          sql +=" AND addr_type in ('1','3')";
		   sql +=" AND addr_type ='1' ORDER BY NVL(primary_flag,'N')  DESC";
		 }else if (addressType.compareTo("bill")==0){
		   sql +=" AND addr_type ='2' ORDER BY NVL(primary_flag,'N')  DESC";
		 }
	return db.getQuery(sql,null);
  }

  
  public void setAddressType(String addressType1){
    addressType = addressType1;
  }


}
