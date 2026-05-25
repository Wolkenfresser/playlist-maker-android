package com.practicum.myapplication.ui.playlists

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.practicum.myapplication.R
import com.practicum.myapplication.data.network.Track
import com.practicum.myapplication.ui.components.TrackCardItem

@Composable
fun PlaylistDetailsScreen(
    viewModel: PlaylistDetailsViewModel,
    onNavigateBack: () -> Unit,
    onOpenTrack: (Long) -> Unit
) {
    val state by viewModel.state.collectAsState()
    val playlist = state.playlist
    var trackToDelete by remember { mutableStateOf<Track?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.back),
                contentDescription = "Назад",
                modifier = Modifier
                    .size(16.dp)
                    .clickable { onNavigateBack() }
            )
        }

        if (playlist == null) {
            Spacer(modifier = Modifier.height(16.dp))
            Text("Плейлист не найден", modifier = Modifier.padding(16.dp))
            return@Column
        }

        AsyncImage(
            model = playlist.coverUri,
            placeholder = painterResource(id = R.drawable.ic_music),
            error = painterResource(id = R.drawable.ic_music),
            fallback = painterResource(id = R.drawable.ic_music),
            contentDescription = playlist.name,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
        )

        Text(
            text = playlist.name,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A1B22),
            modifier = Modifier.padding(start = 16.dp, top = 12.dp)
        )
        if (playlist.description.isNotBlank()) {
            Text(
                text = playlist.description,
                fontSize = 14.sp,
                color = Color(0xFF1A1B22),
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
        Text(
            text = "${playlist.trackCount} треков",
            fontSize = 13.sp,
            color = Color(0xFF7A7C81),
            modifier = Modifier.padding(start = 16.dp, top = 4.dp, bottom = 8.dp)
        )

        if (state.tracks.isEmpty()) {
            Text(
                text = "В этом плейлисте ещё нет треков",
                color = Color(0xFF7A7C81),
                modifier = Modifier.padding(16.dp)
            )
        } else {
            LazyColumn(modifier = Modifier.fillMaxWidth()) {
                items(state.tracks) { track ->
                    TrackCardItem(
                        track = track,
                        onClick = { onOpenTrack(track.trackId) },
                        onLongClick = { trackToDelete = track }
                    )
                    HorizontalDivider(thickness = 0.5.dp)
                }
            }
        }
    }

    val pending = trackToDelete
    if (pending != null) {
        AlertDialog(
            onDismissRequest = { trackToDelete = null },
            title = { Text("Удалить трек") },
            text = { Text("Хотите удалить трек из плейлиста?") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.removeTrack(pending.trackId)
                    trackToDelete = null
                }) {
                    Text("Удалить")
                }
            },
            dismissButton = {
                TextButton(onClick = { trackToDelete = null }) {
                    Text("Отмена")
                }
            }
        )
    }
}
