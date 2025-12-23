package com.example.s723388lab6_task4androidtabs

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class ViewPagerAdapter(fa: FragmentActivity) : FragmentStateAdapter(fa) {
    override fun getItemCount() = 3
    override fun createFragment(pos: Int): Fragment = when(pos) {
        0 -> HomeFragment()
        1 -> StatusFragment()
        else -> SettingsFragment()
    }
}