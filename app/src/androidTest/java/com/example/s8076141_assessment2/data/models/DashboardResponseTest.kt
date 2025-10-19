package com.example.s8076141_assessment2.data.models

import org.json.JSONArray
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Test

class DashboardResponseTest {

    @Test
    fun testDashboardResponseFromJSON() {
        val entitiesJson = JSONArray()
        entitiesJson.put(JSONObject("""{
            "artistName": "Artist1",
            "albumTitle": "Album1",
            "releaseYear": 2000,
            "genre": "Rock",
            "trackCount": 10,
            "description": "desc1",
            "popularTrack": "track1"
        }"""))
        entitiesJson.put(JSONObject("""{
            "artistName": "Artist2",
            "albumTitle": "Album2",
            "releaseYear": 2001,
            "genre": "Pop",
            "trackCount": 12,
            "description": "desc2",
            "popularTrack": "track2"
        }"""))

        val jsonString = """{
            "entities": ${entitiesJson.toString()},
            "entityTotal": 2
        }"""
        val jsonObject = JSONObject(jsonString)

        val dashboard = DashboardResponse(jsonObject)

        assertEquals(2, dashboard.entities.size)
        assertEquals(2, dashboard.entityTotal)
        assertEquals("Artist1", dashboard.entities[0].artistName)
        assertEquals("Album2", dashboard.entities[1].albumTitle)
    }
}