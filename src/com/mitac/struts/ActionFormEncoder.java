

package com.mitac.struts;

import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.struts.action.ActionForm;

import com.mitac.utils.NullTranslator;
/**
 *
 * Encode and Decode currrent Action Formlets value
 *
 */
public class ActionFormEncoder
{
	private String ITEM_SPLITTER = "\t";

	public ActionFormEncoder()
	{
	}
	public String getSplitter()
	{
		return ITEM_SPLITTER;
	}
	public void setSplitter(String splitter)
	{
		ITEM_SPLITTER= splitter;
	}

	/**
	 * encode actionform data and store it into encoder, encoded string format: item=xxxx\titem=xxx...
	 * 
	 * @param form action form
	 * @param encoderFieldName
	 *            : the field name in the actionform, which doesn't need to be encoded.
	 * @return encode string
	 */
	public String encodeActionForm(ActionForm form, String encoderFieldName)
	{
		Class<? extends ActionForm> clazz = form.getClass();
		Method[] methods = clazz.getMethods();
		StringBuilder sb = new StringBuilder();
		// iterate the methods of (get or is)
		for (Method method : methods)
		{
			String methodName = method.getName();
			String propertyName = null;
			Class<?> returnType = method.getReturnType();

			if (methodName.startsWith("get"))
			{
				propertyName = StringUtils.uncapitalize(methodName.substring(3));
			}
			else if (methodName.startsWith("is"))
			{
				propertyName = StringUtils.uncapitalize(methodName.substring(2));
			}

			int paramCount = method.getParameterTypes().length;
			if(returnType.isArray())//process array
				returnType = returnType.getComponentType();
			// only process String, primitive or its wrapper classes
			if (null != propertyName && !encoderFieldName.equalsIgnoreCase(propertyName) &&
				(returnType.isPrimitive() || returnType.getName().equals("java.lang.String")
				||  isPrimitiveOrWrapper(returnType)) && paramCount == 0)
			{
				try
				{
					Object retVal = method.invoke(form);
					if(null!=retVal)
					{
						if(retVal.getClass().isArray())
						{
							//iterate array
							for(int iPtr=0;iPtr<Array.getLength(retVal);iPtr++)
							{
								Object item=Array.get(retVal, iPtr);
								if ( item instanceof String)
									item = StringEscapeUtils.escapeHtml4(item.toString());
								sb.append(propertyName + "=" + item + ITEM_SPLITTER);
							}
						}
						else
						{
							if ( retVal instanceof String)
								retVal = StringEscapeUtils.escapeHtml4(retVal.toString());
							sb.append(propertyName + "=" + retVal + ITEM_SPLITTER);
						}
						
					}
				}
				catch (IllegalArgumentException | IllegalAccessException | InvocationTargetException e)
				{
					e.printStackTrace();
				}
            }
		}
		return sb.toString();
	}


	/**
	 * reset formlets with an ActionForm, only reset primitive type or String
	 * @param form action form
	 */
	@SuppressWarnings("unused")
    public void resetFormlets(ActionForm form)
	{
		Class<? extends ActionForm> clazz = form.getClass();
		Method[] methods = clazz.getMethods();
		// iterate the methods of (set)
		for (Method method : methods)
		{
			String methodName = method.getName();
			String propertyName = null;
			Class<?> returnType = method.getReturnType();

			if (methodName.startsWith("set"))
			{
				propertyName = methodName.substring(3);
			}
			int paramCount = method.getParameterTypes().length;
			
			// only process String, primitive or its wrapper classes
			if (null != propertyName && returnType.equals(Void.TYPE) && paramCount == 1)
			{
				Class<?> paramType = method.getParameterTypes()[0];
				try
				{
					if (paramType.equals(Short.TYPE)||paramType.equals(Short.class))
					{
						method.invoke(form, (short)0);
					}
					else if (paramType.equals(Byte.TYPE)||paramType.equals(Byte.class))
					{
						method.invoke(form, (byte)0);
					}
					else if (paramType.equals(Integer.TYPE)||paramType.equals(Integer.class))
					{
						method.invoke(form, 0);
					}
					else if (paramType.equals(Double.TYPE)||paramType.equals(Double.class))
					{
						method.invoke(form, 0.0);
					}
					else if (paramType.equals(Float.TYPE)||paramType.equals(Float.class))
					{
						method.invoke(form, (float)0.0);
					}
					else if (paramType.equals(String.class))
					{
						method.invoke(form, "");
					}
				}
				catch (Exception e)
				{
					e.printStackTrace();
				}
			}
		}
	}	
	/**
	 * search method by its name
	 * 
	 * @param clazz class
	 * @param methodName method name
	 * @return method if found, else return null
	 */
	private Method searchMethod(Class<?> clazz, String methodName)
	{
		Method[] methods = clazz.getMethods();
		// iterate the methods of (get or is)
		for (Method method : methods)
		{
			if (method.getName().equals(methodName))
				return method;

		}
		return null;
	}

	
	/**
	 * decode the encoded actionform and put its value back
	 * 
	 * @param form: Action Form
	 * @param code: code
	 * @param overwriteNonEmpty: if true, it will encode everything, and overwrite it. 
	 * 			if false, if the form variable already has value, then ignore encode
	 */
	public void decodeActionForm(ActionForm form, String code, boolean overwriteNonEmpty)
	{
		Class<? extends ActionForm> clazz = form.getClass();
		if (null == code)
			return;
		String[] items = code.split(ITEM_SPLITTER);
		//adjust items for arrays
		Map<String, Object> formItems = new HashMap<>();
		for(String item:items)
		{
			
			int iValPtr = item.indexOf("=");
			if (iValPtr <= 0)
				continue;// ignore invalid item
			String key = item.substring(0, iValPtr);
			Object itemVal = formItems.get(key);
			String val = item.substring(iValPtr + 1);// skip =
			val = StringEscapeUtils.unescapeHtml4(val);
			
			if(null==itemVal)//this item doesn't exist in map
				formItems.put(key,val);
			else
			{
				if(itemVal instanceof List)
				{
					@SuppressWarnings("unchecked")
					List<Object> list = ((List<Object>)itemVal);
					list.add(val);
				}
				else
				{
					List<Object> list = new ArrayList<>();
					list.add(itemVal);
					list.add(val);
					formItems.put(key,list);
				}
			}
		}
		

		// iterate the methods of (get or is)
		for (Entry<String,Object> item : formItems.entrySet())
		{
			 
			String methodName = "set" + StringUtils.capitalize(item.getKey());

			Method setMethod = searchMethod(clazz, methodName);
			if (null == setMethod)
				continue;// ignore invalid method
			methodName =  "get" + StringUtils.capitalize(item.getKey());
			Method getMethod = searchMethod(clazz, methodName);
			if(null==getMethod)
			{
				methodName =  "is" + StringUtils.capitalize(item.getKey());
				getMethod = searchMethod(clazz, methodName);
			}
			
			
			Class<?>[] paramTypes = setMethod.getParameterTypes();
			if (paramTypes.length == 1)
			{
				try
				{
					Object oldItemVal = null;//"";//current action form item value
					//non empty
					if(!overwriteNonEmpty)
					{
						int paramCount = getMethod.getParameterTypes().length;
						Class<?> returnType = getMethod.getReturnType();
						if(returnType.isArray())
							returnType = returnType.getComponentType();
						// only process String, primitive or its wrapper classes
						if ((returnType.isPrimitive() || returnType.getName().equals("java.lang.String")
							||  isPrimitiveOrWrapper(returnType)) && paramCount == 0)
						{
                            oldItemVal = getMethod.invoke(form);// NullTranslator.avoidNull(oRetVal);
						}
					}
					Object val = item.getValue();
					if(oldItemVal==null && val!=null){
						
						String strVal = NullTranslator.avoidNull(val);
						strVal = StringEscapeUtils.unescapeHtml4(strVal);
						if(paramTypes[0].isArray())
						{
							if(val instanceof List )
							{
								//convert list to array
								@SuppressWarnings("rawtypes")
								List listVal = (List)val;
	//							Object [] aItem=listVal.toArray();
								Object aParam = Array.newInstance(listVal.get(0).getClass(), listVal.size());
								for(int iPtr=0;iPtr<listVal.size();iPtr++)
									Array.set(aParam, iPtr, listVal.get(iPtr));
								setMethod.invoke(form, new Object[]{aParam});
							}
							else if(null!=val)
							{
								Class<?> valType = val.getClass();
								if (valType.isPrimitive() || valType.getName().equals("java.lang.String")
												||  isPrimitiveOrWrapper(valType))
								{
									//1 item array
									Object aParam = Array.newInstance(valType, 1);
									Array.set(aParam, 0, val);
									setMethod.invoke(form, new Object[]{aParam});
								}
							}
						}
						else if (paramTypes[0].getName().equals(int.class.getName()))
						{
							setMethod.invoke(form, Integer.parseInt(strVal));
						}
						else if (paramTypes[0].getName().equals(Integer.class.getName()))
						{
							setMethod.invoke(form, new Integer(strVal));
						}
						else if (paramTypes[0].getName().equals(double.class.getName()))
						{
							setMethod.invoke(form, Double.parseDouble(strVal));
						}
						else if (paramTypes[0].getName().equals(Double.class.getName()))
						{
							setMethod.invoke(form, new Double(strVal));
						}
						else if (paramTypes[0].getName().equals(String.class.getName()))
						{
							setMethod.invoke(form, val);
						}
					}
				}
				catch (IllegalArgumentException | IllegalAccessException | InvocationTargetException e)
				{
					e.printStackTrace();
				}
            }
		}
	}
	
	private static boolean isPrimitiveOrWrapper(Class<?> type) {
        if (type == null) {
            return false;
        }
        boolean isPrimitiveWrapper = primitiveWrapperMap.values().contains(type);
        return type.isPrimitive() || isPrimitiveWrapper;
    }
    private static final Map<Class<?>, Class<?>> primitiveWrapperMap = new HashMap<Class<?>, Class<?>>();
    static {
         primitiveWrapperMap.put(Boolean.TYPE, Boolean.class);
         primitiveWrapperMap.put(Byte.TYPE, Byte.class);
         primitiveWrapperMap.put(Character.TYPE, Character.class);
         primitiveWrapperMap.put(Short.TYPE, Short.class);
         primitiveWrapperMap.put(Integer.TYPE, Integer.class);
         primitiveWrapperMap.put(Long.TYPE, Long.class);
         primitiveWrapperMap.put(Double.TYPE, Double.class);
         primitiveWrapperMap.put(Float.TYPE, Float.class);
         primitiveWrapperMap.put(Void.TYPE, Void.TYPE);
    }

    /**
     * copy properties from one object to another, if both objects have same property, it can copy property to another
     * normally it is used to convert data from ActionForm to VO or vice versa
     *
     * @param objFrom from object
     * @param objTo to object
     */
    public void copyProperties(Object objFrom, Object objTo)
    {
        // Assert.notNull(objFrom," objFrom should NOT be null");
        // Assert.notNull(objTo,  "objTo should NOT be null");
        Class<?> fromClazz = objFrom.getClass();
        Class<?> toClazz = objTo.getClass();

        Method[] methods = toClazz.getMethods();
        // iterate the methods of (set)
        for (Method setMethod : methods)
        {
            String setMethodName = setMethod.getName();
            // check methodName starts with "set" and only one parameter
            if (setMethodName.startsWith("set") && setMethod.getParameterTypes().length == 1)
            {
                // convert methodName to get or is
                String getMethodName = "get" + setMethodName.substring(3);
                Method getMethod = searchMethod(fromClazz, getMethodName);
                if (getMethod == null)
                {
                    getMethodName = "is" + setMethodName.substring(3);
                    getMethod = searchMethod(fromClazz, getMethodName);
                }
                if (null != getMethod && getMethod.getParameterTypes().length == 0)
                {
                    // check parameter
                    if (getMethod.getReturnType() == setMethod.getParameterTypes()[0])
                    {
                        Object val;
                        try
                        {
                            val = getMethod.invoke(objFrom);
                            setMethod.invoke(objTo, val);
                        }
                        catch (IllegalArgumentException | IllegalAccessException | InvocationTargetException e)
                        {
                            e.printStackTrace();
                        }

                    }
                }
            }
        }

    }
}
