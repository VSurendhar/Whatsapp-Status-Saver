package com.voiddevelopers.wastatussaver.core.analytics

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import com.google.firebase.analytics.FirebaseAnalytics

class FirebaseAnalyticsClient(private val context: Context) : Analytics {

    private var firebaseAnalytics: FirebaseAnalytics? = null

    @SuppressLint("MissingPermission")
    override fun init() {
        if (firebaseAnalytics != null) return
        firebaseAnalytics = FirebaseAnalytics.getInstance(context)
    }

    override fun track(eventName: String, properties: Map<String, Any?>) {
        val params = if (properties.isEmpty()) null else properties.toBundle(includeNulls = false)
        firebaseAnalytics?.logEvent(eventName, params)
    }

    override fun setSuperProperties(properties: Map<String, Any?>) {
        val params = if (properties.isEmpty()) null else properties.toBundle(includeNulls = true)
        firebaseAnalytics?.setDefaultEventParameters(params)
    }

    private fun Map<String, Any?>.toBundle(includeNulls: Boolean): Bundle = Bundle().apply {
        forEach { (key, value) ->
            when (value) {
                null -> if (includeNulls) putString(key, null)
                is String -> putString(key, value.take(MAX_PARAM_VALUE_LENGTH))
                is Int -> putLong(key, value.toLong())
                is Long -> putLong(key, value)
                is Float -> putDouble(key, value.toDouble())
                is Double -> putDouble(key, value)
                is Boolean -> putString(key, value.toString())
                else -> putString(key, value.toString().take(MAX_PARAM_VALUE_LENGTH))
            }
        }
    }

    private companion object {
        const val MAX_PARAM_VALUE_LENGTH = 100
    }
}
