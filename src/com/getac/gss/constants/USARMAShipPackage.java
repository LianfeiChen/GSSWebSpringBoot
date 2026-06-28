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
public enum USARMAShipPackage
{
	NO_OWN_PACKAGE("0"),
	OWN_PACKAGE_WITH_SHIPPING_LABEL("1"),
	OWN_PACKAGE_WITHOUT_SHIPPING_LABEL("2");
	
	private final String value;
	 
	private USARMAShipPackage(String value)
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