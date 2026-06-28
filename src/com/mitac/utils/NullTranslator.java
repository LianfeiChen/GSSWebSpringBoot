package com.mitac.utils;

/**
 * Title:        NullTranslator
 * Description:  Translate object while null into object
 * Copyright:    Copyright (c) 2002
 * Company:      MiTAC Research (Shanghai) LTD.
 * @author jeff.du
 * @version 1.0
 */

public class NullTranslator {

    private NullTranslator() {
    }
    public static String avoidNull(String para) {
      if(para==null) return "";
      return para;
    }
    public static String avoidNull(Object para,String ss) {
      if(para==null) return ss;
      return para.toString();
    }
    public static String avoidNull(Object para) {
      if(para==null) return "";
      return  para.toString();
    }

    public static String convertNullIntoString(Object obj, String replacer) {
        if (obj == null) {
            if (replacer == null) {
                return "";
            } else {
                return replacer;
            }
        } else {
            return obj.toString();
        }
    }
    public static Object convertNullIntoObject(Object obj, Object replacer) {
        if (obj == null) {
            if (replacer == null) {
                return "";
            } else {
                return replacer;
            }
        } else {
            return obj;
        }
    }

    /**
     * if obj is null or obj is an empty String, return true, else return false
     * @param obj
     * @return if obj is null or obj is an empty String, return true, else return false
     */
    public static boolean isNullEmpty(Object obj) {
        return obj==null || obj.toString().isEmpty();
    }
    /**
     * check if obj is neither null nor empty string
     * @param obj
     * @return if obj is neither null nor empty string return true, else false
     */
    public static boolean isNotEmpty(Object obj) {
        return !isNullEmpty(obj);
    }

}
