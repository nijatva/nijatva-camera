package com.nijatva.camera.ui

/**
 * What the volume keys do while the camera is open.
 *
 * A hard shutter button is the one hardware control a phone camera has, and what it should
 * do is a matter of taste: some people shoot with it, some zoom with it, some want it left
 * alone so the phone volume still works. AGC offers the same three choices.
 */
enum class VolumeKeyAction(val label: String) {
    SHUTTER("Shutter"),
    ZOOM("Zoom"),
    NONE("Nothing"),
    ;

    companion object {
        fun next(current: VolumeKeyAction): VolumeKeyAction {
            val values = values()
            return values[(current.ordinal + 1) % values.size]
        }

        /** True when the key press should be consumed rather than passed to the system. */
        fun consumes(action: VolumeKeyAction): Boolean = action != NONE

        /**
         * The zoom factor after a key press, clamped by the lens. `zoomIn` is volume-up.
         * Kept here, as a pure function, so the arithmetic is testable without a device.
         */
        fun zoomAfter(current: Float, zoomIn: Boolean, maxZoom: Float): Float {
            val step = if (zoomIn) 1.5f else 1f / 1.5f
            return (current * step).coerceIn(1f, maxZoom.coerceAtLeast(1f))
        }
    }
}
