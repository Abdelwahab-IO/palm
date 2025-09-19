package com.example.myapplication

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LifecycleRegistry
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Observer
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.*
import kotlin.test.assertEquals


class LiveDataLifecycleTest {



    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    class TestLifecycleOwner( ) : LifecycleOwner {
        override val lifecycle: Lifecycle = LifecycleRegistry(this)
         fun setLifecycleState(state: Lifecycle.State) {
            (lifecycle as LifecycleRegistry).currentState = state


        }

    }
    @Test
    fun `observer is ignored if owner is DESTROYED`() {
        val liveData = MutableLiveData<String>()
        val owner = TestLifecycleOwner()
        val observedValues = mutableListOf<String>()


        owner.setLifecycleState(Lifecycle.State.STARTED)
        owner.setLifecycleState(Lifecycle.State.DESTROYED)



        val observer = Observer<String> { value -> observedValues.add(value) }


        liveData.observe(owner, observer)
        liveData.value = "test"

        assertEquals(0, observedValues.size, "Observer should not be called when owner is DESTROYED")
    }

    @Test
    fun `observer receives values when owner is STARTED`() {

        val liveData = MutableLiveData<String>()
        val owner = TestLifecycleOwner()
        val observedValues = mutableListOf<String>()


        owner.setLifecycleState(Lifecycle.State.STARTED)

        val observer = Observer<String> { value -> observedValues.add(value) }


        liveData.observe(owner, observer)
        liveData.value = "hello"
        liveData.value = "world"

        assertEquals(listOf("hello", "world"), observedValues)
    }
}
