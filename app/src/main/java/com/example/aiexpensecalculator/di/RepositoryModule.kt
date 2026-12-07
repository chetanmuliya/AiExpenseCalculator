package com.example.aiexpensecalculator.di

import android.content.ContentResolver
import com.example.aiexpensecalculator.data.model.sms.SmsReader
import com.example.aiexpensecalculator.data.repository.MessageRepositoryImpl
import com.example.aiexpensecalculator.domain.repository.MessageRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideRepo(smsReader: SmsReader): MessageRepository =
        MessageRepositoryImpl(smsReader)
}