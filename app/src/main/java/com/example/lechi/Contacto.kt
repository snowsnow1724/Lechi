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
 * Clase Contacto: Muestra los medios de contacto (correo electrónico) de soporte.
 */
class Contacto : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contacto)
        
        // Configuración de la barra superior Toolbar
        val toolbar: Toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        // supportActionBar?.setDisplayShowTitleEnabled(false): Desactiva el título automático de la app
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // Manejo de márgenes del sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    
     //onPrepareOptionsMenu: Controla la visibilidad de ítems del menú según el rol.
     // Se usa SharedPreferences para recuperar el rol del usuario logueado.
    override fun onPrepareOptionsMenu(menu: Menu?): Boolean {
        val sharedPref = getSharedPreferences("Sesion", Context.MODE_PRIVATE)
        val rol = sharedPref.getString("roltrabajador", null)
        if (rol == "trabajador") {
            // Restricción de acceso visual para el trabajador en las opciones de edición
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
            // Borrado de sesión persistente y regreso al Login
            val sharedPref = getSharedPreferences("Sesion", Context.MODE_PRIVATE)
            sharedPref.edit().clear().apply()
            val intent = Intent(this, Login::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
        if (item.itemId == R.id.mCreador) {
            val cambio = Intent(this, Creador::class.java)
            startActivity(cambio)
        }
        if (item.itemId == R.id.mContacto) {
            Toast.makeText(this, "Ya estas en contacto", Toast.LENGTH_LONG).show()
        }
        return super.onOptionsItemSelected(item)
    }
}
