package com.mris.technologies.browser.engine

import android.content.Context
import org.mozilla.geckoview.GeckoRuntime

object GeckoRuntimeProvider {
    @Volatile
    private var runtime: GeckoRuntime? = null

    fun getOrCreate(context: Context): GeckoRuntime {
        return runtime ?: synchronized(this) {
            runtime ?: GeckoRuntime.create(context.applicationContext).also {
                runtime = it
            }
        }
    }
}
