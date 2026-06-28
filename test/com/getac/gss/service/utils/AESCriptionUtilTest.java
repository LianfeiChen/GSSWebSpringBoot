package com.getac.gss.service.utils;


import org.junit.Test;

public class AESCriptionUtilTest {

	@Test
	public void testEncrypt() {
		//fail("Not yet implemented");
	}

	@Test
	public void testDecrypt() {
		String pwd = "5034352F37654E35734A652B4839766C5379433864673D3D";
		AESCriptionUtil util = new AESCriptionUtil();
		String plainPwd = util.decrypt(pwd);
		System.out.println(plainPwd);
	}

}
