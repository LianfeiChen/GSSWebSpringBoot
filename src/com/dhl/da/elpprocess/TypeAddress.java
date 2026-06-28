
package com.dhl.da.elpprocess;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TypeAddress complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TypeAddress">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CommunicationDevice" type="{http://www.dhl.com/DA/ElpProcess}TypeCommunicationDevice" maxOccurs="unbounded" minOccurs="0" form="qualified"/>
 *       &lt;/sequence>
 *       &lt;attribute name="Id" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_Id" />
 *       &lt;attribute name="AddrBookMatchCode" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_AddrBookMatchCode" />
 *       &lt;attribute name="Zip" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_Zip2" />
 *       &lt;attribute name="StrNo" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_StrNo2" />
 *       &lt;attribute name="StrNm" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_StrNm2" />
 *       &lt;attribute name="SCBldNm" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_SCBldNm2" />
 *       &lt;attribute name="CustNm" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_CustNm2" />
 *       &lt;attribute name="CtyNm" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_CtyNm2" />
 *       &lt;attribute name="Dist" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_Dist" />
 *       &lt;attribute name="CtryCd" type="{http://www.dhl.com/DA/ElpProcess}TypeCode2" />
 *       &lt;attribute name="CtryDivNm" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_CtryDivNm2" />
 *       &lt;attribute name="CntNm" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_CntNm2" />
 *       &lt;attribute name="Ref" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_Ref2" />
 *       &lt;attribute name="Phone" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_Phone" />
 *       &lt;attribute name="Fax" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_Fax" />
 *       &lt;attribute name="Mobile" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_Mobile" />
 *       &lt;attribute name="Email" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_Email" />
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TypeAddress", propOrder = {
    "communicationDevice"
})
public class TypeAddress {

    @XmlElement(name = "CommunicationDevice")
    protected List<TypeCommunicationDevice> communicationDevice;
    @XmlAttribute(name = "Id")
    protected Integer id;
    @XmlAttribute(name = "AddrBookMatchCode")
    protected String addrBookMatchCode;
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
    @XmlAttribute(name = "Dist")
    protected String dist;
    @XmlAttribute(name = "CtryCd")
    protected String ctryCd;
    @XmlAttribute(name = "CtryDivNm")
    protected String ctryDivNm;
    @XmlAttribute(name = "CntNm")
    protected String cntNm;
    @XmlAttribute(name = "Ref")
    protected String ref;
    @XmlAttribute(name = "Phone")
    protected String phone;
    @XmlAttribute(name = "Fax")
    protected String fax;
    @XmlAttribute(name = "Mobile")
    protected String mobile;
    @XmlAttribute(name = "Email")
    protected String email;

    /**
     * Gets the value of the communicationDevice property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the communicationDevice property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCommunicationDevice().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TypeCommunicationDevice }
     * 
     * 
     */
    public List<TypeCommunicationDevice> getCommunicationDevice() {
        if (communicationDevice == null) {
            communicationDevice = new ArrayList<TypeCommunicationDevice>();
        }
        return this.communicationDevice;
    }

    /**
     * Gets the value of the id property.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getId() {
        return id;
    }

    /**
     * Sets the value of the id property.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setId(Integer value) {
        this.id = value;
    }

    /**
     * Gets the value of the addrBookMatchCode property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAddrBookMatchCode() {
        return addrBookMatchCode;
    }

    /**
     * Sets the value of the addrBookMatchCode property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAddrBookMatchCode(String value) {
        this.addrBookMatchCode = value;
    }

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
     * Gets the value of the dist property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDist() {
        return dist;
    }

    /**
     * Sets the value of the dist property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDist(String value) {
        this.dist = value;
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
     * Gets the value of the phone property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Sets the value of the phone property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPhone(String value) {
        this.phone = value;
    }

    /**
     * Gets the value of the fax property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFax() {
        return fax;
    }

    /**
     * Sets the value of the fax property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFax(String value) {
        this.fax = value;
    }

    /**
     * Gets the value of the mobile property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMobile() {
        return mobile;
    }

    /**
     * Sets the value of the mobile property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMobile(String value) {
        this.mobile = value;
    }

    /**
     * Gets the value of the email property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the value of the email property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEmail(String value) {
        this.email = value;
    }

}
