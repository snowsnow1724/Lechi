package com.example.lechi

import MutableLeche.listaLeches
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.Menu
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

class Actualizar : AppCompatActivity() {
    // Componentes del layout vinculados
    lateinit var tipo: Spinner
    lateinit var nivel: Spinner
    lateinit var intensidad: Spinner
    lateinit var presentacion: Spinner
    lateinit var peso: Spinner

    // EditText: Cajas de texto interactivo
    lateinit var marcaE: EditText
    lateinit var paisE: EditText
    lateinit var empresaE: EditText
    lateinit var telefonoE: EditText
    lateinit var precioE: EditText
    lateinit var btnac: Button
    lateinit var btna: Button
    lateinit var btns: Button

    // pos: Variable de control del índice del café que se está visualizando en pantalla actualmente.
    var pos: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_actualizar)

        val toolbar: Toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false) // Desactiva título nativo de Android

        // Enlace de vistas mediante sus IDs correspondientes en el layout XML
        marcaE = findViewById<EditText>(R.id.marca1)
        paisE = findViewById<EditText>(R.id.pais1)
        empresaE = findViewById<EditText>(R.id.empresa1)
        telefonoE = findViewById<EditText>(R.id.telefono1)
        precioE = findViewById<EditText>(R.id.precio1)
        btnac = findViewById<Button>(R.id.actualiza)
        btna = findViewById<Button>(R.id.Ant)
        btns=findViewById<Button>(R.id.Sig)

        // Arreglos fuentes para poblar los Spinners de selección
        val t = arrayOf("Entera", "Deslactosada", "Light", "Semidescremada")
        val n = arrayOf("0%", "1%", "2%", "3%")
        val i = arrayOf("Natural", "Vainilla", "Chocolate", "Fresa")
        val pr = arrayOf("Bolsa", "Caja", "Botella", "Tetra Pak")
        val p = arrayOf("250ml", "500ml", "1L", "2L")

        tipo = findViewById<Spinner>(R.id.tipo1)
        nivel = findViewById<Spinner>(R.id.nivel1)
        intensidad = findViewById<Spinner>(R.id.intensidad1)
        presentacion = findViewById<Spinner>(R.id.presentacion1)
        peso = findViewById<Spinner>(R.id.peso1)

        // Configuración de los ArrayAdapter para inflar cada Spinner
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

        /**
         * mostrarDatos: Función interna auxiliar.
         * Toma el objeto en la posición 'pos' de listaLeches y setea el contenido de los EditTexts y Spinners.
         * t.indexOf(leche.tipo): Busca el índice numérico de la opción para indicarle al Spinner cuál preseleccionar.
         */
        fun mostrarDatos() {
            if (listaLeches.isNotEmpty()) {
                val leche = listaLeches[pos]
                marcaE.setText(leche.marca) // .setText(): Setea el valor de la caja de texto
                paisE.setText(leche.pais)
                empresaE.setText(leche.empresa)
                telefonoE.setText(leche.telefono)
                precioE.setText(leche.precio)
                tipo.setSelection(t.indexOf(leche.tipo)) // .setSelection(): Elige la opción del menú desplegable
                nivel.setSelection(n.indexOf(leche.nivel))
                intensidad.setSelection(i.indexOf(leche.intensidad))
                presentacion.setSelection(pr.indexOf(leche.presentacion))
                peso.setSelection(p.indexOf(leche.peso))
            }
            else {
                Toast.makeText(this, "La lista está vacía", Toast.LENGTH_LONG).show()
            }
        }
        
        // Ejecución inicial para pintar la primera leche de la lista al abrir la pantalla
        mostrarDatos()

        // Botón Actualizar: Guarda los campos modificados en la misma posición de la lista
        btnac.setOnClickListener {
            if (listaLeches.isEmpty()) {
                Toast.makeText(this, "No hay leches registradas para actualizar", Toast.LENGTH_LONG).show()
                marcaE.text.clear()
                paisE.text.clear()
                empresaE.text.clear()
                telefonoE.text.clear()
                precioE.text.clear()
                tipo.setSelection(0)
                nivel.setSelection(0)
                intensidad.setSelection(0)
                presentacion.setSelection(0)
                peso.setSelection(0)
            }
            else if(marcaE.text.isNotEmpty() && paisE.text.isNotEmpty() && empresaE.text.isNotEmpty() && telefonoE.text.isNotEmpty() && precioE.text.isNotEmpty()) {
                if (telefonoE.length() == 10){
                    // Construcción de la instancia modificada manteniendo el ID original
                    val info = DataClass(
                        id = listaLeches[pos].id, // Preservamos el identificador único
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
                    // Sobrescribimos el objeto viejo en la posición 'pos'
                    listaLeches[pos] = info
                    Toast.makeText(this, "Leche Actualizada correctamente", Toast.LENGTH_SHORT).show()
                }else{
                    Toast.makeText(this,"El numero de telefono debe contener unicamente 10 digitos", Toast.LENGTH_SHORT).show()
                }
            }else{
                Toast.makeText(this,"No dejes campos vacios", Toast.LENGTH_SHORT).show()
            }
        }

        // Botón Siguiente: Incrementa la posición de forma circular usando el operador residuo (%)
        btns.setOnClickListener {
            if (listaLeches.isNotEmpty()) {
                pos = (pos + 1) % listaLeches.size
                mostrarDatos() // Repinta las cajas de texto con la leche del nuevo índice
            }
            else{
                Toast.makeText(this, "No hay leches para mostrar", Toast.LENGTH_SHORT).show()
            }
        }

        // Botón Anterior: Decrementa la posición regresando al último elemento si es menor que 0
        btna.setOnClickListener {
            if (listaLeches.isNotEmpty()) {
                pos = if (pos > 0) pos - 1 else listaLeches.size - 1
                mostrarDatos()
            }
            else{
                Toast.makeText(this, "No hay leches para mostrar", Toast.LENGTH_SHORT).show()
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    }

    // toolbar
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
            Toast.makeText(this, "Estás en Actualizar", Toast.LENGTH_LONG).show()
        }
        if (item.getItemId() == R.id.mEliminar) {
            val cambio = Intent(this, Eliminar::class.java)
            if (listaLeches.isEmpty()) {
                Toast.makeText(this, "La lista está vacía", Toast.LENGTH_LONG).show()
                startActivity(cambio)
            }else{
                startActivity(cambio)
            }
        }
        if (item.itemId == R.id.mCerrarSes) {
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