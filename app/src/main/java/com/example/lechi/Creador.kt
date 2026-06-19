package com.example.lechi

import MutableLeche.listaLeches
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * Clase Creador: Actividad encargada de mostrar la información del desarrollador.
 */
class Creador : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_creador)
        
        // Configuración de la barra superior Toolbar
        val toolbar: Toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        // supportActionBar?.setDisplayShowTitleEnabled(false): Oculta el título automático del sistema
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // Manejo de márgenes del sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    /**
     * onPrepareOptionsMenu: Se ejecuta antes de renderizar el menú.
     * Aquí se aplican restricciones de visibilidad según el rol del usuario guardado en SharedPreferences.
     */
    override fun onPrepareOptionsMenu(menu: Menu?): Boolean {
        val sharedPref = getSharedPreferences("Sesion", Context.MODE_PRIVATE)
        val rol = sharedPref.getString("roltrabajador", null)
        if (rol == "trabajador") {
            // .isVisible = false: Remueve opciones del menú para el rol de trabajador
            menu?.findItem(R.id.mRegistro)?.isVisible = false
            menu?.findItem(R.id.mActualizar)?.isVisible = false
            menu?.findItem(R.id.mEliminar)?.isVisible = false
        }
        return super.onPrepareOptionsMenu(menu)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu,menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.getItemId() == R.id.mRegistro) {
            val cambio = Intent(this, MainActivity::class.java)
            startActivity(cambio)
        }
        if (item.getItemId() == R.id.mVer) {
            val cambio = Intent(this, Ver::class.java)
            if (listaLeches.isNotEmpty()) {
                startActivity(cambio)
            }
            else {
                Toast.makeText(this, "La lista está vacía", Toast.LENGTH_LONG).show()
                startActivity(cambio)
            }
        }
        if (item.getItemId() == R.id.mActualizar) {
            val cambio = Intent(this, Actualizar::class.java)
            if (listaLeches.isNotEmpty()) {
                startActivity(cambio)
            }
            else {
                Toast.makeText(this, "La lista está vacía", Toast.LENGTH_LONG).show()
                startActivity(cambio)
            }
        }
        if (item.getItemId() == R.id.mEliminar) {
            val cambio = Intent(this, Eliminar::class.java)
            if (listaLeches.isNotEmpty()) {
                startActivity(cambio)
            }
            else {
                Toast.makeText(this, "La lista está vacía", Toast.LENGTH_LONG).show()
                startActivity(cambio)
            }
        }
        if (item.itemId == R.id.mCerrarSes) {
            // Limpieza de sesión y redirección al Login
            val sharedPref = getSharedPreferences("Sesion", Context.MODE_PRIVATE)
            sharedPref.edit().clear().apply()
            val intent = Intent(this, Login::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
        if (item.itemId == R.id.mCreador) {
            Toast.makeText(this, "Ya estas en creador", Toast.LENGTH_LONG).show()
        }
        if (item.itemId == R.id.mContacto) {
            val cambio = Intent(this, Contacto::class.java)
            startActivity(cambio)
        }
        return super.onOptionsItemSelected(item)
    }
}
