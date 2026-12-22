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
import android.content.Intent
import android.net.Uri

class RivalsBoostShizuku : Activity() {

    private val background = Color.rgb(10, 13, 25)
    private val cardColor = Color.rgb(22, 28, 48)
    private val blue = Color.rgb(55, 135, 255)

    private lateinit var statusText: TextView
    private lateinit var connectionText: TextView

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
            createLabel("SHIZUKU CONNECT", 24f, true)
        )

        content.addView(
            createLabel(
                "Centro de preparación para permisos avanzados de Android.",
                14f
            ).apply {
                setTextColor(Color.LTGRAY)
                setPadding(0, 8, 0, 22)
            }
        )

        val statusCard = createCard()

        statusCard.addView(
            createLabel("ESTADO DE CONEXIÓN", 15f, true)
        )

        statusText = createLabel(
            "Pendiente de configuración",
            18f,
            true
        ).apply {
            setTextColor(blue)
            setPadding(0, 12, 0, 8)
        }

        statusCard.addView(statusText)

        connectionText = createLabel(
            "Todavía no se ha establecido una conexión con Shizuku.",
            13f
        ).apply {
            setTextColor(Color.LTGRAY)
        }

        statusCard.addView(connectionText)

        content.addView(statusCard)

        val actionsCard = createCard()

        actionsCard.addView(
            createLabel("ACCIONES", 16f, true)
        )

        actionsCard.addView(
            createButton("ABRIR SHIZUKU") {
                openShizuku()
            }
        )

        actionsCard.addView(
            createButton("CONSULTAR INSTALACIÓN") {
                checkShizuku()
            }
        )

        actionsCard.addView(
            createButton("ACTUALIZAR ESTADO") {
                checkShizuku()
            }
        )

        content.addView(actionsCard)

        val infoCard = createCard()

        infoCard.addView(
            createLabel("¿PARA QUÉ SERVIRÁ?", 16f, true)
        )

        infoCard.addView(
            createLabel(
                "La integración futura permitirá solicitar autorización para operaciones Android compatibles. Cada permiso deberá ser aprobado por el usuario. Este módulo todavía no ejecuta comandos ni modifica Roblox.",
                13f
            ).apply {
                setTextColor(Color.LTGRAY)
                setPadding(0, 10, 0, 5)
            }
        )

        content.addView(infoCard)

        content.addView(
            createButton("VOLVER") {
                finish()
            }
        )

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)

        checkShizuku()
    }

    private fun openShizuku() {
        try {
            val intent = packageManager.getLaunchIntentForPackage(
                "moe.shizuku.privileged.api"
            )

            if (intent != null) {
                startActivity(intent)
            } else {
                statusText.text = "SHIZUKU NO INSTALADO"
                connectionText.text =
                    "Instala Shizuku desde su fuente oficial."
                showMessage("Shizuku no está instalado")
            }
        } catch (e: Exception) {
            showMessage("No se pudo abrir Shizuku")
        }
    }

    private fun checkShizuku() {
        val installed = try {
            packageManager.getApplicationInfo(
                "moe.shizuku.privileged.api",
                0
            )
            true
        } catch (e: Exception) {
            false
        }

        if (installed) {
            statusText.text = "SHIZUKU DETECTADO"
            connectionText.text =
                "La aplicación está instalada. La conexión real requiere integrar la biblioteca oficial de Shizuku."
        } else {
            statusText.text = "SHIZUKU NO DETECTADO"
            connectionText.text =
                "No se encontró la aplicación Shizuku en el dispositivo."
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
            setPadding(15, 15, 15, 15)
            setBackgroundColor(blue)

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

    private fun showMessage(message: String) {
        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }
}
