package com.practicum.myapplication.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.practicum.myapplication.data.db.entity.TrackEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TrackDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(track: TrackEntity)

    @Query("DELETE FROM track_table WHERE trackId = :trackId")
    suspend fun deleteById(trackId: Long)

    @Query("SELECT * FROM track_table ORDER BY addedAt DESC")
    fun getAll(): Flow<List<TrackEntity>>

    @Query("SELECT trackId FROM track_table")
    fun getFavoriteIds(): Flow<List<Long>>
}
