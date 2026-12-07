package com.example.aiexpensecalculator.data.model.sms

data class SmsMessageData(
    val id: Long,
    val sender: String,
    val body: String,
    val date: Long
)

data class Transaction(
    val amount: Double,
    val merchant: String,
    val type: TransactionType,
    val date: Long
)

enum class TransactionType {
    DEBIT,
    CREDIT
}
