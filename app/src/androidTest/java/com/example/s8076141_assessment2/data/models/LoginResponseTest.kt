package com.example.s8076141_assessment2.data.models

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Test

class LoginResponseTest {

    @Test
    fun testLoginResponseFromJSON() {
        val jsonString = """{"keypass": "testTopic123", "message": "Login successful"}"""
        val jsonObject = JSONObject(jsonString)

        val loginResponse = LoginResponse(jsonObject)

        assertEquals("testTopic123", loginResponse.keypass)
        assertEquals("Login successful", loginResponse.message)
    }

    @Test
    fun testLoginResponseWithMissingMessage() {
        val jsonString = """{"keypass": "testTopic"}"""
        val jsonObject = JSONObject(jsonString)

        val loginResponse = LoginResponse(jsonObject)

        assertEquals("testTopic", loginResponse.keypass)
        assertEquals("", loginResponse.message)
    }
}