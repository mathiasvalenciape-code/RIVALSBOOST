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

class RivalsBoostDisplay : Activity() {

    private val backgroundColor = Color.rgb(10, 13, 25)
    private val cardColor = Color.rgb(22, 28, 48)
    private val blueColor = Color.rgb(55, 135, 255)

    private var selectedResolution = "Automática"
    private var selectedRefreshRate = "Predeterminada"
    private lateinit var resolutionStatus: TextView
    private lateinit var refreshStatus: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(20, 25, 20, 20)
            setBackgroundColor(backgroundColor)
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val title = TextView(this).apply {
            text = "PANTALLA Y FLUIDEZ"
            textSize = 23f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
        }
        content.addView(title)

        val subtitle = TextView(this).apply {
            text = "Configura tus preferencias de visualización para Roblox Rivals."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(0, 8, 0, 22)
        }
        content.addView(subtitle)

        val resolutionCard = createCard()

        resolutionCard.addView(createHeading("RESOLUCIÓN PREFERIDA"))

        resolutionStatus = createStatus(selectedResolution)
        resolutionCard.addView(resolutionStatus)

        val resolutions = listOf(
            "Automática",
            "Resolución baja",
            "Resolución media",
            "Resolución alta"
        )

        resolutions.forEach { resolution ->
            resolutionCard.addView(
                createOption(resolution) {
                    selectedResolution = resolution
                    resolutionStatus.text = "Seleccionada: $resolution"
                    showMessage("Preferencia guardada")
                }
            )
        }

        content.addView(resolutionCard)

        val refreshCard = createCard()

        refreshCard.addView(createHeading("FRECUENCIA DE PANTALLA"))

        refreshStatus = createStatus(selectedRefreshRate)
        refreshCard.addView(refreshStatus)

        val refreshRates = listOf(
            "Predeterminada",
            "60 Hz",
            "90 Hz",
            "120 Hz"
        )

        refreshRates.forEach { rate ->
            refreshCard.addView(
                createOption(rate) {
                    selectedRefreshRate = rate
                    refreshStatus.text = "Seleccionada: $rate"
                    showMessage("Preferencia guardada")
                }
            )
        }

        content.addView(refreshCard)

        val informationCard = createCard()

        informationCard.addView(
            createHeading("INFORMACIÓN")
        )

        val information = TextView(this).apply {
            text = "Estas opciones guardan tus preferencias. La resolución y los Hz reales dependen de las capacidades de tu pantalla y de Android. Esta aplicación todavía no modifica directamente esos ajustes."
            textSize = 13f
            setTextColor(Color.LTGRAY)
            setPadding(0, 10, 0, 5)
        }

        informationCard.addView(information)
        content.addView(informationCard)

        val backButton = TextView(this).apply {
            text = "VOLVER"
            textSize = 14f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setPadding(18, 16, 18, 16)
            setBackgroundColor(Color.rgb(43, 75, 130))

            setOnClickListener {
                finish()
            }
        }

        content.addView(backButton)

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }

    private fun createCard(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 18, 18, 18)
            setBackgroundColor(cardColor)

            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 16
            }
        }
    }

    private fun createHeading(text: String): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = 15f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
        }
    }

    private fun createStatus(text: String): TextView {
        return TextView(this).apply {
            this.text = "Seleccionada: $text"
            textSize = 13f
            setTextColor(blueColor)
            setPadding(0, 12, 0, 12)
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
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                topMargin = 7
            }
        }
    }

    private fun showMessage(message: String) {
        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }
}
