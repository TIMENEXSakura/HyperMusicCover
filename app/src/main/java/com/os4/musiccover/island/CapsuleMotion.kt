package com.os4.musiccover.island

/** Horizontal displacement in dp. The second peak coincides with the second haptic tick. */
internal object CapsuleMotion {
    const val DURATION = 275L
    fun shake(ms: Long): Float {
        if (ms <= 0 || ms >= DURATION) return 0f
        val t = ms.toFloat() / DURATION
        val envelope = 1f - t * t
        return (3.4 * envelope * envelope * kotlin.math.sin(ms * 1.5 * Math.PI / CapsuleHapticSequence.SECOND_TICK_DELAY_MS)).toFloat()
    }

    fun shadeAlpha(expansion: Float): Float {
        val t = (expansion / 0.16f).coerceIn(0f, 1f)
        return 1f - t * t * (3f - 2f * t)
    }
}
