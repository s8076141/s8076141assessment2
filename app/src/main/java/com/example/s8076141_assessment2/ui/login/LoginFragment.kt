package com.example.s8076141_assessment2.ui.login

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import org.json.JSONObject
import javax.inject.Inject
import com.example.s8076141_assessment2.R
import com.example.s8076141_assessment2.api.ApiService
import com.example.s8076141_assessment2.data.SessionManager
import com.example.s8076141_assessment2.data.models.LoginResponse

@AndroidEntryPoint
class LoginFragment : Fragment() {

    @Inject
    lateinit var apiService: ApiService

    @Inject
    lateinit var sessionManager: SessionManager

    private lateinit var usernameField: EditText
    private lateinit var passwordField: EditText
    private lateinit var loginButton: Button
    private lateinit var errorText: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_login, container, false)
    }
    // UI element references that will be initialized in onViewCreated
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Find and reference UI elements by their IDs
        usernameField = view.findViewById(R.id.username_input)
        passwordField = view.findViewById(R.id.password_input)
        loginButton = view.findViewById(R.id.login_button)
        errorText = view.findViewById(R.id.error_message)

        // Set click listener on login button to trigger handleLogin when pressed
        loginButton.setOnClickListener {
            handleLogin()
        }
    }
    // handleLogin validates user input and makes an API call to authenticate.
    // If successful, saves the authentication token and navigates to the dashboard.
    private fun handleLogin() {
        // Get text from input fields
        val username = usernameField.text.toString().trim()
        val password = passwordField.text.toString().trim()

        // Validate that both fields have input
        if (username.isEmpty() || password.isEmpty()) {
            showError("Please enter both username and password")
            return
        }
        // Launch a coroutine to perform the network request
        lifecycleScope.launch {
            try {
                // create JSON object for request body
                val jsonBody = JSONObject().apply {
                    put("username", username)
                    put("password", password)
                }.toString()

                // Make POST request to login endpoint (using Footscray endpoint)
                val response = apiService.loginFootscray(jsonBody)

                // Check if HTTP response was successful
                if (response.isSuccessful) {
                    val responseBody = response.body()
                    if (responseBody != null) {
                        android.util.Log.d("LoginFragment", "Response: $responseBody")
                        val jsonObject = JSONObject(responseBody)
                        val loginResponse = LoginResponse(jsonObject)

                        // Save the keypass token
                        sessionManager.saveKeypass(loginResponse.keypass)

                        // Navigate to the Dashboard screen
                        findNavController().navigate(R.id.action_loginFragment_to_dashboardFragment)
                    }
                } else {
                    // Handle unsuccessful HTTP response
                    val errorBody = response.errorBody()?.string()
                    android.util.Log.e("LoginFragment", "Error: ${response.code()} - $errorBody")
                    showError("Login failed: ${response.message()}")
                }
            } catch (e: Exception) {
                // Handle any exceptions
                showError("Error: ${e.message}")
            }
        }
    }


    // showError displays an error message to the user via a TextView
    private fun showError(message: String) {
        errorText.text = message
        errorText.visibility = View.VISIBLE
    }
}

