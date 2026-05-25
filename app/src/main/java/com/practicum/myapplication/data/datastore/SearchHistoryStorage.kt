package com.practicum.myapplication.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

private val Context.searchHistoryDataStore by preferencesDataStore(name = "search_history")

class SearchHistoryStorage(private val context: Context) {

    private val key = stringPreferencesKey("history_ids")
    private val maxSize = 10

    suspend fun getHistoryIds(): List<Long> {
        val raw = context.searchHistoryDataStore.data.first()[key].orEmpty()
        return if (raw.isBlank()) emptyList() else raw.split(",").mapNotNull { it.toLongOrNull() }
    }

    suspend fun addTrack(trackId: Long) {
        context.searchHistoryDataStore.edit { prefs ->
            val current = prefs[key].orEmpty()
                .split(",")
                .mapNotNull { it.toLongOrNull() }
                .toMutableList()
            current.remove(trackId)
            current.add(0, trackId)
            prefs[key] = current.take(maxSize).joinToString(",")
        }
    }

    suspend fun clear() {
        context.searchHistoryDataStore.edit { it.remove(key) }
    }
}
