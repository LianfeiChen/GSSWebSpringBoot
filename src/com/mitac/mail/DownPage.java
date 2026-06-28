package com.mitac.mail;

public class DownPage {
  private java.net.URL url;
  private String encoding="UTF-8";

  public void setEncoding(String encoding)
{
  this.encoding = encoding;
}
public String getEncoding()
{
  return encoding;
}


  public DownPage() {
  }
  public void setUrl(java.net.URL url) {
    this.url = url;
  }
  public void setUrl(String url) {
  try{
    this.url =new java.net.URL(url);
    }catch(Exception fdsfsd){}
  }
  public java.net.URL getUrl() {
    return url;
  }
  public String download() {
        String str1="";
        String str2="";
        try{
             java.io.BufferedReader reader=new java.io.BufferedReader(new java.io.InputStreamReader(url.openStream(),this.encoding));


              str1=reader.readLine();
              while(str1!=null)
                {

                  str2+=str1+"\n";
                  str1=reader.readLine();

                }
            }catch(Exception dfd){str2=dfd.toString();}
            return str2;

  }
  public String downloadWithoutEncoding(){
  String content = download();
  if (content.toLowerCase().indexOf("=big5") > 0) {
    this.encoding="BIG5";
    content = download();
  }
  else if (content.toLowerCase().indexOf("=utf-8") > 0) {
    this.encoding = "UTF-8";
    content = download();
  }
  else {
    this.encoding = "GBK";
    content = download();
  }
  return content;
}


}