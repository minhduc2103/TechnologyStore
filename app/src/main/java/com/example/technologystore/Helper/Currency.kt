package com.example.technologystore.Helper

import java.text.DecimalFormat

object Currency {

    fun formatToVnd(amount: Double): String {
        val formatter = DecimalFormat("#,###")
        formatter.isGroupingUsed = true
        return formatter.format(amount)
    }

    fun formatToVndWithSymbol(amount: Double): String {
        return "${formatToVnd(amount)} ₫"
    }

    fun formatToVnd(amount: Long): String {
        val formatter = DecimalFormat("#,###")
        return formatter.format(amount)
    }

    fun formatToVndWithSymbol(amount: Long): String {
        return "${formatToVnd(amount)} ₫"
    }

    fun formatToVnd(amount: Int): String {
        return formatToVnd(amount.toLong())
    }

    fun formatToVndWithSymbol(amount: Int): String {
        return formatToVndWithSymbol(amount.toLong())
    }
}