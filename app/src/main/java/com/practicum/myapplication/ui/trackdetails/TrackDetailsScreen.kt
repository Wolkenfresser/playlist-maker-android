package com.practicum.myapplication.ui.trackdetails

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.practicum.myapplication.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackDetailsScreen(
    viewModel: TrackDetailsViewModel,
    onNavigateBack: () -> Unit,
    onCreatePlaylist: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current
    var showSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
    ) {
        Icon(
            painter = painterResource(id = R.drawable.back),
            contentDescription = "Назад",
            modifier = Modifier
                .size(16.dp)
                .clickable { onNavigateBack() }
        )

        val track = state.track
        if (track == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Трек не найден")
            }
            return@Column
        }

        Spacer(modifier = Modifier.height(24.dp))

        AsyncImage(
            model = ImageRequest.Builder(context)
                .data(track.coverArtwork)
                .crossfade(true)
                .build(),
            placeholder = painterResource(id = R.drawable.ic_music),
            error = painterResource(id = R.drawable.ic_music),
            fallback = painterResource(id = R.drawable.ic_music),
            contentDescription = track.trackName,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(8.dp))
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = track.trackName,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A1B22)
        )
        Text(
            text = track.artistName,
            fontSize = 14.sp,
            color = Color(0xFF1A1B22)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.add),
                contentDescription = "Добавить в плейлист",
                tint = Color(0xFF3772E7),
                modifier = Modifier
                    .size(40.dp)
                    .clickable { showSheet = true }
            )

            Icon(
                painter = painterResource(
                    id = if (track.isFavorite) R.drawable.favorite else R.drawable.favorite_border
                ),
                contentDescription = "В избранное",
                tint = if (track.isFavorite) Color(0xFFFF5252) else Color(0xFFAEAFB4),
                modifier = Modifier
                    .size(40.dp)
                    .clickable { viewModel.toggleFavorite() }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        InfoRow("Длительность", track.trackTime)
        if (track.collectionName.isNotBlank()) InfoRow("Альбом", track.collectionName)
        InfoRow("Год", track.releaseYear)
        InfoRow("Жанр", track.primaryGenreName)
        InfoRow("Страна", track.country)
    }

    if (showSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSheet = false },
            sheetState = sheetState
        ) {
            Column(modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp)) {
                Text(
                    text = "Добавить в плейлист",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(16.dp)
                )
                Text(
                    text = "+ Новый плейлист",
                    fontSize = 16.sp,
                    color = Color(0xFF3772E7),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            showSheet = false
                            onCreatePlaylist()
                        }
                        .padding(16.dp)
                )
                LazyColumn(modifier = Modifier.height(280.dp)) {
                    items(state.playlists) { playlist ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    viewModel.addToPlaylist(playlist) { added, name ->
                                        val msg = if (added) {
                                            "Добавлено в плейлист $name"
                                        } else {
                                            "Трек уже добавлен в плейлист $name"
                                        }
                                        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                                    }
                                    showSheet = false
                                }
                                .padding(horizontal = 16.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            AsyncImage(
                                model = playlist.coverUri,
                                placeholder = painterResource(id = R.drawable.ic_music),
                                error = painterResource(id = R.drawable.ic_music),
                                fallback = painterResource(id = R.drawable.ic_music),
                                contentDescription = playlist.name,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(RoundedCornerShape(4.dp))
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(playlist.name, fontWeight = FontWeight.SemiBold)
                                Text(
                                    "${playlist.trackCount} треков",
                                    fontSize = 12.sp,
                                    color = Color(0xFF7A7C81)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 13.sp, color = Color(0xFFAEAFB4))
        Text(text = value, fontSize = 13.sp, color = Color(0xFF1A1B22))
    }
}
