package hu.bme.aut.android.gyrolab.ui.screens.menu

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import hu.bme.aut.android.gyrolab.R
import hu.bme.aut.android.gyrolab.model.controls.Input
import hu.bme.aut.android.gyrolab.model.controls.scale
import hu.bme.aut.android.gyrolab.ui.common.Backdrop

@Composable
fun MenuScreen(
    modifier: Modifier = Modifier,
    viewModel: MenuScreenViewModel = hiltViewModel(),
    onTrackingGamemode: () -> Unit,
    onJumpsGamemode: () -> Unit,
    onSettings: () -> Unit,
    onLeaderboard: () -> Unit,
) {
    val offset = viewModel.tiltReadings.collectAsState(
        initial = Input(0f, 0f)
    ).value
    val offsetWithSmoothing =
        offset.scale(1 - viewModel.smoothing) + viewModel.lastReadings.scale(viewModel.smoothing)
    viewModel.lastReadings = offsetWithSmoothing

    val backgroundOffset = offsetWithSmoothing.scale(5f)
    val centerButtonsOffset = offsetWithSmoothing.scale(30f)
    val cornerButtonsOffset = offsetWithSmoothing.scale(10f)

    Backdrop(
        modifier = modifier.offset(backgroundOffset.x.dp, backgroundOffset.y.dp),
        showGrid = true,
        showParticles = true
    )
    Box(
        modifier = modifier
            .fillMaxSize()
    ) {
        Row(
            modifier = modifier
                .align(Alignment.Center)
                .height(175.dp)
                .offset(centerButtonsOffset.x.dp, centerButtonsOffset.y.dp)
        ) {
            Button(
                modifier = Modifier
                    .aspectRatio(1f)
                    .fillMaxHeight()
                    .padding(12.dp),
                onClick = onTrackingGamemode,
            ) {
                Icon(
                    modifier = Modifier.size(125.dp),
                    painter = painterResource(id = R.drawable.tracking),
                    tint = MaterialTheme.colorScheme.onPrimary,
                    contentDescription = "Play tracking game"
                )
            }
            Button(
                modifier = Modifier
                    .aspectRatio(1f)
                    .fillMaxHeight()
                    .padding(12.dp),
                onClick = onJumpsGamemode,
            ) {
                Icon(
                    modifier = Modifier.size(125.dp),
                    painter = painterResource(id = R.drawable.jumps),
                    tint = MaterialTheme.colorScheme.onPrimary,
                    contentDescription = "Play jumps game"
                )
            }
        }
        IconButton(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(10.dp)
                .size(70.dp)
                .offset(x = (cornerButtonsOffset.x).dp, y = cornerButtonsOffset.y.dp),
            onClick = onSettings
        ) {
            Icon(
                modifier = Modifier.size(50.dp),
                imageVector = Icons.Rounded.Settings,
                tint = MaterialTheme.colorScheme.primary,
                contentDescription = "App settings"

            )
        }
        IconButton(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(10.dp)
                .size(70.dp)
                .offset(x = cornerButtonsOffset.x.dp, y = cornerButtonsOffset.y.dp),
            onClick = onLeaderboard
        ) {
            Icon(
                modifier = Modifier.size(50.dp),
                painter = painterResource(id = R.drawable.leaderboard),
                tint = MaterialTheme.colorScheme.primary,
                contentDescription = "Leaderboards"
            )
        }
    }

}