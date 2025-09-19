package com.example.myapplication.chat.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.chat.data.DummyChatRepository
import kotlinx.coroutines.launch

class ChatViewModel(private val repository: DummyChatRepository = DummyChatRepository()) :
    ViewModel() {


    val messages: LiveData<List<String>> = repository.messages

    init {
        viewModelScope.launch { repository.startMessageReceiving() }
    }




}