package com.getac.gss.constants;
//Cost type select type; select type_id=CL0004305
public enum AddressType
{
	ORG_SHIPPING_ADDRESS("1"),
	ORG_BILL_ADDRESS("2"),
	ENDUSER_SHIPPING_ADDRESS("3"),
	ENDUSER_BILL_ADDRESS("4"),
	PICKUP_ADDRESS("5"),//this is used by CAR RMA
	ESHOP_SHIP_ADDRESS("7"),
	ESHOP_BILL_ADDRESS("8")	; 
	private final String value;
	 
	private AddressType(String value)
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
