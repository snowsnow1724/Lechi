package com.example.lechi

import LecheAdapter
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
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

/**
 * Clase Ver: Pantalla donde se visualiza el catálogo de leches guardadas.
 * Utiliza un RecyclerView para optimizar el rendimiento al listar colecciones de datos dinámicas.
 */
class Ver : AppCompatActivity() {
    // RecyclerView: Vista avanzada que renderiza listas de datos grandes de forma eficiente reciclando sus vistas.
    lateinit var recy: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ver)

        // Configuración de la barra de herramientas Toolbar personalizada.
        val toolbar: Toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false) // Desactiva el título automático para que no rompa el diseño

        // Vinculación del RecyclerView definido en el XML
        recy = findViewById<RecyclerView>(R.id.recicler)
        
        /**
         * LinearLayoutManager: Define la orientación del scroll del RecyclerView.
         * En este caso, organiza los elementos de forma secuencial en una lista vertical única.
         */
        recy.layoutManager = LinearLayoutManager(this)

        /**
         * LecheAdapter: Adaptador personalizado encargado de mapear la lista global (listaLeches)
         * a cada contenedor visual (ViewHolder) del RecyclerView.
         * .notifyDataSetChanged(): Notifica al adaptador que el origen de datos mutó y que debe refrescar la interfaz.
         */
        val adapter = LecheAdapter(listaLeches)
        recy.adapter = adapter
        adapter.notifyDataSetChanged()

        // Ajustes para esquivar áreas restringidas de la pantalla física (barras de estado)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    /**
     * onPrepareOptionsMenu: Se llama justo antes de pintar el menú.
     * Sirve para realizar modificaciones dinámicas en tiempo de ejecución.
     * SharedPreferences: Se lee el rol guardado para ocultar opciones del menú si el usuario es "trabajador".
     */
    override fun onPrepareOptionsMenu(menu: Menu?): Boolean {
        val sharedPref = getSharedPreferences("Sesion", Context.MODE_PRIVATE)
        val rol = sharedPref.getString("roltrabajador", null)
        if (rol == "trabajador") {
            // .isVisible = false: Remueve de la vista del menú las acciones restringidas para este rol
            menu?.findItem(R.id.mRegistro)?.isVisible = false
            menu?.findItem(R.id.mActualizar)?.isVisible = false
            menu?.findItem(R.id.mEliminar)?.isVisible = false
        }
        return super.onPrepareOptionsMenu(menu)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu, menu)
        return super.onCreateOptionsMenu(menu)
    }

    /**
     * onOptionsItemSelected: Controla los eventos de navegación por Intents al tocar opciones de menú.
     */
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.getItemId() == R.id.mRegistro) {
            val cambio = Intent(this, MainActivity::class.java)
            startActivity(cambio)
        }
        if (item.getItemId() == R.id.mVer) {
            Toast.makeText(this, "Ya estas en ver", Toast.LENGTH_LONG).show()
        }
        if (item.getItemId() == R.id.mActualizar) {
            val cambio = Intent(this, Actualizar::class.java)
            if (listaLeches.isEmpty()) {
                Toast.makeText(this, "La lista está vacía", Toast.LENGTH_LONG).show()
                startActivity(cambio)
            } else {
                startActivity(cambio)
            }
        }
        if (item.getItemId() == R.id.mEliminar) {
            val cambio = Intent(this, Eliminar::class.java)
            if (listaLeches.isEmpty()) {
                Toast.makeText(this, "La lista está vacía", Toast.LENGTH_LONG).show()
                startActivity(cambio)
            } else {
                startActivity(cambio)
            }
        }
        if (item.itemId == R.id.mCerrarSes) {
            // Cierra la sesión activa borrando SharedPreferences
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
            val cambio = Intent(this, Contacto::class.java)
            startActivity(cambio)
        }
        return super.onOptionsItemSelected(item)
    }
}
