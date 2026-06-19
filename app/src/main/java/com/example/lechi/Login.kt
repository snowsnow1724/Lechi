package com.example.lechi

import MutableLeche.listaLeches
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * Clase Login: Se encarga de gestionar el inicio de sesión de la aplicación.
 * Aquí se validan las credenciales y se manejan las sesiones persistentes.
 */
class Login : AppCompatActivity() {
    // lateinit: Indica que la variable se inicializará después (en el onCreate)
    lateinit var btnlog: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Permite que el diseño use toda la pantalla (incluyendo barras de estado)
        enableEdgeToEdge()

        /**
         * SharedPreferences: Sistema de almacenamiento clave-valor persistente.
         * Se usa aquí para guardar si el usuario ya inició sesión y su rol.
         * Context.MODE_PRIVATE: Solo esta aplicación puede leer estos datos.
         */
        val sharedPref = getSharedPreferences("Sesion", Context.MODE_PRIVATE)

        // getString: Recupera un valor de SharedPreferences. Si no existe, devuelve el segundo parámetro (null)
        val sesionActiva = sharedPref.getString("sesion_activa", null)

        // Verificamos si ya hay una sesión guardada para saltar el login
        if (sesionActiva != null) {
            if (sesionActiva == "admin") {
                // Intent: Objeto que permite navegar entre actividades o componentes
                startActivity(Intent(this, MainActivity::class.java))
                finish() // Cierra la actividad actual para que no se regrese con el botón "atrás"
            } else if (sesionActiva == "trabajador") {
                startActivity(Intent(this, Ver::class.java))
                finish()
            }
        }

        // setContentView: Infla el diseño XML asociado a esta actividad
        setContentView(R.layout.activity_login)

        /**
         * findViewById: Busca un elemento visual en el XML por su ID.
         * EditText: Campo donde el usuario puede escribir texto.
         */
        val user = findViewById<EditText>(R.id.user)
        val pass = findViewById<EditText>(R.id.pass)
        btnlog = findViewById<Button>(R.id.btnlogin)

        // setOnClickListener: Define la acción a realizar cuando se presiona el botón
        btnlog.setOnClickListener {
            /**
             * .text: Obtiene el contenido del EditText.
             * .toString(): Convierte el objeto editable a una cadena de texto simple.
             */
            val usuario = user.text.toString()
            val password = pass.text.toString()

            /**
             * sharedPref.edit(): Abre el modo edición de las preferencias.
             * putString: Guarda un dato de tipo texto.
             * apply(): Guarda los cambios de forma asíncrona en segundo plano (preferible sobre commit()).
             * Nota: Aquí se están "quemando" (hardcoding) las credenciales por defecto.
             */
            sharedPref.edit().putString("rol1", "trabajador").apply()
            sharedPref.edit().putString("rol", "admin").apply()
            sharedPref.edit().putString("claveadm", "admin").apply()
            sharedPref.edit().putString("clavetrab", "1234").apply()

            // Validación de campos vacíos
            if (usuario.isEmpty()) {
                // Toast: Pequeña notificación emergente que desaparece después de unos segundos
                Toast.makeText(this, "Usuario Vacio", Toast.LENGTH_LONG).show()
            } else if (password.isEmpty()) {
                Toast.makeText(this, "Contraseña Vacía", Toast.LENGTH_LONG).show()
            }
            else {
                // Recuperamos las credenciales guardadas para comparar
                val adminUser = sharedPref.getString("rol", "")
                val adminPass = sharedPref.getString("claveadm", "")
                val userTrab = sharedPref.getString("rol1", "")
                val passTrab = sharedPref.getString("clavetrab", "")

                // Lógica de validación de usuario y contraseña
                if (usuario == adminUser && password == adminPass) {
                    sharedPref.edit().putString("sesion_activa", "admin").apply()
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                } else if (usuario == userTrab && password == passTrab) {
                    sharedPref.edit().putString("sesion_activa", "trabajador").apply()
                    sharedPref.edit().putString("roltrabajador", "trabajador").apply()
                    
                    val cambio = Intent(this, Ver::class.java)
                    if (listaLeches.isNotEmpty()) {
                        startActivity(cambio)
                    } else {
                        Toast.makeText(this, "La lista está vacía", Toast.LENGTH_LONG).show()
                        startActivity(cambio)
                    }
                    finish()
                } else {
                    // Mensajes de error específicos si las credenciales fallan
                    if(usuario == adminUser && password != adminPass){
                        Toast.makeText(this, "Contraseña incorrecta", Toast.LENGTH_SHORT).show()
                        pass.text.clear() // .clear(): Borra el texto del EditText
                    }
                    if(usuario != adminUser && password == adminPass){
                        Toast.makeText(this, "Usuario incorrecto", Toast.LENGTH_SHORT).show()
                        user.text.clear()
                    }
                    if(usuario == userTrab && password != passTrab){
                        Toast.makeText(this, "Contraseña incorrecta", Toast.LENGTH_SHORT).show()
                        pass.text.clear()
                    }
                    if(usuario != userTrab && password == passTrab){
                        Toast.makeText(this, "Usuario incorrecto", Toast.LENGTH_SHORT).show()
                        user.text.clear()
                    }
                }
            }
        }

        // Manejo de márgenes del sistema (notch, barra de navegación) para que el diseño no se encime
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

}

/**
 * NOTA SOBRE VOLLEY:
 * Volley es una librería de Android que sirve para realizar peticiones HTTP (consumir APIs).
 * Aunque no se usa en este archivo, se aplica cuando quieres traer datos de internet (JSON)
 * en lugar de usar datos guardados localmente. Funciona creando una cola de peticiones (RequestQueue).
 */
