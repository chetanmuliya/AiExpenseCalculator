package com.example.aiexpensecalculator.data.model.sms

import android.annotation.SuppressLint
import android.content.ContentResolver
import android.provider.Telephony
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject


class TransactionSmsReader @Inject constructor(
    private val contentResolver: ContentResolver
) {

    private val keywords = listOf(
        "debited", "credited", "spent", "withdrawn",
        "deposited", "received", "refund", "paid", "sent"
    )

    @SuppressLint("MissingPermission")
    suspend fun readTransactions(): List<TransactionData> =
        withContext(Dispatchers.IO) {

            // Build: (body LIKE ? OR body LIKE ? OR ...)
            val selection = keywords.joinToString(" OR ") {
                "${Telephony.Sms.BODY} LIKE ?"
            }
            val selectionArgs = keywords.map { "%$it%" }.toTypedArray()

            val projection = arrayOf(
                Telephony.Sms._ID,
                Telephony.Sms.ADDRESS,
                Telephony.Sms.BODY,
                Telephony.Sms.DATE
            )

            val transactions = mutableListOf<TransactionData>()

            contentResolver.query(
                Telephony.Sms.Inbox.CONTENT_URI,
                projection,
                selection,
                selectionArgs,
                "${Telephony.Sms.DATE} DESC"
            )?.use { cursor ->
                val idIndex = cursor.getColumnIndexOrThrow(Telephony.Sms._ID)
                val senderIndex = cursor.getColumnIndexOrThrow(Telephony.Sms.ADDRESS)
                val bodyIndex = cursor.getColumnIndexOrThrow(Telephony.Sms.BODY)
                val dateIndex = cursor.getColumnIndexOrThrow(Telephony.Sms.DATE)

                while (cursor.moveToNext()) {
                    val sms = SmsMessageData(
                        id = cursor.getLong(idIndex),
                        sender = cursor.getString(senderIndex) ?: "",
                        body = cursor.getString(bodyIndex) ?: "",
                        date = cursor.getLong(dateIndex)
                    )
                    Log.d(" **********", "readTransactions: $sms")
                    // The parser does the final check (amount + type)
                    SmsTransactionParser.parse(sms)?.let {
                        Log.d(" **********", "Adddedd: $it")
                        transactions.add(it)
                    }
                }
            }

            transactions
        }
}