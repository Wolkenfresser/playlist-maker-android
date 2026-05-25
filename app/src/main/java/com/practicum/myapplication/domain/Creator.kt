package com.practicum.myapplication.domain

import android.content.Context
import androidx.room.Room
import com.practicum.myapplication.data.PlaylistRepositoryImpl
import com.practicum.myapplication.data.datastore.SearchHistoryStorage
import com.practicum.myapplication.data.db.AppDatabase
import com.practicum.myapplication.data.network.ItunesApi
import com.practicum.myapplication.data.network.RetrofitNetworkClient
import com.practicum.myapplication.data.network.TracksRepositoryImpl
import com.practicum.myapplication.data.storage.ImageStorage
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object Creator {
    private const val ITUNES_BASE_URL = "https://itunes.apple.com/"

    private lateinit var appContext: Context

    private val database: AppDatabase by lazy {
        Room.databaseBuilder(appContext, AppDatabase::class.java, "playlist_maker.db").build()
    }

    private val itunesApi: ItunesApi by lazy {
        Retrofit.Builder()
            .baseUrl(ITUNES_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ItunesApi::class.java)
    }

    fun init(context: Context) {
        appContext = context.applicationContext
    }

    fun getTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(
            RetrofitNetworkClient(itunesApi),
            database.trackDao(),
            SearchHistoryStorage(appContext)
        )
    }

    fun getPlaylistRepository(): PlaylistRepository {
        return PlaylistRepositoryImpl(database.playlistDao())
    }

    fun getImageStorage(): ImageStorage = ImageStorage(appContext)
}
