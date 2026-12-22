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

class RivalsBoostAdvanced : Activity() {

    private val background = Color.rgb(10, 13, 25)
    private val cardColor = Color.rgb(22, 28, 48)
    private val blue = Color.rgb(55, 135, 255)

    private lateinit var statusText: TextView
    private lateinit var reportText: TextView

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
            createLabel("OPTIMIZACIÓN AVANZADA", 23f, true)
        )

        content.addView(
            createLabel(
                "Analiza el estado de RIVALS BOOST y prepara recomendaciones.",
                14f
            ).apply {
                setTextColor(Color.LTGRAY)
                setPadding(0, 8, 0, 22)
            }
        )

        val statusCard = createCard()

        statusCard.addView(
            createLabel("ESTADO DEL SISTEMA", 14f, true)
        )

        statusText = createLabel(
            "Esperando análisis...",
            18f,
            true
        ).apply {
            setTextColor(blue)
            setPadding(0, 12, 0, 8)
        }

        statusCard.addView(statusText)

        reportText = createLabel(
            "Pulsa analizar para consultar los recursos.",
            13f
        ).apply {
            setTextColor(Color.LTGRAY)
            setPadding(0, 8, 0, 5)
        }

        statusCard.addView(reportText)
        content.addView(statusCard)

        val optionsCard = createCard()

        optionsCard.addView(
            createLabel("HERRAMIENTAS AVANZADAS", 16f, true)
        )

        optionsCard.addView(
            createOption("Analizar memoria") {
                analyzeMemory()
            }
        )

        optionsCard.addView(
            createOption("Analizar almacenamiento") {
                analyzeStorage()
            }
        )

        optionsCard.addView(
            createOption("Recomendaciones de rendimiento") {
                showRecommendations()
            }
        )

        content.addView(optionsCard)

        val warningCard = createCard()

        warningCard.addView(
            createLabel("PROTECCIÓN DEL DISPOSITIVO", 15f, true)
        )

        warningCard.addView(
            createLabel(
                "RIVALS BOOST no elimina archivos de Roblox, no modifica archivos protegidos y no realiza cambios ocultos en Android.",
                13f
            ).apply {
                setTextColor(Color.LTGRAY)
                setPadding(0, 10, 0, 5)
            }
        )

        content.addView(warningCard)

        content.addView(
            createButton("VOLVER") {
                finish()
            }
        )

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }

    private fun analyzeMemory() {
        val runtime = Runtime.getRuntime()

        val used = (
            runtime.totalMemory() - runtime.freeMemory()
        ) / 1048576

        val maximum = runtime.maxMemory() / 1048576

        statusText.text = "ANÁLISIS COMPLETADO"

        reportText.text =
            "Memoria utilizada por RIVALS BOOST: $used MB\n" +
            "Límite de memoria de esta aplicación: $maximum MB\n\n" +
            "Estos datos corresponden a RIVALS BOOST, no a Roblox."

        showMessage("Análisis de memoria terminado")
    }

    private fun analyzeStorage() {
        val available = filesDir.usableSpace / 1048576
        val total = filesDir.totalSpace / 1048576

        statusText.text = "ALMACENAMIENTO ANALIZADO"

        reportText.text =
            "Espacio disponible: $available MB\n" +
            "Capacidad del área privada: $total MB"

        showMessage("Análisis terminado")
    }

    private fun showRecommendations() {
        statusText.text = "RECOMENDACIONES"

        reportText.text =
            "1. Cierra aplicaciones que no estés utilizando.\n\n" +
            "2. Mantén suficiente espacio libre.\n\n" +
            "3. Utiliza una configuración gráfica adecuada.\n\n" +
            "4. Evita que el dispositivo se sobrecaliente.\n\n" +
            "5. Comprueba la estabilidad de tu conexión."

        showMessage("Recomendaciones preparadas")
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
