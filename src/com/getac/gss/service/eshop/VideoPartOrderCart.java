package com.getac.gss.service.eshop;

import java.util.List;
import java.util.Map;

import com.mitac.utils.JavaLangUtil;
import org.apache.commons.lang3.StringUtils;

import static com.mitac.utils.NullTranslator.avoidNull;

public class VideoPartOrderCart extends ShoppingCart{

    private String errorMessage="";
//    private String supplySiteId=null;

    public VideoPartOrderCart(String keyId,String jsonItems){
        super(keyId,jsonItems,true);
    }

    // check if supply site is already set, if is, can't set it again
    public boolean setSupplySite(String newSupplySiteId){
        String oldSupplySiteId = getSupplySiteId();
        return null == oldSupplySiteId || StringUtils.equals( newSupplySiteId, oldSupplySiteId);
    }
    public String getSupplySiteId(){
//        return this.supplySiteId;
        if(items.size()<=0)
            return null;
        else
            return avoidNull(items.get(0).get("TPM_ORG_ID"));
    }
    /**
     * add item
     */
    public synchronized boolean addItem(Map<String,Object> product)
    {
        String currentPn = avoidNull(product.get("PN"),"");
        if(items.size()==0){
            items.add(product);
        }else{
            int flag = 0;
            for (Map<String, Object> item : items) {
                String pn = avoidNull(item.get("PN"), "");
                flag++;
                if (currentPn.equals(pn)) {
                    Integer oldQty = JavaLangUtil.parseInt(avoidNull(item.get("QTY")));
                    if(null==oldQty) oldQty = 0;
                    Integer toAddQty = JavaLangUtil.parseInt(avoidNull(product.get("QTY")));
                    if(null==toAddQty) toAddQty = 0;
                    item.put("QTY", oldQty +toAddQty);
                    // errorMessage = "The selected parts have been added.";
                    return true;
                }
            }
            if(flag==items.size()){
                items.add(product);
            }
        }
        return true;
    }

    /**
     * modify items
     * @param pn
     * @param Qty
     * @return
     */
    public synchronized boolean modifyItem(String pn,int Qty)
    {
        List <Map<String,Object>> item = this.getItems();
        for(int x=0;x<item.size();x++){
            if(pn.equals(avoidNull(item.get(x).get("PN")))){
                if(Qty==0){
                    item.remove(item.get(x));
//                    if(item.size() == 0 ) // reset supply site
//                        this.supplySiteId = null;
                    errorMessage = "delete this("+pn+") vedio part successful.";
                    return true;
                }else{
                    errorMessage = "modify this("+pn+") vedio part successful.";
                    item.get(x).put("QTY", Qty);
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * get error message if exists
     * @return error message
     */
    public String getErrorMessage()
    {
        return errorMessage;
    }

    /**
     * get cart size
     * @return
     */
    public synchronized int getCartSize() {
        return super.items.size();
    }

    public synchronized List<Map<String,Object>> getItems(){
        return super.items;
    }

}
