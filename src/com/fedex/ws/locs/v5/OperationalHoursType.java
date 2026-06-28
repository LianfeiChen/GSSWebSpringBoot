
package com.fedex.ws.locs.v5;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for OperationalHoursType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="OperationalHoursType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="CLOSED_ALL_DAY"/>
 *     &lt;enumeration value="OPEN_ALL_DAY"/>
 *     &lt;enumeration value="OPEN_BY_HOURS"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "OperationalHoursType")
@XmlEnum
public enum OperationalHoursType {

    CLOSED_ALL_DAY,
    OPEN_ALL_DAY,
    OPEN_BY_HOURS;

    public String value() {
        return name();
    }

    public static OperationalHoursType fromValue(String v) {
        return valueOf(v);
    }

}
