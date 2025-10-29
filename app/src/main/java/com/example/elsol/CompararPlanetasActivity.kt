package com.example.elsol

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CompararPlanetasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.comparar_planetas)

        val planetas = listOf(
            Planeta("Mercurio", 4879.0, 57.9, 5.43),
            Planeta("Venus", 12104.0, 108.2, 5.24),
            Planeta("Tierra", 12756.0, 149.6, 5.51),
            Planeta("Marte", 6792.0, 227.9, 3.93),
            Planeta("Júpiter", 142984.0, 778.6, 1.33),
            Planeta("Saturno", 120536.0, 1433.5, 0.69),
            Planeta("Urano", 51118.0, 2872.5, 1.27),
            Planeta("Neptuno", 49528.0, 4495.1, 1.64)
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, planetas)

        val autoCompleteTextView1: AutoCompleteTextView = findViewById(R.id.autoCompleteTextView1)
        val autoCompleteTextView2: AutoCompleteTextView = findViewById(R.id.autoCompleteTextView2)

        autoCompleteTextView1.setAdapter(adapter)
        autoCompleteTextView2.setAdapter(adapter)

        val diametro1: TextView = findViewById(R.id.diametro1)
        val distancia1: TextView = findViewById(R.id.distancia1)
        val densidad1: TextView = findViewById(R.id.densidad1)

        val diametro2: TextView = findViewById(R.id.diametro2)
        val distancia2: TextView = findViewById(R.id.distancia2)
        val densidad2: TextView = findViewById(R.id.densidad2)

        autoCompleteTextView1.setOnItemClickListener { parent, _, position, _ ->
            val planetaSeleccionado = parent.adapter.getItem(position) as Planeta
            diametro1.text = planetaSeleccionado.diametro.toString()
            distancia1.text = planetaSeleccionado.distanciaAlSol.toString()
            densidad1.text = planetaSeleccionado.densidad.toString()
        }

        autoCompleteTextView2.setOnItemClickListener { parent, _, position, _ ->
            val planetaSeleccionado = parent.adapter.getItem(position) as Planeta
            diametro2.text = planetaSeleccionado.diametro.toString()
            distancia2.text = planetaSeleccionado.distanciaAlSol.toString()
            densidad2.text = planetaSeleccionado.densidad.toString()
        }
    }
}