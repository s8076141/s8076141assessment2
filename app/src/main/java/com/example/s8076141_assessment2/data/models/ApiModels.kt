package com.example.s8076141_assessment2.data.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import org.json.JSONObject

//login API requests (first name and student ID).
data class LoginRequest(
    val username: String,
    val password: String
)

class LoginResponse(json: JSONObject) {
    val keypass: String = json.getString("keypass")
    val message: String = json.optString("message", "")
}

class DashboardResponse(json: JSONObject) {
    val entities: List<Entity>
    val entityTotal: Int = json.getInt("entityTotal")

    init {
        val entitiesArray = json.getJSONArray("entities")
        entities = (0 until entitiesArray.length()).map { i ->
            Entity(entitiesArray.getJSONObject(i))
        }
    }
}


// Entity represents a single album with all its information.
//@Parcelize enables this class to be passed between fragments via Bundle.
@Parcelize
data class Entity(
    val artistName: String = "",
    val albumTitle: String = "",
    val releaseYear: Int = 0,
    val genre: String = "",
    val trackCount: Int = 0,
    val description: String = "",
    val popularTrack: String = ""
) : Parcelable {

    //Parses Entity data from a JSON object
    constructor(json: JSONObject) : this(
        artistName = json.optString("artistName", ""),
        albumTitle = json.optString("albumTitle", ""),
        releaseYear = json.optInt("releaseYear", 0),
        genre = json.optString("genre", ""),
        trackCount = json.optInt("trackCount", 0),
        description = json.optString("description", ""),
        popularTrack = json.optString("popularTrack", "")
    )
}