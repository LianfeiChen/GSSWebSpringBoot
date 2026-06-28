package com.mitac.utils;

import java.security.SecureRandom;
 

public class TokenGenerator {
	private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
	private static final char[] SYMBOLS = CHARACTERS.toCharArray();

	// 2048 bit keys should be secure until 2030 - https://web.archive.org/web/20170417095741/https://www.emc.com/emc-plus/rsa-labs/historical/twirl-and-rsa-key-size.htm
	private static final int SECURE_TOKEN_LENGTH = 256;
	private static final SecureRandom random = new SecureRandom();

	/**
	 * Generate the next secure random token in the series.
	 * 
	 * @param iTokenLen : token length, max 256
	 * @return token
	 * @created on Jun 4, 2019
	 */
	public static String nextToken(int iTokenLen) {
		int iLen = Math.min(iTokenLen, SECURE_TOKEN_LENGTH);
		char[] buf = new char[iLen];
	    for (int idx = 0; idx < iLen; ++idx)
	        buf[idx] = SYMBOLS[random.nextInt(SYMBOLS.length)];
	    
	    return new String(buf);
	    
	}
}
