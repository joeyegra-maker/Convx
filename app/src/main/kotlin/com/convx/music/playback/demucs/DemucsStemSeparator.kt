package com.convx.music.playback.demucs

import android.content.Context
import android.os.Build
import android.os.PowerManager
import java.io.File

/**
 * Phone-safe Demucs stem separation scaffold (Phase 1).
 *
 * Full ONNX/TFLite inference is intentionally not bundled: the model is several
 * hundred MB and would bloat the APK. Stems are produced on demand, only for the
 * outro (<=30s) of the current track and the intro (<=30s) of the next track,
 * on a background thread, cached per song id, and gated by thermal/battery state.
 * Until a model is downloaded and validated, [isReady] is false and callers
 * must fall back to the normal AutoMix/crossfade path.
 */
object DemucsStemSeparator {

    const val MAX_SEGMENT_SECONDS = 30

    fun cacheDir(context: Context): File =
        File(context.cacheDir, "demucs_stems").apply { mkdirs() }

    fun isReady(context: Context): Boolean = DemucsModelDownloader.isDownloaded(context)

    fun notReadyReason(context: Context): String =
        if (!DemucsModelDownloader.isDownloaded(context)) "model not downloaded" else "ready"

    fun thermalOrBatteryGuard(context: Context): String? {
        val pm = context.getSystemService(Context.POWER_SERVICE) as? PowerManager
        if (pm != null && Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && pm.isPowerSaveMode) {
            return "battery saver"
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val thermal = pm?.currentThermalStatus ?: PowerManager.THERMAL_STATUS_NONE
            if (thermal >= PowerManager.THERMAL_STATUS_MODERATE) return "thermal"
        }
        return null
    }

    fun clearOldCache(context: Context, keepSongIds: Set<String>) {
        val dir = cacheDir(context)
        dir.listFiles()?.forEach { f ->
            if (keepSongIds.none { f.name.startsWith(it) }) f.delete()
        }
    }
}
