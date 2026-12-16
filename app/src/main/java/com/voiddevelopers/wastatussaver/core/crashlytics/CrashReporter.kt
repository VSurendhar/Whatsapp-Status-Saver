package com.voiddevelopers.wastatussaver.core.crashlytics

import com.google.firebase.crashlytics.CustomKeysAndValues
import com.google.firebase.crashlytics.FirebaseCrashlytics
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Thin wrapper around [FirebaseCrashlytics] for non-fatal error reporting,
 * custom keys, and breadcrumb logs. Safe to call in unit tests / previews
 * where Firebase may not be initialized.
 */
@Singleton
class CrashReporter @Inject constructor() {

    fun log(message: String) = Companion.log(message)

    fun recordException(throwable: Throwable, keys: Map<String, Any?> = emptyMap()) =
        Companion.recordException(throwable, keys)

    fun setCustomKeys(keys: Map<String, Any?>) = Companion.setCustomKeys(keys)

    companion object {
        private val crashlytics: FirebaseCrashlytics?
            get() = runCatching { FirebaseCrashlytics.getInstance() }.getOrNull()

        fun log(message: String) {
            crashlytics?.log(message)
        }

        fun recordException(throwable: Throwable, keys: Map<String, Any?> = emptyMap()) {
            val instance = crashlytics ?: return
            if (keys.isEmpty()) {
                instance.recordException(throwable)
            } else {
                instance.recordException(throwable, keys.toCustomKeysAndValues())
            }
        }

        fun setCustomKeys(keys: Map<String, Any?>) {
            val instance = crashlytics ?: return
            keys.forEach { (key, value) ->
                when (value) {
                    is Boolean -> instance.setCustomKey(key, value)
                    is Int -> instance.setCustomKey(key, value)
                    is Long -> instance.setCustomKey(key, value)
                    is Float -> instance.setCustomKey(key, value)
                    is Double -> instance.setCustomKey(key, value)
                    is String -> instance.setCustomKey(key, value)
                    null -> instance.setCustomKey(key, "")
                    else -> instance.setCustomKey(key, value.toString())
                }
            }
        }

        private fun Map<String, Any?>.toCustomKeysAndValues(): CustomKeysAndValues =
            CustomKeysAndValues.Builder().apply {
                forEach { (key, value) ->
                    when (value) {
                        is Boolean -> putBoolean(key, value)
                        is Int -> putInt(key, value)
                        is Long -> putLong(key, value)
                        is Float -> putFloat(key, value)
                        is Double -> putDouble(key, value)
                        is String -> putString(key, value)
                        null -> putString(key, "")
                        else -> putString(key, value.toString())
                    }
                }
            }.build()
    }
}
