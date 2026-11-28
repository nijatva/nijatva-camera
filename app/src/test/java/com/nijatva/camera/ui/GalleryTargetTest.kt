package com.nijatva.camera.ui

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GalleryTargetTest {

    @Test
    fun `auto prefers the suite gallery, then photos`() {
        val packages = GalleryTarget.packages(GalleryTarget.AUTO)
        assertEquals(GalleryTarget.PKG_NIJATVA, packages.first())
        assertEquals(GalleryTarget.PKG_PHOTOS, packages.last())
    }

    @Test
    fun `system means let android choose`() {
        assertTrue(GalleryTarget.packages(GalleryTarget.SYSTEM).isEmpty())
    }

    @Test
    fun `a named target offers only itself`() {
        assertEquals(listOf(GalleryTarget.PKG_NIJATVA), GalleryTarget.packages(GalleryTarget.NIJATVA_GALLERY))
        assertEquals(listOf(GalleryTarget.PKG_PHOTOS), GalleryTarget.packages(GalleryTarget.PHOTOS))
    }

    @Test
    fun `next cycles and returns`() {
        var target = GalleryTarget.AUTO
        repeat(GalleryTarget.values().size) { target = GalleryTarget.next(target) }
        assertEquals(GalleryTarget.AUTO, target)
    }
}
