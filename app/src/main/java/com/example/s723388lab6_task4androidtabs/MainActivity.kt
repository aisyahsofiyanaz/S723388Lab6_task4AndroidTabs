package com.example.s723388lab6_task4androidtabs
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.*
import com.example.s723388lab6_task4androidtabswithstateretentionandsensors.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val vp = findViewById<ViewPager2>(R.id.viewPager)
        val tl = findViewById<TabLayout>(R.id.tabLayout)
        vp.adapter = ViewPagerAdapter(this)

        TabLayoutMediator(tl, vp) { tab, pos ->
            tab.text = when(pos) {
                0 -> "Home"
                1 -> "Status"
                else -> "Settings"
            }
        }.attach()
    }
}