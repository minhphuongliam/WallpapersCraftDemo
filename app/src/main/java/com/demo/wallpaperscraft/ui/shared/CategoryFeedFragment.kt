package com.demo.wallpaperscraft.ui.shared

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.demo.wallpaperscraft.data.model.ImageType
import com.demo.wallpaperscraft.data.model.SortType
import com.demo.wallpaperscraft.databinding.FragmentCategoryFeedBinding
import com.demo.wallpaperscraft.ui.adapter.WallpaperAdapter
import com.demo.wallpaperscraft.ui.base.BaseFragment
import com.demo.wallpaperscraft.util.AppConfig
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class CategoryFeedFragment : BaseFragment<FragmentCategoryFeedBinding>(
    FragmentCategoryFeedBinding::inflate){
    private val viewModel : WallpaperGridViewModel by viewModels()
    private lateinit var wallpaperAdapter: WallpaperAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()

        //kéo để refresh
        binding.contentRefresh.setOnRefreshListener {
            viewModel.loadWallpapers(forceRefresh = true)
        }
    }

    private fun setupRecyclerView(){
        // Khi click 1 ảnh
        wallpaperAdapter = WallpaperAdapter{ wallpaper ->
            // TODO CHÈN LOGIC ĐẾN DETAIL SCREEN
            Toast.makeText(context, "Clicked on ${wallpaper.id}", Toast.LENGTH_SHORT).show()
        }

        //Thêm  danh sách recycler
        binding.contentList.apply {
            adapter = wallpaperAdapter
            layoutManager = GridLayoutManager(context, AppConfig.GRID_COLUMN)

            //THêm scroll listener load thêm dữ liệu
            addOnScrollListener(object: RecyclerView.OnScrollListener() {
                override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                    super.onScrolled(recyclerView, dx, dy)
                    // Nếu ảnh hiển thị cuối cùng còn <=6 cái so với số ảnh đã load cái thì load thêm
                    val layoutManager = recyclerView.layoutManager as GridLayoutManager
                    val totalItemCount =    layoutManager.itemCount // số ảnh đã load và adapter
                    val lastVisibleItem = layoutManager.findLastVisibleItemPosition() // vị trí của ảnh cuối đang hiển thị
                    if (totalItemCount <= lastVisibleItem + AppConfig.PREFETCH_THRESHOLD)
                    {
                        viewModel.loadWallpapers(forceRefresh = false)
                    }

                }
            })
        }
    }
    // Quan sát dữ liệu từ ViewModel
    // Cập nhật UI dựa trên StateUI
    private fun observeViewModel(){
        viewLifecycleOwner.lifecycleScope.launch {
        // collect stateFlow uiState --> logic tương ứng
            viewModel.uiState.collect { state ->
                //load cái refresh icon trên đỉnh trong trường hợp không phải loading lần đầu
                binding.contentRefresh.isRefreshing = state is UiState.Loading && wallpaperAdapter.currentList.isNotEmpty()

                when (state) {
                    is UiState.Loading -> {
                        if(wallpaperAdapter.currentList.isEmpty()){
                            binding.progress.visibility = View.VISIBLE
                            binding.contentList.visibility = View.GONE
                            binding.errorView.visibility = View.GONE
                            binding.contentEmpty.visibility = View.GONE
                        }
                    }
                    is UiState.Success -> {
                        binding.progress.visibility = View.GONE
                        binding.errorView.visibility = View.GONE
                        binding.contentList.visibility = if (state.wallpapers.isEmpty()) View.GONE else View.VISIBLE
                        binding.contentEmpty.visibility = if (state.wallpapers.isEmpty()) View.VISIBLE else View.GONE
                        wallpaperAdapter.submitList(state.wallpapers)
                    }
                    is UiState.Error -> {
                        binding.progress.visibility = View.GONE
                        if(wallpaperAdapter.currentList.isEmpty()){
                            binding.errorView.visibility = View.VISIBLE
                        } else {
                            Toast.makeText(context, state.message, Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            }
        }
    }
    companion object {
        // Sử dụng const để trình biên dịch có thể nội tuyến hóa các giá trị này
        const val ARG_CATEGORY_ID = "arg_category_id"
        const val ARG_SORT_BY = "arg_sort_by"
        const val ARG_IMAGE_TYPES = "arg_image_types"

        fun newInstance(categoryId: Int, sortBy: SortType, imageTypes: List<ImageType>): CategoryFeedFragment {
            return CategoryFeedFragment().apply {
                arguments = bundleOf(
                    ARG_CATEGORY_ID to categoryId,
                    ARG_SORT_BY to sortBy.name, // Truyền tên của enum
                    ARG_IMAGE_TYPES to imageTypes.map { it.name }.toTypedArray()
                )
            }
        }
    }

}