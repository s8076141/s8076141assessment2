package com.example.s8076141_assessment2.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.s8076141_assessment2.R
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import org.json.JSONObject
import javax.inject.Inject
import com.example.s8076141_assessment2.api.ApiService
import com.example.s8076141_assessment2.data.SessionManager
import com.example.s8076141_assessment2.data.models.DashboardResponse
import com.example.s8076141_assessment2.data.models.Entity

@AndroidEntryPoint
class DashboardFragment : Fragment() {

    @Inject
    lateinit var apiService: ApiService

    @Inject
    lateinit var sessionManager: SessionManager

    // UI element references
    private lateinit var recyclerView: RecyclerView
    private lateinit var errorText: TextView

    // The adapter manages the RecyclerView and displays the list of albums
    private lateinit var adapter: EntityAdapter

    // initialize the RecyclerView and load data from the API
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_dashboard, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize views
        recyclerView = view.findViewById(R.id.recycler_view)
        errorText = view.findViewById(R.id.error_text)

        // Set up RecyclerView
        adapter = EntityAdapter { entity ->
            // Navigate to Details with entity data
            navigateToDetails(entity)
        }
        // Configure the RecyclerView with a LinearLayoutManager for vertical scrolling
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        // Load dashboard data
        loadDashboard()
    }


    // loadDashboard retrieves the list of albums from the API.
    // It uses the keypass token stored during login to authenticate the request.
    private fun loadDashboard() {
        // Clear any previous error messages
        errorText.visibility = View.GONE
        // Launch a coroutine to perform the network request

        lifecycleScope.launch {
            try {
                val keypass = sessionManager.getKeypass()
                // If no keypass is found, the session has expired
                if (keypass == null) {
                    showError("Session expired. Please login again.")
                    return@launch
                }

                // Make GET request to retrieve the list of albums
                val response = apiService.getDashboard(keypass)

                // Check if the HTTP response was successful
                if (response.isSuccessful) {
                    val dashboardResponse = response.body()
                    if (dashboardResponse != null) {
                        // Parse JSON response
                        val jsonObject = JSONObject(dashboardResponse)
                        val dashboard = DashboardResponse(jsonObject)

                        // Submit the list of entities to the adapter for display
                        adapter.submitList(dashboard.entities)
                    }

                    // Handle unsuccessful HTTP response
                } else {
                    showError("Failed to load dashboard: ${response.message()}")
                }

                // Handle any exceptions
            } catch (e: Exception) {
                showError("Error: ${e.message}")
            }
        }
    }

    private fun showError(message: String) {
        errorText.text = message
        errorText.visibility = View.VISIBLE
    }
    // Create a Bundle to pass data between fragments
    private fun navigateToDetails(entity: Entity) {
        val bundle = Bundle().apply {
            // Put the entire Entity object (which is Parcelable) into the bundle
            putParcelable("entity", entity)
        }
        // Navigate to the Details fragment, passing the bundle as arguments
        findNavController().navigate(R.id.action_dashboardFragment_to_detailsFragment, bundle)
    }
}