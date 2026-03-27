package hu.bme.aut.android.gyrolab.ui.screens.leaderboard

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import hu.bme.aut.android.gyrolab.data.score.entities.HighScore
import hu.bme.aut.android.gyrolab.ui.common.Backdrop
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter


@Composable
fun LeaderboardScreen(
    viewModel: LeaderboardViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val trackingScores by viewModel.trackingTopTen.collectAsState(initial = emptyList())
    val jumpScores by viewModel.jumpsTopTen.collectAsState(initial = emptyList())

    var showConfirmDialog by remember { mutableStateOf(false) }

    Backdrop(
        showGrid = true,
        showParticles = true
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(10.dp)
                .size(70.dp)
        ) {
            Icon(
                modifier = Modifier.size(50.dp),
                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                tint = MaterialTheme.colorScheme.primary,
                contentDescription = "Back"
            )
        }
        IconButton(
            onClick = { showConfirmDialog = true },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(10.dp)
                .size(70.dp)
        ) {
            Icon(
                modifier = Modifier.size(50.dp),
                imageVector = Icons.Rounded.Delete,
                tint = MaterialTheme.colorScheme.primary,
                contentDescription = "Clear All scores"
            )
        }
        Row(
            modifier = Modifier
                .padding(vertical = 10.dp, horizontal = 30.dp)
                .fillMaxSize(),
            horizontalArrangement = Arrangement.Absolute.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            ScoreColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .scale(0.8f),
                title = "Tracking",
                scores = trackingScores
            )

            ScoreColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .scale(0.8f),
                title = "Jumps",
                scores = jumpScores
            )
        }
    }

    if (showConfirmDialog) {
        AlertDialog(
            modifier = Modifier
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.primary,
                    shape = RoundedCornerShape(24.dp)
                ),
            shape = RoundedCornerShape(24.dp),
            onDismissRequest = { showConfirmDialog = false },
            title = { Text("Clear all scores?") },
            text = { Text("This will permanently remove ALL stored high scores.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.clearAllScores()
                        showConfirmDialog = false
                    }
                ) {
                    Text("Confirm", style = MaterialTheme.typography.labelSmall)
                }
            },
            dismissButton = {
                TextButton(onClick = { showConfirmDialog = false }) {
                    Text("Cancel", style = MaterialTheme.typography.labelSmall)
                }
            }
        )
    }
}

@Composable
private fun ScoreColumn(
    modifier: Modifier = Modifier,
    title: String,
    scores: List<HighScore>
) {
    Column(
        modifier = modifier
            .padding(16.dp)
    ) {

        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .padding(bottom = 12.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        scores.forEachIndexed { index, score ->
            ScoreRow(
                rank = index + 1,
                username = score.userName,
                score = score.score,
                timestamp = score.timestamp
            )
        }
    }
}

@Composable
private fun ScoreRow(
    rank: Int,
    username: String,
    score: Int,
    timestamp: Long
) {
    val formattedTime = remember(timestamp) {
        val formatter = DateTimeFormatter.ofPattern("yyyy.MM.dd. HH:mm")
        Instant.ofEpochMilli(timestamp)
            .atZone(ZoneId.systemDefault())
            .format(formatter)
            .split(" ")
    }

    Card(
        modifier = Modifier
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(12.dp)
            ),
        shape = RoundedCornerShape(12.dp),
        colors = CardColors(
            containerColor = MaterialTheme.colorScheme.background,
            contentColor = MaterialTheme.colorScheme.onBackground,
            disabledContainerColor = MaterialTheme.colorScheme.background,
            disabledContentColor = MaterialTheme.colorScheme.onBackground
        )
    ) {
        Row(
            modifier = Modifier
                .padding(vertical = 6.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "$rank.",
                modifier = Modifier.width(60.dp),
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(username, style = MaterialTheme.typography.labelLarge)
                Text(
                    "on ${formattedTime[0]} at ${formattedTime[1]}",
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 10.sp
                )
            }
            Text(
                score.toString(),
                modifier = Modifier.width(120.dp),
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )
        }
    }
    Spacer(modifier = Modifier.height(6.dp))
}