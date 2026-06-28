
package com.fedex.ws.locs.v5;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for SupportedRedirectToHoldServiceType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="SupportedRedirectToHoldServiceType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="FEDEX_EXPRESS"/>
 *     &lt;enumeration value="FEDEX_GROUND"/>
 *     &lt;enumeration value="FEDEX_GROUND_HOME_DELIVERY"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "SupportedRedirectToHoldServiceType")
@XmlEnum
public enum SupportedRedirectToHoldServiceType {

    FEDEX_EXPRESS,
    FEDEX_GROUND,
    FEDEX_GROUND_HOME_DELIVERY;

    public String value() {
        return name();
    }

    public static SupportedRedirectToHoldServiceType fromValue(String v) {
        return valueOf(v);
    }

}
