package com.example.s8076141_assessment2.ui.details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import android.widget.Button
import androidx.navigation.fragment.findNavController
import com.example.s8076141_assessment2.R
import com.example.s8076141_assessment2.data.models.Entity

class DetailsFragment : Fragment() {

    private lateinit var artistNameText: TextView
    private lateinit var albumTitleText: TextView
    private lateinit var releaseYearText: TextView
    private lateinit var genreText: TextView
    private lateinit var trackCountText: TextView
    private lateinit var popularTrackText: TextView
    private lateinit var descriptionText: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_details, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize views
        artistNameText = view.findViewById(R.id.artist_name_detail)
        albumTitleText = view.findViewById(R.id.album_title_detail)
        releaseYearText = view.findViewById(R.id.release_year_detail)
        genreText = view.findViewById(R.id.genre_detail)
        trackCountText = view.findViewById(R.id.track_count_detail)
        popularTrackText = view.findViewById(R.id.popular_track_detail)
        descriptionText = view.findViewById(R.id.description_detail)


        // Initialize views
        val backButton: Button = view.findViewById(R.id.back_button)
        backButton.setOnClickListener {
            findNavController().navigate(R.id.action_detailsFragment_to_dashboardFragment)
        }
        // Get Entity from Bundle
        val entity = arguments?.getParcelable<Entity>("entity")
        if (entity != null) {
            displayDetails(entity)
        }
    }

    private fun displayDetails(entity: Entity) {
        artistNameText.text = "Artist: ${entity.artistName}"
        albumTitleText.text = "Album: ${entity.albumTitle}"
        releaseYearText.text = "Release Year: ${entity.releaseYear}"
        genreText.text = "Genre: ${entity.genre}"
        trackCountText.text = "Track Count: ${entity.trackCount}"
        popularTrackText.text = "Popular Track: ${entity.popularTrack}"
        descriptionText.text = "Description:\n${entity.description}"
    }
}