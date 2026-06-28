package com.mitac.struts;

import org.apache.struts.action.ActionForm;

@SuppressWarnings("serial")
public class GSSActionForm extends ActionForm
{
	//message type, used by setMessage(String msg, String messageType) 
	final public static String INFO_MESSAGE="infoMessage";
	final public static String SUCCESS_MESSAGE="successMessage";
	final public static String ERROR_MESSAGE="errorMessage";
	final public static String WARNING_MESSAGE="warningMessage";
	
	private String  method;
	private String  message;

	public void setMethod(String  method)
	{
		this.method = method;
	}

	public String  getMethod()
	{
		return this.method;
	}

	public String getMessage()
	{
		return message;
	}

	public void setMessage(String message)
	{
		this.message = message;
	}
 
	//set message with message type
	public void setMessage(String msg, String messageType)
	{
		this.message = "<span class='"+messageType+"'>"+msg+"</span>";
	}
}
