package com.mitac.utils


object NullChecker {
    fun avoidNull(para: Any?): String {
        return para?.toString() ?: ""
    }
}