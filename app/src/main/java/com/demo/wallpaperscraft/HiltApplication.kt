package com.demo.wallpaperscraft

import android.app.Application
import com.demo.wallpaperscraft.util.PrefsHelper
import com.demo.wallpaperscraft.util.ScreenUtils
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class HiltApplication : Application(){

    @Inject
    lateinit var prefsHelper: PrefsHelper

    override fun onCreate() {
        setTheme(R.style.CraftTheme)
        super.onCreate()
        // Thực hiện logic kiểm tra một lần duy nhất khi app khởi động
        setupOneTimePreferences()

        // Khởi tạo các SDK khác ở đây (Firebase, Analytics...)
    }

    private fun setupOneTimePreferences() {
        // Chỉ lấy và lưu kích thước màn hình nếu nó chưa được lưu
        if (prefsHelper.screenWidth == 0 || prefsHelper.screenHeight == 0) {
            prefsHelper.screenWidth = ScreenUtils.getScreenWidth(this)
            prefsHelper.screenHeight = ScreenUtils.getScreenHeight(this)
        }

        // Logic kiểm tra first run cũng có thể đặt ở đây
        // if (prefsHelper.isFirstRun) {
        //     // Làm gì đó cho lần chạy đầu tiên
        //     prefsHelper.isFirstRun = false
        // }
    }
}