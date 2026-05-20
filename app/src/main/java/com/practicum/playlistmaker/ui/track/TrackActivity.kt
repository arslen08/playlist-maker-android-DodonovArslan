package com.practicum.playlistmaker.ui.track

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage

class TrackActivity : ComponentActivity() {

    private val viewModel by viewModels<TrackViewModel> {
        TrackViewModel.getViewModelFactory("123")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TrackScreen(viewModel)
        }
    }
}

@Composable
fun TrackScreen(viewModel: TrackViewModel) {
    val screenState by viewModel.trackScreenState.collectAsState()

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        when (val state = screenState) {
            is TrackScreenState.Content -> {
                TrackScreenContent(viewModel, state)
            }

            is TrackScreenState.Loading -> {
                CircularProgressIndicator()
            }
        }
    }
}

@Composable
fun TrackScreenContent(
    viewModel: TrackViewModel,
    screenState: TrackScreenState.Content,
) {
    val playerStatus by viewModel.playerStatusState.collectAsState()

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        AsyncImage(
            model = screenState.trackModel.pictureUrl,
            contentDescription = null,
            modifier = Modifier.size(240.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = screenState.trackModel.name,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = screenState.trackModel.author,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Слайдер с прогрессом проигрывания
        Slider(
            value = playerStatus.progress,
            onValueChange = { newPosition -> viewModel.seek(newPosition) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Кнопка Play/Pause
        Button(
            onClick = {
                if (playerStatus.isPlaying) {
                    viewModel.pause()
                } else {
                    viewModel.play()
                }
            }
        ) {
            val buttonIcon = if (playerStatus.isPlaying) {
                Icons.Default.Pause
            } else {
                Icons.Default.PlayArrow
            }
            Icon(imageVector = buttonIcon, contentDescription = null)
        }
    }
}