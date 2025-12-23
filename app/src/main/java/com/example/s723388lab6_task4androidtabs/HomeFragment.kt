package com.example.s723388lab6_task4androidtabs

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class HomeFragment : Fragment(R.layout.fragment_home) {
    override fun onResume() {
        super.onResume()
        applyPrefsToUi()
    }

    private fun applyPrefsToUi() {
        val sp = requireActivity().getSharedPreferences(Prefs.FILE_NAME, Context.MODE_PRIVATE)
        val username = sp.getString(Prefs.KEY_USERNAME, "Guest") ?: "Guest"
        val theme = sp.getString(Prefs.KEY_THEME, "Light") ?: "Light"
        val fontSize = sp.getInt(Prefs.KEY_FONT_SIZE, 18)

        val view = requireView()
        val tvUser = view.findViewById<TextView>(R.id.tvHomeUser)
        val tvTheme = view.findViewById<TextView>(R.id.tvHomeTheme)
        val tvFont = view.findViewById<TextView>(R.id.tvHomeFont)

        tvUser.text = "User: $username"
        tvTheme.text = "Theme: $theme"
        tvFont.text = "Font Size: $fontSize"
        tvUser.textSize = fontSize.toFloat()

        // Logik tukar warna latar belakang
        when (theme) {
            "Dark" -> view.setBackgroundColor(0xFF121212.toInt())
            "Blue" -> view.setBackgroundColor(0xFFBBDEFB.toInt())
            else -> view.setBackgroundColor(0xFFFFFFFF.toInt())
        }
    }
}