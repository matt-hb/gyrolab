package hu.bme.aut.android.gyrolab.ui.screens.game

import android.graphics.PointF
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import hu.bme.aut.android.gyrolab.ui.common.Backdrop
import kotlin.math.min

@Composable
fun GameScreen(
    modifier: Modifier = Modifier,
    viewModel: BaseGameViewModel,
    onBack: () -> Unit = {},
) {
    val state = viewModel.gameState.collectAsStateWithLifecycle().value
    val targetColor = MaterialTheme.colorScheme.primary
    val crosshairColor = MaterialTheme.colorScheme.onPrimary
    val crosshairSize = viewModel.settings.crosshairSize

    if (state.gamePhase == Phase.POST_GAME) {
        Backdrop(
            showGrid = true,
            showParticles = true
        )
    } else {
        Backdrop(
            showGrid = true,
            showParticles = false
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .clickable(
                enabled = state.gamePhase == Phase.PLAYING,
                onClick = { viewModel.tryIncreaseScore() },
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
            )
    ) {
        if (state.gamePhase == Phase.LOADING) {
            LinearProgressIndicator(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth()
                    .height(8.dp)
            )
        }
        if (state.gamePhase == Phase.COUNTDOWN) {
            Text(
                text = state.countdown.toString(),
                modifier = Modifier
                    .align(Alignment.Center)
                    .offset(y = (-40).dp),
                style = MaterialTheme.typography.titleLarge,
                fontSize = 68.sp
            )
        }
        if (state.gamePhase == Phase.PLAYING || state.gamePhase == Phase.COUNTDOWN) {
            Canvas(
                modifier = modifier
                    .padding(10.dp)
                    .aspectRatio(MAP_WIDTH / MAP_HEIGHT)
                    .align(Alignment.Center)
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(12.dp)
                    ),
            ) {
                val width = size.width - 12.dp.toPx() // inner padding
                val height = size.height - 12.dp.toPx() // inner padding

                for (target in state.targets) {
                    drawCircle(
                        color = targetColor,
                        radius = viewModel.hitboxSize.toCanvasDistance(width, height),
                        center = target.toCanvasOffset(width, height, 12.dp.toPx())
                    )
                }

                drawCircle(
                    color = crosshairColor,
                    radius = crosshairSize.dp.toPx() * 4,
                    center = state.crosshair.toCanvasOffset(width, height, 12.dp.toPx())
                )

            }
        }
        if (state.gamePhase != Phase.LOADING) {
            Text(
                text = state.timeLeft.toString() + " s",
                modifier = modifier
                    .align(Alignment.TopStart)
                    .padding(20.dp),
                style = MaterialTheme.typography.labelLarge,
                color = if (state.timeLeft in listOf(1, 3, 5)) targetColor else crosshairColor
            )
            Text(
                text = String.format("%04d", state.score),
                modifier = modifier
                    .align(Alignment.TopEnd)
                    .padding(20.dp),
                style = MaterialTheme.typography.labelLarge,
            )
        }
        if (state.gamePhase == Phase.POST_GAME) {
            var name by remember { mutableStateOf("") }
            Card(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(20.dp)
                    .border(
                        width = 1.dp,
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(12.dp)
                    ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                ) {
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Enter name") },
                        singleLine = true,
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row {
                        Button(
                            onClick = {
                                onBack()
                            },
                        ) {
                            Text("Cancel")
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Button(
                            onClick = {
                                if (name.isNotBlank()) {
                                    viewModel.submitScore(name)
                                    onBack()
                                }
                            },
                            enabled = name.isNotBlank()
                        ) {
                            Text("Submit")
                        }
                    }
                }
            }
        }
    }
}

fun PointF.toCanvasOffset(
    canvasWidth: Float,
    canvasHeight: Float,
    innerPadding: Float
): Offset {
    val scale = min(canvasWidth / MAP_WIDTH, canvasHeight / MAP_HEIGHT)

    val canvasX = canvasWidth / 2 + innerPadding / 2 + x * scale
    val canvasY = canvasHeight / 2 + innerPadding / 2 + y * scale

    return Offset(canvasX, canvasY)
}

fun Float.toCanvasDistance(
    canvasWidth: Float,
    canvasHeight: Float,
): Float {
    val scale = min(canvasWidth / MAP_WIDTH, canvasHeight / MAP_HEIGHT)

    return this * scale
}