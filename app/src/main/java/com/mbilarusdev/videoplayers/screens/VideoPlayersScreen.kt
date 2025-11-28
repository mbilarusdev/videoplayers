package com.mbilarusdev.videoplayers.screens

import android.content.Context
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import com.mbilarusdev.videoplayers.widgets.VideoPlayer
import com.mbilarusdev.videoplayers.Constants

@Composable
fun createMultipleExoPlayers(count: Int, context: Context): List<ExoPlayer> {
    return List(count) { remember { ExoPlayer.Builder(context).build() } }
}
@Composable
fun VideoPlayersScreen() {
    val context = LocalContext.current

    val players = createMultipleExoPlayers(2, context)

    val activePlayerIndex = remember { mutableIntStateOf(0) }

    LaunchedEffect(activePlayerIndex.intValue) {
        players.forEachIndexed { idx, player ->
            if(idx==activePlayerIndex.intValue) {
                player.volume=1f
            } else {
                player.volume=0f
            }
        }
    }

    LaunchedEffect(Unit) {
        players.forEachIndexed { idx, player ->
            val videoNum = idx+1
            player.setMediaItems(listOf(MediaItem.fromUri("${Constants.ASSET_URI_PREFIX}video$videoNum.mp4")))
            player.prepare()
            player.play()
        }
    }

    Scaffold(
        content = { innerPadding ->
            Column(modifier = Modifier.padding(innerPadding)) {
                players.forEachIndexed { idx, player ->
                    if(idx > 0) {
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                    VideoPlayer(player = player, idx, activePlayerIndex)
                }
            }
        },
        modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)
    )
}