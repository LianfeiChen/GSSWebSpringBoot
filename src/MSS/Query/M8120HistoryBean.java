package MSS.Query;

/**
 * <p>Title:M8120HistoryBean </p>
 * <p>Description: æŸ¥è¯¢rmadetail date  </p>
 * <p>Copyright: Copyright (c) 2005-03-18</p>
 * <p>Company: smitac </p>
 * @author :Julin.Ren
 * @version 1.0
 * @last edit date :2005-04-05
 */
import java.util.*;

import com.mitac.db.DBBean;
 

import com.mitac.utils.ListTool; 

public class M8120HistoryBean {

  public M8120HistoryBean(){
  }

  public Hashtable<String,Object>[] getHistoryList(DBBean db,String rma_line_sys_id){ //å¾—åˆ°snè¯¦ç»†ä¿¡æ�¯
     try{
       return ListTool.convertList2Array(db.getQuery(this.getHistory(rma_line_sys_id),null));
     }
     catch(Exception e){
       db.closeConnection();
       return null;
     }
   }
   public Hashtable<String,Object>[] getLegList(DBBean db,String rma_line_sys_id){ //å¾—åˆ°snè¯¦ç»†ä¿¡æ�¯
      try{
        return ListTool.convertList2Array(db.getQuery(this.getLegSql(rma_line_sys_id),null));
      }
      catch(Exception e){
        db.closeConnection();
        return null;
      }
    }
    public Hashtable<String,Object>[] getNecNo(DBBean db,String rma_line_sys_id){ //å¾—åˆ°nec  noè¯¦ç»†ä¿¡æ�¯
       try{
         return ListTool.convertList2Array(db.getQuery(this.getNecSql(rma_line_sys_id),null));
       }
       catch(Exception e){
         db.closeConnection();
         return null;
       }
     }

	 public boolean checkComId(DBBean db,String emp_sys_id){
		try{
			String sql = "select * from  V_EMP_FUN where fun_id = 'M3710' and EMP_ID='"+emp_sys_id+"'" ;
			return db.getQuery(sql,null)==null?false:true;
		}
		catch(Exception e){
		  db.closeConnection();
		  return false;
		}
	  }


    public String getHistory(String rma_line_sys_id) {//rma historyè¯¦ç»†ä¿¡æ�¯
      String sql=
          "  select rd.rma_line_sys_id,rd.rma_batch_sys_id"
          +"  ,to_char(rd.approve_date,'dd-mm-yyyy hh24:mi:ss') approve_date,rd.remark"
         +"   ,to_char(rcd.confirm_date,'dd-mm-yyyy hh24:mi:ss') receive_date,rcd.RECEIVING_REMARK "
         +"   ,to_char(rr.repair_begin_date,'dd-mm-yyyy hh24:mi:ss') repair_date,rr.INTERNAL_REM "
         +"   ,to_char(rr.repair_end_date,'dd-mm-yyyy hh24:mi:ss') repairok_date"
         +"   ,to_char(dd.packing_list_date,' dd-mm-yyyy hh24:mi:ss') shipping_date,pl.SHIPPING_REMARK "
         +"   ,to_char(dd.confirm_date,' dd-mm-yyyy hh24:mi:ss') packing_date ,pl.DELIVERY_REMARK "
         +" , MSS_UTIL.get_emp_name(rcd.EMP_SYS_ID) receive_operator"
         +" , MSS_UTIL.get_emp_name(rr.ENGINEER) repair_operator"
         +" , MSS_UTIL.get_emp_name(pl.ISSUE_BY) packing_operator"
         +" , MSS_UTIL.get_emp_name(pl.SHIPPING_OP) shipping_operator"
        +"    ,rs.symptom_desc "
        +"    from rma_main rm,rma_detail rd,receive_confirm_detail rcd ,repair_rec rr,delivery_detail dd,packing_list pl,rma_sym_info rs "
        + "   where rm.rma_batch_sys_id=rd.rma_batch_sys_id "
        +"    and rd.rma_line_sys_id=rs.rma_line_sys_id(+)"
        + "   and rd.rma_line_sys_id = rcd.rma_line_sys_id(+)"
        + "   and rd.rma_line_sys_id = rr.rma_line_sys_id(+)"
        +"    and rd.rma_line_sys_id = dd.rma_line_sys_id(+)"
        +"    and dd.pack_list_sys_id = pl.pack_list_sys_id (+)"
         +"    and rd.rma_line_sys_id='"+rma_line_sys_id.trim()+"'";

      return sql;
      }

      public String getLegSql(String rma_line_sys_id) {//rma legè¯¦ç»†ä¿¡æ�¯
        String sql=
         "   select rma.*,leg1.*,leg2.*,leg3.* from"
         +"   (select d.rma_line_sys_id,d.customer_def_rma,mss_util.GET_CODENAME('status',d.rma_status)rma_status,"
         +"   d.leg_one_num,to_char(d.leg_one_begin_time,'dd-mm-yyyy')leg_one_begin_time,"
         +"   d.leg_two_num,d.leg_thr_num,to_char(m.apply_date,'dd-mm-yyyy')apply_date,"
         +"   mss_util.GET_FORWARDER(m.customer_sys_id)org_eng_name,"
         +"   mss_util.get_forwarder(m.depot_sys_id)repair_site,"
         +"   m.depot_sys_id,m.customer_sys_id from rma_detail d,rma_main m"
         +"   where d.rma_batch_sys_id=m.rma_batch_sys_id"
         +"   )rma,"
         +"   (select a.*,dt.status_code status_1 from dhl_tmp dt,("
         +"   select dt.AIR_WAYBILL_NUMBER dhl_number1,max(dt.DELIVERY_DATETIME) end_time1,min(dt.DELIVERY_DATETIME)start_time1,d.rma_line_sys_id"
         +"   from dhl_tmp dt,rma_detail d where dt.AIR_WAYBILL_NUMBER=d.leg_one_num(+)"
         +"   and rma_line_sys_id='"+rma_line_sys_id.trim()+"' group by dt.AIR_WAYBILL_NUMBER,d.rma_line_sys_id) a"
         +"   where dt.AIR_WAYBILL_NUMBER =a.dhl_number1"
         +"   AND A.ENd_TIME1=dt.DELIVERY_DATETIME)leg1,"
         +"   (select a.*,dt.status_code status_2 from dhl_tmp dt,("
         +"    select dt.AIR_WAYBILL_NUMBER dhl_number2,max(dt.DELIVERY_DATETIME) end_time2,min(dt.DELIVERY_DATETIME)start_time2,d.rma_line_sys_id"
         +"    from dhl_tmp dt,rma_detail d where dt.AIR_WAYBILL_NUMBER=d.leg_two_num(+)"
         +"    and rma_line_sys_id='"+rma_line_sys_id.trim()+"' group by dt.AIR_WAYBILL_NUMBER,d.rma_line_sys_id) a"
         +"    where dt.AIR_WAYBILL_NUMBER =a.dhl_number2"
         +"    AND A.ENd_TIME2=dt.DELIVERY_DATETIME)leg2,"
         +"    (select a.*,dt.status_code status_3 from dhl_tmp dt,("
         +"    select dt.AIR_WAYBILL_NUMBER dhl_number3,max(dt.DELIVERY_DATETIME) end_time3,min(dt.DELIVERY_DATETIME)start_time3,d.rma_line_sys_id"
         +"    from dhl_tmp dt,rma_detail d where dt.AIR_WAYBILL_NUMBER=d.leg_thr_num(+)"
         +"    and rma_line_sys_id='"+rma_line_sys_id.trim()+"' group by dt.AIR_WAYBILL_NUMBER,d.rma_line_sys_id) a"
         +"    where dt.AIR_WAYBILL_NUMBER =a.dhl_number3"
         +"    AND A.ENd_TIME3=dt.DELIVERY_DATETIME)leg3"
         +"    where rma.rma_line_sys_id=leg1.rma_line_sys_id(+)"
         +"    and rma.rma_line_sys_id=leg2.rma_line_sys_id(+)"
         +"    and rma.rma_line_sys_id=leg3.rma_line_sys_id(+)"
         +"    and rma.rma_line_sys_id='"+rma_line_sys_id.trim()+"'";
        return sql;
        }
  public String getNecSql(String rma_line_sys_id) {//nec no.
    String sql=" select CUSTOMER_DEF_RMA from rma_detail "
              +" where RMA_LINE_SYS_ID ='"+rma_line_sys_id+"'  and RMA_LIVE = '1' ";
        return sql;
  }
}
