package com.nijatva.camera.grade

import kotlin.math.pow

/**
 * Puts back the colour that auto-exposure takes away.
 *
 * When AE opens up a dark scene the sensor is pushed, and a pushed sensor loses
 * chroma before it loses luma: shadows go grey-brown, skin goes flat, and the photo
 * looks desaturated even though the exposure is right. AGC exposes a slider for it,
 * and this is the same idea.
 *
 * It is honest about what it is: an approximation, weighted by luma, not a per-frame
 * measurement of how far AE pushed this particular capture. It lifts chroma where the
 * loss is worst - shadows and low midtones - and leaves highlights alone, so a bright
 * sky does not gain colour it never had.
 */
object ChromaRestore {

    /** Gain applied to chroma at a given display luma, for an amount in 0..1. */
    fun gain(luma: Float, amount: Float): Float {
        val a = amount.coerceIn(0f, 1f)
        if (a <= 0f) return 1f
        val l = luma.coerceIn(0f, 1f)
        // Weight rises as luma falls, and is 0 at white: (1 - l)^2 is 1 in black,
        // 0.25 at mid-grey, 0 at white.
        val weight = (1f - l).pow(2)
        return 1f + a * MAX_BOOST * weight
    }

    /** The most chroma can be multiplied, at black with the slider at full. */
    const val MAX_BOOST = 0.6f
}
