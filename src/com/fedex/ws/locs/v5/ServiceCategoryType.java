
package com.fedex.ws.locs.v5;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ServiceCategoryType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ServiceCategoryType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="EXPRESS_FREIGHT"/>
 *     &lt;enumeration value="EXPRESS_PARCEL"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ServiceCategoryType")
@XmlEnum
public enum ServiceCategoryType {

    EXPRESS_FREIGHT,
    EXPRESS_PARCEL;

    public String value() {
        return name();
    }

    public static ServiceCategoryType fromValue(String v) {
        return valueOf(v);
    }

}
