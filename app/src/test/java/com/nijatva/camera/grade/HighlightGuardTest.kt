package com.nijatva.camera.grade

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HighlightGuardTest {

    @Test
    fun `midtones keep their colour`() {
        assertEquals(1f, HighlightGuard.weight(0f), 0.0001f)
        assertEquals(1f, HighlightGuard.weight(0.5f), 0.0001f)
        assertEquals(1f, HighlightGuard.weight(HighlightGuard.FADE_START), 0.0001f)
    }

    @Test
    fun `white keeps none`() {
        assertEquals(0f, HighlightGuard.weight(HighlightGuard.FADE_END), 0.0001f)
        assertEquals(0f, HighlightGuard.weight(1f), 0.0001f)
    }

    @Test
    fun `the fade never goes back up`() {
        var previous = 2f
        var i = 0
        while (i <= 100) {
            val w = HighlightGuard.weight(i / 100f)
            assertTrue("weight rose at $i", w <= previous + 0.0001f)
            previous = w
            i++
        }
    }

    @Test
    fun `it is smooth at both ends`() {
        // A step at the seam would draw a visible line across a sky gradient.
        val before = HighlightGuard.weight(HighlightGuard.FADE_START - 0.01f)
        val at = HighlightGuard.weight(HighlightGuard.FADE_START)
        val justAfter = HighlightGuard.weight(HighlightGuard.FADE_START + 0.01f)
        assertTrue("jump at the start", (before - justAfter) < 0.05f)
        assertEquals(1f, at, 0.0001f)

        val nearEnd = HighlightGuard.weight(HighlightGuard.FADE_END - 0.01f)
        assertTrue("should be almost gone just before the end", nearEnd < 0.02f)
    }

    @Test
    fun `out of range values are clamped, not trusted`() {
        assertEquals(1f, HighlightGuard.weight(-3f), 0.0001f)
        assertEquals(0f, HighlightGuard.weight(9f), 0.0001f)
    }
}
