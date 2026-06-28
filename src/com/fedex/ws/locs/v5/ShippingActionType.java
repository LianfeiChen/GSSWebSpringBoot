
package com.fedex.ws.locs.v5;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ShippingActionType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ShippingActionType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="DELIVERIES"/>
 *     &lt;enumeration value="PICKUPS"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ShippingActionType")
@XmlEnum
public enum ShippingActionType {

    DELIVERIES,
    PICKUPS;

    public String value() {
        return name();
    }

    public static ShippingActionType fromValue(String v) {
        return valueOf(v);
    }

}
