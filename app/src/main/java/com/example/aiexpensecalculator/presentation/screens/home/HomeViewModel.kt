package com.example.aiexpensecalculator.presentation.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aiexpensecalculator.data.model.sms.TransactionData
import com.example.aiexpensecalculator.domain.repository.MessageRepository
import com.example.aiexpensecalculator.presentation.helper.MessagesHelper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: MessageRepository
): ViewModel() {

    private val _messagesState = MutableStateFlow<MessagesHelper<List<TransactionData>>>(MessagesHelper.Loading)
    val messagesState = _messagesState.asStateFlow()

    fun getTransaction(){

        _messagesState.value = MessagesHelper.Loading

        viewModelScope.launch(Dispatchers.IO) {
            try {
                _messagesState.value = MessagesHelper.Result(repository.getSmsMessage())
            }catch (c: CancellationException) {
                throw c
            }catch (e: Exception){
                _messagesState.value = MessagesHelper.Error(e.message?:"Something Went Wrong!")
            }
        }

    }

}