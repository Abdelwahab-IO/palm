package com.example.myapplication.chat.data


import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.myapplication.chat.domain.IChatRepository
import kotlinx.coroutines.delay

class DummyChatRepository() : IChatRepository {
    private val _messages = MutableLiveData<List<String>>(emptyList())
    override val messages: LiveData<List<String>> = _messages
    var isReceivingMessages = false

    private var currentNumber = 0

    override suspend fun startMessageReceiving() {
        if (isReceivingMessages) return
        else isReceivingMessages = true

        while (isReceivingMessages) {
            delay(1000)
            addMessage("Message number $currentNumber")
            currentNumber++
        }

    }

    override fun stopMessageReceiving() {
        isReceivingMessages = false
    }

    override fun addMessage(message: String) {
        val current = _messages.value ?: emptyList()
        _messages.postValue(current + message)
    }
}
