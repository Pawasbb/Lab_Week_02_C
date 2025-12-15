package com.example.lab_week_02_c

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val clickListener = View.OnClickListener { view ->
            when (view.id) {
                R.id.button_standard ->
                    startActivity(Intent(this, StandardActivity::class.java))
                R.id.button_single_top ->
                    startActivity(Intent(this, SingleTopActivity::class.java))
            }
        }

        findViewById<Button>(R.id.button_standard)
            .setOnClickListener(clickListener)
        findViewById<Button>(R.id.button_single_top)
            .setOnClickListener(clickListener)
    }
}
