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
import android.provider.Settings

class RivalsBoostAndroidPermissions : Activity() {

    private val background = Color.rgb(10, 13, 25)
    private val cardColor = Color.rgb(22, 28, 48)
    private val blue = Color.rgb(55, 135, 255)

    private lateinit var overlayStatus: TextView
    private lateinit var accessibilityStatus: TextView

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
            createLabel("PERMISOS ANDROID", 24f, true)
        )

        content.addView(
            createLabel(
                "Consulta y administra los permisos especiales de RIVALS BOOST.",
                14f
            ).apply {
                setTextColor(Color.LTGRAY)
                setPadding(0, 8, 0, 22)
            }
        )

        val overlayCard = createCard()

        overlayCard.addView(
            createLabel("MOSTRAR SOBRE OTRAS APPS", 16f, true)
        )

        overlayStatus = createLabel(
            "Estado pendiente de consultar.",
            13f
        ).apply {
            setTextColor(blue)
            setPadding(0, 10, 0, 12)
        }

        overlayCard.addView(overlayStatus)

        overlayCard.addView(
            createButton("CONSULTAR PERMISO") {
                checkOverlayPermission()
            }
        )

        overlayCard.addView(
            createButton("ABRIR CONFIGURACIÓN") {
                openOverlaySettings()
            }
        )

        content.addView(overlayCard)

        val accessibilityCard = createCard()

        accessibilityCard.addView(
            createLabel("ACCESIBILIDAD", 16f, true)
        )

        accessibilityStatus = createLabel(
            "RIVALS BOOST no necesita accesibilidad para sus funciones actuales.",
            13f
        ).apply {
            setTextColor(Color.LTGRAY)
            setPadding(0, 10, 0, 10)
        }

        accessibilityCard.addView(accessibilityStatus)

        content.addView(accessibilityCard)

        val informationCard = createCard()

        informationCard.addView(
            createLabel("SEGURIDAD", 16f, true)
        )

        informationCard.addView(
            createLabel(
                "Los permisos especiales deben ser autorizados manualmente por el usuario desde Android. No se activan automáticamente. No concedas permisos que no entiendas.",
                13f
            ).apply {
                setTextColor(Color.LTGRAY)
                setPadding(0, 10, 0, 5)
            }
        )

        content.addView(informationCard)

        content.addView(
            createButton("VOLVER") {
                finish()
            }
        )

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }

    override fun onResume() {
        super.onResume()

        if (::overlayStatus.isInitialized) {
            checkOverlayPermission()
        }
    }

    private fun checkOverlayPermission() {
        val allowed = Settings.canDrawOverlays(this)

        overlayStatus.text =
            if (allowed) {
                "Permiso de superposición: CONCEDIDO"
            } else {
                "Permiso de superposición: NO CONCEDIDO"
            }
    }

    private fun openOverlaySettings() {
        if (Settings.canDrawOverlays(this)) {
            showMessage("El permiso ya está concedido")
            return
        }

        try {
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:$packageName")
            )

            startActivity(intent)
        } catch (e: Exception) {
            showMessage("No se pudo abrir la configuración")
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
