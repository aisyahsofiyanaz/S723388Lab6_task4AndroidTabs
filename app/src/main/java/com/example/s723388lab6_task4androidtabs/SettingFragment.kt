package com.example.s723388lab6_task4androidtabs

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.fragment.app.Fragment

import com.example.s723388lab6_task4androidtabswithstateretentionandsensors.R

class SettingsFragment : Fragment(R.layout.fragment_setting) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etUser = view.findViewById<EditText>(R.id.etUsername)
        val spTheme = view.findViewById<Spinner>(R.id.spTheme)
        val seekFont = view.findViewById<SeekBar>(R.id.seekFont)
        val btnSave = view.findViewById<Button>(R.id.btnSave)
        val tvLabel = view.findViewById<TextView>(R.id.tvFontLabel)

        val themes = arrayOf("Light", "Dark", "Blue")
        spTheme.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, themes)

        seekFont.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(s: SeekBar?, p: Int, f: Boolean) {
                tvLabel.text = "Font Size: ${p + 12}"
            }
            override fun onStartTrackingTouch(s: SeekBar?) {}
            override fun onStopTrackingTouch(s: SeekBar?) {}
        })

        btnSave.setOnClickListener {
            val sp = requireActivity().getSharedPreferences(Prefs.FILE_NAME, Context.MODE_PRIVATE)
            val editor = sp.edit()

            editor.putString(Prefs.KEY_USERNAME, etUser.text.toString())
            editor.putString(Prefs.KEY_THEME, spTheme.selectedItem.toString())
            editor.putInt(Prefs.KEY_FONT_SIZE, seekFont.progress + 12)

            editor.apply() // PENTING: Untuk simpan kekal
            Toast.makeText(requireContext(), "Saved!", Toast.LENGTH_SHORT).show()
        }
    }
}