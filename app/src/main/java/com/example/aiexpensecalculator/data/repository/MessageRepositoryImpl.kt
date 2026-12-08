package com.example.aiexpensecalculator.data.repository

import com.example.aiexpensecalculator.data.model.sms.SmsMessageData
import com.example.aiexpensecalculator.data.model.sms.TransactionData
import com.example.aiexpensecalculator.data.model.sms.TransactionSmsReader
import com.example.aiexpensecalculator.domain.repository.MessageRepository
import javax.inject.Inject

class MessageRepositoryImpl @Inject constructor(
    private val transactionSmsReader: TransactionSmsReader
) : MessageRepository {

    override suspend fun getSmsMessage(): List<TransactionData> {
        return transactionSmsReader.readTransactions()
    }

}