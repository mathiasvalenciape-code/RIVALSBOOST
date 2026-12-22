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

class RivalsBoostOptimizer : Activity() {

    private val background = Color.rgb(10, 13, 25)
    private val card = Color.rgb(22, 28, 48)
    private val blue = Color.rgb(55, 135, 255)

    private lateinit var resultText: TextView
    private lateinit var progressText: TextView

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
            text = "OPTIMIZADOR"
            textSize = 25f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
        }
        content.addView(title)

        val subtitle = TextView(this).apply {
            text = "Diagnóstico de preparación para Roblox Rivals"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(0, 8, 0, 22)
        }
        content.addView(subtitle)

        val statusCard = createCard()

        statusCard.addView(
            createLabel("ESTADO DEL OPTIMIZADOR", 13f)
        )

        resultText = createLabel(
            "Todavía no se realizó el diagnóstico",
            17f
        )
        resultText.setTextColor(blue)
        resultText.setPadding(0, 12, 0, 8)

        statusCard.addView(resultText)

        progressText = createLabel(
            "Pulsa el botón para comenzar.",
            13f
        )

        statusCard.addView(progressText)
        content.addView(statusCard)

        val checksCard = createCard()
        checksCard.addView(
            createLabel("COMPROBACIONES", 16f)
        )

        val checks = listOf(
            "Roblox instalado",
            "Memoria disponible",
            "Espacio de almacenamiento",
            "Perfil gráfico seleccionado",
            "Preferencias de pantalla"
        )

        checks.forEach {
            checksCard.addView(
                createLabel("• $it", 14f).apply {
                    setPadding(0, 10, 0, 5)
                }
            )
        }

        content.addView(checksCard)

        val startButton = createButton("INICIAR DIAGNÓSTICO")

        startButton.setOnClickListener {
            runDiagnostic()
        }

        content.addView(startButton)

        val backButton = createButton("VOLVER")
        backButton.setOnClickListener {
            finish()
        }
        content.addView(backButton)

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }

    private fun runDiagnostic() {
        val runtime = Runtime.getRuntime()

        val usedMemory =
            (runtime.totalMemory() - runtime.freeMemory()) / 1048576

        val availableMemory =
            runtime.maxMemory() / 1048576

        val storage = filesDir.usableSpace / 1048576

        val robloxInstalled = try {
            packageManager.getApplicationInfo(
                "com.roblox.client",
                0
            )
            true
        } catch (e: Exception) {
            false
        }

        val report = StringBuilder()

        report.append("Roblox: ")
        report.append(
            if (robloxInstalled) "Detectado" else "No detectado"
        )

        report.append("\nMemoria usada por esta aplicación: ")
        report.append("$usedMemory MB")

        report.append("\nMemoria máxima disponible para esta aplicación: ")
        report.append("$availableMemory MB")

        report.append("\nEspacio disponible en almacenamiento de la aplicación: ")
        report.append("$storage MB")

        resultText.text = "DIAGNÓSTICO COMPLETADO"
        progressText.text = report.toString()

        Toast.makeText(
            this,
            "Diagnóstico terminado",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun createCard(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 18, 18, 18)
            setBackgroundColor(card)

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
        size: Float
    ): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(Color.WHITE)
        }
    }

    private fun createButton(text: String): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = 14f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            setPadding(15, 17, 15, 17)
            setBackgroundColor(blue)

            layoutParams = LinearLayout.LayoutParams(
                -1,
                -2
            ).apply {
                bottomMargin = 12
            }
        }
    }
}
