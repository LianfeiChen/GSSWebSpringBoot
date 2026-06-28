package MSS.Update;
import com.mitac.db.DBBean;
import com.mitac.utils.Translator;


public class updatePicBean {

  private String strSQL="";
  private int stat=0;
  private String file_seq="",sys_id="",file_name="",file_url="";
  private String upload_type="";
  private String emp_sys_id="";
  public updatePicBean() {
  }
  public void setEmp_sys_id(String emp_sys_id){
    this.emp_sys_id=emp_sys_id;
  }
  public void setUpload_type(String upload_type){
    this.upload_type=upload_type;
  }
  public void setFileseq(String file_seq){
    this.file_seq=file_seq;
  }
  public void setFilname(String file_name){
    this.file_name=file_name;
  }
  public void setFileurl(String file_url){
    this.file_url=file_url;
  }
  public void setSysid(String sys_id){
    this.sys_id=sys_id;
  }
  public void setStat(int stat){
    this.stat=stat;
  }
  public boolean updatePic(DBBean db) throws Exception{
    if(stat==1){
		file_name = Translator.dealUTF2Uni(file_name);
		if(file_name.length()>20) file_name = file_name.substring(0,20);
        strSQL="insert into rma_pic_detail(picfile_sys_id,rma_line_sys_id,picfile_name,picfile_url,issue_date,category,UPLOAD_PPL,PIC_HOST)"+
            " values('" + file_seq + "','" + sys_id + "','" +file_name + "','" +file_url +
            "',sysdate,'"+upload_type+"','"+emp_sys_id+"','')";
    }
    if(stat==2){
     strSQL="delete from rma_pic_detail where rma_line_sys_id is not null";
     if(sys_id.length()>1)strSQL+=" and rma_line_sys_id='"+sys_id+"'";
     if(file_seq.length()>1)strSQL+=" and picfile_sys_id='"+file_seq+"'";
    }
    db.executeDML(strSQL,null);
    return true;
  }
}
