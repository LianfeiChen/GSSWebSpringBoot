
package com.fedex.ws.locs.v5;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for MultipleMatchesActionType.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <p>
 * <pre>
 * &lt;simpleType name="MultipleMatchesActionType">
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     &lt;enumeration value="RETURN_ALL"/>
 *     &lt;enumeration value="RETURN_ERROR"/>
 *     &lt;enumeration value="RETURN_FIRST"/>
 *   &lt;/restriction>
 * &lt;/simpleType>
 * </pre>
 * 
 */
@XmlType(name = "MultipleMatchesActionType")
@XmlEnum
public enum MultipleMatchesActionType {

    RETURN_ALL,
    RETURN_ERROR,
    RETURN_FIRST;

    public String value() {
        return name();
    }

    public static MultipleMatchesActionType fromValue(String v) {
        return valueOf(v);
    }

}
