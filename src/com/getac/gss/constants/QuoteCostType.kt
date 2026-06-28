package com.getac.gss.constants
// define quote cost type
enum class QuoteCostType (val costType: String) {
    //basic rma status
    LABOR_FEE("1"),
    FREIGHT_FEE("2"),
    PART_FEE("3"),
    SERVICE_FEE("5"),
    PAID_FEE("10");

    override fun toString(): String {
        return costType
    }
}