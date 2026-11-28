package com.nijatva.camera.ui

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class VolumeKeysTest {

    @Test
    fun `zoom in and out are inverses`() {
        val zoomed = VolumeKeyAction.zoomAfter(1f, zoomIn = true, maxZoom = 8f)
        val back = VolumeKeyAction.zoomAfter(zoomed, zoomIn = false, maxZoom = 8f)
        assertEquals(1f, back, 0.0001f)
    }

    @Test
    fun `zoom never goes below 1x or past the lens`() {
        assertEquals(1f, VolumeKeyAction.zoomAfter(1f, zoomIn = false, maxZoom = 8f), 0.0001f)
        val maxed = VolumeKeyAction.zoomAfter(7.5f, zoomIn = true, maxZoom = 8f)
        assertEquals(8f, maxed, 0.0001f)
    }

    @Test
    fun `a lens that cannot zoom stays at 1x`() {
        assertEquals(1f, VolumeKeyAction.zoomAfter(1f, zoomIn = true, maxZoom = 1f), 0.0001f)
    }

    @Test
    fun `nothing is passed through, the other two are consumed`() {
        assertFalse(VolumeKeyAction.consumes(VolumeKeyAction.NONE))
        assertTrue(VolumeKeyAction.consumes(VolumeKeyAction.SHUTTER))
        assertTrue(VolumeKeyAction.consumes(VolumeKeyAction.ZOOM))
    }

    @Test
    fun `next cycles and returns`() {
        var action = VolumeKeyAction.SHUTTER
        repeat(VolumeKeyAction.values().size) { action = VolumeKeyAction.next(action) }
        assertEquals(VolumeKeyAction.SHUTTER, action)
    }
}
