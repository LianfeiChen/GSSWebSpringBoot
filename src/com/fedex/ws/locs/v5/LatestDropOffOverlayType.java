
package com.fedex.ws.locs.v5;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for LatestDropOffOverlayType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="LatestDropOffOverlayType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="US_WEST_COAST"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "LatestDropOffOverlayType")
@XmlEnum
public enum LatestDropOffOverlayType {

    US_WEST_COAST;

    public String value() {
        return name();
    }

    public static LatestDropOffOverlayType fromValue(String v) {
        return valueOf(v);
    }

}
