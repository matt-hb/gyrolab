package hu.bme.aut.android.gyrolab.ui.screens.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import hu.bme.aut.android.gyrolab.data.settings.UserSettings
import hu.bme.aut.android.gyrolab.ui.common.Backdrop

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
    onBack: () -> Unit
) {
    val settings =
        viewModel.settings.collectAsStateWithLifecycle(
            UserSettings(
                xOffset = Float.NEGATIVE_INFINITY,
                yOffset = Float.NEGATIVE_INFINITY,
                sensitivity = -1f,
                crosshairSize = -1f
            )
        ).value
    var sens by remember { mutableFloatStateOf(settings.sensitivity) }
    if (sens == -1f) sens = settings.sensitivity
    var crosshair by remember { mutableFloatStateOf(settings.crosshairSize) }
    if (crosshair == -1f) crosshair = settings.crosshairSize
    var xoff by remember { mutableFloatStateOf(settings.xOffset) }
    if (xoff == Float.NEGATIVE_INFINITY) xoff = settings.xOffset
    var yoff by remember { mutableFloatStateOf(settings.yOffset) }
    if (yoff == Float.NEGATIVE_INFINITY) yoff = settings.yOffset

    Backdrop(
        showGrid = true,
        showParticles = false
    )

    Box {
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
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .padding(horizontal = 80.dp, vertical = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "X offset: " + String.format(
                        "%.2f", if (xoff == Float.NEGATIVE_INFINITY) 0f else xoff
                    ),
                    style = MaterialTheme.typography.labelSmall,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .padding(end = 6.dp)
                        .width(120.dp)
                )
                Slider(
                    modifier = modifier
                        .fillMaxWidth(),
                    value = xoff,
                    onValueChange = { newX -> xoff = newX },
                    onValueChangeFinished = { viewModel.changeXOffset(xoff) },
                    valueRange = -1f..1f,
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Y offset: " + String.format(
                        "%.2f", if (yoff == Float.NEGATIVE_INFINITY) 0f else yoff
                    ),
                    style = MaterialTheme.typography.labelSmall,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .padding(end = 4.dp)
                        .width(120.dp)
                )
                Slider(
                    modifier = modifier
                        .fillMaxWidth(),
                    value = yoff,
                    onValueChange = { newY -> yoff = newY },
                    onValueChangeFinished = { viewModel.changeYOffset(yoff) },
                    valueRange = -1f..1f,
                )
            }
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .padding(bottom = 16.dp)
            ) {
                Button(
                    modifier = Modifier.padding(end = 8.dp),
                    onClick = {
                        xoff = Float.NEGATIVE_INFINITY
                        yoff = Float.NEGATIVE_INFINITY
                        settings.xOffset = xoff
                        settings.yOffset = yoff
                        viewModel.saveOffset()
                    },
                ) {
                    Text(
                        modifier = Modifier.padding(end = 4.dp),
                        text = "Measure Offset",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Icon(
                        imageVector = Icons.Rounded.Edit,
                        contentDescription = "Measure Offset"
                    )
                }
                Button(
                    modifier = Modifier.padding(start = 8.dp),
                    onClick = { xoff = 0f; yoff = 0f; viewModel.clearOffset() },
                ) {
                    Text(
                        modifier = Modifier.padding(end = 4.dp),
                        text = "Reset Offset",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = "Reset Offset"
                    )
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Sensitivity: " + String.format("%.2f", sens),
                    style = MaterialTheme.typography.labelSmall,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .padding(end = 4.dp)
                        .width(120.dp)
                )
                Button(
                    modifier = Modifier
                        .padding(end = 4.dp)
                        .width(120.dp),
                    onClick = { sens = 1f; viewModel.resetSensitivity() },
                ) {
                    Text(
                        modifier = Modifier.padding(end = 4.dp),
                        text = "Reset",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = "Reset Sensitivity"
                    )
                }
                Slider(
                    value = sens,
                    onValueChange = { newSens -> sens = newSens },
                    onValueChangeFinished = { viewModel.changeSensitivity(sens) },
                    valueRange = 0.01f..4f,
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Crosshair size: " + String.format("%.2f", crosshair),
                    style = MaterialTheme.typography.labelSmall,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .padding(end = 4.dp)
                        .width(120.dp)
                )
                Button(
                    modifier = Modifier
                        .padding(end = 4.dp)
                        .width(120.dp),
                    onClick = { crosshair = 1f; viewModel.resetCrosshairSize() },
                ) {
                    Text(
                        modifier = Modifier.padding(end = 4.dp),
                        text = "Reset",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                    Icon(
                        imageVector = Icons.Rounded.Refresh,
                        contentDescription = "Reset Sensitivity"
                    )
                }
                Slider(
                    value = crosshair,
                    onValueChange = { newCrosshair -> crosshair = newCrosshair },
                    onValueChangeFinished = { viewModel.changeCrosshairSize(crosshair) },
                    valueRange = 0.01f..2f,
                )
            }
            ThemeColorPickerRow(
                backgroundColor = settings.backgroundColor,
                targetColor = settings.targetColor,
                crosshairColor = settings.crosshairColor,
                onBackgroundColorChanged = { viewModel.changeBackgroundColor(it) },
                onTargetColorChanged = { viewModel.changeTargetColor(it) },
                onCrosshairColorChanged = { viewModel.changeCrosshairColor(it) }
            )
        }
    }
}

@Composable
fun ThemeColorPickerRow(
    backgroundColor: Color,
    targetColor: Color,
    crosshairColor: Color,
    onBackgroundColorChanged: (Color) -> Unit,
    onTargetColorChanged: (Color) -> Unit,
    onCrosshairColorChanged: (Color) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            modifier = Modifier
                .fillMaxHeight(),
            onClick = {
                val defaults = UserSettings()
                onBackgroundColorChanged(defaults.backgroundColor)
                onTargetColorChanged(defaults.targetColor)
                onCrosshairColorChanged(defaults.crosshairColor)
            }
        ) {
            Text(
                modifier = Modifier.padding(end = 4.dp),
                text = "Reset Theme Colors",
                style = MaterialTheme.typography.labelSmall,
            )
            Icon(
                imageVector = Icons.Rounded.Refresh,
                contentDescription = "Reset Theme Colors"
            )
        }

        SingleColorPicker(
            label = "Background",
            color = backgroundColor,
            onColorChanged = onBackgroundColorChanged
        )

        SingleColorPicker(
            label = "Target",
            color = targetColor,
            onColorChanged = onTargetColorChanged
        )

        SingleColorPicker(
            label = "Crosshair",
            color = crosshairColor,
            onColorChanged = onCrosshairColorChanged
        )
    }
}

@Composable
private fun SingleColorPicker(
    label: String,
    color: Color,
    onColorChanged: (Color) -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(color)
                .border(2.dp, MaterialTheme.colorScheme.onPrimary, RoundedCornerShape(12.dp))
                .clickable { showDialog = true }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(label, style = MaterialTheme.typography.titleLarge)
    }

    if (showDialog) {
        ColorPickerDialog(
            initialColor = color,
            onDismiss = { showDialog = false },
            onColorSelected = { newColor ->
                onColorChanged(newColor)
                showDialog = false
            }
        )
    }
}

@Composable
fun ColorPickerDialog(
    initialColor: Color,
    onDismiss: () -> Unit,
    onColorSelected: (Color) -> Unit
) {
    var red by remember { mutableStateOf(initialColor.red) }
    var green by remember { mutableStateOf(initialColor.green) }
    var blue by remember { mutableStateOf(initialColor.blue) }

    AlertDialog(
        modifier = Modifier
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(24.dp)
            ),
        shape = RoundedCornerShape(24.dp),
        onDismissRequest = onDismiss,
        text = {
            Column {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(red, green, blue))
                )

                Spacer(Modifier.height(16.dp))

                ColorSlider("R", red) { red = it }
                ColorSlider("G", green) { green = it }
                ColorSlider("B", blue) { blue = it }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onColorSelected(Color(red, green, blue))
                }
            ) { Text("OK") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
private fun ColorSlider(
    label: String,
    value: Float,
    onValueChange: (Float) -> Unit
) {
    Column {
        Text("$label: ${(value * 255).toInt()}", style = MaterialTheme.typography.labelSmall)
        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = 0f..1f
        )
    }
}