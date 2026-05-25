package com.practicum.myapplication.data.storage

import android.content.Context
import android.net.Uri
import androidx.core.net.toUri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

/**
 * Копирует выбранную пользователем обложку (content:// uri) во внутреннее
 * хранилище приложения и возвращает постоянный file:// uri.
 * Это нужно, чтобы обложка не пропадала после перезапуска приложения,
 * т.к. доступ к content:// uri теряется.
 */
class ImageStorage(private val context: Context) {

    suspend fun saveCover(sourceUri: String): String? = withContext(Dispatchers.IO) {
        try {
            val uri = Uri.parse(sourceUri)
            val dir = File(context.filesDir, COVERS_DIR)
            if (!dir.exists()) dir.mkdirs()
            val file = File(dir, "cover_${System.currentTimeMillis()}.jpg")
            context.contentResolver.openInputStream(uri)?.use { input ->
                FileOutputStream(file).use { output ->
                    input.copyTo(output)
                }
            } ?: return@withContext null
            file.toUri().toString()
        } catch (e: Exception) {
            null
        }
    }

    companion object {
        private const val COVERS_DIR = "playlist_covers"
    }
}
