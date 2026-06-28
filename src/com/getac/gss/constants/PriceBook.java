package com.getac.gss.constants;
/**
 * Price Book constant
 * @author lianfei.chen
 *
 */
public enum PriceBook
{
	MOBO_PRICE_BOOK("TSD(MOBO)-PMS"), //mobo price book
	STANDARD_PRICE_BOOK("TSD-IBU (Standard)"); //standard price book
	private final String value;
	 
	private PriceBook(String value)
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
