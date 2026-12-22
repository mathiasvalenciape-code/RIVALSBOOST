
package com.rivalsboost

import android.app.Activity
import android.app.AlertDialog
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.*

class RivalsBoostMenu : Activity() {

    private val bg = Color.rgb(7, 10, 23)
    private val card = Color.rgb(20, 25, 48)
    private val purple = Color.rgb(145, 105, 255)
    private lateinit var root: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        val scroll = ScrollView(this).apply {
            setBackgroundColor(bg)
        }

        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 30, 22, 30)
        }

        scroll.addView(root)
        setContentView(scroll)

        showMenu()
    }

    private fun panel(): GradientDrawable {
        return GradientDrawable().apply {
            setColor(card)
            cornerRadius = 22f
            setStroke(1, Color.rgb(48, 48, 82))
        }
    }

    private fun label(value: String, size: Float, color: Int) =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            setTypeface(null, Typeface.BOLD)
            setPadding(0, 10, 0, 10)
        }

    private fun actionButton(value: String, action: () -> Unit) =
        Button(this).apply {
            text = value
            setTextColor(Color.WHITE)
            background = GradientDrawable().apply {
                setColor(purple)
                cornerRadius = 16f
            }
            setOnClickListener { action() }
        }

    private fun showMenu() {
        root.removeAllViews()

        root.addView(
            label("RIVALS BOOST", 26f, Color.WHITE)
        )

        root.addView(
            label("CENTRO DE NAVEGACIÓN", 13f, purple)
        )

        val sections = listOf(
            "Inicio" to "Página principal de RIVALS BOOST",
            "Rendimiento" to "Herramientas de rendimiento",
            "Gráficos" to "Configuración gráfica",
            "Pantalla" to "Resolución y visualización",
            "Verificación" to "Comprobar Roblox instalado",
            "Seguridad" to "Permisos y restauración",
            "Ajustes" to "Preferencias de la aplicación"
        )

        sections.forEach { (name, description) ->

            val item = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                background = panel()
                setPadding(18, 12, 18, 12)
                isClickable = true
                isFocusable = true
            }

            item.addView(
                label(name, 17f, Color.WHITE)
            )

            item.addView(
                TextView(this).apply {
                    text = description
                    textSize = 12f
                    setTextColor(Color.LTGRAY)
                }
            )

            item.setOnClickListener {
                AlertDialog.Builder(this)
                    .setTitle(name)
                    .setMessage(
                        "Esta sección se conectará con las herramientas correspondientes en los próximos módulos."
                    )
                    .setPositiveButton("Aceptar", null)
                    .show()
            }

            root.addView(
                item,
                LinearLayout.LayoutParams(-1, -2).apply {
                    bottomMargin = 12
                }
            )
        }

        root.addView(
            actionButton("CERRAR APLICACIÓN") {
                finish()
            }
        )
    }
}
