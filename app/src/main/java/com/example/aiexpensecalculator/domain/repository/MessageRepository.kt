package com.example.aiexpensecalculator.domain.repository

import com.example.aiexpensecalculator.data.model.sms.SmsMessageData
import com.example.aiexpensecalculator.data.model.sms.TransactionData

interface MessageRepository {
    suspend fun getSmsMessage(): List<TransactionData>
}