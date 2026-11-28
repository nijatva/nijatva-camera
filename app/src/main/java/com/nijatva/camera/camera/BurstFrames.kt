package com.nijatva.camera.camera

/**
 * How many frames a stacked capture keeps.
 *
 * The engine used to hardcode 8. More frames average noise better but cost memory - each
 * full-resolution YUV frame is about 18 MB - so the range is deliberately narrow and the
 * clamp lives here where it can be tested.
 */
object BurstFrames {
    const val AUTO = 0
    const val MIN = 3
    const val MAX = 12
    const val DEFAULT = 8

    /** The count to actually capture, given the setting. 0 means "whatever we think is best". */
    fun resolve(setting: Int): Int =
        if (setting <= AUTO) DEFAULT else setting.coerceIn(MIN, MAX)

    /** Rough heap cost of a burst, in megabytes, at 1.5 bytes per pixel. */
    fun heapMb(frames: Int, megapixels: Float): Int =
        (frames * megapixels * 1.5f).toInt()
}
