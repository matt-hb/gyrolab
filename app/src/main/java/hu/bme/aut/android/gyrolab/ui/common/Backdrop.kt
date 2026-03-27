package hu.bme.aut.android.gyrolab.ui.common

import androidx.compose.animation.core.EaseOut
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import kotlin.random.Random

@Composable
fun Backdrop(
    modifier: Modifier = Modifier,
    showGrid: Boolean = false,
    showParticles: Boolean = false
) {
    val backgroundColor = MaterialTheme.colorScheme.background
    val primaryColor = MaterialTheme.colorScheme.primary
    val primary10 = primaryColor.copy(alpha = 0.1f)
    val primary20 = primaryColor.copy(alpha = 0.2f)

    Canvas(
        modifier = modifier
            .fillMaxSize()
    ) {
        drawRect(
            color = backgroundColor
        )
    }

    if (showGrid) {
        Canvas(
            modifier = modifier
                .fillMaxSize()
        ) {
            val width = size.width
            val height = size.height

            val gridSize = 300f

            var x = (width % gridSize) / 2f - gridSize
            while (x <= width + gridSize) {
                drawLine(
                    color = primary10,
                    start = Offset(x, -gridSize),
                    end = Offset(x, height + gridSize),
                    strokeWidth = 10f
                )
                x += gridSize
            }

            var y = (height % gridSize) / 2f - gridSize
            while (y <= height + gridSize) {
                drawLine(
                    color = primary10,
                    start = Offset(-gridSize, y),
                    end = Offset(width + 2 * gridSize, y),
                    strokeWidth = 10f
                )
                y += gridSize
            }
        }
    }

    if (showParticles) {
        val particles = remember {
            List(30) {
                Particle(
                    listOf(
                        primary10,
                        primary20,
                    ).random()
                )
            }
        }

        val infiniteTransition = rememberInfiniteTransition(label = "particles")
        val timeMillis by infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(150000, easing = EaseOut),
                repeatMode = RepeatMode.Reverse
            ),
            label = "positionProgress"
        )
        
        Canvas(
            modifier = modifier
                .fillMaxSize()
        ) {
            val width = size.width
            val height = size.height

            particles.forEach { particle ->
                var rawX = (particle.x + (particle.velX * timeMillis))
                var rawY = (particle.y + (particle.velY * timeMillis))

                if (rawX < -0.2f) rawX += 1.4f
                else if (rawX > 1.2f) rawX -= 1.4f
                if (rawY < -0.2f) rawY += 1.4f
                else if (rawY > 1.2f) rawY -= 1.4f

                val currentX = rawX * width
                val currentY = rawY * height

                drawCircle(
                    color = particle.color,
                    radius = particle.size,
                    center = Offset(currentX, currentY)
                )
            }
        }
    }

}

private class Particle(val color: Color) {
    val x = Random.nextFloat()
    val y = Random.nextFloat()
    val velX = (Random.nextFloat() - 0.5f) * 10f
    val velY = (Random.nextFloat() - 0.5f) * 10f
    val size = Random.nextFloat() * 100f + 150f
}
