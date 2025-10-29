package com.example.elsol

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "El sol"

        val recyclerViewSolar: RecyclerView = findViewById(R.id.recyclerViewSolar)
        recyclerViewSolar.layoutManager = GridLayoutManager(this, 2)

        val solarList = mutableListOf(
            SolarItem("corona solar", R.drawable.corona_solar),
            SolarItem("erupcion solar", R.drawable.erupcionsolar),
            SolarItem("espículas", R.drawable.espiculas),
            SolarItem("filamentos", R.drawable.filamentos),
            SolarItem("magnetoesfera", R.drawable.magnetosfera),
            SolarItem("mancha solar", R.drawable.manchasolar)
        )

        val solarAdapter = SolarAdapter(solarList)
        recyclerViewSolar.adapter = solarAdapter
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_compare -> {
                val intent = Intent(this, CompararPlanetasActivity::class.java)
                startActivity(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}