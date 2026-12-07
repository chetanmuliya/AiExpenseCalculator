package com.example.aiexpensecalculator.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aiexpensecalculator.data.model.sms.SmsReader
import com.example.aiexpensecalculator.domain.repository.MessageRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: MessageRepository
): ViewModel() {


    fun getTransaction(){

        viewModelScope.launch {

            repository.getSmsMessage()

        }

    }

}