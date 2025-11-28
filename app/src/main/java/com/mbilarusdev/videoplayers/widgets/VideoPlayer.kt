package com.mbilarusdev.videoplayers.widgets

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.mbilarusdev.videoplayers.R

@Composable
fun VideoPlayer(
    player: ExoPlayer,
    index: Int,
    activePlayerIndex: MutableState<Int>,
) {
    Box(modifier = Modifier.fillMaxWidth(), Alignment.Center) {
        AndroidView(
            factory = { ctx -> PlayerView(ctx).apply {
                this.player = player
                useController = false
                keepScreenOn = true
                isClickable = false
                isFocusable = false
            }},

            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(ratio = 16f / 9f)
        )

        IconButton(onClick = {
            activePlayerIndex.value = index
        }) {
            Icon(
                contentDescription = "Toggle sound",
                painter = painterResource(id = if (activePlayerIndex.value != index) R.drawable.outline_volume_up_24 else R.drawable.outline_volume_off_24),
                tint = Color.Black.copy(alpha = 0.4f)
            )
        }
    }
}