package com.example.aiexpensecalculator.domain.repository

import com.example.aiexpensecalculator.data.model.sms.SmsMessageData

interface MessageRepository {
    suspend fun getSmsMessage(): List<SmsMessageData>
}