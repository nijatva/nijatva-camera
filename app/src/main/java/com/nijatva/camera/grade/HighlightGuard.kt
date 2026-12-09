package com.nijatva.camera.grade

/**
 * Keeps saturation away from the top of the range.
 *
 * A patch project for a much larger camera hit this exact bug: a look's saturation boost
 * pushed one channel past 255 on pixels that were already near white, the clamp flattened
 * it, and the channel ratios changed - so highlights went neon instead of white. The
 * chroma ceiling in ColorGrade limits the *peak* colour difference, but it does not know
 * how close the pixel already is to clipping.
 *
 * So: fade the chroma gain out as luma approaches white. By 0.98 it is gone entirely.
 */
object HighlightGuard {

    /** Chroma multiplier for a pixel at this luma: 1 in the midtones, 0 at white. */
    fun weight(luma: Float): Float {
        val l = luma.coerceIn(0f, 1f)
        if (l <= FADE_START) return 1f
        if (l >= FADE_END) return 0f
        // Smooth, so a gradient in the sky does not show the seam of a linear ramp.
        val t = (l - FADE_START) / (FADE_END - FADE_START)
        val smooth = t * t * (3f - 2f * t)
        return 1f - smooth
    }

    /** Where the fade starts and ends, in display luma. */
    const val FADE_START = 0.80f
    const val FADE_END = 0.98f
}
