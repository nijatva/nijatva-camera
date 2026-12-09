package com.nijatva.camera.grade

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ChromaRestoreTest {

    @Test
    fun `zero leaves the frame alone`() {
        assertEquals(1f, ChromaRestore.gain(0f, 0f), 0.0001f)
        assertEquals(1f, ChromaRestore.gain(0.5f, 0f), 0.0001f)
        assertEquals(1f, ChromaRestore.gain(1f, 0f), 0.0001f)
    }

    @Test
    fun `highlights are never lifted`() {
        assertEquals(1f, ChromaRestore.gain(1f, 1f), 0.0001f)
        val nearWhite = ChromaRestore.gain(0.95f, 1f)
        assertTrue("0.95 should barely move, was $nearWhite", nearWhite < 1.01f)
    }

    @Test
    fun `shadows gain the most`() {
        val black = ChromaRestore.gain(0f, 1f)
        val mid = ChromaRestore.gain(0.5f, 1f)
        assertEquals(1f + ChromaRestore.MAX_BOOST, black, 0.0001f)
        assertTrue(mid < black)
        assertTrue(mid > 1f)
    }

    @Test
    fun `more amount means more gain, and it never runs away`() {
        val quarter = ChromaRestore.gain(0.2f, 0.25f)
        val full = ChromaRestore.gain(0.2f, 1f)
        assertTrue(full > quarter)
        assertTrue(full <= 1f + ChromaRestore.MAX_BOOST + 0.0001f)
    }

    @Test
    fun `amount is clamped rather than trusted`() {
        assertEquals(ChromaRestore.gain(0.3f, 1f), ChromaRestore.gain(0.3f, 5f), 0.0001f)
        assertEquals(ChromaRestore.gain(0.3f, 0f), ChromaRestore.gain(0.3f, -2f), 0.0001f)
    }
}
