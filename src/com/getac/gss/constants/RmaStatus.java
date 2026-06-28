package com.getac.gss.constants;

import org.apache.commons.lang3.StringUtils;
 

//RMA Status list: type_id=CL0000025
public enum RmaStatus
{
	//basic rma status
	RMA_REGISTERED("0"),
	RMA_APPROVED("1"),
	RMA_RECEIVED("2"),
	REPAIRING("3"),
	TESTING("4"),
	PENDING_SERVICE_PART_SHORTAGE("15"),
	REPAIRED_WAITING_TO_BE_SHIPPED("5"),
	SWAPPED_WAITING_TO_BE_SHIPPED("6"),
	PACKED("7"),
	SHIPPED("8"),

	//quotation rma status
	PENDING_QUOTATION("16"),
	QUOTATION_REJECT_SCRAP("10"),
	QUOTATION_REJECT_RETURN_BACK("11"),
	QUOTATION_APPROVED_BY_CUSTOMER("12"),
	QUOTATION_WAITING_FOR_CUSTOMER_APPROVAL("34"),
	AR_RELEASE("43"),

	//special rma status
	PENDING_ENGINEERING_ISSUE("14"),
	RECEIVING_REJECT_RETURN_BACK("20"),
	PENDING_WAITING_PAYMENT("21"),
	ADVANCE_EXCHANGE_RMA_CLOSED("23"),
	TECHNICAL_INVESTIGATION("26"),
	PENDING_CUSTOMER_PART("31"),
	SERVICE_PARTS_ALLOCATED("33"),
	WAITING_FOR_CUSTOMER_CONFIRMATION("41"),
	CLOSE_BY_ADVANCE_SWAP_BUFFER("45"),
	REPAIRED_WAITING_TO_BE_STORED("51"),
	STORED("72"),
	TRANSFERED("81"),
	WAITING_FOR_CAR_CONFIRMATION("82"),
	WAITING_FOR_WARRANTY_CHANGE_APPROVAL("83"),
	PENDING_WIN8_RDPK("84"),
	SWAP_UNIT_SHIPPED_OUT("85"),
    WAITING_FOR_BANK_TRANSFER_CONFIRMATION("89");


	private final String statusId;

	private RmaStatus(String statusId)
	{
		this.statusId = statusId;
	}
	@Override
	public String toString()
	{
		return statusId;
	}
	public boolean equals(String val)
	{
		return statusId.equals(val);
	}		
	/**
	 * get all Non WIP rma status, separated by comma
	 * it includes RMA Applied, Approved and shipped or closed rma
	 * @return
	 */
	public static String getNonWIPRMAStatus()
	{
		final RmaStatus [] NON_WIP_RMA_STATUS_LIST = 
		{
			RMA_REGISTERED, RMA_APPROVED,SHIPPED,
			ADVANCE_EXCHANGE_RMA_CLOSED, CLOSE_BY_ADVANCE_SWAP_BUFFER,QUOTATION_REJECT_SCRAP
		};
		 
		return "'"+StringUtils.join(NON_WIP_RMA_STATUS_LIST,"','")+"'";
	}
}
