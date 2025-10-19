package com.example.s8076141_assessment2.ui.dashboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.s8076141_assessment2.R
import com.example.s8076141_assessment2.data.models.Entity

/**
 * EntityAdapter manages the RecyclerView that displays a list of albums.
 * It binds Entity data to the item_entity.xml layout for each album.
 */
class EntityAdapter(
    private val onItemClick: (Entity) -> Unit
) : ListAdapter<Entity, EntityAdapter.EntityViewHolder>(EntityDiffCallback()) {

    /**
     * onCreateViewHolder is called when the RecyclerView needs a new ViewHolder.
     * It inflates the item_entity.xml layout and creates a ViewHolder to hold the views.
     */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EntityViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_entity, parent, false)
        return EntityViewHolder(view, onItemClick)
    }

    /**
     * onBindViewHolder is called to bind data from the Entity list to the ViewHolder.
     * It updates the views with album information.
     */
    override fun onBindViewHolder(holder: EntityViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    /**
     * EntityViewHolder holds references to the views for each album item.
     * It populates the TextViews with album data and sets up the button click listener.
     */
    class EntityViewHolder(
        itemView: View,
        private val onItemClick: (Entity) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {

        private val artistNameText: TextView = itemView.findViewById(R.id.artist_name)
        private val albumTitleText: TextView = itemView.findViewById(R.id.album_title)
        private val releaseYearText: TextView = itemView.findViewById(R.id.release_year)
        private val genreText: TextView = itemView.findViewById(R.id.genre)
        private val trackCountText: TextView = itemView.findViewById(R.id.track_count)
        private val viewDetailsButton: Button = itemView.findViewById(R.id.view_details_button)

        /**
         * bind populates the views with data from an Entity object.
         * It also sets up the click listener on the "View Details" button.
         */
        fun bind(entity: Entity) {
            // Display album information in TextViews
            artistNameText.text = "Artist: ${entity.artistName}"
            albumTitleText.text = "Album: ${entity.albumTitle}"
            releaseYearText.text = "Year: ${entity.releaseYear}"
            genreText.text = "Genre: ${entity.genre}"
            trackCountText.text = "Tracks: ${entity.trackCount}"

            // Set click listener on the button (not the entire item)
            viewDetailsButton.setOnClickListener {
                onItemClick(entity)
            }
        }
    }

    /**
     * EntityDiffCallback is used by ListAdapter to efficiently update only changed items.
     * It compares items to determine which ones have changed between updates.
     */
    class EntityDiffCallback : DiffUtil.ItemCallback<Entity>() {
        // Check if items are the same by comparing album titles
        override fun areItemsTheSame(oldItem: Entity, newItem: Entity): Boolean {
            return oldItem.albumTitle == newItem.albumTitle
        }

        // Check if item contents are the same
        override fun areContentsTheSame(oldItem: Entity, newItem: Entity): Boolean {
            return oldItem == newItem
        }
    }
}