/**
 * Document   : PSServiceType.java
 * Description: 
 * Created	  : Mar 9, 2016
 * @author    : lianfei.chen
 * 
 */
package com.getac.gss.constants;

/**
 * Class      : PSServiceType
 * Description: 
 * Created	  : Mar 9, 2016
 * @author    : lianfei.chen
 *
 */
public enum PSServiceType
{
	BATTERY_EXTENSION("1"),
	PROTECTION_PLUS("16"),
	PACK_COLLECT("19"),
	UNIT_EXTENSION("5"),
	STANDARD_WARRANTY("20"),
	//below service type not considered in service system yet
	KEEP_YOU_HDD("10"),
	ASSET_TAGGING("2"),
	//gusa premium service
	EXPRESS_CARE("24"), // 2 DAY Express Delivery
	PRIORITY_CARE("23"); // Standard Overnight Delivery
	//SELF_MAINTAIN("?")	;
	
	private final String value;
	 
	private PSServiceType(String value)
	{
		this.value = value;
	}
	@Override
	public String toString()
	{
		return value;
	}
	public boolean equals(String val)
	{
		return value.equals(val);
	}	
}