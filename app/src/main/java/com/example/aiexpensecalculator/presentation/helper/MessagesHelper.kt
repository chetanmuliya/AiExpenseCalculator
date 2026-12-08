package com.example.aiexpensecalculator.presentation.helper

import com.example.aiexpensecalculator.data.model.sms.SmsMessageData

sealed interface MessagesHelper<out T> {

    object Loading: MessagesHelper<Nothing>

    class Error<T>(val message: String): MessagesHelper<T>

    class Result<T>(val data: T): MessagesHelper<T>

}