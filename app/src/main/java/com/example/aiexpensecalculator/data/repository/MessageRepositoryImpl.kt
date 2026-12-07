package com.example.aiexpensecalculator.data.repository

import com.example.aiexpensecalculator.data.model.sms.SmsMessageData
import com.example.aiexpensecalculator.data.model.sms.SmsReader
import com.example.aiexpensecalculator.domain.repository.MessageRepository
import javax.inject.Inject

class MessageRepositoryImpl @Inject constructor(
    private val smsReader: SmsReader
) : MessageRepository {

    override suspend fun getSmsMessage(): List<SmsMessageData> {
        return smsReader.readInbox()
    }

}