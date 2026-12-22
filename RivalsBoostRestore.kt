package com.rivalsboost

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.app.AlertDialog
import android.widget.Toast

class RivalsBoostRestore : Activity() {

    private val backgroundColor = Color.rgb(10, 15, 28)
    private val blueColor = Color.rgb(35, 130, 255)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 40, 30, 40)
            setBackgroundColor(backgroundColor)
        }

        val title = TextView(this).apply {
            text = "Restaurar configuración"
            textSize = 25f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "Puedes restablecer las preferencias guardadas dentro de RIVALS BOOST."
            textSize = 15f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 30)
        }

        val restoreButton = Button(this).apply {
            text = "RESTAURAR CONFIGURACIÓN"
            setBackgroundColor(blueColor)
            setTextColor(Color.WHITE)

            setOnClickListener {
                AlertDialog.Builder(this@RivalsBoostRestore)
                    .setTitle("¿Restaurar configuración?")
                    .setMessage(
                        "Se eliminarán las preferencias guardadas de RIVALS BOOST. " +
                        "Esto no modificará Roblox ni los ajustes de Android."
                    )
                    .setNegativeButton("Cancelar", null)
                    .setPositiveButton("Restaurar") { _, _ ->
                        getSharedPreferences(
                            "rivals_boost_settings",
                            MODE_PRIVATE
                        ).edit().clear().apply()

                        Toast.makeText(
                            this@RivalsBoostRestore,
                            "Configuración restaurada",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                    .show()
            }
        }

        val backButton = Button(this).apply {
            text = "VOLVER"
            setOnClickListener {
                finish()
            }
        }

        layout.addView(title)
        layout.addView(description)
        layout.addView(restoreButton)
        layout.addView(backButton)

        setContentView(layout)
    }
}
