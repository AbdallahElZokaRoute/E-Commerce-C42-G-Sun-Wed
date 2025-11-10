package com.route.e_commercec42gsunwed

import junit.framework.TestCase.assertFalse
import junit.framework.TestCase.assertTrue
import org.junit.Test


class AuthTest {
    // 1- Target Unit         2-    Context           3-   Expected Result

    @Test
    fun `validateRegistrationFields() with Valid Data Then Returns True`() {
        // Triple-A Rules
        //   Arrange
        val email = "ahmed@gmail.com"
        val password = "123456"
        val age = "25"
        val fullName = "Ahmed Kareem"
        val auth = Auth()
        //   Act
        val actual = auth.validateRegistrationFields(email, password, fullName, age)
        //  Assert
        assertTrue("Different From Expected !!! ", actual)
    }

    @Test
    fun `validateRegistrationFields() with short Password Data Then Returns false`() {
        // Triple-A Rules
        //   Arrange
        val email = "ahmed@gmail.com"
        val password = "123"
        val age = "25"
        val fullName = "Ahmed Kareem"
        val auth = Auth()
        //   Act
        val actual = auth.validateRegistrationFields(email, password, fullName, age)
        //  Assert
        assertFalse(actual)
    }
    @Test
    fun `validateRegistrationFields() with short FullName Then Returns false`() {
        // Triple-A Rules
        //   Arrange
        val email = "ahmed@gmail.com"
        val password = "123456"
        val age = "25"
        val fullName = "Aya"
        val auth = Auth()
        //   Act
        val actual = auth.validateRegistrationFields(email, password, fullName, age)
        //  Assert
        assertFalse(actual)
    }
}