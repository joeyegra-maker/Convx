package com.convx.music.playback.demucs

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.io.FileOutputStream

/**
 * Downloads the Demucs ONNX model on first use (not bundled, to keep APK small).
 * Model URL is a placeholder; replace with a real hosted model before shipping.
 */
object DemucsModelDownloader {
    private const val MODEL_URL = "https://example.com/demucs.onnx" // TODO replace
    private const val MODEL_NAME = "demucs.onnx"

    fun modelFile(context: Context): File = File(DemucsStemSeparator.cacheDir(context).parentFile, MODEL_NAME)

    fun isDownloaded(context: Context): Boolean = modelFile(context).exists() && modelFile(context).length() > 0

    suspend fun download(context: Context, onProgress: (Float) -> Unit): Boolean = withContext(Dispatchers.IO) {
        val file = modelFile(context)
        val client = OkHttpClient()
        val req = Request.Builder().url(MODEL_URL).build()
        runCatching {
            client.newCall(req).execute().use { resp ->
                if (!resp.isSuccessful) return@withContext false
                val body = resp.body ?: return@withContext false
                val total = body.contentLength()
                FileOutputStream(file).use { out ->
                    body.byteStream().use { input ->
                        val buf = ByteArray(8192)
                        var read = 0L
                        var n: Int
                        while (input.read(buf).also { n = it } != -1) {
                            out.write(buf, 0, n)
                            read += n
                            if (total > 0) onProgress(read.toFloat() / total)
                        }
                    }
                }
            }
            true
        }.getOrElse { false }
    }
}
