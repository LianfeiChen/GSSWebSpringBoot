package com.getac.gss.constants;
//Cost type select type; select type_id=CL0005240
public enum EMEARMADeliveryOptions
{
	PAC("PAC"),
    CAR("CAR"),
	AES_SWAP("AES_SWAP"), //REPLACEMENT
	RTB("RTB");
	private final String value;
	 
	EMEARMADeliveryOptions(String value)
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

	public static boolean needLabel(String shipService) {
		return PAC.equals(shipService) || CAR.equals(shipService);
	}
}
