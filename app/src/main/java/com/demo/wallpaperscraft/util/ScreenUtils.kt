package com.demo.wallpaperscraft.util

import android.content.Context
import android.os.Build
import android.util.DisplayMetrics
import android.view.WindowManager
import androidx.core.content.ContextCompat

object ScreenUtils {

    fun getScreenWidth(context: Context): Int {
        val windowManager = ContextCompat.getSystemService(context, WindowManager::class.java)

        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            // Dành cho Android 11 (API 30) trở lên
            windowManager?.currentWindowMetrics?.bounds?.width() ?: 0
        } else {
            // Dành cho các phiên bản cũ hơn
            val displayMetrics = android.util.DisplayMetrics()
            @Suppress("DEPRECATION")
            windowManager?.defaultDisplay?.getMetrics(displayMetrics)
            displayMetrics.widthPixels
        }
    }

    fun getScreenHeight(context: Context): Int {
        val windowManager = ContextCompat.getSystemService(context, WindowManager::class.java)

        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            // Dành cho Android 11 (API 30) trở lên
            windowManager?.currentWindowMetrics?.bounds?.height() ?: 0
        } else {
            // Dành cho các phiên bản cũ hơn
            val displayMetrics = android.util.DisplayMetrics()
            @Suppress("DEPRECATION")
            windowManager?.defaultDisplay?.getMetrics(displayMetrics)
            displayMetrics.heightPixels
        }
    }

    fun getScreenAspectRatio(context: Context): Float {
        val width = getScreenWidth(context).toFloat()
        val height = getScreenHeight(context).toFloat()
        return if (width > 0) height / width else 16f / 9f // Fallback về 16:9 nếu có lỗi
    }
}