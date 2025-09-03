package com.demo.wallpaperscraft.ui.shared

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demo.wallpaperscraft.data.model.ImageType
import com.demo.wallpaperscraft.data.model.Wallpaper
import com.demo.wallpaperscraft.data.repository.WallpaperRepository
import com.demo.wallpaperscraft.util.AppConfig
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

//  trạng thái
sealed class UiState{
    object Loading : UiState() // trả obj loading nếu load mới / refresh
    data class Success(val wallpapers: List<Wallpaper> ) : UiState()  // trả list wallpaper nếu thành công
    data class Error(val message: String): UiState()// trả message lỗi nếu lỗi
}
@HiltViewModel
class WallpaperGridViewModel @Inject constructor(
    private val wallpaperRepository: WallpaperRepository,
    private val savedStateHandle: SavedStateHandle  // nhận tham số từ NavComponent
) : ViewModel(){

    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState : StateFlow<UiState> = _uiState

    // Lấy tham số khởi tạo từ navigation arguments
    private val categoryId: Int = savedStateHandle.get<Int>("categoryId") ?: -1
    private val sortBy: String = savedStateHandle.get<String>("sortBy") ?: "rating"
    // Nhận mảng các chuỗi từ arguments và chuyển đổi lại thành List<ImageType>
    private val imageTypes: List<ImageType> = savedStateHandle.get<Array<String>>("imageTypes")
        ?.mapNotNull { ImageType.valueOf(it) } ?: AppConfig.CATEGORY_FEED_TYPES

    //Thuộc tính ảnh hưởng logic load
    private var currentOffset = 0
    private var isLoading = false
    private var isLastPage = false
    private val wallpapers = mutableListOf<Wallpaper>()

    init {
        //Tự load lần đầu khi ViewModel được tạo
        loadWallpapers()
    }
    //Hàm load ảnh được update lại
    //Nhận xử lý logic nếu người dùng ép tải lại trang
    fun loadWallpapers(forceRefresh : Boolean = false){

        // Nếu đang load rồi, hoặc là load thêm nhưng đã hết trang thì không làm gì
        if (isLoading || (!forceRefresh && isLastPage)) return

        // Bắt tải lại thì xóa sạch dữ liệu cũ
        if (forceRefresh) {
            currentOffset = 0
            isLastPage = false
            wallpapers.clear()
        }

        viewModelScope.launch {
            isLoading = true
            //Lần đầu load để là  Loading
            if (currentOffset ==0 ){
                _uiState.value = UiState.Loading
            }

            wallpaperRepository.getWallpapers(
                categoryId = categoryId,
                sortBy = sortBy,
                types = imageTypes,
                offset = currentOffset,
                limit = AppConfig.IMAGE_PAGE_SIZE
            ).onSuccess { newWallpapers -> // Nhận ảnh mới, rỗng thì là page cuối, ok thì load
                if(newWallpapers.isEmpty()){
                    isLastPage = true
                }else{
                    // Check loại bỏ ảnh trùng lặp
                    // FilterNot không đổi thứ tự đã sort
                    val currentIds = wallpapers.map {it.id}.toSet()
                    val uniqueNewWallpapers = newWallpapers.filterNot { currentIds.contains(it.id) }

                    wallpapers.addAll(uniqueNewWallpapers)
                    currentOffset = wallpapers.size

                }
                _uiState.value = UiState.Success(wallpapers.toList())

            }.onFailure{
                _uiState.value = UiState.Error("Failed to load wallpapers")
            }
            isLoading = false
        }
    }
}