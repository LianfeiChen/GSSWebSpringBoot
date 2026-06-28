package com.getac.gss.service.eshop;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class ShoppingCart
{

	//items in the cart
    protected List<Map<String,Object>> items;
    //total item count
    private int numberOfItems;
    
//    private double total;
    //key column field name in items[], items[iPtr].get(keyId) identify the item
    protected String keyId;
    //flag to identify if this cart can add by Part by SN (one by one) or by PN,Qty
    protected boolean isOneByOne=true;
    // items[iPtr].get(QTY_KEY) means the qty of the item
    final String QTY_KEY="QTY";

    /**
     * constructor of Shopping cart with 0 item in the cart
     * @param keyId : 
     * @param isOneByOne
     */
    public ShoppingCart(String keyId, boolean isOneByOne) {
    	this(keyId,null,isOneByOne);
    }
    /**
     * constructor of Shopping Cart
     * @param keyId
     * @param jsonItems : item list using json format 
     * @param isOneByOne
     */
    public ShoppingCart(String keyId, String jsonItems, boolean isOneByOne)
    {
		this.keyId = keyId;
		this.isOneByOne = isOneByOne;
		if(null!=jsonItems){
			
    		items = fromJSONString(jsonItems);
    		getNumberOfItems();
    	}
    	else
    	{
    		items = new ArrayList<Map<String,Object>>();
    		numberOfItems = 0;
//            total = 0;
    	}
    }

    /**
     * convert json string to list data
     * @param jsonItems
     * @return item list
     */
    private List<Map<String,Object>> fromJSONString(String jsonItems){
    	if(jsonItems.isEmpty())
			jsonItems = "[]";
    	JSONArray jsonArray = new JSONArray( jsonItems);
    	List<Map<String,Object>> list = new ArrayList<Map<String,Object>>();
    	if(jsonArray!=null && !jsonArray.isEmpty()){
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject child=jsonArray.getJSONObject(i);
                if(child!=null ){
                	Map<String,Object> map = new HashMap<String,Object> (); 
                    for(Object key:child.keySet())
                    {
                    	map.put(key.toString(), child.get(key.toString()));
                    }
                    list.add(map);
                }
            }
        }
    	return list;    	
    }
    
    /**
     * convert items in current cart  to  json string
     * @return
     */
    public String toJSONString()
    {
        JSONArray json_arr=new JSONArray();
        for (Map<String, Object> map : items) {
            JSONObject json_obj=new JSONObject();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                try {
                    json_obj.put(key,value);
                } catch (JSONException e) {
                    e.printStackTrace();
                }                           
            }
            
            json_arr.put(json_obj);
        }
        return json_arr.toString();
    }
    
    /**
     * Adds a <code>Map<String,Object></code> to the <code>ShoppingCart</code>'s
     * <code>items</code> list.
     * if isOneByOne = false, then If item of the specified <code>product</code>
     * already exists in shopping cart list, the quantity of that item is
     * incremented and return true
     * if isOneByOne=true, and the product already exists in the cart list, it return false
     *
     * @param product the <code>Map<String,Object></code> that defines the type of shopping cart item
     * @see Map<String,Object>
     */
    public synchronized boolean addItem(Map<String,Object> product) {
        boolean newItem = true;
        for (Map<String,Object> scItem : items) {
            if (scItem.get(keyId).equals(product.get(keyId))) {
                newItem = false;
                //increase qty
                if(!isOneByOne){
	                int qty = ((Number)scItem.get(QTY_KEY)).intValue();
	                qty ++;
	                scItem.put(QTY_KEY, qty);
                }
                else 
                	return false;
                break;
            }
        }

        if (newItem) {
            items.add(product);
        }
        return true;
    }

    /**
     * remove an item if it exists
     * @param keyVal
     */
    public void removeItem(Object keyVal)
    {
		for(int index=0;index<items.size();index++)
		{
			Map<String,Object> scItem = items.get(index);
    		if (null!=scItem.get(keyId) && scItem.get(keyId).equals(keyVal))
    		{
    			items.remove(index);
    			return;
    		}
    	}
    }

    /**
     * Updates the <code>Map<String,Object></code> of the specified
     * <code>product</code> to the specified quantity. If '<code>0</code>'
     * is the given quantity, the <code>Map<String,Object></code> is removed
     * from the <code>ShoppingCart</code>'s <code>items</code> list.
     *
     * @param product the <code>Map<String,Object></code> that defines the type of shopping cart item
     * @param quantity the number which the <code>Map<String,Object></code> is updated to
     * @see Map<String,Object>
     */
//    public synchronized void update(Map<String,Object> product, String quantity) {
//
//        short qty = -1;
//
//        // cast quantity as short
//        qty = Short.parseShort(quantity);
//
//        if (qty >= 0) {
//
//            Map<String,Object> item = null;
//
//            for (Map<String,Object> scItem : items) {
//
//                if (scItem.getProduct().getId() == product.getId()) {
//
//                    if (qty != 0) {
//                        // set item quantity to new value
//                        scItem.setQuantity(qty);
//                    } else {
//                        // if quantity equals 0, save item and break
//                        item = scItem;
//                        break;
//                    }
//                }
//            }
//
//            if (item != null) {
//                // remove from cart
//                items.remove(item);
//            }
//        }
//    }

    /**
     * Returns the list of <code>Map<String,Object>s</code>.
     *
     * @return the <code>items</code> list
     * @see Map<String,Object>
     */
    public synchronized List<Map<String,Object>> getItems() {

        return items;
    }

    /**
     * Returns the sum of quantities for all items maintained in shopping cart
     * <code>items</code> list.
     *
     * @return the number of items in shopping cart
     * @see Map<String,Object>
     */
    public synchronized int getNumberOfItems() {
    	numberOfItems = items.size();
    	return numberOfItems;
//
//        numberOfItems = 0;
//
//        for (Map<String,Object> scItem : items) {
//        	int qty = ((Number)scItem.get(QTY_KEY)).intValue();
//            numberOfItems += qty;
//        }
//
//        return numberOfItems;
    }

    /**
     * Returns the sum of the product price multiplied by the quantity for all
     * items in shopping cart list. This is the total cost excluding the surcharge.
     *
     * @return the cost of all items times their quantities
     * @see Map<String,Object>
     */
//    public synchronized double getSubtotal() {
//
//        double amount = 0;
//
//        for (Map<String,Object> scItem : items) {
//
//            amount += (scItem.getQuantity() * scItem.getPrice().doubleValue());
//        }
//
//        return amount;
//    }

    /**
     * Calculates the total cost of the order. This method adds the subtotal to
     * the designated surcharge and sets the <code>total</code> instance variable
     * with the result.
     *
     * @param surcharge the designated surcharge for all orders
     * @see Map<String,Object>
     */
//    public synchronized void calculateTotal(String surcharge) {
//
//        double amount = 0;
//
//        // cast surcharge as double
//        double s = Double.parseDouble(surcharge);
//
//        amount = this.getSubtotal();
//        amount += s;
//
//        total = amount;
//    }

    /**
     * Returns the total cost of the order for the given
     * <code>ShoppingCart</code> instance.
     *
     * @return the cost of all items times their quantities plus surcharge
     */
//    public synchronized double getTotal() {
//
//        return total;
//    }
//
    
    /**
     * Empties the shopping cart. All items are removed from the shopping cart
     * <code>items</code> list, <code>numberOfItems</code> and
     * <code>total</code> are reset to '<code>0</code>'.
     *
     * @see Map<String,Object>
     */
    public synchronized void clear() {
        items.clear();
        numberOfItems = 0;
//        total = 0;
    }

}
