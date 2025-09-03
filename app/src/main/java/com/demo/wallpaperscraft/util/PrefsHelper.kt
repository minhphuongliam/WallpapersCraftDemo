package com.demo.wallpaperscraft.util

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class PrefsHelper(context: Context) {

    companion object {
        private const val PREFS_FILENAME = "app_prefs"
        private const val KEY_IS_FIRST_RUN = "is_first_run"
        private const val KEY_SCREEN_WIDTH = "screen_width"
        private const val KEY_SCREEN_HEIGHT = "screen_height"
    }

    private val prefs: SharedPreferences = context.getSharedPreferences(PREFS_FILENAME, Context.MODE_PRIVATE)

    // Sử dụng property delegate để tự động hóa getter/setter
    var isFirstRun: Boolean by BooleanPreference(prefs, KEY_IS_FIRST_RUN, true)

    var screenWidth: Int by IntPreference(prefs, KEY_SCREEN_WIDTH, 0)

    var screenHeight: Int by IntPreference(prefs, KEY_SCREEN_HEIGHT, 0)

}

// Bạn có thể tạo các lớp Delegate này trong cùng file hoặc file riêng để tái sử dụng
// (Đây là một kỹ thuật nâng cao nhưng rất hiệu quả)
private class BooleanPreference(private val prefs: SharedPreferences, private val key: String, private val defaultValue: Boolean) {
    operator fun getValue(thisRef: Any?, property: kotlin.reflect.KProperty<*>): Boolean {
        return prefs.getBoolean(key, defaultValue)
    }

    operator fun setValue(thisRef: Any?, property: kotlin.reflect.KProperty<*>, value: Boolean) {
        prefs.edit { putBoolean(key, value) }
    }
}

private class IntPreference(private val prefs: SharedPreferences, private val key: String, private val defaultValue: Int) {
    operator fun getValue(thisRef: Any?, property: kotlin.reflect.KProperty<*>): Int {
        return prefs.getInt(key, defaultValue)
    }

    operator fun setValue(thisRef: Any?, property: kotlin.reflect.KProperty<*>, value: Int) {
        prefs.edit{putInt(key, value)}
    }
}