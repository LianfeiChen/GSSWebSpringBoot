
package com.dhl.da.elpprocess;

import java.math.BigDecimal;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TypeCommand complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TypeCommand">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;attribute name="Name" use="required" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_Name" />
 *       &lt;attribute name="DirectRelease" type="{http://www.dhl.com/DA/ElpProcess}TypeFlag" />
 *       &lt;attribute name="NextBusinessDay" type="{http://www.dhl.com/DA/ElpProcess}TypeFlag" />
 *       &lt;attribute name="CompletePreviousLeg" type="{http://www.dhl.com/DA/ElpProcess}TypeFlag" />
 *       &lt;attribute name="IncludePaperwork" type="{http://www.dhl.com/DA/ElpProcess}TypeFlag" />
 *       &lt;attribute name="CalendarNoOfDays" type="{http://www.w3.org/2001/XMLSchema}decimal" />
 *       &lt;attribute name="CallMethod" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_CallMethod" />
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TypeCommand")
public class TypeCommand {

    @XmlAttribute(name = "Name", required = true)
    protected String name;
    @XmlAttribute(name = "DirectRelease")
    protected String directRelease;
    @XmlAttribute(name = "NextBusinessDay")
    protected String nextBusinessDay;
    @XmlAttribute(name = "CompletePreviousLeg")
    protected String completePreviousLeg;
    @XmlAttribute(name = "IncludePaperwork")
    protected String includePaperwork;
    @XmlAttribute(name = "CalendarNoOfDays")
    protected BigDecimal calendarNoOfDays;
    @XmlAttribute(name = "CallMethod")
    protected String callMethod;

    /**
     * Gets the value of the name property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the value of the name property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setName(String value) {
        this.name = value;
    }

    /**
     * Gets the value of the directRelease property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDirectRelease() {
        return directRelease;
    }

    /**
     * Sets the value of the directRelease property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDirectRelease(String value) {
        this.directRelease = value;
    }

    /**
     * Gets the value of the nextBusinessDay property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNextBusinessDay() {
        return nextBusinessDay;
    }

    /**
     * Sets the value of the nextBusinessDay property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNextBusinessDay(String value) {
        this.nextBusinessDay = value;
    }

    /**
     * Gets the value of the completePreviousLeg property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCompletePreviousLeg() {
        return completePreviousLeg;
    }

    /**
     * Sets the value of the completePreviousLeg property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCompletePreviousLeg(String value) {
        this.completePreviousLeg = value;
    }

    /**
     * Gets the value of the includePaperwork property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIncludePaperwork() {
        return includePaperwork;
    }

    /**
     * Sets the value of the includePaperwork property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIncludePaperwork(String value) {
        this.includePaperwork = value;
    }

    /**
     * Gets the value of the calendarNoOfDays property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCalendarNoOfDays() {
        return calendarNoOfDays;
    }

    /**
     * Sets the value of the calendarNoOfDays property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCalendarNoOfDays(BigDecimal value) {
        this.calendarNoOfDays = value;
    }

    /**
     * Gets the value of the callMethod property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCallMethod() {
        return callMethod;
    }

    /**
     * Sets the value of the callMethod property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCallMethod(String value) {
        this.callMethod = value;
    }

}
