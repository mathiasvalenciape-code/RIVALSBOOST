package com.rivalsboost

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class RivalsBoostAppIdentity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 40, 30, 40)
            setBackgroundColor(Color.rgb(10, 15, 28))
        }

        val logo = TextView(this).apply {
            text = "RB"
            textSize = 64f
            setTextColor(Color.rgb(35, 130, 255))
            gravity = Gravity.CENTER
        }

        val title = TextView(this).apply {
            text = "RIVALS BOOST"
            textSize = 27f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Optimización y herramientas para Roblox Rivals"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 0)
        }

        layout.addView(logo)
        layout.addView(title)
        layout.addView(subtitle)

        setContentView(layout)
    }
}
