package com.example.myapplication



import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.myapplication.chat.data.DummyChatRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ChatRepositoryTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    @Test
    fun `addMessage appends messages to list`() {
        val repo = DummyChatRepository()

        repo.addMessage("Hello")
        repo.addMessage("World")

        val result = repo.messages.value
        assertEquals(listOf("Hello", "World"), result)
    }
    @Test
    fun `startMessageReceiving emits until stopped`() = runTest(testDispatcher) {
        val repo = DummyChatRepository()
        launch { repo.startMessageReceiving() }
        advanceTimeBy(3001)
        repo.stopMessageReceiving()
        assertEquals(3, repo.messages.value?.size)

    }

}
