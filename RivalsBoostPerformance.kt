
package com.rivalsboost

import android.app.Activity
import android.app.AlertDialog
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.*

class RivalsBoostPerformance : Activity() {

    private val bg = Color.rgb(7, 10, 23)
    private val card = Color.rgb(20, 25, 48)
    private val purple = Color.rgb(145, 105, 255)
    private val green = Color.rgb(52, 211, 153)

    private lateinit var root: LinearLayout
    private lateinit var result: TextView

    private var selectedMode = "Equilibrado"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        val scroll = ScrollView(this).apply {
            setBackgroundColor(bg)
        }

        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 30, 22, 35)
        }

        scroll.addView(root)
        setContentView(scroll)

        createInterface()
    }

    private fun panel() = GradientDrawable().apply {
        setColor(card)
        cornerRadius = 22f
        setStroke(1, Color.rgb(48, 48, 82))
    }

    private fun title(value: String, size: Float, color: Int) =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            setTypeface(null, Typeface.BOLD)
            setPadding(0, 10, 0, 10)
        }

    private fun createInterface() {

        root.addView(title("RIVALS BOOST", 25f, Color.WHITE))
        root.addView(title("CENTRO DE RENDIMIENTO", 14f, purple))

        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = panel()
            setPadding(20, 20, 20, 20)
        }

        box.addView(title("Selecciona tu perfil", 19f, Color.WHITE))

        val modes = listOf(
            "Máxima fluidez",
            "Equilibrado",
            "Calidad visual"
        )

        modes.forEach { mode ->

            val option = Button(this).apply {
                text = mode
                setTextColor(Color.WHITE)
                background = GradientDrawable().apply {
                    setColor(Color.rgb(39, 35, 76))
                    cornerRadius = 14f
                }

                setOnClickListener {
                    selectedMode = mode
                    updateResult()
                }
            }

            box.addView(
                option,
                LinearLayout.LayoutParams(-1, -2).apply {
                    bottomMargin = 9
                }
            )
        }

        result = title(
            "Perfil seleccionado: $selectedMode",
            14f,
            green
        )

        box.addView(result)

        root.addView(
            box,
            LinearLayout.LayoutParams(-1, -2).apply {
                topMargin = 20
            }
        )

        val info = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            background = panel()
            setPadding(20, 20, 20, 20)
        }

        info.addView(title("Recomendaciones", 18f, Color.WHITE))

        info.addView(
            title(
                "• Cierra aplicaciones que no utilices.\n\n" +
                "• Evita jugar mientras el dispositivo se calienta demasiado.\n\n" +
                "• Mantén Roblox actualizado.\n\n" +
                "• Utiliza una conexión estable.\n\n" +
                "• Ajusta los gráficos desde las opciones oficiales de Roblox.",
                13f,
                Color.LTGRAY
            )
        )

        root.addView(
            info,
            LinearLayout.LayoutParams(-1, -2).apply {
                topMargin = 15
            }
        )

        root.addView(
            Button(this).apply {
                text = "INFORMACIÓN DEL PERFIL"
                setTextColor(Color.WHITE)
                background = GradientDrawable().apply {
                    setColor(purple)
                    cornerRadius = 15f
                }

                setOnClickListener {
                    AlertDialog.Builder(this@RivalsBoostPerformance)
                        .setTitle(selectedMode)
                        .setMessage(
                            "Este perfil muestra recomendaciones. Todavía no modifica automáticamente los ajustes internos de Roblox."
                        )
                        .setPositiveButton("ENTENDIDO", null)
                        .show()
                }
            },
            LinearLayout.LayoutParams(-1, -2).apply {
                topMargin = 20
            }
        )
    }

    private fun updateResult() {
        result.text = "Perfil seleccionado: $selectedMode"
    }
}
