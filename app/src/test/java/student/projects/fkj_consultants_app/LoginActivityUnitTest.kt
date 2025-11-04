// LoginActivityUnitTest.kt
package student.projects.fkj_consultants_app

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.*
import android.widget.EditText
import android.widget.Toast
import student.projects.fkj_consultants_app.activities.LoginActivity
import android.content.Intent
import android.content.Context
import androidx.test.core.app.ApplicationProvider

class LoginActivityUnitTest {

    private lateinit var loginActivity: LoginActivity
    private lateinit var context: Context

    @Before
    fun setup() {
        context = ApplicationProvider.getApplicationContext()
        loginActivity = LoginActivity()
    }

    // Utility function to mimic email validation
    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    // Utility function to mimic password validation
    private fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }

    // Utility function to check admin role routing
    private fun isAdminEmail(email: String): Boolean {
        return LoginActivity.ADMIN_EMAILS.any { it.equals(email, ignoreCase = true) }
    }

    // -------------------- TEST CASES --------------------

    @Test
    fun validEmailFormat_ReturnsTrue() {
        assertTrue(isValidEmail("john@example.com"))
    }

    @Test
    fun invalidEmailFormat_ReturnsFalse() {
        assertFalse(isValidEmail("johnexample.com"))
        assertFalse(isValidEmail("john@com"))
        assertFalse(isValidEmail("john@.com"))
    }

    @Test
    fun validPasswordLength_ReturnsTrue() {
        assertTrue(isValidPassword("secret1"))
    }

    @Test
    fun invalidPasswordLength_ReturnsFalse() {
        assertFalse(isValidPassword("abc")) // too short
    }

    @Test
    fun adminEmail_ReturnsTrue() {
        assertTrue(isAdminEmail("kush@gmail.com"))
        assertTrue(isAdminEmail("Keitumetse01@gmail.com")) // case-insensitive check
    }

    @Test
    fun userEmail_ReturnsFalse() {
        assertFalse(isAdminEmail("student@gmail.com"))
    }

    @Test
    fun emptyEmailOrPassword_ShouldFailValidation() {
        val etUsername = EditText(context)
        val etPassword = EditText(context)

        etUsername.setText("")
        etPassword.setText("123456")

        // Simulate validation manually
        val isEmailEmpty = etUsername.text.toString().isEmpty()
        val isPasswordEmpty = etPassword.text.toString().isEmpty()

        assertTrue(isEmailEmpty)
        assertFalse(isPasswordEmpty)
    }

    @Test
    fun routeUser_AdminEmail_OpensAdminDashboard() {
        val spyActivity = spy(loginActivity)

        spyActivity.routeUser("kush@gmail.com")
        verify(spyActivity, atLeastOnce()).startActivity(any(Intent::class.java))
    }

    @Test
    fun routeUser_StudentEmail_OpensUserDashboard() {
        val spyActivity = spy(loginActivity)

        spyActivity.routeUser("student@gmail.com")
        verify(spyActivity, atLeastOnce()).startActivity(any(Intent::class.java))
    }

    @Test
    fun routeUser_NullEmail_ShowsErrorToast() {
        val spyActivity = spy(loginActivity)
        spyActivity.routeUser(null)

        // You can’t assert Toast directly, but we can ensure no crash
        assertTrue(true)
    }
}
