package com.example.farm.audit

import com.facesdk.facerecognitionsdk.kit.FaceLimits

/**
 * Farm labour attendance: the numbers that decide what counts as a pass.
 * These are starting points. Tune them on photos from the devices you will really use.
 */
object Policy {
    const val MATCH = 0.78f
    const val LIVENESS = 0.50f
    const val COOLDOWN_SEC = 6
    const val MAX_FAILS = 4
    const val FRAME_GAP_MS = 600L
    const val NOUN = "worker"
    const val ID_LABEL = "gang no."

    val limits = FaceLimits(match = MATCH, liveness = LIVENESS)
}
