package com.nijatva.camera.camera

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class BurstFramesTest {

    @Test
    fun `auto means the default`() {
        assertEquals(BurstFrames.DEFAULT, BurstFrames.resolve(BurstFrames.AUTO))
        assertEquals(BurstFrames.DEFAULT, BurstFrames.resolve(-5))
    }

    @Test
    fun `a request outside the range is clamped, not obeyed`() {
        assertEquals(BurstFrames.MIN, BurstFrames.resolve(1))
        assertEquals(BurstFrames.MAX, BurstFrames.resolve(99))
        assertEquals(6, BurstFrames.resolve(6))
    }

    @Test
    fun `heap cost grows with frames and is honest about it`() {
        val eight = BurstFrames.heapMb(8, 12f)
        val twelve = BurstFrames.heapMb(12, 12f)
        assertTrue(twelve > eight)
        // 8 frames of a 12 MP YUV frame is about 144 MB, which is the number that matters.
        assertTrue("8 frames of 12 MP should be ~144 MB, was $eight", eight in 130..160)
    }
}
