package com.example.myapplication


import android.content.Context
import android.content.Intent
import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.UiSelector
import androidx.test.uiautomator.Until
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
// this description is ambiguous
// 3. Navigate back 4. Return to Chat (back then return cant be done) so
// i needed to test both scenarios
class ChatNavigationTest {
    @Before
    fun launchActivity() {
        switchAirplane(true)
        ActivityScenario.launch(MainActivity::class.java)
    }

    @Test
    //first scenario pop chat then push chat
    fun testChatNavigationFlowPopPush() {
        val device: UiDevice = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        onView(withId(R.id.button_push_chat)).perform(click())
        runBlocking { delay(2000) }
        switchAirplane(false)
        device.pressBack()
        onView(withId(R.id.button_push_chat)).perform(click())
        runBlocking { delay(2000) }
        device.pressBack()


    }


    @Test
    //second scenario navigate to any screen then back to chat
    fun testChatNavigationFlowNavigateBack() {
        val device: UiDevice = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        onView(withId(R.id.button_push_chat)).perform(click())
        runBlocking { delay(2000) }
        switchAirplane(false)
        onView(withId(R.id.button_push_first_screen)).perform(click())
        runBlocking { delay(2000) }
        device.pressBack()
        runBlocking { delay(2000) }

    }
}

fun switchAirplane(isAirplaneRestIntent: Boolean ) {
    val device: UiDevice = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
    val context = openInternetSettingAndReturnSettingContext(device)
    val airplaneSwitch = device.findObject(UiSelector().className("android.widget.Switch"))
    if (isAirplaneRestIntent) {
        if (airplaneSwitch.isChecked) airplaneSwitch.click()
    } else airplaneSwitch.click()
    val appIntent = context.packageManager.getLaunchIntentForPackage(context.packageName)
    context.startActivity(appIntent)
    device.wait(Until.hasObject(By.pkg(context.packageName)), 5000)

}



fun openInternetSettingAndReturnSettingContext(device: UiDevice): Context {
    device.pressHome()
    val context = InstrumentationRegistry.getInstrumentation().targetContext
    val intent = context.packageManager.getLaunchIntentForPackage("com.android.settings")
    intent?.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK)
    context.startActivity(intent)
    device.wait(Until.hasObject(By.pkg("com.android.settings")), 5000)
    device.findObject(UiSelector().textContains("Wi‑Fi")).click()
    return context
}