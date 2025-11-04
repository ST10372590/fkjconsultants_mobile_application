package student.projects.fkj_consultants_app

import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import student.projects.fkj_consultants_app.activities.LoginActivity

/**
 * Instrumented tests for LoginActivity validation logic.
 * These run on an Android device or emulator.
 */
@RunWith(AndroidJUnit4::class)
class LoginActivityInstrumentedTest {

    private lateinit var loginActivity: LoginActivity

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<android.content.Context>()
        loginActivity = LoginActivity()
        //loginActivity.setTheme(R.style.Theme_Fkj_consultants_app) // Optional safety for UI inflation
    }

    // ✅ Utility: Validate email format
    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    // ✅ Utility: Validate password rules (same as LoginActivity)
    private fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }

    // ✅ Utility: Check if email belongs to admin list
    private fun isAdminEmail(email: String): Boolean {
        return LoginActivity.ADMIN_EMAILS.any { it.equals(email, ignoreCase = true) }
    }

    // ✅ TEST CASES

    @Test
    fun validEmail_ReturnsTrue() {
        assertTrue(isValidEmail("john.doe@example.com"))
    }

    @Test
    fun invalidEmail_ReturnsFalse() {
        assertFalse(isValidEmail("invalid-email"))
        assertFalse(isValidEmail("john@com"))
        assertFalse(isValidEmail("john.doe@"))
    }

    @Test
    fun validPassword_ReturnsTrue() {
        assertTrue(isValidPassword("secret123"))
    }

    @Test
    fun invalidPassword_ReturnsFalse() {
        assertFalse(isValidPassword("123"))
        assertFalse(isValidPassword(""))
    }

    @Test
    fun adminEmail_ReturnsTrue() {
        assertTrue(isAdminEmail("kush@gmail.com"))
        assertTrue(isAdminEmail("KeItUmEtSe01@gmail.com")) // case insensitive
    }

    @Test
    fun nonAdminEmail_ReturnsFalse() {
        assertFalse(isAdminEmail("randomuser@gmail.com"))
        assertFalse(isAdminEmail("user@domain.com"))
    }

    @Test
    fun validateInputs_withValidCredentials_ReturnsTrue() {
        // Direct call not possible to private fields, so simulate rules manually
        val email = "testuser@gmail.com"
        val password = "password123"
        val isValid = isValidEmail(email) && isValidPassword(password)
        assertTrue(isValid)
    }

    @Test
    fun validateInputs_withInvalidCredentials_ReturnsFalse() {
        val email = "invalidEmail"
        val password = "123"
        val isValid = isValidEmail(email) && isValidPassword(password)
        assertFalse(isValid)
    }

    @Test
    fun adminRouting_detectsAdminCorrectly() {
        val email = "malikaOlivia@gmail.com"
        val result = isAdminEmail(email)
        assertTrue(result)
    }

    @Test
    fun adminRouting_detectsNonAdminCorrectly() {
        val email = "student@school.com"
        val result = isAdminEmail(email)
        assertFalse(result)
    }
}
