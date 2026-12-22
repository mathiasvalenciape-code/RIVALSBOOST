package com.rivalsboost

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class RivalsBoostIntegration : Activity() {

    private val background = Color.rgb(10, 15, 28)
    private val blue = Color.rgb(35, 130, 255)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(25, 35, 25, 35)
            setBackgroundColor(background)
        }

        val title = TextView(this).apply {
            text = "RIVALS BOOST"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Centro de herramientas"
            textSize = 15f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 25)
        }

        layout.addView(title)
        layout.addView(subtitle)

        addModule(layout, "Menú principal", MainActivity::class.java)
        addModule(layout, "Verificar Roblox", RivalsBoostVerification::class.java)
        addModule(layout, "Rendimiento", RivalsBoostPerformance::class.java)
        addModule(layout, "Gráficos", RivalsBoostGraphics::class.java)
        addModule(layout, "Pantalla", RivalsBoostDisplay::class.java)
        addModule(layout, "Optimizador", RivalsBoostOptimizer::class.java)
        addModule(layout, "Memoria", RivalsBoostMemory::class.java)
        addModule(layout, "Modos de juego", RivalsBoostGameMode::class.java)
        addModule(layout, "Configuración", RivalsBoostSettings::class.java)
        addModule(layout, "Opciones avanzadas", RivalsBoostAdvanced::class.java)
        addModule(layout, "Rendimiento Plus", RivalsBoostPerformancePlus::class.java)
        addModule(layout, "Permisos Android", RivalsBoostAndroidPermissions::class.java)
        addModule(layout, "Shizuku", RivalsBoostShizuku::class.java)
        addModule(layout, "Restaurar configuración", RivalsBoostRestore::class.java)

        setContentView(layout)
    }

    private fun addModule(
        layout: LinearLayout,
        label: String,
        activity: Class<out Activity>
    ) {
        val button = Button(this).apply {
            text = label
            setTextColor(Color.WHITE)
            setBackgroundColor(blue)

            setOnClickListener {
                startActivity(
                    android.content.Intent(
                        this@RivalsBoostIntegration,
                        activity
                    )
                )
            }
        }

        layout.addView(
            button,
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 8
            }
        )
    }
}
