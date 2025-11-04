// RegisterActivityInstrumentedTest.kt
package student.projects.fkj_consultants_app

import android.content.Intent
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import com.google.common.base.Verify.verify
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import org.hamcrest.CoreMatchers.containsString
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.Mockito.*
import student.projects.fkj_consultants_app.activities.RegisterActivity

@RunWith(AndroidJUnit4::class)
class RegisterActivityInstrumentedTest {

    // Mock FirebaseAuth and FirebaseDatabase
    private lateinit var mockAuth: FirebaseAuth
    private lateinit var mockUser: FirebaseUser
    private lateinit var mockDatabase: DatabaseReference

    @Before
    fun setUp() {
        mockAuth = mock(FirebaseAuth::class.java)
        mockUser = mock(FirebaseUser::class.java)
        mockDatabase = mock(DatabaseReference::class.java)

        // Mock current user UID
        `when`(mockAuth.currentUser).thenReturn(mockUser)
        `when`(mockUser.uid).thenReturn("123456")
    }

    @Test
    fun testSuccessfulRegistration() {
        // Launch RegisterActivity
        ActivityScenario.launch(RegisterActivity::class.java)

        // Fill in registration fields
        onView(withId(R.id.etFirstName)).perform(typeText("John"), closeSoftKeyboard())
        onView(withId(R.id.etLastName)).perform(typeText("Doe"), closeSoftKeyboard())
        onView(withId(R.id.etUsername)).perform(typeText("jdoe"), closeSoftKeyboard())
        onView(withId(R.id.etEmail)).perform(typeText("john@example.com"), closeSoftKeyboard())
        onView(withId(R.id.etAddress)).perform(typeText("123 Street"), closeSoftKeyboard())
        onView(withId(R.id.etPassword)).perform(typeText("Password1"), closeSoftKeyboard())
        onView(withId(R.id.etConfirmPassword)).perform(typeText("Password1"), closeSoftKeyboard())

        // Click confirm
        onView(withId(R.id.btnConfirm)).perform(click())

        // TODO: Verify Toast message or navigation
        // Since we mocked Firebase, you can check that FirebaseAuth and Database calls were made
        verify(mockAuth, atLeastOnce()).createUserWithEmailAndPassword("john@example.com", "Password1")
        verify(mockDatabase, atLeastOnce()).setValue(any())
    }

    @Test
    fun testPasswordMismatch() {
        ActivityScenario.launch(RegisterActivity::class.java)

        onView(withId(R.id.etPassword)).perform(typeText("Password1"), closeSoftKeyboard())
        onView(withId(R.id.etConfirmPassword)).perform(typeText("Password2"), closeSoftKeyboard())

        onView(withId(R.id.btnConfirm)).perform(click())

        // Verify error message for password mismatch
        onView(withText(containsString("Passwords do not match"))).check(matches(isDisplayed()))
    }

    @Test
    fun testEmptyFields() {
        ActivityScenario.launch(RegisterActivity::class.java)

        // Click confirm without filling fields
        onView(withId(R.id.btnConfirm)).perform(click())

        onView(withText(containsString("Please fill in all fields"))).check(matches(isDisplayed()))
    }

    @Test
    fun testWeakPassword() {
        ActivityScenario.launch(RegisterActivity::class.java)

        onView(withId(R.id.etPassword)).perform(typeText("pass"), closeSoftKeyboard())
        onView(withId(R.id.etConfirmPassword)).perform(typeText("pass"), closeSoftKeyboard())
        onView(withId(R.id.btnConfirm)).perform(click())

        onView(withText(containsString("Password must be 8+ chars with letters & numbers"))).check(matches(isDisplayed()))
    }
}
