package com.getac.gss.utils;


import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * AESEncryptionUtil (Password Based  Encryption by AES)
 *
 */
public class AESEncryptionUtil {
    // encryption password
    final private   String password = "<!--***SoaringGetacKey***-->";
    final private   String salt;// = "<--***SoaringFrameworkSalt***-->";
    final static String ENCRYPT_METHOD="AES/CBC/PKCS5Padding";

    /**
     * constructor to create encrption util
     * @param salt : encryption salt
     */
    public AESEncryptionUtil(  String salt){
//		this.password = password;
        this.salt = salt;
    }

//	public AESEncryptionUtil() {
//	}
//
//	public static void main(String[] args)  {
//		String data = "dH-Q@Rrf>hu=Dx#dHk*=";
//		System.out.println(data);
//		AESEncryptionUtil util = new AESEncryptionUtil();
//		String cipherText = util.encrypt(data);
//		System.out.println(cipherText);
//		String plainText = util.decrypt(cipherText);
//		System.out.println(plainText);
//	}

    /**
     * encrypt a string value
     * @param value
     * @return encryption code
     */
    public   String encrypt(String value)   {

        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            PBEKeySpec pbeKeySpec = new PBEKeySpec(password.toCharArray(), salt.getBytes("UTF-8"), 1000, 384);
            Key secretKey = factory.generateSecret(pbeKeySpec);

            byte[] key = new byte[32];
            byte[] iv = new byte[16];
            System.arraycopy(secretKey.getEncoded(), 0, key, 0, 32);
            System.arraycopy(secretKey.getEncoded(), 32, iv, 0, 16);


            SecretKeySpec secret = new SecretKeySpec(key, "AES");
            AlgorithmParameterSpec ivSpec = new IvParameterSpec(iv);
            Cipher cipher = Cipher.getInstance(ENCRYPT_METHOD);
            cipher.init(Cipher.ENCRYPT_MODE, secret, ivSpec);
            byte[] result = cipher.doFinal(value.getBytes("UTF-8"));
            String encoded = Base64.getEncoder().encodeToString(result);
            String output = ToHexString(encoded);

            return output;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * decrypt a encryption code to original text
     * @param value : encrption code
     * @return : original text
     */
    public   String decrypt(String value)  {
        try {
            value = fromHexStringToChar(value);

            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            PBEKeySpec pbeKeySpec = new PBEKeySpec(password.toCharArray(), salt.getBytes("UTF-8"), 1000, 384);
            Key secretKey = factory.generateSecret(pbeKeySpec);

            byte[] key = new byte[32];
            byte[] iv = new byte[16];
            System.arraycopy(secretKey.getEncoded(), 0, key, 0, 32);
            System.arraycopy(secretKey.getEncoded(), 32, iv, 0, 16);



            SecretKeySpec secret = new SecretKeySpec(key, "AES");
            AlgorithmParameterSpec ivSpec = new IvParameterSpec(iv);
            Cipher cipher = Cipher.getInstance(ENCRYPT_METHOD);
            cipher.init(Cipher.DECRYPT_MODE, secret, ivSpec);
            byte[] result = cipher.doFinal(Base64.getDecoder().decode(value));

            String output = new String(result, StandardCharsets.UTF_8);
            return output;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    /**
     * convert string to hex value string
     * @param value
     * @return hex value string
     */
    private static String ToHexString(String value) {
        String hexOutput = "";
        for(char c : value.toCharArray()){
            int i = (int)c;
            hexOutput += Integer.toHexString(i);
        }
        return hexOutput.toUpperCase();
    }
    /**
     * convert hex string back to original text
     * @param hexValues
     * @return original text
     */
    private static String fromHexStringToChar(String hexValues)
    {
        String strRet = "";
        for (int i = 0; i < hexValues.length(); i += 2)
        {
            int value = Integer.parseInt(hexValues.substring(i, i+2), 16);
            strRet += (char)value;
        }
        return strRet;
    }

}
