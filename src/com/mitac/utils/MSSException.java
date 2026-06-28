package com.mitac.utils;
/**
 * <p>Title: TPM RMA EDI</p>
 *
 * <p>Description: Download TPM RMA Creation/variation from FTP Site or or Upload MSS RMA Creation /Variation to FTP
 * Site</p>
 *
 * <p>Copyright: Copyright (c) 2009</p>
 *
 * <p>Company: MUK</p>
 *
 * @author not attributable
 * @version 1.0
 */
@SuppressWarnings("serial")
public class MSSException extends Exception {
		public MSSException(String message) {
			  // Constructor.  Create a ParseError object containing
			  // the given message as its error message.
		   super(message);
		}
	 }
