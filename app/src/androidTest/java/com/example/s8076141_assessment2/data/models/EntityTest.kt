package com.example.s8076141_assessment2.data.models

import android.os.Parcelable
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Test

class EntityTest {

    @Test
    fun testEntityCreationFromJSON() {
        val jsonString = """{
            "artistName": "Radiohead",
            "albumTitle": "OK Computer",
            "releaseYear": 1997,
            "genre": "Alternative Rock",
            "trackCount": 12,
            "description": "A great album",
            "popularTrack": "Karma Police"
        }"""
        val jsonObject = JSONObject(jsonString)

        val entity = Entity(jsonObject)

        assertEquals("Radiohead", entity.artistName)
        assertEquals("OK Computer", entity.albumTitle)
        assertEquals(1997, entity.releaseYear)
        assertEquals("Alternative Rock", entity.genre)
        assertEquals(12, entity.trackCount)
        assertEquals("A great album", entity.description)
        assertEquals("Karma Police", entity.popularTrack)
    }

    @Test
    fun testEntityParcelable() {
        val entity = Entity(
            artistName = "The Beatles",
            albumTitle = "Abbey Road",
            releaseYear = 1969,
            genre = "Rock",
            trackCount = 17,
            description = "Classic album",
            popularTrack = "Come Together"
        )

        val isParcelable = entity is Parcelable

        assertEquals(true, isParcelable)
    }
}