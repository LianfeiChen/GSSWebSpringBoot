
package com.dhl.da.elpprocess;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TypePayerAddressSegement complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TypePayerAddressSegement">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;attribute name="Zip" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_Zip" />
 *       &lt;attribute name="StrNo" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_StrNo" />
 *       &lt;attribute name="StrNm" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_StrNm" />
 *       &lt;attribute name="SCBldNm" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_SCBldNm" />
 *       &lt;attribute name="CustNm" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_CustNm" />
 *       &lt;attribute name="CtyNm" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_CtyNm" />
 *       &lt;attribute name="CtryCd" type="{http://www.dhl.com/DA/ElpProcess}TypeCode2" />
 *       &lt;attribute name="CtryDivNm" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_CtryDivNm" />
 *       &lt;attribute name="CntNm" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_CntNm" />
 *       &lt;attribute name="Ref" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_Ref" />
 *       &lt;attribute name="AccNo" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_AccNo" />
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TypePayerAddressSegement")
public class TypePayerAddressSegement {

    @XmlAttribute(name = "Zip")
    protected String zip;
    @XmlAttribute(name = "StrNo")
    protected String strNo;
    @XmlAttribute(name = "StrNm")
    protected String strNm;
    @XmlAttribute(name = "SCBldNm")
    protected String scBldNm;
    @XmlAttribute(name = "CustNm")
    protected String custNm;
    @XmlAttribute(name = "CtyNm")
    protected String ctyNm;
    @XmlAttribute(name = "CtryCd")
    protected String ctryCd;
    @XmlAttribute(name = "CtryDivNm")
    protected String ctryDivNm;
    @XmlAttribute(name = "CntNm")
    protected String cntNm;
    @XmlAttribute(name = "Ref")
    protected String ref;
    @XmlAttribute(name = "AccNo")
    protected String accNo;

    /**
     * Gets the value of the zip property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getZip() {
        return zip;
    }

    /**
     * Sets the value of the zip property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setZip(String value) {
        this.zip = value;
    }

    /**
     * Gets the value of the strNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStrNo() {
        return strNo;
    }

    /**
     * Sets the value of the strNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStrNo(String value) {
        this.strNo = value;
    }

    /**
     * Gets the value of the strNm property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStrNm() {
        return strNm;
    }

    /**
     * Sets the value of the strNm property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStrNm(String value) {
        this.strNm = value;
    }

    /**
     * Gets the value of the scBldNm property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSCBldNm() {
        return scBldNm;
    }

    /**
     * Sets the value of the scBldNm property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSCBldNm(String value) {
        this.scBldNm = value;
    }

    /**
     * Gets the value of the custNm property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustNm() {
        return custNm;
    }

    /**
     * Sets the value of the custNm property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustNm(String value) {
        this.custNm = value;
    }

    /**
     * Gets the value of the ctyNm property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCtyNm() {
        return ctyNm;
    }

    /**
     * Sets the value of the ctyNm property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCtyNm(String value) {
        this.ctyNm = value;
    }

    /**
     * Gets the value of the ctryCd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCtryCd() {
        return ctryCd;
    }

    /**
     * Sets the value of the ctryCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCtryCd(String value) {
        this.ctryCd = value;
    }

    /**
     * Gets the value of the ctryDivNm property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCtryDivNm() {
        return ctryDivNm;
    }

    /**
     * Sets the value of the ctryDivNm property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCtryDivNm(String value) {
        this.ctryDivNm = value;
    }

    /**
     * Gets the value of the cntNm property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCntNm() {
        return cntNm;
    }

    /**
     * Sets the value of the cntNm property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCntNm(String value) {
        this.cntNm = value;
    }

    /**
     * Gets the value of the ref property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRef() {
        return ref;
    }

    /**
     * Sets the value of the ref property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRef(String value) {
        this.ref = value;
    }

    /**
     * Gets the value of the accNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccNo() {
        return accNo;
    }

    /**
     * Sets the value of the accNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccNo(String value) {
        this.accNo = value;
    }

}
