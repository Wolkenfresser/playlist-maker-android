package com.practicum.myapplication.data.network

import com.practicum.myapplication.data.dto.TrackDto
import com.practicum.myapplication.data.dto.TracksSearchRequest
import com.practicum.myapplication.data.dto.TracksSearchResponse
import com.practicum.myapplication.domain.NetworkClient

class RetrofitNetworkClient(private val itunesApi: ItunesApi) : NetworkClient {

    override suspend fun doRequest(dto: Any): TracksSearchResponse {
        if (dto !is TracksSearchRequest) {
            return TracksSearchResponse(emptyList()).apply { resultCode = 400 }
        }
        return try {
            val response = itunesApi.search(dto.expression)
            TracksSearchResponse(response.results).apply { resultCode = 200 }
        } catch (e: Throwable) {
            TracksSearchResponse(emptyList()).apply { resultCode = -1 }
        }
    }

    override suspend fun getById(trackId: Long): TrackDto? {
        return try {
            itunesApi.lookup(trackId).results.firstOrNull()
        } catch (e: Throwable) {
            null
        }
    }
}
