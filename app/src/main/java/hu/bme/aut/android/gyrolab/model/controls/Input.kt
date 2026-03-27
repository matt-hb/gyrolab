package hu.bme.aut.android.gyrolab.model.controls

data class Input(
    val x: Float,
    val y: Float

) {
    operator fun plus(b: Input): Input {
        return Input(x + b.x, y + b.y)
    }
}

fun Input.scale(scale: Float): Input {
    return Input(x * scale, y * scale)
}
