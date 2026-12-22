
package com.rivalsboost

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(7, 10, 23)
    private val card = Color.rgb(20, 25, 48)
    private val purple = Color.rgb(145, 105, 255)
    private val white = Color.WHITE
    private lateinit var root: LinearLayout
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        showHome()
    }

    private fun rounded(color: Int, radius: Float = 20f): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius
            setStroke(1, Color.rgb(48, 48, 82))
        }
    }

    private fun text(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
            setPadding(0, 8, 0, 8)
        }
    }

    private fun button(value: String, action: () -> Unit): Button {
        return Button(this).apply {
            text = value
            textSize = 13f
            setTextColor(white)
            background = rounded(purple, 14f)
            setOnClickListener { action() }
        }
    }

    private fun showHome() {
        val scroll = ScrollView(this).apply {
            setBackgroundColor(bg)
        }

        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 25, 22, 35)
        }

        scroll.addView(root)
        setContentView(scroll)

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        header.addView(
            text("RIVALS ", 21f, white, true)
        )
        header.addView(
            text("BOOST", 21f, purple, true)
        )

        val menu = button("☰") {
            showMenu()
        }

        header.addView(
            menu,
            LinearLayout.LayoutParams(
                65,
                55
            ).apply {
                gravity = Gravity.END
                weight = 1f
            }
        )

        root.addView(header)

        val hero = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = rounded(
                Color.rgb(27, 25, 62),
                25f
            )
            setPadding(22, 22, 22, 22)
        }

        hero.addView(
            text("ROBLOX RIVALS PERFORMANCE", 11f, purple, true)
        )

        hero.addView(
            text("Domina cada partida.", 29f, white, true)
        )

        hero.addView(
            text(
                "Configura tu experiencia de juego con herramientas diseñadas para Roblox Rivals.",
                14f,
                Color.LTGRAY
            )
        )

        root.addView(
            hero,
            LinearLayout.LayoutParams(
                -1,
                -2
            ).apply {
                topMargin = 22
            }
        )

        root.addView(
            text("CENTRO DE OPTIMIZACIÓN", 17f, white, true)
        )

        addFeature("⚡", "Rendimiento", "Herramientas de fluidez")
        addFeature("◈", "Gráficos", "10 niveles de configuración")
        addFeature("▣", "Pantalla", "Resolución y visualización")
        addFeature("🛡", "Seguridad", "Control de permisos Android")

        val verify = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = rounded(card, 20f)
            setPadding(18, 18, 18, 18)
        }

        verify.addView(
            text("ROBLOX INSTALADO", 17f, white, true)
        )

        verify.addView(
            text(
                "Comprueba Roblox antes de utilizar las herramientas.",
                13f,
                Color.LTGRAY
            )
        )

        verify.addView(
            button("VERIFICAR ROBLOX") {
                status.text =
                    "La verificación real se añadirá en el siguiente módulo Android."
            }
        )

        status = text(
            "Estado: esperando verificación",
            12f,
            purple
        )

        verify.addView(status)

        root.addView(
            verify,
            LinearLayout.LayoutParams(-1, -2).apply {
                topMargin = 20
            }
        )

        root.addView(
            text(
                "RIVALS BOOST · Optimización independiente",
                11f,
                Color.GRAY
            ).apply {
                gravity = Gravity.CENTER
                setPadding(0, 30, 0, 10)
            }
        )
    }

    private fun addFeature(
        symbol: String,
        title: String,
        description: String
    ) {
        val item = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = rounded(card, 17f)
            setPadding(17, 12, 17, 12)
        }

        item.addView(text(symbol, 22f, purple, true))
        item.addView(text(title, 16f, white, true))
        item.addView(text(description, 12f, Color.LTGRAY))

        root.addView(
            item,
            LinearLayout.LayoutParams(-1, -2).apply {
                topMargin = 10
            }
        )
    }

    private fun showMenu() {
        val options = arrayOf(
            "Inicio",
            "Rendimiento",
            "Gráficos",
            "Pantalla",
            "Seguridad",
            "Ajustes"
        )

        AlertDialog.Builder(this)
            .setTitle("RIVALS BOOST")
            .setItems(options) { _, position ->
                Toast.makeText(
                    this,
                    options[position] +
                        " estará disponible en los próximos módulos.",
                    Toast.LENGTH_SHORT
                ).show()
            }
            .show()
    }
}
