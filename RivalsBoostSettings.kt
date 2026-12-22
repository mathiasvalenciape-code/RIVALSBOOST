package com.rivalsboost

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import android.content.Context

class RivalsBoostSettings : Activity() {

    private val background = Color.rgb(10, 13, 25)
    private val cardColor = Color.rgb(22, 28, 48)
    private val blue = Color.rgb(55, 135, 255)

    private val preferences by lazy {
        getSharedPreferences("rivals_boost_settings", Context.MODE_PRIVATE)
    }

    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 25, 20, 20)
            setBackgroundColor(background)
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        content.addView(createLabel("AJUSTES", 25f, true))

        content.addView(
            createLabel(
                "Personaliza el comportamiento de RIVALS BOOST.",
                14f
            ).apply {
                setTextColor(Color.LTGRAY)
                setPadding(0, 8, 0, 22)
            }
        )

        val appearanceCard = createCard()
        appearanceCard.addView(createLabel("APARIENCIA", 16f, true))

        val themes = listOf(
            "Azul",
            "Violeta",
            "Verde"
        )

        themes.forEach { theme ->
            appearanceCard.addView(
                createOption("Tema $theme") {
                    preferences.edit()
                        .putString("theme", theme)
                        .apply()

                    updateStatus("Tema $theme guardado")
                }
            )
        }

        content.addView(appearanceCard)

        val behaviorCard = createCard()
        behaviorCard.addView(createLabel("COMPORTAMIENTO", 16f, true))

        behaviorCard.addView(
            createOption("Iniciar con pantalla principal") {
                preferences.edit()
                    .putBoolean("show_home", true)
                    .apply()

                updateStatus("Preferencia guardada")
            }
        )

        behaviorCard.addView(
            createOption("Recordar último modo seleccionado") {
                preferences.edit()
                    .putBoolean("remember_mode", true)
                    .apply()

                updateStatus("Preferencia guardada")
            }
        )

        content.addView(behaviorCard)

        val statusCard = createCard()
        statusCard.addView(createLabel("ESTADO", 16f, true))

        statusText = createLabel(
            "Configuración lista.",
            13f
        ).apply {
            setTextColor(blue)
            setPadding(0, 12, 0, 5)
        }

        statusCard.addView(statusText)
        content.addView(statusCard)

        content.addView(
            createButton("VOLVER") {
                finish()
            }
        )

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }

    private fun updateStatus(message: String) {
        statusText.text = message

        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun createCard(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 18, 18, 18)
            setBackgroundColor(cardColor)

            layoutParams = LinearLayout.LayoutParams(
                -1,
                -2
            ).apply {
                bottomMargin = 15
            }
        }
    }

    private fun createLabel(
        text: String,
        size: Float,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(Color.WHITE)

            if (bold) {
                typeface = Typeface.DEFAULT_BOLD
            }
        }
    }

    private fun createOption(
        text: String,
        action: () -> Unit
    ): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = 14f
            gravity = Gravity.CENTER_VERTICAL
            setTextColor(Color.WHITE)
            setPadding(15, 15, 15, 15)
            setBackgroundColor(Color.rgb(35, 43, 68))

            setOnClickListener {
                action()
            }

            layoutParams = LinearLayout.LayoutParams(
                -1,
                -2
            ).apply {
                topMargin = 8
            }
        }
    }

    private fun createButton(
        text: String,
        action: () -> Unit
    ): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = 14f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(15, 16, 15, 16)
            setBackgroundColor(blue)

            setOnClickListener {
                action()
            }
        }
    }
}
