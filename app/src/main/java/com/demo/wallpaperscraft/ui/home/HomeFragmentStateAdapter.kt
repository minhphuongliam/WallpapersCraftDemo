package com.demo.wallpaperscraft.ui.home

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.demo.wallpaperscraft.data.model.HomeTab
import com.demo.wallpaperscraft.ui.shared.CategoryFeedFragment
import com.demo.wallpaperscraft.util.AppConfig

//Cung cấp fragment cho ViewPager 2
//VP2 dùng các FragmentStateAdapter, FragmentStateAdapter dùng fragment được tạo làm nguồn cấp
class HomeFragmentStateAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
    private val tabs = HomeTab.entries

    override fun getItemCount(): Int {
        return tabs.size
    }

    override fun createFragment(position: Int): Fragment {
        val tab = tabs[position]

        //Lấy category trả về setup fragment
        val categoryId = when(tab)
        {
            HomeTab.HOME -> AppConfig.HOME_FEED_CATEGORY_ID
            HomeTab.EXCLUSIVE -> AppConfig.EXCLUSIVE_FEED_CATEGORY_ID
        }

        return CategoryFeedFragment.newInstance(
            categoryId = categoryId,
            sortBy = tab.defaultSort,
            imageTypes = tab.types
        )
    }
}