package com.getac.gss.web.m8000.m8100;

import java.util.List;
import java.util.Map;

import com.mitac.struts.GSSActionForm;

/**
 * M3340 Create USA/Canada RMA Action Form
 * @author LianFei
 *
 */
@SuppressWarnings("serial")
public class M8138MyRMAsActionForm extends GSSActionForm
{
	//<html:text styleId="sn" property="sn" />
	private String sn;
	//<html:text styleId="rmaId" property="rmaId" />
	private String rmaId;
	//<html:text styleId="fromDate" property="fromDate" />
	private String fromDate;
	//<html:text styleId="toDate" property="toDate" />
	private String toDate;
	private String fileId;
 
	

	public String getFileId() {
		return fileId;
	}
	public void setFileId(String fileId) {
		this.fileId = fileId;
	}
	//${m1801SearchSNForm.searchedRMAList}
	private List<Map<String,Object>> searchedRMAList;
	//${m1801SearchSNForm.recentRMAList}
	private List<Map<String,Object>> recentRMAList;	
	
	public String getSn()
	{
		return sn;
	}
	public void setSn(String sn)
	{
		this.sn = sn;
	}
	public String getRmaId()
	{
		return rmaId;
	}
	public void setRmaId(String rmaId)
	{
		this.rmaId = rmaId;
	}
	public String getFromDate()
	{
		return fromDate;
	}
	public void setFromDate(String fromDate)
	{
		this.fromDate = fromDate;
	}
	public String getToDate()
	{
		return toDate;
	}
	public void setToDate(String toDate)
	{
		this.toDate = toDate;
	}
	public List<Map<String, Object>> getSearchedRMAList()
	{
		return searchedRMAList;
	}
	public void setSearchedRMAList(List<Map<String, Object>> searchedRMAList)
	{
		this.searchedRMAList = searchedRMAList;
	}
	public List<Map<String, Object>> getRecentRMAList()
	{
		return recentRMAList;
	}
	public void setRecentRMAList(List<Map<String, Object>> recentRMAList)
	{
		this.recentRMAList = recentRMAList;
	}
 
	
}
