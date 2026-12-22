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

class RivalsBoostMemory : Activity() {

    private val background = Color.rgb(10, 13, 25)
    private val cardColor = Color.rgb(22, 28, 48)
    private val blue = Color.rgb(55, 135, 255)

    private lateinit var memoryStatus: TextView
    private lateinit var storageStatus: TextView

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
            text = "MEMORIA Y RECURSOS"
            textSize = 23f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
        }
        content.addView(title)

        val subtitle = TextView(this).apply {
            text = "Consulta los recursos de esta aplicación."
            textSize = 14f
            setTextColor(Color.LTGRAY)
            setPadding(0, 8, 0, 22)
        }
        content.addView(subtitle)

        val memoryCard = createCard()

        memoryCard.addView(
            createLabel("MEMORIA DE LA APLICACIÓN", 16f)
        )

        memoryStatus = createLabel(
            "Pulsa actualizar para consultar.",
            14f
        )

        memoryStatus.setTextColor(blue)
        memoryStatus.setPadding(0, 14, 0, 10)
        memoryCard.addView(memoryStatus)

        memoryCard.addView(
            createButton("ACTUALIZAR MEMORIA") {
                updateMemory()
            }
        )

        content.addView(memoryCard)

        val storageCard = createCard()

        storageCard.addView(
            createLabel("ALMACENAMIENTO", 16f)
        )

        storageStatus = createLabel(
            "Información pendiente.",
            14f
        )

        storageStatus.setTextColor(blue)
        storageStatus.setPadding(0, 14, 0, 10)
        storageCard.addView(storageStatus)

        storageCard.addView(
            createButton("ACTUALIZAR ALMACENAMIENTO") {
                updateStorage()
            }
        )

        content.addView(storageCard)

        val infoCard = createCard()

        infoCard.addView(
            createLabel("¿QUÉ ANALIZA?", 16f)
        )

        infoCard.addView(
            createLabel(
                "• Memoria utilizada por RIVALS BOOST.\n" +
                "• Memoria máxima asignada a la aplicación.\n" +
                "• Espacio disponible en el almacenamiento privado de la aplicación.\n\n" +
                "Estos datos no representan toda la RAM del teléfono ni modifican la memoria de Roblox.",
                13f
            ).apply {
                setPadding(0, 12, 0, 5)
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
    }

    private fun updateMemory() {
        val runtime = Runtime.getRuntime()

        val used = (
            runtime.totalMemory() - runtime.freeMemory()
        ) / 1048576

        val maximum = runtime.maxMemory() / 1048576

        memoryStatus.text =
            "Memoria utilizada: $used MB\n" +
            "Límite de memoria de la aplicación: $maximum MB"

        Toast.makeText(
            this,
            "Información actualizada",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun updateStorage() {
        val available = filesDir.usableSpace / 1048576
        val total = filesDir.totalSpace / 1048576

        storageStatus.text =
            "Espacio disponible: $available MB\n" +
            "Capacidad del área privada: $total MB"

        Toast.makeText(
            this,
            "Almacenamiento actualizado",
            Toast.LENGTH_SHORT
        ).show()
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
        size: Float
    ): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(Color.WHITE)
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

            layoutParams = LinearLayout.LayoutParams(
                -1,
                -2
            ).apply {
                topMargin = 12
            }
        }
    }
}
