/**
 * 
 */
package com.getac.gss.web.m1000.m1800;


import java.util.List;
import java.util.Map;

import com.mitac.struts.GSSActionForm;

/**
 * @author LianFei
 *
 */
@SuppressWarnings("serial")
public class M1801SearchSNActionForm extends GSSActionForm
{
	//${m1801SearchSNForm.standardWarrantyList}
	private List<Map<String,Object>> standardWarrantyList;
	//${m1801SearchSNForm.psWarrantyList}
	private List<Map<String,Object>> psWarrantyList;
	//${m1801SearchSNForm.rmaInfoList}
	private List<Map<String,Object>> rmaInfoList;
	//<input type='text' name='sn' size='30' value='' >
	private String sn;
	//check if this sn is pilot run sn
	private String isPilotRunSN;
	public List<Map<String, Object>> getStandardWarrantyList()
	{
		return standardWarrantyList;
	}
	public void setStandardWarrantyList(List<Map<String, Object>> standardWarrantyList)
	{
		this.standardWarrantyList = standardWarrantyList;
	}
	public List<Map<String, Object>> getPsWarrantyList()
	{
		return psWarrantyList;
	}
	public void setPsWarrantyList(List<Map<String, Object>> psWarrantyList)
	{
		this.psWarrantyList = psWarrantyList;
	}
	public List<Map<String, Object>> getRmaInfoList()
	{
		return rmaInfoList;
	}
	public void setRmaInfoList(List<Map<String, Object>> rmaInfoList)
	{
		this.rmaInfoList = rmaInfoList;
	}
	public String getSn()
	{
		return sn;
	}
	public void setSn(String sn)
	{
		this.sn = sn;
	}
	public String getIsPilotRunSN()
	{
		return isPilotRunSN;
	}
	public void setIsPilotRunSN(String isPilotRunSN)
	{
		this.isPilotRunSN = isPilotRunSN;
	}

}
