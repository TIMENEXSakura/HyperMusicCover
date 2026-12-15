package com.os4.musiccover.island

import org.junit.Assert.*
import org.junit.Test
import kotlin.math.abs

class CapsuleMotionTest {
    @Test fun shakeReversesDecaysAndStops() {
        assertEquals(0f, CapsuleMotion.shake(0), 0f)
        val a = CapsuleMotion.shake(37)
        val b = CapsuleMotion.shake(CapsuleHapticSequence.SECOND_TICK_DELAY_MS)
        val c = CapsuleMotion.shake(183)
        assertTrue(a > 0 && b < 0 && c > 0 && a > abs(b) && abs(b) > c)
        for (ms in 0L..300L) assertTrue(abs(CapsuleMotion.shake(ms)) <= 3.4f)
        assertEquals(0f, CapsuleMotion.shake(275), 0f)
    }

    @Test fun notificationPanelCoversThePillAndReturnsToRest() {
        assertEquals(1f, CapsuleMotion.shadeAlpha(0f), 0f)
        assertEquals(0.5f, CapsuleMotion.shadeAlpha(.08f), .001f)
        for (i in 16..100) assertEquals(0f, CapsuleMotion.shadeAlpha(i / 100f), 0f)
        assertEquals(1f, CapsuleMotion.shadeAlpha(-.1f), 0f)
    }
}
