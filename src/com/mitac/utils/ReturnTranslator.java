package com.mitac.utils;

import java.util.*;
/**
 * Title:        A design pattern for j2ee application
 * Description:
 * Copyright:    Copyright (c) 2002
 * Company:      MiTAC Research (Shanghai) LTD.
 * @author jeff.du
 * @version 1.0
 */

public class ReturnTranslator {

    public ReturnTranslator() {

    }
    /**
     * 去掉奇�\uFFFD�的�\uFFFD
     * 如果在表单里有textarea输入�\uFFFD篇的东西，�\uFFFD�不是一行�\uFFFD�这种情况如何处理呢
     * 在读出表单，写入数据库后程序会自动记录换行的字符并放入到数据库中，但读出来显示时回车换行却被忽略了�\uFFFD\uFFFD
     * 这里定义了addBr方法对读出的数据字符串采用了�\uFFFD<br>置换/n的方式�\uFFFD�奇怪的是置换完成以后字符串虽然能够换行了，却每行多了一些�\uFFFD�：”分隔符号，�\uFFFD以又定义了RemoveComment()方法将�\uFFFD�：”处理掉。�\uFFFD\uFFFD
     */

    public  static String removeComment(String Content){
        String makeContent=new String();
        StringTokenizer strToken=new StringTokenizer(Content,"\n");
        String tempToken=null;

        while(strToken.hasMoreTokens()){
            tempToken=strToken.nextToken();
            if(tempToken.indexOf(":")!=0)
                makeContent=makeContent+tempToken+"\n";
        }

        return makeContent;
    }

    //�\uFFFD/n转换成为回车<br>
    public  static String addBreak(String Content){
        String makeContent=new String();
        StringTokenizer strToken=new StringTokenizer(Content,"\n");
        int flag=0;
        while(strToken.hasMoreTokens()){
            if(flag==0){
                makeContent=makeContent+strToken.nextToken();
            }else{
                makeContent=makeContent+"<br>"+strToken.nextToken();
            }
            flag=flag+1;
        }
        return makeContent;
    }
}
