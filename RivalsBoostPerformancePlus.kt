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

class RivalsBoostPerformancePlus : Activity() {

    private val background = Color.rgb(10, 13, 25)
    private val cardColor = Color.rgb(22, 28, 48)
    private val blue = Color.rgb(55, 135, 255)

    private lateinit var selectedProfile: TextView
    private lateinit var recommendation: TextView

    private var profile = "EQUILIBRADO"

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

        content.addView(
            createLabel("RENDIMIENTO PLUS", 24f, true)
        )

        content.addView(
            createLabel(
                "Perfiles adicionales para preparar Roblox Rivals.",
                14f
            ).apply {
                setTextColor(Color.LTGRAY)
                setPadding(0, 8, 0, 22)
            }
        )

        val activeCard = createCard()

        activeCard.addView(
            createLabel("PERFIL ACTUAL", 13f, true)
        )

        selectedProfile = createLabel(
            profile,
            22f,
            true
        ).apply {
            setTextColor(blue)
            setPadding(0, 12, 0, 8)
        }

        activeCard.addView(selectedProfile)
        content.addView(activeCard)

        val profilesCard = createCard()

        profilesCard.addView(
            createLabel("PERFILES DISPONIBLES", 16f, true)
        )

        val profiles = listOf(
            "FLUIDEZ PLUS",
            "COMPETITIVO PLUS",
            "EQUILIBRADO PLUS",
            "VISUAL PLUS"
        )

        profiles.forEach { item ->
            profilesCard.addView(
                createOption(item) {
                    profile = item
                    selectedProfile.text = item
                    updateRecommendation(item)

                    showMessage("Perfil seleccionado")
                }
            )
        }

        content.addView(profilesCard)

        val recommendationCard = createCard()

        recommendationCard.addView(
            createLabel("RECOMENDACIÓN", 16f, true)
        )

        recommendation = createLabel(
            "Selecciona un perfil para ver sus recomendaciones.",
            13f
        ).apply {
            setTextColor(Color.LTGRAY)
            setPadding(0, 12, 0, 5)
        }

        recommendationCard.addView(recommendation)
        content.addView(recommendationCard)

        content.addView(
            createButton("GUARDAR PERFIL") {
                getSharedPreferences(
                    "rivals_boost_settings",
                    MODE_PRIVATE
                ).edit()
                    .putString("advanced_profile", profile)
                    .apply()

                showMessage("Perfil guardado: $profile")
            }
        )

        content.addView(
            createButton("VOLVER") {
                finish()
            }
        )

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }

    private fun updateRecommendation(item: String) {
        recommendation.text = when (item) {
            "FLUIDEZ PLUS" ->
                "Recomendación: utiliza gráficos bajos o medios y cierra aplicaciones que no necesites."

            "COMPETITIVO PLUS" ->
                "Recomendación: prioriza una imagen clara, controles cómodos y una conexión estable."

            "EQUILIBRADO PLUS" ->
                "Recomendación: utiliza una calidad gráfica intermedia y vigila la temperatura del dispositivo."

            "VISUAL PLUS" ->
                "Recomendación: prueba una calidad visual mayor si tu dispositivo mantiene un funcionamiento estable."

            else ->
                "Selecciona un perfil."
        }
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
            setPadding(15, 16, 15, 16)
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

            layoutParams = LinearLayout.LayoutParams(
                -1,
                -2
            ).apply {
                topMargin = 10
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
