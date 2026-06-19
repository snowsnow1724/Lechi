package com.example.lechi

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * Clase Tarjeta: Muestra los detalles completos de un café específico seleccionado desde la lista.
 * Incluye funcionalidad para realizar llamadas telefónicas directamente desde la app.
 */
class Tarjeta : AppCompatActivity() {
    // REQUEST_CALL: Código de solicitud para el permiso de realizar llamadas
    private val REQUEST_CALL=1
    
    // Declaración de variables para los TextViews que mostrarán la información detallada
    lateinit var marca: TextView
    lateinit var pais: TextView
    lateinit var empresa: TextView
    lateinit var telefono: TextView
    lateinit var tipo: TextView
    lateinit var nivel: TextView
    lateinit var intensidad: TextView
    lateinit var presentacion: TextView
    lateinit var peso: TextView
    lateinit var precio: TextView
    lateinit var btn: Button
    lateinit var regreso: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tarjeta)
        
        // Vinculación de las vistas mediante findViewById
        marca=findViewById<TextView>(R.id.marcaV)
        pais=findViewById<TextView>(R.id.paisV)
        empresa=findViewById<TextView>(R.id.empresaV)
        telefono=findViewById<TextView>(R.id.telefonoV)
        tipo=findViewById<TextView>(R.id.tipoV)
        nivel=findViewById<TextView>(R.id.nivelV)
        intensidad=findViewById<TextView>(R.id.intensidadV)
        presentacion=findViewById<TextView>(R.id.presentacionV)
        peso=findViewById<TextView>(R.id.pesoV)
        precio=findViewById<TextView>(R.id.precioV)
        btn=findViewById<Button>(R.id.llamada)
        regreso=findViewById<Button>(R.id.regresar)

        /**
         * intent.getIntExtra: Recupera la posición del elemento que fue pasada desde el adaptador
         * a través de un Intent. El valor '-1' es el valor por defecto si no se encuentra la clave.
         */
        val position: Int
        position= intent.getIntExtra("pos",-1)
        
        // Obtenemos el objeto de la lista global usando el índice recibido
        val item=MutableLeche.listaLeches[position]
        
        /**
         * .text: Setea el contenido visual.
         * Concatenamos etiquetas manuales con los datos reales del objeto.
         */
        marca.text = "Marca: ${item.marca}"
        pais.text = "País: ${item.pais}"
        empresa.text = "Empresa: ${item.empresa}"
        telefono.text = "Teléfono: ${item.telefono}"
        tipo.text = "Tipo: ${item.tipo}"
        nivel.text = "Nivel: ${item.nivel}"
        intensidad.text = "Intensidad: ${item.intensidad}"
        presentacion.text = "Presentación: ${item.presentacion}"
        peso.text = "Peso: ${item.peso}"
        precio.text = "Precio: $ ${item.precio}"

        // Listeners para los botones de acción
        btn.setOnClickListener { llamar() } // Llama a la función de telefonía
        regreso.setOnClickListener { 
            // Inicia navegación de regreso a la lista
            startActivity(Intent(this, Ver::class.java))
            finish() // Cierra la tarjeta para liberar recursos
        }

        // Manejo de márgenes del sistema (notch, barra de navegación)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    /**
     * llamar: Función que gestiona los permisos y la acción de marcado telefónico.
     */
    private fun llamar(){
        /**
         * ContextCompat.checkSelfPermission: Verifica si el usuario ya otorgó permiso de realizar llamadas.
         * Manifest.permission.CALL_PHONE: Permiso sensible que requiere aceptación explícita en Android 6.0 o superior.
         */
        if(ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)!= PackageManager.PERMISSION_GRANTED)
        {
            // ActivityCompat.requestPermissions: Abre el diálogo nativo de Android para solicitar el permiso.
            ActivityCompat.requestPermissions(this,arrayOf(Manifest.permission.CALL_PHONE),REQUEST_CALL)
        }
        else{
            /**
             * Intent(Intent.ACTION_CALL): Intent implícito para realizar una llamada inmediatamente.
             * Uri.parse("tel:..."): Convierte el número de teléfono en una dirección entendible por el sistema de telefonía.
             */
            val intent= Intent(Intent.ACTION_CALL)
            // Se usa el número de teléfono extraído del TextView para la llamada
            intent.data= Uri.parse("tel:" + telefono.text.toString().replace("Teléfono: ", ""))
            startActivity(intent)
        }
    }
}
/**
 * NOTA SOBRE VOLLEY:
 * Aunque no se implementa en esta pantalla, Volley podría usarse para traer la imagen del café
 * desde un servidor externo (usando ImageRequest) en lugar de usar un recurso local.
 */
