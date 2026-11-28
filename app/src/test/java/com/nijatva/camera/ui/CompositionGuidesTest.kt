package com.nijatva.camera.ui

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CompositionGuidesTest {

    @Test
    fun `off draws nothing`() {
        assertTrue(CompositionGuide.shapes(CompositionGuide.OFF).isEmpty())
    }

    @Test
    fun `every shape stays inside the frame`() {
        CompositionGuide.values().forEach { guide ->
            CompositionGuide.shapes(guide).forEach { (cx, cy, r) ->
                assertTrue("$guide centre x", cx - r >= -0.001f && cx + r <= 1.001f)
                assertTrue("$guide centre y", cy - r >= -0.001f && cy + r <= 1.001f)
                assertTrue("$guide radius", r > 0f && r < 0.5f)
            }
        }
    }

    @Test
    fun `centre guide is centred and close-up is the widest`() {
        val centre = CompositionGuide.shapes(CompositionGuide.CENTER).single()
        assertEquals(0.5f, centre.first, 0.0001f)
        assertEquals(0.5f, centre.second, 0.0001f)

        val closeUp = CompositionGuide.shapes(CompositionGuide.CLOSE_UP).maxOf { it.third }
        val centreR = CompositionGuide.shapes(CompositionGuide.CENTER).single().third
        assertTrue(closeUp > centreR)
    }

    @Test
    fun `high angle puts the subject high, aerial puts it low`() {
        val high = CompositionGuide.shapes(CompositionGuide.HIGH_ANGLE).first().second
        val aerial = CompositionGuide.shapes(CompositionGuide.AERIAL).first().second
        assertTrue("high angle should sit above the middle", high < 0.5f)
        assertTrue("aerial should sit below the middle", aerial > 0.5f)
    }

    @Test
    fun `next cycles through every guide and comes back`() {
        var guide = CompositionGuide.OFF
        repeat(CompositionGuide.values().size) { guide = CompositionGuide.next(guide) }
        assertEquals(CompositionGuide.OFF, guide)
    }
}
