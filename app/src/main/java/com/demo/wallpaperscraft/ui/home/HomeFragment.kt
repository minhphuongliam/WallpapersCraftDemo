package com.demo.wallpaperscraft.ui.home

import android.os.Bundle
import android.view.View
import com.demo.wallpaperscraft.databinding.FragmentCategoryBinding
import com.demo.wallpaperscraft.ui.base.BaseFragment
import com.demo.wallpaperscraft.ui.main.MainActivity
import com.demo.wallpaperscraft.R
import com.demo.wallpaperscraft.data.model.HomeTab
import com.google.android.material.tabs.TabLayoutMediator
import androidx.viewpager2.widget.ViewPager2
import com.demo.wallpaperscraft.data.model.SortType

/** Fix lại Fragment này */
class HomeFragment : BaseFragment<FragmentCategoryBinding>(FragmentCategoryBinding::inflate) {

    //Sử dụng stateAdpter cho VP2
    private lateinit var pagerAdapter : HomeFragmentStateAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // Nối Toolbar với MainActivity để có thể mở được DrawerLayout
        //Nếu activity cha là Main thì có toolbar này, hãy coi cái toolbar này là actionbar chính thức
        (activity as? MainActivity)?.setupToolbarForNavigation(binding.toolbar)
        binding.toolbar.title = getString(R.string.navigation_item_all)

        setupViewPagerAndTabs()
        updateSortButtonText()
    }

    private fun setupViewPagerAndTabs(){
        pagerAdapter = HomeFragmentStateAdapter(this)

        binding.pager.adapter = pagerAdapter
        // link tablayout vs viewpager2
        // 2 tham số cho onConfigureTab() , interface TabConfigurationStrategy
        TabLayoutMediator(binding.tabs, binding.pager ){ tab, position ->
            // gắn tên tab theo vị trí
            tab.text = getString(HomeTab.entries[position].titleResId)
            // Đặt ContentDescription và Tooltip để đảm bảo nó luôn hiển thị

            androidx.appcompat.widget.TooltipCompat.setTooltipText(tab.view, tab.text)
        }.attach()

        // Theo dõi sự kiện chuyển tab để cập nhật nút Sort
        binding.pager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                updateSortButtonText()
            }
        })
    }

    private fun updateSortButtonText(){
        val currentTabPosition = binding.pager.currentItem
        val currentTab = HomeTab.entries[currentTabPosition]
        //thay lại thành sort mặc định, set string

        binding.sortButton.setText( when(currentTab.defaultSort){
            SortType.BY_DATE -> R.string.sort_new
            SortType.BY_RATING -> R.string.sort_rating
            SortType.BY_RANDOM -> R.string.sort_random
        })

    }
}
