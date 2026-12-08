package com.example.aiexpensecalculator.data.model.sms

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.util.Log

enum class TxnType { CREDIT, DEBIT }

data class TransactionData(
    val id: Long,
    val sender: String,
    val type: TxnType,
    val amount: Double,
    val date: Long,
    val body: String
)

object SmsTransactionParser {

    // "Rs 1,250.50", "Rs.500", "INR 2000", "₹300"
    private val amountRegex =
        Regex("""(?:Rs\.?|INR|₹)\s*([0-9][0-9,]*(?:\.\d{1,2})?)""", RegexOption.IGNORE_CASE)

    private val debitRegex =
        Regex("""\b(debited|spent|withdrawn|paid|sent)\b""", RegexOption.IGNORE_CASE)

    private val creditRegex =
        Regex("""\b(credited|received|deposited|refund(?:ed)?)\b""", RegexOption.IGNORE_CASE)

    fun parse(sms: SmsMessageData): TransactionData? {
        val body = sms.body

        val amount = amountRegex.find(body)
            ?.groupValues?.get(1)
            ?.replace(",", "")
            ?.toDoubleOrNull()
            ?: return null

        val type = when {
            debitRegex.containsMatchIn(body) -> TxnType.DEBIT
            creditRegex.containsMatchIn(body) -> TxnType.CREDIT
            else -> return null
        }

        Log.d(" **********", "readTransactions: $amount")

        return TransactionData(
            id = sms.id,
            sender = sms.sender,
            type = type,
            amount = amount,
            date = sms.date,
            body = body
        )
    }
}

data class ParsedTransaction(
    val amount: Double,
    val type: TransactionType
)