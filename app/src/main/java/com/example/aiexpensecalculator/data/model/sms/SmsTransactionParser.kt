package com.example.aiexpensecalculator.data.model.sms

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.util.Log

class SmsTransactionParser {

    fun parse(message: String): ParsedTransaction? {

        val amountRegex = Regex(
            """(?i)(?:INR|Rs\.?|₹)\s*([\d,]+(?:\.\d{1,2})?)"""
        )

        val amount = amountRegex
            .find(message)
            ?.groupValues
            ?.get(1)
            ?.replace(",", "")
            ?.toDoubleOrNull()
            ?: return null

        val type = when {
            Regex(
                """(?i)\b(debited|spent|withdrawn|paid)\b"""
            ).containsMatchIn(message) -> TransactionType.DEBIT

            Regex(
                """(?i)\b(credited|received)\b"""
            ).containsMatchIn(message) -> TransactionType.CREDIT

            else -> return null
        }

        return ParsedTransaction(
            amount = amount,
            type = type
        )
    }
}

data class ParsedTransaction(
    val amount: Double,
    val type: TransactionType
)