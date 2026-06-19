package com.example.lechi
import EliminarAdapter
import MutableLeche.listaLeches
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

/**
 * Clase Eliminar: Actividad encargada de la remoción de productos del catálogo.
 * Solo accesible para el rol de Administrador.
 */
class Eliminar : AppCompatActivity() {
    lateinit var recy: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_eliminar)

        // Configuración de la Toolbar superior con el ID específico de este layout
        val toolbar: Toolbar = findViewById<Toolbar>(R.id.toolbar1)
        setSupportActionBar(toolbar)
        // Desactiva el título automático para mantener el diseño personalizado del include
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // Inicialización del RecyclerView para mostrar la lista con Checkboxes
        recy=findViewById<RecyclerView>(R.id.reciclerE)
        recy.layoutManager= LinearLayoutManager(this)


         //Inicialización del Adaptador especializado en eliminación.
         // listaLeches: Es la fuente de datos global.

        val adapter=EliminarAdapter(listaLeches)
        recy.adapter=adapter
        adapter.notifyDataSetChanged()

        // Botón Eliminar: Ejecuta la limpieza de los elementos seleccionados
        val btnEliminar = findViewById<Button>(R.id.btnE)
        btnEliminar.setOnClickListener {
            // seleccionados: Accedemos al Set de objetos marcados dentro del adaptador
            val seleccionados = adapter.seleccionados
            if (seleccionados.isNotEmpty()) {
                /**
                 * Eliminamos por ID único para evitar que registros similares se borren por error.
                 */
                val idsParaBorrar = seleccionados.map { it.id }.toSet()
                listaLeches.removeAll { it.id in idsParaBorrar }

                seleccionados.clear() // Limpiamos el Set de selección después de borrar
                adapter.notifyDataSetChanged() // Refrescamos la lista visualmente
                Toast.makeText(this, "Leches eliminadas correctamente", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "No hay nada seleccionado para eliminar", Toast.LENGTH_SHORT).show()
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    
    /**
     * onPrepareOptionsMenu: Se ejecuta antes de mostrar el menú.
     * Se usa para validar permisos y ocultar opciones según el rol del usuario.
     */
    override fun onPrepareOptionsMenu(menu: Menu?): Boolean {
        /**
         * SharedPreferences: Recupera la sesión persistente para validar el rol.
         */
        val sharedPref = getSharedPreferences("Sesion", Context.MODE_PRIVATE)
        val rol = sharedPref.getString("rol", null)
        if (rol == "trabajador") {
            // El trabajador no tiene permiso para ver estas opciones en el menú
            menu?.findItem(R.id.mRegistro)?.isVisible = false
            menu?.findItem(R.id.mActualizar)?.isVisible = false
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
            if (listaLeches.isEmpty()) {
                Toast.makeText(this, "La lista está vacía", Toast.LENGTH_LONG).show()
                startActivity(cambio)
            }else{
                startActivity(cambio)
            }
        }
        if (item.getItemId() == R.id.mActualizar) {
            val cambio = Intent(this, Actualizar::class.java)
            if (listaLeches.isEmpty()) {
                Toast.makeText(this, "La lista está vacía", Toast.LENGTH_LONG).show()
                startActivity(cambio)
            }else{
                startActivity(cambio)
            }
        }
        if (item.getItemId() == R.id.mEliminar) {
            Toast.makeText(this, "Ya estas en Eliminar", Toast.LENGTH_LONG).show()
        }
        if (item.itemId == R.id.mCerrarSes) {
            // Borra la sesión y redirige al Login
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