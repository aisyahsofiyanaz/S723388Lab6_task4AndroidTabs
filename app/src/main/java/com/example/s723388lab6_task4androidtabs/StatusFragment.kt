package com.example.s723388lab6_task4androidtabs

import android.content.Context
import android.hardware.*
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.fragment.app.Fragment

import com.example.s723388lab6_task4androidtabswithstateretentionandsensors.R

class StatusFragment : Fragment(R.layout.fragment_status), SensorEventListener {
    private lateinit var sm: SensorManager
    private var lightSensor: Sensor? = null
    private lateinit var tvLux: TextView
    private lateinit var bar: ProgressBar

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        tvLux = view.findViewById(R.id.tvLuxValue)
        bar = view.findViewById(R.id.lightProgress)
        sm = requireActivity().getSystemService(Context.SENSOR_SERVICE) as SensorManager
        lightSensor = sm.getDefaultSensor(Sensor.TYPE_LIGHT)
    }

    override fun onSensorChanged(event: SensorEvent?) {
        val lux = event?.values?.get(0) ?: 0f
        tvLux.text = "${lux.toInt()} Lux"
        bar.progress = lux.toInt()
    }

    override fun onAccuracyChanged(s: Sensor?, a: Int) {}

    override fun onResume() {
        super.onResume()
        lightSensor?.let { sm.registerListener(this, it, SensorManager.SENSOR_DELAY_UI) }
    }

    override fun onPause() {
        super.onPause()
        sm.unregisterListener(this)
    }
}