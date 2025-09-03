package com.demo.wallpaperscraft.util

import com.demo.wallpaperscraft.data.model.ImageType

object AppConfig {
    const val GRID_COLUMN =  3// Số cột cho view ảnh dạng lưới
    const val IMAGE_PAGE_SIZE = 21 // số ảnh mỗi lần load
    const val PREFETCH_THRESHOLD = 6  // số item còn lại trước khi load tiếp

    //ratio màn hình
    const val DEFAULT_SCREEN_HEIGHT_RATIO = 16
    const val DEFAULT_SCREEN_WIDTH_RATIO  = 9

    // ID đặc biệt cho các feed không thuộc category cụ thể
    const val HOME_FEED_CATEGORY_ID = -1
    const val EXCLUSIVE_FEED_CATEGORY_ID = -2 // Dùng ID khác để phân biệt

    // Định nghĩa các bộ lọc
    val HOME_FEED_TYPES = listOf(ImageType.FREE)
    val EXCLUSIVE_FEED_TYPES = listOf(ImageType.PREMIUM)
    val CATEGORY_FEED_TYPES = listOf(ImageType.FREE, ImageType.PREMIUM)
    val SEARCH_FEED_TYPES = listOf(ImageType.FREE, ImageType.PREMIUM)

}