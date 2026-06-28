package MSS.Query;
import java.util.*;

import com.mitac.db.DBBean;
import com.mitac.utils.ConfigSet;
import com.mitac.utils.ListTool;

public class getReceiveBean {
  private String sys_id="",batch_sys_id="";
  private int query_status=0;
  private String rec_status="2";//收货成功标志
  private String emp_sys_id="";
  private String depot_com_id="";
  private int stat=0;//默认状态是按rma_line_sys_id查询收货细节
  private String inbound_sys_id="";
  private int repair_status=-1;
  private String upload_type="";
  private int appr_req_type=-1;

  public void setUpload_type(String upload_type){
    this.upload_type=upload_type;
  }
  public void setApprreqtype(int appr_req_type){
    this.appr_req_type=appr_req_type;
  }
  public void setRepairstatus(int repair_status){
    this.repair_status=repair_status;
  }
  public void setBatch_sys_id(String batch_sys_id){
    this.batch_sys_id=batch_sys_id;
  }
  public void setStat(int stat){
    this.stat=stat;
  }
  public void setSysid(String sys_id){
    this.sys_id=sys_id;
  }
  public void setRmastatus(String rma_status){
//    this.rma_status=rma_status;
  }
  public void setRecstatus(String rec_status){
    this.rec_status=rec_status;
  }
  public void setQuerystatus(int query_status){
    this.query_status=query_status;
  }
  public void setEmpsysid(String emp_sys_id){
    this.emp_sys_id=emp_sys_id;
  }
  public void setDepotcomid(String depot_com_id){
    this.depot_com_id=depot_com_id;
  }
  public void setInbound_sys_id(String inbound_sys_id){
    this.inbound_sys_id=inbound_sys_id;
  }
  public String getInbound_sys_id(){
   return inbound_sys_id;
  }
  public getReceiveBean() {
  }
  public Hashtable<String,Object>[] getReceived() throws Exception{
    DBBean db= DBBean.createInstance();
    db.getConnection();
    Hashtable<String,Object>[] result =  getReceived(db) ;
    db.closeConnection();
    return result;
  }

	public Hashtable<String,Object>[] getReceived(DBBean db) throws Exception
	{
		String sql = "";
		String strShortDateFormat = new ConfigSet().getConfig("shortdateformat");

		if (query_status == 0)
		{// 查询收货是否有记录

			sql = "select * from receive_confirm_detail where rma_line_sys_id='" + sys_id + "'";
			if (depot_com_id.length() > 1)
				sql += " and com_id='" + depot_com_id + "'";
		}
		if (query_status == 1)
		{// 查询rma收货细节
			sql = " select rm.CUSTOMER_SYS_ID,b.CUSTOMER_DEF_RMA , MSS_UTIL.get_codename('status',b.RMA_STATUS) RMA_STATUS_DESC,MSS_UTIL.get_codename('Service Type',rd.REQ_TYPE) REQ_TYPE_name,MSS_UTIL.get_codename('repair status',nvl(rec.REPAIR_STATUS,'1')) REPAIR_STATUS_name,MSS_UTIL.get_emp_name(rec.engineer) engineer_code,sym.SYMPTOM_DESC symptom_code,p.com_part_id,com_part_name,COM_PART_DESC,pc.PM_PART_CATEGORY_NAME PM_PART_CATEGORY_EN_NAME,b.appr_req_type,mss_util.get_codename('Warranty',nvl(b.ENGINEER_IOW,RECEIVE_IOW)) iow_name,nvl(b.ENGINEER_IOW,RECEIVE_IOW) iow,to_char(CONFIRM_DATE,'yyyy-mm-dd') CONFIRM_DATE_D,rec.repair_rec_sys_id,b.remark,b.rma_status,rec.repair_status,rec.comments,rd.*"
				+ " from receive_confirm_detail rd,rma_detail b,repair_rec rec,com_model m,pm_part_category pc,com_part p,rma_sym_info sym,rma_main rm"
				+ " where rd.status='" + rec_status + "' and rd.com_id='" + depot_com_id + "' and rd.rma_line_sys_id=b.rma_line_sys_id and rec.rma_line_sys_id(+)=b.rma_line_sys_id and p.status='1' and rd.com_part_sys_id=p.com_part_sys_id and m.com_model_id(+)=p.com_model_id and pc.pm_part_category_sys_id(+)=p.pm_part_category_sys_id"
				+ " and sym.rma_line_sys_id(+)=b.rma_line_sys_id and b.rma_status!='N' and rm.rma_batch_sys_id=b.rma_batch_sys_id and m.status(+)='1' and pc.status(+)='1'";
			if (!sys_id.trim().equals(""))
				sql += " and rd.rma_line_sys_id='" + sys_id + "'";
			if (emp_sys_id.length() > 2)
				sql += " and rec.ENGINEER(+)='" + emp_sys_id + "'";
			if (appr_req_type != -1)
			{
				sql += " and rd.req_type=" + appr_req_type;
			}
			if (repair_status != -1)
			{
				sql += " and rec.repair_status='" + repair_status + "'";
			}
			sql += " order by rec.repair_rec_sys_id desc";
			// System.out.println("receive"+sql);
		}
		if (query_status == 2)
		{// 显示rma收货细节
			if (stat == 0)
			{// 按rma_line_sys_id查询时使用

				sql = "  select to_char(sysdate,'" + strShortDateFormat + "')current_date, rcd.inbound_sys_id ,to_char(rcd.confirm_date,'" + strShortDateFormat + "')confirm_date,rcd.emp_sys_id,rd.rma_line_sys_id ," +
					" MSS_UTIL.get_forwarder(rd.courier_id)courier,rcd.receiving_remark,e.emp_eng_name,rd.leg_two_num" +
					" ,rd.customer_def_rma,rd.customer_def_rma2,MSS_UTIL.get_codename('Service Type',rcd.req_type)req_type,rcd.req_type req_type_rec,MSS_UTIL.get_codename('Warranty',rcd.receive_iow) rec_iow,rcd.receive_iow" +
					" ,o.org_eng_name,o.org_reg_id,rcd.DATE_CODE,rcd.RECEIVING_REMARK,rcd.actual_qty,rcd.com_part_sys_id,MSS_UTIL.code2name(rcd.com_part_sys_id,'PART2CATE')category ,rcd.PM_PART_CATEGORY_SYS_ID," +
					" MSS_UTIL.code2name(rcd.model_sys_id,'MODEL')model,rcd.model_sys_id,MSS_UTIL.code2name(rcd.com_part_sys_id,'PARTNUMBER')pn,MSS_UTIL.code2name(rcd.com_part_sys_id,'PARTNAME')COM_PART_DESC," +
					" rcd.sn ,rd.customer_model,rd.customer_pn,rd.customer_sn,rcd.RECV_DAY_CNT sequence,MSS_UTIL.get_codename('warranty_RT_type',rcd.wrr_type)wrr_type,part_BU||'--'||part_COM pn_bu, " +
					" mss_util.get_codename('nec_service_type',rd.nec_service_type) nec_service_type " +
					" from receive_confirm_detail rcd,rma_detail rd,employee e" +
					" ,rma_main rm,organization o" +
					" where rcd.rma_line_sys_id=rd.rma_line_sys_id and rd.rma_batch_sys_id=rm.rma_batch_sys_id and rm.customer_sys_id=o.org_id and rcd.emp_sys_id=e.emp_sys_id and bat_id='1'";
				// if (sys_id.length() > 2)
				sql += " and rcd.rma_line_sys_id='" + sys_id + "'";
			}
			if (stat == 1)
			{// 按rma_batch_sys_id查询时使用

				sql = "select a.* ,b.receive_qty from(" +
					" select  rcd.inbound_sys_id ,rcd.rma_batch_sys_id,to_char(rcd.confirm_date,'yyyy-mm-dd')confirm_date,rcd.emp_sys_id, MSS_UTIL.get_forwarder(rd.courier_id)courier,rcd.receiving_remark,e.emp_eng_name,rd.leg_two_num,rd.customer_pn," +
					" MSS_UTIL.get_codename('Warranty',rcd.receive_iow) rec_iow,MSS_UTIL.get_codename('warranty_RT_type',rcd.wrr_type)wrr_type" +
					" ,rd.customer_def_rma,rd.customer_def_rma2,MSS_UTIL.get_codename('Service Type',rcd.req_type)req_type,MSS_UTIL.code2name(rcd.com_part_sys_id,'PART2CATE')category," +
					" MSS_UTIL.code2name(rcd.com_part_sys_id,'PARTNUMBER')pn,o.org_eng_name,o.org_reg_id " +
					" from receive_confirm_detail rcd,rma_detail rd,employee e,rma_main rm,organization o where rcd.rma_line_sys_id=rd.rma_line_sys_id and" +
					" rcd.emp_sys_id=e.emp_sys_id and bat_id='2' and rm.rma_batch_sys_id=rd.rma_batch_sys_id and o.org_id=rm.customer_sys_id)a," +
					" (select count(inbound_sys_id)receive_qty,inbound_sys_id from receive_confirm_detail group by inbound_sys_id)" +
					"b where a.inbound_sys_id=b.inbound_sys_id";
				// if (batch_sys_id.length() > 2)
				sql += " and a.rma_batch_sys_id='" + batch_sys_id + "'";
			}
		}
		if (query_status == 3)
		{// 查询rma基本细节
			sql = " select rm.CUSTOMER_SYS_ID,MSS_UTIL.get_forwarder(rm.customer_sys_id) cust_name"
				+ "  ,MSS_UTIL.get_codename('status',b.RMA_STATUS) RMA_STATUS_DESC"
				+ "  ,sym.SYMPTOM_DESC symptom_code,p.com_part_id,com_part_name,COM_PART_DESC"
				+ "  ,pc.PM_PART_CATEGORY_NAME PM_PART_CATEGORY_EN_NAME,b.appr_req_type,b.remark,b.rma_status"
				+ "   from rma_detail b,com_model m,pm_part_category pc,com_part p,rma_sym_info sym,rma_main rm "
				+ "   where rm.rma_batch_sys_id=b.rma_batch_sys_id  and p.status='1' "
				+ "    and m.com_model_id(+)=p.com_model_id "
				+ "   and pc.pm_part_category_sys_id(+)=p.pm_part_category_sys_id "
				+ "   and sym.rma_line_sys_id(+)=b.rma_line_sys_id "
				+ "   and m.status(+)='1' and pc.status(+)='1' and rownum =1";
			// if(sys_id.length()>2)
			sql += " and b.rma_line_sys_id='" + sys_id + "'";
			// System.out.println("sql-3----"+sql);
		}

		Hashtable<String,Object>[] result = ListTool.convertList2Array(db.getQuery(sql, null));
		return result;
	}
/*
  public Vector getReceived(DBBean db) throws Exception{
	String sql="";
	if(query_status==0){//查询收货是否有记录
	  sql="select * from receive_confirm_detail where rma_line_sys_id='"+sys_id+"'";
	   if(depot_com_id.length()>1)sql+=" and com_id='"+depot_com_id+"'";
	}
	Vector result = db.getQuery(sql,null);
	return result;
  }
*/
  public Hashtable<String,Object>[] getAccess(DBBean db) throws Exception{
    String sql="";
    sql="select * from rma_kc_info where add_by='2'";
    sql+=" and rma_line_sys_id='"+sys_id+"'";

    Hashtable<String,Object>[] result = ListTool.convertList2Array(db.getQuery(sql,null));
    return result;

  }
  public Hashtable<String,Object>[] getIqc(DBBean db) throws Exception{
    String sql="";
    sql="select rcd.rma_line_sys_id,rcd.inbound_sys_id,MSS_UTIL.get_codename('damage type',rd.damage_type)damage_type,rd.IQC_CONDITION"+
        " from rma_detail rd,rma_pic_detail rpd,receive_confirm_detail rcd"+
        " where rd.rma_line_sys_id=rpd.rma_line_sys_id(+) and rcd.rma_line_sys_id=rd.rma_line_sys_id(+)";
    if(sys_id.length()>2) {sql+=" and rcd.rma_line_sys_id='"+sys_id+"'";}
    if(inbound_sys_id.length()>2) {sql+=" and rcd.inbound_sys_id='"+inbound_sys_id+"'";}

    Hashtable<String,Object>[] result = ListTool.convertList2Array(db.getQuery(sql,null));
    return result;

  }
  public Hashtable<String,Object>[] getPic(DBBean db) throws Exception{
    String sql="";
    sql="select rpd.*,MSS_UTIL.get_emp_name(rpd.UPLOAD_PPL) ENGINEER,"+
		" to_char(rpd.issue_date,'yyyy-mm-dd') "+
		" upload_date,decode(rpd.category,1,'APPLY',2,'RECEIVE',3,'REPAIR') upload_type, rpd.category upload_type_id "+
		" from rma_pic_detail rpd,receive_confirm_detail rcd where rcd.rma_line_sys_id(+)=rpd.rma_line_sys_id ";
    if(upload_type.compareTo("")!=0) sql+=" and rpd.category='"+upload_type+"'";
    if(sys_id.length()>2) sql+=" and rpd.rma_line_sys_id='"+sys_id+"'";
    if(inbound_sys_id.length()>2){sql+=" and rcd.inbound_sys_id='"+inbound_sys_id+"'";}

    Hashtable<String,Object>[] result = ListTool.convertList2Array(db.getQuery(sql,null));
    return result;
  }
}
