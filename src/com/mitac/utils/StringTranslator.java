package com.mitac.utils;

/**
 * Title:        StringTranslator
 * Description:  Convert String into another type
 * Copyright:    Copyright (c) 2001
 * Company:      MMiTAC Research (Shanghai) LTD.
 * @author jeff.du
 * @version 1.0
 */

public class StringTranslator {

    protected  StringTranslator() {
    }
    public static String[] convertStringIntoArray(String originalStr ,char separator) {
        String tempStr = NullTranslator.convertNullIntoString(originalStr,"");
        int length = tempStr.length();
        String[] tempArray = new String[50];
        String[] results = null;
        int idx = 0;
        int i = 0;
        try{
            while(idx< length) {
                int idx2 = tempStr.indexOf(separator,idx);
                if (idx2 != -1) {
                    tempArray[i] = tempStr.substring(idx,idx2);
                    idx =idx2 +1;
                    i++;
                } else {
                    tempArray[i] = tempStr.substring(idx);
                    idx=length;
                }
                results = new String[i+1];
                int j = results.length;
                for(int m = 0; m< j; m++){
                    results[m] = tempArray[m];
                }
            }
        }catch(Exception ex){
            ex.printStackTrace();
         }

        return results;

    }

    public static String convertStringIntoLowerCase(String originalStr) {
        return NullTranslator.convertNullIntoString(originalStr,"").toLowerCase();
    }

    public static String convertStringIntoUpperCase(String originalStr) {
        return NullTranslator.convertNullIntoString(originalStr,"").toUpperCase();
    }
    public static String replaceCharacterWithCharacter(String originalStr,char oldChar,char newChar) {
        String tempStr = NullTranslator.convertNullIntoString(originalStr,"");
        return tempStr.replace(oldChar,newChar);
    }
    public static String replaceStringWithCharacter(String originalStr,String oldStr,char newChar) {
        String tempStr = NullTranslator.convertNullIntoString(originalStr,"");
        String renewedStr = "";
        int length = oldStr.length();
        int atPos=-1;
        while((atPos = tempStr.indexOf(oldStr))!=-1) {
            renewedStr += tempStr.substring(0,atPos)+newChar;
            tempStr=tempStr.substring(atPos+length);
        }
        renewedStr += tempStr;
        return(renewedStr);
    }
    public static String replaceStringWithString(String originalStr,String oldStr,String newStr) {
        String tempStr = NullTranslator.convertNullIntoString(originalStr,"");
        String renewedStr = "";
        int length = oldStr.length();
        int atPos=-1;
        while((atPos = tempStr.indexOf(oldStr))!=-1) {
            renewedStr += tempStr.substring(0,atPos)+newStr;
            tempStr=tempStr.substring(atPos+length);
        }
        renewedStr += tempStr;
        return(renewedStr);
    }
    public static String replaceStringWithString2(String originalStr,String oldStr,String newStr) {
      if(oldStr.equals("+")){
        replaceStringWithString2(originalStr,oldStr,newStr);
      }
      else originalStr.replaceAll(oldStr,newStr);
      return originalStr;
    }
    public static String replaceEnterchar(String originalStr,String oldStr,String newStr) {
        String tempStr = NullTranslator.convertNullIntoString(originalStr,"");
        String renewedStr = "";
        int length = oldStr.length();
        int atPos=-1;
        while((atPos = tempStr.indexOf(oldStr))!=-1) {
            renewedStr += tempStr.substring(0,atPos)+newStr;
            tempStr=tempStr.substring(atPos+length);
        }
        renewedStr += tempStr;
        return(renewedStr);
    }
    public static String RandomActionNo(int length){
      String password = "";
      char pw[] = {'0','1','2','3','4','5','6','7','8','9','a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z','A','B','C','D','E','F','G','H','I','J','K','L','M','N','O','P','Q','R','S','T','U','V','W','X','Y','Z'};
      for ( int i =0;i <length;i++){
        password += String.valueOf(pw[(int)(Math.random()*62f)]);
      }
      return password;
    }
    public static boolean IsEng(String mystr){
      String str = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
      for (int i=0;i<mystr.length();i++){
        if (str.indexOf(mystr.charAt(i))==-1) return false;
      }
      return true;
    }
    public static boolean IsNum(String mystr){
      String str = "0123456789";
      for (int i=0;i<mystr.length();i++){
        if (str.indexOf(mystr.charAt(i))==-1) return false;
      }
      return true;
    }
    public static boolean IsNumEng(String mystr){
      String str = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
      for (int i=0;i<mystr.length();i++){
        if (str.indexOf(mystr.charAt(i))==-1) return false;
      }
      return true;
    }
    
    /**
     * truncate a string to limited size, if it is null, return ""
     * @param str
     * @param iTruncSize
     * @return truncated string
     */
    public static String truncString(Object str, int iTruncSize)
    {
    	String string = NullTranslator.avoidNull(str).trim();
    	if(string.length()>iTruncSize)
    		string = string.substring(0, iTruncSize);
    	return string;
    }
}


