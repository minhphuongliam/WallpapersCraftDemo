package com.demo.wallpaperscraft.data.model

import androidx.annotation.StringRes
import com.demo.wallpaperscraft.R
import com.demo.wallpaperscraft.util.AppConfig


enum class ImageType(val value: String) {
    FREE("free"),
    PREMIUM("premium")
}

enum class SortType(val value: String) {
    BY_DATE("date"),
    BY_RATING("rating"),
    BY_RANDOM("random")
}

// Enum này sẽ định nghĩa các tab chính
enum class HomeTab(
    @StringRes val titleResId: Int,
    val types: List<ImageType>,
    val defaultSort: SortType
) {
    HOME(R.string.category_tab_home, AppConfig.HOME_FEED_TYPES, SortType.BY_DATE),
    EXCLUSIVE(R.string.category_tab_exclusive, AppConfig.EXCLUSIVE_FEED_TYPES, SortType.BY_RATING)
}