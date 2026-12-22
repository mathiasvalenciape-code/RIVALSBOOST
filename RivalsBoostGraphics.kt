package com.rivalsboost

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.ScrollView
import android.widget.Toast

class RivalsBoostGraphics : Activity() {

    private val backgroundColor = Color.rgb(10, 13, 25)
    private val cardColor = Color.rgb(22, 28, 48)
    private val blueColor = Color.rgb(55, 135, 255)
    private val textColor = Color.WHITE

    private var selectedLevel = 5
    private lateinit var statusText: TextView
    private lateinit var levelsContainer: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(backgroundColor)
            setPadding(20, 25, 20, 20)
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val title = TextView(this).apply {
            text = "CONFIGURACIÓN GRÁFICA"
            textSize = 23f
            setTextColor(textColor)
            typeface = Typeface.DEFAULT_BOLD
        }
        content.addView(title)

        val subtitle = TextView(this).apply {
            text = "Selecciona un perfil visual para Roblox Rivals"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(0, 8, 0, 22)
        }
        content.addView(subtitle)

        val infoCard = createCard()
        val infoTitle = TextView(this).apply {
            text = "NIVEL SELECCIONADO"
            textSize = 12f
            setTextColor(Color.LTGRAY)
        }

        statusText = TextView(this).apply {
            text = "Nivel 5"
            textSize = 25f
            setTextColor(blueColor)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, 8, 0, 0)
        }

        infoCard.addView(infoTitle)
        infoCard.addView(statusText)
        content.addView(infoCard)

        val levelsTitle = TextView(this).apply {
            text = "10 NIVELES GRÁFICOS"
            textSize = 16f
            setTextColor(textColor)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, 24, 0, 12)
        }
        content.addView(levelsTitle)

        levelsContainer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val descriptions = listOf(
            "Mínimo absoluto",
            "Muy bajo",
            "Bajo",
            "Bajo equilibrado",
            "Equilibrado",
            "Equilibrado visual",
            "Medio",
            "Alto",
            "Muy alto",
            "Máxima calidad"
        )

        for (i in 1..10) {
            val levelCard = createCard().apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(16, 15, 16, 15)
            }

            val label = TextView(this).apply {
                text = "NIVEL $i\n${descriptions[i - 1]}"
                textSize = 14f
                setTextColor(textColor)
                typeface = Typeface.DEFAULT_BOLD
            }

            val button = TextView(this).apply {
                text = if (i == selectedLevel) "ACTIVO" else "ELEGIR"
                textSize = 11f
                gravity = Gravity.CENTER
                setTextColor(Color.WHITE)
                setPadding(15, 10, 15, 10)
                setBackgroundColor(
                    if (i == selectedLevel) blueColor
                    else Color.rgb(48, 57, 82)
                )
                setOnClickListener {
                    selectedLevel = i
                    updateSelection(descriptions)
                    Toast.makeText(
                        this@RivalsBoostGraphics,
                        "Perfil visual $i seleccionado",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

            levelCard.addView(
                label,
                LinearLayout.LayoutParams(0, -2, 1f)
            )
            levelCard.addView(button)

            levelsContainer.addView(
                levelCard,
                LinearLayout.LayoutParams(-1, -2).apply {
                    bottomMargin = 9
                }
            )
        }

        content.addView(levelsContainer)

        val warning = TextView(this).apply {
            text = "IMPORTANTE: estos perfiles son recomendaciones. Android no permite que esta aplicación cambie directamente los gráficos internos de Roblox. Para aplicar los cambios, revisa las opciones gráficas dentro del juego."
            textSize = 12f
            setTextColor(Color.LTGRAY)
            setPadding(12, 18, 12, 18)
        }
        content.addView(warning)

        val backButton = TextView(this).apply {
            text = "VOLVER"
            textSize = 14f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setPadding(18, 15, 18, 15)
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
            setPadding(18, 17, 18, 17)
            setBackgroundColor(cardColor)
        }
    }

    private fun updateSelection(descriptions: List<String>) {
        statusText.text = "Nivel $selectedLevel — ${descriptions[selectedLevel - 1]}"

        for (i in 0 until levelsContainer.childCount) {
            val card = levelsContainer.getChildAt(i) as LinearLayout
            val button = card.getChildAt(1) as TextView

            if (i + 1 == selectedLevel) {
                button.text = "ACTIVO"
                button.setBackgroundColor(blueColor)
            } else {
                button.text = "ELEGIR"
                button.setBackgroundColor(Color.rgb(48, 57, 82))
            }
        }
    }
}
