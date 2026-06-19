import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.lechi.R
import com.example.lechi.DataClass

/**
 * EliminarAdapter: Adaptador especializado para gestionar la selección múltiple y eliminación de elementos.
 * Vincula objetos 'DataClass' a una vista que incluye un CheckBox.
 */
class EliminarAdapter(private val lista:List<DataClass>) :
    RecyclerView.Adapter<EliminarAdapter.ViewHolderClass>(){
    
    // seleccionados: Conjunto mutable (Set) para almacenar los objetos que el usuario marca para eliminar.
    // Un Set evita duplicados de forma automática.
    val seleccionados = mutableSetOf<DataClass>()

    /**
     * onCreateViewHolder: Se encarga de 'inflar' (crear) la vista visual de cada fila basándose en un XML.
     * R.layout.holder_eliminar: Es el archivo XML que contiene el diseño de cada tarjeta con checkbox.
     */
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolderClass {
        val view= LayoutInflater.from(parent.context).inflate(R.layout.holder_eliminar,parent,false)
        return ViewHolderClass(view)
    }

    /**
     * onBindViewHolder: Conecta los datos de un objeto Leche específico con los componentes visuales de una fila.
     * holder: Referencia a los elementos gráficos de la fila (TextViews, CheckBox).
     * position: Índice del elemento actual en la lista.
     */
    override fun onBindViewHolder(holder: ViewHolderClass, position: Int) {
        val item=lista[position]
        
        /**
         * .text: Propiedad utilizada para asignar el contenido visual a un TextView.
         * Concatenamos la etiqueta manual (ej: "Marca: ") con el valor dinámico del objeto (${item.marca}).
         */
        holder.marcaE.text = "Marca: ${item.marca}"
        holder.empresaE.text = "Empresa: ${item.empresa}"
        holder.pesoE.text = "Peso: ${item.peso}"
        holder.presentacionE.text = "Presentación: ${item.presentacion}"

        /**
         * Gestión del CheckBox:
         * 1. Limpiamos el Listener anterior (.setOnCheckedChangeListener(null)) para evitar activaciones 
         *    erróneas durante el reciclaje de la vista por parte del RecyclerView.
         * 2. Marcamos el CheckBox si el objeto ya estaba en nuestra lista de 'seleccionados'.
         * 3. Definimos un nuevo Listener para agregar/quitar el objeto del Set 'seleccionados' al ser marcado/desmarcado.
         */
        holder.checkE.setOnCheckedChangeListener(null)
        holder.checkE.isChecked = seleccionados.contains(item)
        holder.checkE.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                seleccionados.add(item) // Añade el objeto a la lista de candidatos a borrar
            } else {
                seleccionados.remove(item) // Lo quita si el usuario desmarca la opción
            }
        }
    }

    // getItemCount: Retorna el tamaño total de la colección de datos para que el RecyclerView sepa cuántas filas crear.
    override fun getItemCount(): Int=lista.size

    /**
     * ViewHolderClass: Clase contenedora que mantiene las referencias a los IDs del XML para no tener que buscarlos 
     * repetidamente con findViewById, lo cual ahorra procesamiento y mejora la fluidez del scroll.
     */
    class ViewHolderClass(view: View):
        RecyclerView.ViewHolder(view){
        val marcaE: TextView = view.findViewById(R.id.marcaE)
        val empresaE: TextView = view.findViewById(R.id.empresaE)
        val pesoE: TextView = view.findViewById(R.id.pesoE)
        val presentacionE: TextView = view.findViewById(R.id.presentacionE)
        val checkE: CheckBox = view.findViewById(R.id.check)
    }

}
