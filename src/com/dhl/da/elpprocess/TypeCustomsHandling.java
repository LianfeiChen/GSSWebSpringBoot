
package com.dhl.da.elpprocess;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for TypeCustomsHandling complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="TypeCustomsHandling">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CustomsDocuments" type="{http://www.dhl.com/DA/ElpProcess}TypeCustomsDocument" maxOccurs="unbounded" minOccurs="0" form="qualified"/>
 *         &lt;element name="CustomsItem" type="{http://www.dhl.com/DA/ElpProcess}TypeCustomsItem" maxOccurs="unbounded" minOccurs="0" form="qualified"/>
 *       &lt;/sequence>
 *       &lt;attribute name="TotGWgt" type="{http://www.dhl.com/DA/ElpProcess}TypeWeight" />
 *       &lt;attribute name="TrmTrdCd" type="{http://www.dhl.com/DA/ElpProcess}TypeCode3" />
 *       &lt;attribute name="RefNo" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_RefNo" />
 *       &lt;attribute name="ExprtRsn" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_ExprtRsn" />
 *       &lt;attribute name="TypeOfExport" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_TypeOfExport" />
 *       &lt;attribute name="CustVal" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_CustVal" />
 *       &lt;attribute name="CustValCurCd" type="{http://www.dhl.com/DA/ElpProcess}TypeCode3" />
 *       &lt;attribute name="CustRmk" type="{http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider}_x0040_CustRmk" />
 *       &lt;attribute name="ProformaInvoice" type="{http://www.dhl.com/DA/ElpProcess}TypeFlag" />
 *       &lt;attribute name="CommercialInvoice" type="{http://www.dhl.com/DA/ElpProcess}TypeFlag" />
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TypeCustomsHandling", propOrder = {
    "customsDocuments",
    "customsItem"
})
public class TypeCustomsHandling {

    @XmlElement(name = "CustomsDocuments")
    protected List<TypeCustomsDocument> customsDocuments;
    @XmlElement(name = "CustomsItem")
    protected List<TypeCustomsItem> customsItem;
    @XmlAttribute(name = "TotGWgt")
    protected BigDecimal totGWgt;
    @XmlAttribute(name = "TrmTrdCd")
    protected String trmTrdCd;
    @XmlAttribute(name = "RefNo")
    protected String refNo;
    @XmlAttribute(name = "ExprtRsn")
    protected String exprtRsn;
    @XmlAttribute(name = "TypeOfExport")
    protected String typeOfExport;
    @XmlAttribute(name = "CustVal")
    protected BigDecimal custVal;
    @XmlAttribute(name = "CustValCurCd")
    protected String custValCurCd;
    @XmlAttribute(name = "CustRmk")
    protected String custRmk;
    @XmlAttribute(name = "ProformaInvoice")
    protected String proformaInvoice;
    @XmlAttribute(name = "CommercialInvoice")
    protected String commercialInvoice;

    /**
     * Gets the value of the customsDocuments property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the customsDocuments property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCustomsDocuments().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TypeCustomsDocument }
     * 
     * 
     */
    public List<TypeCustomsDocument> getCustomsDocuments() {
        if (customsDocuments == null) {
            customsDocuments = new ArrayList<TypeCustomsDocument>();
        }
        return this.customsDocuments;
    }

    /**
     * Gets the value of the customsItem property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the customsItem property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCustomsItem().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TypeCustomsItem }
     * 
     * 
     */
    public List<TypeCustomsItem> getCustomsItem() {
        if (customsItem == null) {
            customsItem = new ArrayList<TypeCustomsItem>();
        }
        return this.customsItem;
    }

    /**
     * Gets the value of the totGWgt property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getTotGWgt() {
        return totGWgt;
    }

    /**
     * Sets the value of the totGWgt property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setTotGWgt(BigDecimal value) {
        this.totGWgt = value;
    }

    /**
     * Gets the value of the trmTrdCd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrmTrdCd() {
        return trmTrdCd;
    }

    /**
     * Sets the value of the trmTrdCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrmTrdCd(String value) {
        this.trmTrdCd = value;
    }

    /**
     * Gets the value of the refNo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRefNo() {
        return refNo;
    }

    /**
     * Sets the value of the refNo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRefNo(String value) {
        this.refNo = value;
    }

    /**
     * Gets the value of the exprtRsn property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExprtRsn() {
        return exprtRsn;
    }

    /**
     * Sets the value of the exprtRsn property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExprtRsn(String value) {
        this.exprtRsn = value;
    }

    /**
     * Gets the value of the typeOfExport property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTypeOfExport() {
        return typeOfExport;
    }

    /**
     * Sets the value of the typeOfExport property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTypeOfExport(String value) {
        this.typeOfExport = value;
    }

    /**
     * Gets the value of the custVal property.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getCustVal() {
        return custVal;
    }

    /**
     * Sets the value of the custVal property.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setCustVal(BigDecimal value) {
        this.custVal = value;
    }

    /**
     * Gets the value of the custValCurCd property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustValCurCd() {
        return custValCurCd;
    }

    /**
     * Sets the value of the custValCurCd property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustValCurCd(String value) {
        this.custValCurCd = value;
    }

    /**
     * Gets the value of the custRmk property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustRmk() {
        return custRmk;
    }

    /**
     * Sets the value of the custRmk property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustRmk(String value) {
        this.custRmk = value;
    }

    /**
     * Gets the value of the proformaInvoice property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProformaInvoice() {
        return proformaInvoice;
    }

    /**
     * Sets the value of the proformaInvoice property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProformaInvoice(String value) {
        this.proformaInvoice = value;
    }

    /**
     * Gets the value of the commercialInvoice property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCommercialInvoice() {
        return commercialInvoice;
    }

    /**
     * Sets the value of the commercialInvoice property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCommercialInvoice(String value) {
        this.commercialInvoice = value;
    }

}
