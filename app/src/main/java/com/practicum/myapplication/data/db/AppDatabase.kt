package com.practicum.myapplication.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.practicum.myapplication.data.db.dao.PlaylistDao
import com.practicum.myapplication.data.db.dao.TrackDao
import com.practicum.myapplication.data.db.entity.PlaylistEntity
import com.practicum.myapplication.data.db.entity.PlaylistTrackEntity
import com.practicum.myapplication.data.db.entity.TrackEntity

@Database(
    entities = [TrackEntity::class, PlaylistEntity::class, PlaylistTrackEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun trackDao(): TrackDao
    abstract fun playlistDao(): PlaylistDao
}
