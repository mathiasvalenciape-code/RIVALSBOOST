package com.rivalsboost

import android.app.Activity
import android.app.AlertDialog
import android.content.pm.PackageManager
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class RivalsBoostVerification : Activity() {

    private val bg = Color.rgb(7, 10, 23)
    private val purple = Color.rgb(145, 105, 255)
    private val green = Color.rgb(52, 211, 153)
    private val red = Color.rgb(255, 105, 105)

    private lateinit var root: LinearLayout
    private lateinit var status: TextView

    private var verified = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        val scroll = ScrollView(this)
        scroll.setBackgroundColor(bg)

        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(25, 45, 25, 35)
        }

        scroll.addView(root)
        setContentView(scroll)

        createInterface()
    }

    private fun panel() = GradientDrawable().apply {
        setColor(Color.rgb(20, 25, 48))
        cornerRadius = 25f
        setStroke(1, Color.rgb(48, 48, 82))
    }

    private fun createInterface() {

        root.addView(
            TextView(this).apply {
                text = "RIVALS BOOST"
                textSize = 27f
                setTextColor(Color.WHITE)
                setTypeface(null, Typeface.BOLD)
                gravity = Gravity.CENTER
            }
        )

        root.addView(
            TextView(this).apply {
                text = "VERIFICACIÓN DE ROBLOX"
                textSize = 13f
                setTextColor(purple)
                setPadding(0, 15, 0, 25)
            }
        )

        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = panel()
            setPadding(22, 25, 22, 25)
        }

        box.addView(
            TextView(this).apply {
                text = "Comprueba Roblox"
                textSize = 20f
                setTextColor(Color.WHITE)
                setTypeface(null, Typeface.BOLD)
            }
        )

        box.addView(
            TextView(this).apply {
                text = "RIVALS BOOST comprobará si Roblox está instalado en este dispositivo antes de habilitar las herramientas."
                textSize = 14f
                setTextColor(Color.LTGRAY)
                setPadding(0, 12, 0, 20)
            }
        )

        val verifyButton = Button(this).apply {
            text = "VERIFICAR ROBLOX INSTALADO"
            setTextColor(Color.WHITE)
            background = GradientDrawable().apply {
                setColor(purple)
                cornerRadius = 16f
            }

            setOnClickListener {
                verifyRoblox()
            }
        }

        box.addView(verifyButton)

        status = TextView(this).apply {
            text = "Estado: pendiente de verificación"
            textSize = 13f
            setTextColor(purple)
            setPadding(0, 20, 0, 5)
        }

        box.addView(status)

        root.addView(
            box,
            LinearLayout.LayoutParams(-1, -2)
        )

        root.addView(
            TextView(this).apply {
                text = "La verificación no modifica Roblox ni sus archivos."
                textSize = 12f
                setTextColor(Color.GRAY)
                gravity = Gravity.CENTER
                setPadding(0, 25, 0, 0)
            }
        )
    }

    private fun verifyRoblox() {

        val installed = try {
            val info = packageManager.getApplicationInfo(
                "com.roblox.client",
                0
            )
            info.enabled
        } catch (e: PackageManager.NameNotFoundException) {
            false
        }

        verified = installed

        if (verified) {

            status.text = "✓ Roblox está instalado"
            status.setTextColor(green)

            AlertDialog.Builder(this)
                .setTitle("Verificación completada")
                .setMessage(
                    "Roblox fue detectado correctamente. Ya puedes continuar con la configuración de RIVALS BOOST."
                )
                .setPositiveButton("CONTINUAR", null)
                .show()

        } else {

            status.text = "✕ Roblox no fue detectado"
            status.setTextColor(red)

            AlertDialog.Builder(this)
                .setTitle("Roblox no detectado")
                .setMessage(
                    "Instala Roblox desde una tienda oficial y vuelve a verificarlo."
                )
                .setPositiveButton("ENTENDIDO", null)
                .show()
        }
    }
}

