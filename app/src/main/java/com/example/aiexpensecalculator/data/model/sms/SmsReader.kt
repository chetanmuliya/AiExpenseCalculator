package com.example.aiexpensecalculator.data.model.sms

import android.annotation.SuppressLint
import android.content.ContentResolver
import android.content.Context
import android.provider.Telephony
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class SmsReader @Inject constructor(
    private val contentResolver: ContentResolver
) {

    @SuppressLint("MissingPermission")
    suspend fun readInbox(): List<SmsMessageData> =
        withContext(Dispatchers.IO) {

            val messages = mutableListOf<SmsMessageData>()

            val uri = Telephony.Sms.Inbox.CONTENT_URI

            val projection = arrayOf(
                Telephony.Sms._ID,
                Telephony.Sms.ADDRESS,
                Telephony.Sms.BODY,
                Telephony.Sms.DATE
            )

            contentResolver.query(
                uri,
                projection,
                null,
                null,
                "${Telephony.Sms.DATE} DESC"
            )?.use { cursor ->

                val idIndex = cursor.getColumnIndexOrThrow(
                    Telephony.Sms._ID
                )

                val senderIndex = cursor.getColumnIndexOrThrow(
                    Telephony.Sms.ADDRESS
                )

                val bodyIndex = cursor.getColumnIndexOrThrow(
                    Telephony.Sms.BODY
                )

                val dateIndex = cursor.getColumnIndexOrThrow(
                    Telephony.Sms.DATE
                )

                while (cursor.moveToNext()) {

                    Log.d("************", "readInbox: ${cursor.getString(bodyIndex) ?: ""}")

                    messages.add(
                        SmsMessageData(
                            id = cursor.getLong(idIndex),
                            sender = cursor.getString(senderIndex) ?: "",
                            body = cursor.getString(bodyIndex) ?: "",
                            date = cursor.getLong(dateIndex)
                        )
                    )

                }
            }

            messages
        }
}
