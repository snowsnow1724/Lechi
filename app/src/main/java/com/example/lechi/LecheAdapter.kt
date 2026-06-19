import MutableLeche.listaLeches
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.lechi.R
import com.example.lechi.Tarjeta
import com.example.lechi.DataClass

class LecheAdapter (private val lista:List<DataClass>) :
    RecyclerView.Adapter<LecheAdapter.ViewHolderClass>(){

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolderClass {
        val view= LayoutInflater.from(parent.context).inflate(R.layout.item_holder,parent,false)
        return ViewHolderClass(view)
    }

    override fun onBindViewHolder(holder: ViewHolderClass, position: Int) {
        val item=listaLeches[position]
        holder.marca.text=item.marca
        holder.empresa.text=item.empresa
        holder.marca.setOnClickListener {
            val context=holder.itemView.context
            val tarj= Intent(context, Tarjeta::class.java)
            tarj.putExtra("pos",position)
            context.startActivity(tarj)
        }
    }

    override fun getItemCount(): Int=lista.size

    class ViewHolderClass(view: View):
        RecyclerView.ViewHolder(view){
        val marca=view.findViewById<TextView>(R.id.txtmarca)
        val empresa=view.findViewById<TextView>(R.id.txtempresa)
    }

}
