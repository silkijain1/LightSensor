package com.example.lightsensor

import android.content.ContentValues.TAG
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.io.IOException

class MainActivity : AppCompatActivity(), SensorEventListener {

    var sensor: Sensor ?= null
    var sensorManager: SensorManager ?= null
    lateinit var image: ImageView
    lateinit var background: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        image = findViewById(R.id.mainImg)
        background = findViewById(R.id.mainBg)
        image.visibility = View.INVISIBLE

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        sensor = sensorManager?.getDefaultSensor(Sensor.TYPE_LIGHT)

    }

    override fun onResume() {
        //Register a listener for the sensor.
        super.onResume()
        sensorManager?.registerListener(this, sensor, SensorManager.SENSOR_DELAY_NORMAL)
    }

    override fun onAccuracyChanged(p0: Sensor?, p1: Int) {

    }

    override fun onSensorChanged(event: SensorEvent?) {

        try {
            if(event != null){
                Log.d(TAG, "onSensorChanged: " + event.values[0])
            }
            if (event?.values?.get(0) ?:0f < 30){
                //light is dim
                image.visibility = View.VISIBLE
                background.setBackgroundColor(resources.getColor(R.color.black))

            }else{
                image.visibility = View.INVISIBLE
                background.setBackgroundColor(resources.getColor(R.color.white))
            }
        }catch (e: IOException){
            Log.d(TAG, "onSensorChanged: + ${e.message}")
        }
    }

    override fun onPause() {
        //Be sure to unregister the sensor when the activity pauses
        super.onPause()
        sensorManager?.unregisterListener(this)
    }
}