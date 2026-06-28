package com.getac.gss.constants

import com.mitac.utils.NullChecker.avoidNull

// define quote cost type
enum class PaymentType (private val paymentType: String) {
    //  M6760 Payment type
    VIDEO_ORDER("Video Order"),
    STANDARD_ORDER("Standard Order"),
    DIRECT_ORDER("Direct Order"),
    QUOTE("Quote"),
    REQUOTE("Requote");

    override fun toString(): String {
        return paymentType
    }

    companion object {
        // calculate payment type by gg, orderNumber or quoteId
        @JvmStatic
        fun calcPaymentType(ggNumber: String?, orderNumber: String?, quoteId: String?): PaymentType? {
            return when {
                avoidNull(orderNumber).startsWith("SO-") -> VIDEO_ORDER
                avoidNull(ggNumber).contains("-") -> DIRECT_ORDER
                avoidNull(quoteId).contains("QR") -> REQUOTE
                avoidNull(quoteId).contains("Q") -> QUOTE
                avoidNull(ggNumber).isNotEmpty() -> STANDARD_ORDER
                else -> null
            }
        }
    }
}