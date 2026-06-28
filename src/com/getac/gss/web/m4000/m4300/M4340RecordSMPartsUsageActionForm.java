package com.getac.gss.web.m4000.m4300;

import java.util.List;
import java.util.Map;


import com.mitac.struts.GSSActionForm;

/**
 * M4340 Self Maintain Parts Usage
 * @author LianFei
 *
 */
@SuppressWarnings("serial")
public class M4340RecordSMPartsUsageActionForm extends GSSActionForm
{
	//${m3210CreatePartsOrderForm.modelName}
	private String modelName;
	//${m3210CreatePartsOrderForm.sn}
	private String sn;
	//${m4340RecordSMPartsUsageForm.partsStockList}
	private List<Map<String,Object>> partsStockList;
	//<html:hidden property="smPartId" styleId="smPartId" />
	private String smPartId;
	public String getModelName()
	{
		return modelName;
	}
	public void setModelName(String modelName)
	{
		this.modelName = modelName;
	}
	public String getSn()
	{
		return sn;
	}
	public void setSn(String sn)
	{
		this.sn = sn;
	}
	public List<Map<String, Object>> getPartsStockList()
	{
		return partsStockList;
	}
	public void setPartsStockList(List<Map<String, Object>> partsStockList)
	{
		this.partsStockList = partsStockList;
	}
	public String getSmPartId()
	{
		return smPartId;
	}
	public void setSmPartId(String smPartId)
	{
		this.smPartId = smPartId;
	}
 
}
