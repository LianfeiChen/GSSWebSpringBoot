
package com.fedex.ws.locs.v5;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for LocationAccessibilityType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="LocationAccessibilityType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="INSIDE"/>
 *     &lt;enumeration value="OUTSIDE"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "LocationAccessibilityType")
@XmlEnum
public enum LocationAccessibilityType {

    INSIDE,
    OUTSIDE;

    public String value() {
        return name();
    }

    public static LocationAccessibilityType fromValue(String v) {
        return valueOf(v);
    }

}
