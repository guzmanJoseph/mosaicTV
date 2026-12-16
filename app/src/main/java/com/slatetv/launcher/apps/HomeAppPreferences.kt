package com.slatetv.launcher.apps

import android.content.Context

/** Stores only the app lineup; unrelated launcher preferences stay untouched. */
object HomeAppPreferences {
    private const val FILE_NAME = "home_app_preferences"
    private const val KEY_PACKAGES = "selected_packages"

    fun load(context: Context): List<String>? =
        context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)
            .getString(KEY_PACKAGES, null)
            ?.lineSequence()
            ?.map(String::trim)
            ?.filter(String::isNotEmpty)
            ?.distinct()
            ?.take(8)
            ?.toList()

    fun save(context: Context, packageNames: List<String>) {
        context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_PACKAGES, packageNames.distinct().take(8).joinToString("\n"))
            .apply()
    }

    fun restoreDefault(context: Context) {
        context.getSharedPreferences(FILE_NAME, Context.MODE_PRIVATE)
            .edit()
            .remove(KEY_PACKAGES)
            .apply()
    }
}
