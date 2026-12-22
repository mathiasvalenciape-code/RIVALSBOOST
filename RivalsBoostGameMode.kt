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

class RivalsBoostGameMode : Activity() {

    private val background = Color.rgb(10, 13, 25)
    private val cardColor = Color.rgb(22, 28, 48)
    private val blue = Color.rgb(55, 135, 255)

    private var selectedMode = "COMPETITIVO"
    private lateinit var selectedText: TextView
    private lateinit var modesContainer: LinearLayout

    private val modes = listOf(
        "COMPETITIVO",
        "MÁXIMA FLUIDEZ",
        "EQUILIBRADO",
        "CALIDAD VISUAL"
    )

    private val descriptions = listOf(
        "Prioriza una experiencia visual sencilla.",
        "Recomendaciones orientadas a la fluidez.",
        "Combina fluidez y calidad visual.",
        "Prioriza la apariencia visual."
    )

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

        val title = TextView(this).apply {
            text = "MODOS DE JUEGO"
            textSize = 24f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
        }
        content.addView(title)

        val subtitle = TextView(this).apply {
            text = "Elige cómo quieres preparar Roblox Rivals."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(0, 8, 0, 22)
        }
        content.addView(subtitle)

        val selectedCard = createCard()

        selectedCard.addView(
            createLabel("MODO ACTUAL", 12f)
        )

        selectedText = createLabel(
            selectedMode,
            22f
        ).apply {
            setTextColor(blue)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, 10, 0, 5)
        }

        selectedCard.addView(selectedText)
        content.addView(selectedCard)

        modesContainer = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        modes.forEachIndexed { index, mode ->
            val modeCard = createCard()

            val name = createLabel(mode, 16f).apply {
                typeface = Typeface.DEFAULT_BOLD
            }

            val description = createLabel(
                descriptions[index],
                13f
            ).apply {
                setTextColor(Color.LTGRAY)
                setPadding(0, 8, 0, 12)
            }

            val button = createButton(
                if (mode == selectedMode) "SELECCIONADO" else "ELEGIR"
            ) {
                selectedMode = mode
                updateModes()
                Toast.makeText(
                    this@RivalsBoostGameMode,
                    "Modo $mode seleccionado",
                    Toast.LENGTH_SHORT
                ).show()
            }

            modeCard.addView(name)
            modeCard.addView(description)
            modeCard.addView(button)

            modesContainer.addView(modeCard)
        }

        content.addView(modesContainer)

        val info = createLabel(
            "Los modos guardan preferencias dentro de RIVALS BOOST. No modifican automáticamente los ajustes internos de Roblox.",
            12f
        ).apply {
            setTextColor(Color.LTGRAY)
            setPadding(5, 15, 5, 15)
        }

        content.addView(info)

        content.addView(
            createButton("VOLVER") {
                finish()
            }
        )

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }

    private fun updateModes() {
        selectedText.text = selectedMode

        for (index in 0 until modesContainer.childCount) {
            val modeCard =
                modesContainer.getChildAt(index) as LinearLayout

            val button =
                modeCard.getChildAt(2) as TextView

            if (modes[index] == selectedMode) {
                button.text = "SELECCIONADO"
                button.setBackgroundColor(blue)
            } else {
                button.text = "ELEGIR"
                button.setBackgroundColor(
                    Color.rgb(48, 57, 82)
                )
            }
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
                bottomMargin = 14
            }
        }
    }

    private fun createLabel(
        text: String,
        size: Float
    ): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(Color.WHITE)
        }
    }

    private fun createButton(
        text: String,
        action: () -> Unit
    ): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = 13f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(14, 14, 14, 14)
            setBackgroundColor(blue)

            setOnClickListener {
                action()
            }

            layoutParams = LinearLayout.LayoutParams(
                -1,
                -2
            ).apply {
                topMargin = 5
            }
        }
    }
}
