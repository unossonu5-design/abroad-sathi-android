package com.abroadsathi.app.calculator

import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.floor

object Formatters {
    fun formatNPR(amount: Double): String {
        val isNegative = amount < 0
        val intPart = floor(abs(amount)).toLong()
        val str = intPart.toString()

        val formatted = if (str.length <= 3) {
            str
        } else {
            val last3 = str.takeLast(3)
            val remaining = str.dropLast(3)
            val pairs = mutableListOf<String>()
            var idx = remaining.length
            while (idx > 0) {
                val start = maxOf(0, idx - 2)
                pairs.add(0, remaining.substring(start, idx))
                idx -= 2
            }
            pairs.joinToString(",") + "," + last3
        }
        return (if (isNegative) "-" else "") + "रु " + formatted
    }

    fun formatJPY(amount: Double): String {
        val isNegative = amount < 0
        val intPart = floor(abs(amount)).toLong()
        val str = intPart.toString()
        val formatted = str.reversed().chunked(3).joinToString(",").reversed()
        return (if (isNegative) "-" else "") + "¥" + formatted
    }

    fun formatMonths(months: Double?, isNepali: Boolean): String {
        if (months == null) {
            return if (isNepali) "तिर्न सकिँदैन" else "Cannot repay"
        }
        val rounded = ceil(months).toInt()
        return if (isNepali) "$rounded महिना" else "$rounded months"
    }
}
