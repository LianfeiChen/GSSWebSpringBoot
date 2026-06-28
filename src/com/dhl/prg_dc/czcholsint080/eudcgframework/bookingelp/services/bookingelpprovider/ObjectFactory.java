
package com.dhl.prg_dc.czcholsint080.eudcgframework.bookingelp.services.bookingelpprovider;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.dhl.prg_dc.czcholsint080.eudcgframework.bookingelp.services.bookingelpprovider package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _BookingElpEntryResponse_QNAME = new QName("http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider", "BookingElpEntryResponse");
    private final static QName _BookingElpEntry_QNAME = new QName("http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider", "BookingElpEntry");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.dhl.prg_dc.czcholsint080.eudcgframework.bookingelp.services.bookingelpprovider
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link BookingElpEntryResponse }
     * 
     */
    public BookingElpEntryResponse createBookingElpEntryResponse() {
        return new BookingElpEntryResponse();
    }

    /**
     * Create an instance of {@link BookingElpEntry }
     * 
     */
    public BookingElpEntry createBookingElpEntry() {
        return new BookingElpEntry();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BookingElpEntryResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider", name = "BookingElpEntryResponse")
    public JAXBElement<BookingElpEntryResponse> createBookingElpEntryResponse(BookingElpEntryResponse value) {
        return new JAXBElement<BookingElpEntryResponse>(_BookingElpEntryResponse_QNAME, BookingElpEntryResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BookingElpEntry }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://czcholsint080.prg-dc.dhl.com/euDcgFramework/BookingELP/services/BookingElpProvider", name = "BookingElpEntry")
    public JAXBElement<BookingElpEntry> createBookingElpEntry(BookingElpEntry value) {
        return new JAXBElement<BookingElpEntry>(_BookingElpEntry_QNAME, BookingElpEntry.class, null, value);
    }

}
