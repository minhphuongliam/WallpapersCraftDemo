package com.demo.wallpaperscraft.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.demo.wallpaperscraft.data.model.Wallpaper
import com.demo.wallpaperscraft.databinding.ItemFeedBinding
import com.demo.wallpaperscraft.util.AppConfig
import com.demo.wallpaperscraft.util.ScreenUtils

class WallpaperAdapter(private val onItemClick: (Wallpaper) -> Unit
): ListAdapter<Wallpaper, WallpaperAdapter.WallpaperViewHolder>(WallpaperDiffCallback()) {

    // lưu chiều rộng, ratio
    private var itemWidth: Int = 0
    private var screenAspectRatio: Float = 16f/9f //default 16:
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): WallpaperViewHolder {
        // Tính toán chiều rộng 1 lần để tối ưu layout
        if (itemWidth == 0) {
            val screenWidth = ScreenUtils.getScreenWidth(parent.context)
            // Lấy padding của RecyclerView nếu có
            val parentPadding = parent.paddingLeft + parent.paddingRight
            itemWidth = (screenWidth - parentPadding) / AppConfig.GRID_COLUMN // độ rộng 1 item

            screenAspectRatio = ScreenUtils.getScreenAspectRatio(parent.context)
            android.util.Log.d("AdapterRatio", "Calculated Screen Aspect Ratio: $screenAspectRatio")
        }

        val binding = ItemFeedBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return WallpaperViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WallpaperViewHolder, position: Int) {
        holder.bind(getItem(position))
        }
        // Load ảnh preview vào viewholder trong danh sách
        inner class WallpaperViewHolder(private val binding: ItemFeedBinding) : RecyclerView.ViewHolder(binding.root){
            fun bind(wallpaper: Wallpaper){

                // Set chiều cao động cho item
                val itemHeight = (itemWidth * screenAspectRatio).toInt()
                itemView.layoutParams.height = itemHeight

                Glide.with(itemView.context)
                    .load(wallpaper.previewUrl)
                    .centerCrop()
                    .into(binding.imageItemView)

                // Tạm thời chưa xử lý premium, sẽ thêm sau
                binding.imageItemPrice.visibility = if (wallpaper.isPremium) View.VISIBLE else View.GONE

                itemView.setOnClickListener { onItemClick(wallpaper) }
            }
        }
    // override khi nào recycler cần vẽ lại
    class WallpaperDiffCallback: DiffUtil.ItemCallback<Wallpaper>(){
        // cùng 1 entity
        override fun areItemsTheSame(
            oldItem: Wallpaper,
            newItem: Wallpaper
        ): Boolean {
            return oldItem.id == newItem.id
        }
        // thuộc tính chưa thay đổi
        override fun areContentsTheSame(
            oldItem: Wallpaper,
            newItem: Wallpaper
        ): Boolean {
            return oldItem == newItem
        }
    }
}
