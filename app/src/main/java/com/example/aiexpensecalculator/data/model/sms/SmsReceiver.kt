package com.example.aiexpensecalculator.data.model.sms

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.util.Log

class SmsReceiver : BroadcastReceiver() {

    override fun onReceive(
        context: Context,
        intent: Intent
    ) {
        if (intent.action != Telephony.Sms.Intents.SMS_RECEIVED_ACTION) {
            return
        }

        val messages =
            Telephony.Sms.Intents.getMessagesFromIntent(intent)

        val body = messages.joinToString("") {
            it.messageBody.orEmpty()
        }

        val sender = messages.firstOrNull()
            ?.originatingAddress.orEmpty()

//        val parser = SmsTransactionParser()
//
//        val transaction = parser.parse(body)
//
//        if (transaction != null) {
//            Log.d(
//                "ExpenseTracker",
//                "Transaction detected: ${transaction.amount}, ${transaction.type}"
//            )
//
//            // Next: Save transaction in Room
//        }

    }
}