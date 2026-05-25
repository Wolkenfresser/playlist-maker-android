package com.practicum.myapplication.data.network

import com.google.gson.annotations.SerializedName
import com.practicum.myapplication.data.dto.TrackDto
import retrofit2.http.GET
import retrofit2.http.Query

data class ItunesResponse(
    @SerializedName("resultCount") val resultCount: Int = 0,
    @SerializedName("results") val results: List<TrackDto> = emptyList()
)

interface ItunesApi {
    @GET("search")
    suspend fun search(
        @Query("term") term: String,
        @Query("entity") entity: String = "song"
    ): ItunesResponse

    @GET("lookup")
    suspend fun lookup(@Query("id") id: Long): ItunesResponse
}
