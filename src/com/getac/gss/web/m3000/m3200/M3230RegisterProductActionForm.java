package com.getac.gss.web.m3000.m3200;

import java.util.List;
import java.util.Map;

import org.apache.struts.upload.FormFile;

import com.mitac.struts.GSSActionForm;

@SuppressWarnings("serial")
public class M3230RegisterProductActionForm extends GSSActionForm
{
 
	//${m3230RegisterProductForm.totalSNCount}
	private int  totalSNCount;
	//${m3230RegisterProductForm.registeredSNList}
	private List<Map<String,Object>> registeredSNList;
	//<input type="file" id="fileExcel" name="fileExcel" size="20" />
	private FormFile  fileExcel;
	private String sn;
	
	public int getTotalSNCount()
	{
		return totalSNCount;
	}
	public void setTotalSNCount(int totalSNCount)
	{
		this.totalSNCount = totalSNCount;
	}
	public List<Map<String, Object>> getRegisteredSNList()
	{
		return registeredSNList;
	}
	public void setRegisteredSNList(List<Map<String, Object>> registeredSNList)
	{
		this.registeredSNList = registeredSNList;
	}
	public FormFile getFileExcel()
	{
		return fileExcel;
	}
	public void setFileExcel(FormFile fileExcel)
	{
		this.fileExcel = fileExcel;
	}
	public String getSn()
	{
		return sn;
	}
	public void setSn(String sn)
	{
		this.sn = sn;
	}

}
