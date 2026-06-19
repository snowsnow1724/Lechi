package com.example.lechi

import DataClass
import android.content.Intent
import MutableLeche.listaLeches
import android.content.Context
import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.collections.indexOf

/**
 * MainActivity: Clase encargada del registro inicial de productos de café.
 * Recopila entradas mediante formularios visuales (EditText y Spinners) y guarda objetos en memoria.
 */
class MainActivity : AppCompatActivity() {
    // Variables declaradas con lateinit para inicializarse en onCreate cuando las vistas existan.
    // Spinner: Componente de lista desplegable de opciones fijas.
    lateinit var tipo: Spinner
    lateinit var nivel: Spinner
    lateinit var intensidad: Spinner
    lateinit var presentacion: Spinner
    lateinit var peso: Spinner

    // EditText: Componente gráfico para la entrada y edición de texto libre por parte del usuario.
    lateinit var marcaE: EditText
    lateinit var paisE: EditText
    lateinit var empresaE: EditText
    lateinit var telefonoE: EditText
    lateinit var precioE: EditText
    lateinit var btng: Button
    lateinit var btnv: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Hace que el contenido se extienda debajo de las barras del sistema (status & navigation bar)
        setContentView(R.layout.activity_main) // Asocia el layout XML a esta pantalla

        // toolbar: Barra superior personalizada que reemplaza la Action Bar por defecto de Android.
        val toolbar: Toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar) // Registra la toolbar como la barra de soporte oficial de la actividad
        
        /**
         * supportActionBar?.setDisplayShowTitleEnabled(false)
         * Desactiva el título por defecto impuesto por el sistema Android (tomado del label del Manifest)
         * permitiendo que nuestro diseño personalizado centrado dentro de toolbar.xml no se encime.
         */
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // findViewById: Metodo utilizado para vincular un elemento del layout XML con su objeto correspondiente en Kotlin.
        marcaE = findViewById<EditText>(R.id.marca)
        paisE = findViewById<EditText>(R.id.pais)
        empresaE = findViewById<EditText>(R.id.empresa)
        telefonoE = findViewById<EditText>(R.id.telefono)
        precioE = findViewById<EditText>(R.id.precio)
        btng = findViewById<Button>(R.id.guarda)
        btnv = findViewById<Button>(R.id.muestra)

        // Arreglos de Strings con las opciones que alimentarán a los Spinners
        val t = arrayOf("Arabica", "Robusta", "Mezcla")
        val n = arrayOf("Claro", "Medio", "Oscuro")
        val i = arrayOf("Suave", "Medio", "Fuerte")
        val pr = arrayOf("Grano", "Molido")
        val p = arrayOf("250gr", "500gr", "1Kg")

        tipo = findViewById<Spinner>(R.id.tipo)
        nivel = findViewById<Spinner>(R.id.nivel)
        intensidad = findViewById<Spinner>(R.id.intensidad)
        presentacion = findViewById<Spinner>(R.id.presentacion)
        peso = findViewById<Spinner>(R.id.peso)

        /**
         * ArrayAdapter: Adaptador estándar que actúa como intermediario para renderizar colecciones de datos
         * dentro de componentes de lista como los Spinners.
         * t, n, i, pr, p: Son los arrays origen de datos.
         * R.layout.item_spin: Especifica el diseño visual individual para cada fila del dropdown.
         */
        val adapterT = ArrayAdapter(this, R.layout.item_spin, R.id.textospin, t)
        adapterT.setDropDownViewResource(R.layout.item_spin)
        tipo.adapter = adapterT

        val adapterN = ArrayAdapter(this, R.layout.item_spin, R.id.textospin, n)
        adapterN.setDropDownViewResource(R.layout.item_spin)
        nivel.adapter = adapterN

        val adapterI = ArrayAdapter(this, R.layout.item_spin, R.id.textospin, i)
        adapterI.setDropDownViewResource(R.layout.item_spin)
        intensidad.adapter = adapterI

        val adapterPr = ArrayAdapter(this, R.layout.item_spin, R.id.textospin, pr)
        adapterPr.setDropDownViewResource(R.layout.item_spin)
        presentacion.adapter = adapterPr

        val adapterP = ArrayAdapter(this, R.layout.item_spin, R.id.textospin, p)
        adapterP.setDropDownViewResource(R.layout.item_spin)
        peso.adapter = adapterP

        // setOnClickListener: Registra un bloque de código para ejecutarse en el momento en que el usuario hace clic.
        btng.setOnClickListener {
            /**
             * .text: Propiedad que accede al Editable actual que posee el EditText.
             * .isNotEmpty(): Función de validación para asegurar que no se envíen campos en blanco.
             */
            if(marcaE.text.isNotEmpty() && paisE.text.isNotEmpty() && empresaE.text.isNotEmpty() && telefonoE.text.isNotEmpty() && precioE.text.isNotEmpty()) {
                if (telefonoE.length() == 10) {
                    /**
                     * DataClass: Modelo estructurado creado en el proyecto para representar los atributos de un Café.
                     * .text.toString(): Convierte el contenido editable a un String inmutable de Kotlin.
                     * .selectedItem.toString(): Extrae la opción actualmente seleccionada en el menú desplegable del Spinner.
                     */
                    val info = DataClass(
                        marca = marcaE.text.toString(),
                        pais = paisE.text.toString(),
                        empresa = empresaE.text.toString(),
                        telefono = telefonoE.text.toString(),
                        tipo = tipo.selectedItem.toString(),
                        nivel = nivel.selectedItem.toString(),
                        intensidad = intensidad.selectedItem.toString(),
                        presentacion = presentacion.selectedItem.toString(),
                        peso = peso.selectedItem.toString(),
                        precio = precioE.text.toString()
                    )
                    // listas.add(info): Agrega el nuevo elemento a la lista mutable global (ArrayList en memoria)
                    listaLeches.add(info)
                    // Toast: Componente nativo para mostrar notificaciones flotantes rápidas en pantalla.
                    Toast.makeText(this, "Café guardado correctamente", Toast.LENGTH_SHORT).show()
                    
                    // .text.clear(): Borra el texto actual de la caja de entrada para dejarla lista para un nuevo registro
                    marcaE.text.clear()
                    paisE.text.clear()
                    empresaE.text.clear()
                    telefonoE.text.clear()
                    precioE.text.clear()
                    tipo.setSelection(0) // Regresa el Spinner a la primera opción por defecto
                    nivel.setSelection(0)
                    intensidad.setSelection(0)
                    presentacion.setSelection(0)
                    peso.setSelection(0)
                }
                else{
                    Toast.makeText(this,"El numero de telefono debe contener unicamente 10 digitos", Toast.LENGTH_SHORT).show()
                }
            } else{
                Toast.makeText(this,"No dejes campos vacios", Toast.LENGTH_SHORT).show()
            }
        }

        btnv.setOnClickListener {
            /**
             * Intent: Mecanismo de comunicación asíncrona de Android. Aquí se utiliza un 'Intent Explícito'
             * indicando el contexto actual (this) y la clase destino (Ver::class.java) para lanzar otra pantalla.
             */
            val cambio = Intent(this, Ver::class.java)
            if (listaLeches.isNotEmpty()) {
                startActivity(cambio) // Inicia la transición hacia la actividad 'Ver'
            }
            else {
                Toast.makeText(this, "La lista está vacía", Toast.LENGTH_LONG).show()
                startActivity(cambio)
            }
        }

        // Configuración de Paddings automáticos para evitar solapamientos con la barra de navegación o notches.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }}

    // Infla las opciones del menú de navegación definidas en res/menu/menu.xml
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu,menu)
        return super.onCreateOptionsMenu(menu)
    }

    // Gestiona los clics en los elementos de la Toolbar superior.
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.getItemId() == R.id.mRegistro) {
            Toast.makeText(this, "Estás en el registro", Toast.LENGTH_LONG).show()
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
                startActivity(cambio)
            }
        }
        if (item.getItemId() == R.id.mEliminar) {
            val cambio = Intent(this, Eliminar::class.java)
            if (listaLeches.isNotEmpty()) {
                startActivity(cambio)
            } else {
                Toast.makeText(this, "La lista está vacía", Toast.LENGTH_LONG).show()
                startActivity(cambio)
            }
        }

        //Cerrar Sesión
        if (item.itemId == R.id.mCerrarSes) {
            val sharedPref = getSharedPreferences("Sesion", Context.MODE_PRIVATE)
            sharedPref.edit().clear().apply()
            val intent = Intent(this, Login::class.java)
            // FLAG_ACTIVITY_NEW_TASK y CLEAR_TASK: Destruyen la pila de actividades previa, impidiendo volver atrás.
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish() // Finaliza y remueve esta actividad de la pila de memoria del sistema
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
