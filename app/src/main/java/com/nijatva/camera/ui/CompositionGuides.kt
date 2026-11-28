package com.nijatva.camera.ui

/**
 * Subject-placement guides, the shapes AGC calls High Angle / Aerial / Close-up.
 *
 * Each guide is a list of dashed circles as fractions of the frame: centre x, centre y,
 * radius. Fractions rather than pixels so the same numbers work on any preview size and
 * can be unit tested without a device.
 *
 * These are drawing guides, not detection. Nothing here looks at the scene, and the
 * settings label says so - a guide that pretends to be AI is a lie the user pays for in
 * trust.
 */
enum class CompositionGuide(val label: String) {
    OFF("Off"),
    CENTER("Centre"),
    HIGH_ANGLE("High angle"),
    AERIAL("Aerial"),
    CLOSE_UP("Close-up"),
    ;

    companion object {
        fun next(current: CompositionGuide): CompositionGuide {
            val values = values()
            return values[(current.ordinal + 1) % values.size]
        }

        /**
         * Circles to draw, as (centre x, centre y, radius) in 0..1 frame fractions.
         * An empty list means draw nothing.
         */
        fun shapes(guide: CompositionGuide): List<Triple<Float, Float, Float>> = when (guide) {
            OFF -> emptyList()
            // One ring in the middle: where a face lands on a straight-on portrait.
            CENTER -> listOf(Triple(0.5f, 0.5f, 0.26f))
            // Looking up at someone: the head sits high in the frame.
            HIGH_ANGLE -> listOf(Triple(0.5f, 0.30f, 0.24f))
            // Looking down: the subject sits low, and a second ring marks the horizon.
            AERIAL -> listOf(Triple(0.5f, 0.70f, 0.24f), Triple(0.5f, 0.34f, 0.10f))
            // Macro: a tight ring in the middle, with a smaller one for the focal point.
            CLOSE_UP -> listOf(Triple(0.5f, 0.5f, 0.34f), Triple(0.5f, 0.5f, 0.12f))
        }
    }
}
