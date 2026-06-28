package com.getac.gss.constants;
//Cost type select type; select type_id=CL0000029
public enum ServiceType
{
	REPAIR("1"),
	SWAP("2"),
	SWAP_REPAIR("3"),
	ADVANCE_EXCHANGE_REPAIR("4"),
	ADVANCE_EXCHANGE_SWAP("5"), //this is used by FTC Quote and QSL
	ADVANCE_EXCHANGE_RTV("6"),
	LOAN_UNIT_SWAP_REPAIR("7"),
	DOA_UPGRADE("8"),
	SELF_MAINTAIN_PARTS_ORDER("9"),
	SM_PARTS_AUTO_REPLENISH("A"),
	DEMO_REQUEST("B"),
    GLOBAL_REPLACEMENT("H");
	
	private final String value;
	public final static String typeId="CL0000029";
	 
	private ServiceType(String value)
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
