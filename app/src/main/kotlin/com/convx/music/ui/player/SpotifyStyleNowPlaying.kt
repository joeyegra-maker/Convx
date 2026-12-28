package com.convx.music.ui.player

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.convx.music.ui.component.BottomSheetState
import coil3.compose.AsyncImage
import com.convx.music.LocalPlayerConnection
import com.convx.music.playback.PlayerConnection

@Composable
fun SpotifyStyleNowPlaying(
    state: BottomSheetState,
    navController: NavController,
    modifier: Modifier = Modifier,
) {
    val pc = LocalPlayerConnection.current ?: return
    val ui = rememberPlayerUiState(pc)
    val mediaMetadata by ui.mediaMetadata
    val isPlaying by ui.isPlaying
    Column(
        modifier = modifier.fillMaxSize().background(Color(0xFF121212)).padding(16.dp),
    ) {
        AsyncImage(
            model = mediaMetadata?.thumbnailUrl,
            contentDescription = mediaMetadata?.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth().aspectRatio(1f).clip(RoundedCornerShape(8.dp)),
        )
        Spacer(Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(mediaMetadata?.title ?: "", color = Color.White, fontWeight = FontWeight.Bold)
                Text(mediaMetadata?.artists?.joinToString { it.name } ?: "", color = Color.Gray)
            }
            IconButton(onClick = {}) { Icon(Icons.Default.FavoriteBorder, contentDescription = "Like", tint = Color.White) }
        }
        Spacer(Modifier.height(8.dp))
        LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(mediaMetadata?.duration?.let { formatTime(it * 1000L) } ?: "", color = Color.Gray)
            Text("", color = Color.Gray)
        }
        Spacer(Modifier.height(16.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            IconButton(onClick = {}) { Icon(Icons.Default.Shuffle, contentDescription = "Shuffle", tint = Color.White) }
            IconButton(onClick = { pc.seekToPrevious() }) { Icon(Icons.Default.SkipPrevious, contentDescription = "Prev", tint = Color.White) }
            IconButton(onClick = { if (isPlaying) pc.pause() else pc.play() }) {
                Icon(if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow, contentDescription = "Play", tint = Color.White)
            }
            IconButton(onClick = { pc.seekToNext() }) { Icon(Icons.Default.SkipNext, contentDescription = "Next", tint = Color.White) }
            IconButton(onClick = {}) { Icon(Icons.Default.Repeat, contentDescription = "Repeat", tint = Color.White) }
        }
        Spacer(Modifier.height(16.dp))
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(12.dp)) {
                Text("Lyrics")
                Text("Lyrics card", color = Color.Gray)
            }
        }
    }
}

private fun formatTime(ms: Long): String {
    val s = ms / 1000
    return "%d:%02d".format(s / 60, s % 60)
}
