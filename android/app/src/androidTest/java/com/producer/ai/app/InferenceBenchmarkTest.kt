package com.producer.ai.app

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.Build
import android.util.Log
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.runBlocking
import org.junit.Assume.assumeTrue
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.system.measureTimeMillis

/**
 * Měření výkonu on-device inference (PRO-02). Není to regresní test:
 * bez modelu v assets se přeskočí a výsledky jen loguje (BENCHMARK ...).
 * Postup a záznam výsledků: docs/MERENI-ON-DEVICE.md
 */
@RunWith(AndroidJUnit4::class)
class InferenceBenchmarkTest {

    private fun batteryPercent(context: Context): Int {
        val intent = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        val level = intent?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
        val scale = intent?.getIntExtra(BatteryManager.EXTRA_SCALE, -1) ?: -1
        return if (level >= 0 && scale > 0) level * 100 / scale else -1
    }

    @Test
    fun benchmarkInference() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val hasModel = runCatching {
            context.assets.list("")?.contains("gemma-it-2b-int4.tflite") == true
        }.getOrDefault(false)
        assumeTrue("model gemma-it-2b-int4.tflite není v assets, měření se přeskakuje", hasModel)

        val service = LyricsEditorService(context)
        val batteryBefore = batteryPercent(context)
        val initMs = measureTimeMillis {
            val result = service.initialize()
            assumeTrue("inicializace modelu selhala: ${result.exceptionOrNull()}", result.isSuccess)
        }

        val sample = """
            Jedna lajna o městě, co nikdy nespí,
            druhá o snech, co se ráno zase vrací,
            třetí hledá rým, co do beatu sedí,
            čtvrtá to uzavře, ať se lidi baví.
        """.trimIndent()

        val times = mutableListOf<Long>()
        repeat(5) {
            val ms = measureTimeMillis {
                runBlocking { service.analyzeLyrics(sample, "", "AUTO") }
            }
            times += ms
        }
        service.release()
        val median = times.sorted()[times.size / 2]
        Log.i(
            "BENCHMARK",
            "device=${Build.MANUFACTURER} ${Build.MODEL} android=${Build.VERSION.RELEASE} " +
                "initMs=$initMs medianMs=$median runsMs=$times " +
                "batteryBefore=$batteryBefore batteryAfter=${batteryPercent(context)}"
        )
    }
}
