
package com.fedex.ws.cnty.v5;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ExpressRegionCode.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="ExpressRegionCode">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="APAC"/>
 *     &lt;enumeration value="CA"/>
 *     &lt;enumeration value="EMEA"/>
 *     &lt;enumeration value="LAC"/>
 *     &lt;enumeration value="US"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "ExpressRegionCode")
@XmlEnum
public enum ExpressRegionCode {

    APAC,
    CA,
    EMEA,
    LAC,
    US;

    public String value() {
        return name();
    }

    public static ExpressRegionCode fromValue(String v) {
        return valueOf(v);
    }

}
