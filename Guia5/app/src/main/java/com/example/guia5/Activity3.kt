package com.example.guia5

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Activity3 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_3)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_muestra, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean = when (item.itemId) {
        R.id.opcion1 -> {
            Toast.makeText(this, "Abriendo Activity 1", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, Activity1::class.java))
            true
        }
        R.id.opcion2 -> {
            Toast.makeText(this, "Abriendo Activity 2", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, Activity2::class.java))
            true
        }
        R.id.opcion3 -> {
            Toast.makeText(this, "Ya estás en Activity 3", Toast.LENGTH_SHORT).show()
            true
        }
        R.id.opcion4 -> {
            Toast.makeText(this, "Abriendo Activity 4", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, Activity4::class.java))
            true
        }
        R.id.opcion_regresar -> {
            Toast.makeText(this, "Regresando al principal", Toast.LENGTH_SHORT).show()
            val i = Intent(this, MainActivity::class.java)
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(i)
            true
        }
        else -> super.onOptionsItemSelected(item)
    }
}
