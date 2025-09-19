package com.example.myapplication.chat.domain

import androidx.lifecycle.LiveData


interface IChatRepository {
    val messages: LiveData<List<String>>

    suspend fun startMessageReceiving()

    fun stopMessageReceiving()

    fun addMessage(message: String)
}