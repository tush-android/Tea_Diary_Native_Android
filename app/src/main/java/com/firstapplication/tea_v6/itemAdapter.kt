package com.firstapplication.tea_v6

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class itemAdapter(private var ite:List<Item>,context:Context) : RecyclerView.Adapter<itemAdapter.ItemViewHolder>() {
    private val db:DbHelper= DbHelper(context)
    class ItemViewHolder(itemView: View):RecyclerView.ViewHolder(itemView){
        val title:TextView=itemView.findViewById(R.id.iname)
        val price:TextView=itemView.findViewById(R.id.imobile)
        val updatebutton:ImageView=itemView.findViewById(R.id.updateButton)
        val delete:ImageView=itemView.findViewById(R.id.deleteButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val view=LayoutInflater.from(parent.context).inflate(R.layout.item_list,parent,false)
        return ItemViewHolder(view)
    }

    override fun getItemCount(): Int=ite.size

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val ite=ite[position]
        holder.title.text=ite.title
        holder.price.text=ite.price
        holder.updatebutton.setOnClickListener {
            val intent = Intent(holder.itemView.context, itemupdate::class.java).apply {
                putExtra("itemId", ite.id)
            }
            holder.itemView.context.startActivity(intent)
        }
        holder.delete.setOnClickListener {
            val builder= AlertDialog.Builder(holder.itemView.context)
            builder.setTitle("ALERT....!")
            builder.setMessage("Are You Sure You Want To Delete This User?")
            builder.setIcon(android.R.drawable.ic_dialog_alert)
            builder.setPositiveButton("Yes"){dialogInterface , which ->
                db.deleteitem(ite.id)
                refereshData(db.getAllitem())
                Toast.makeText(holder.itemView.context,"Item Deleted...!",Toast.LENGTH_SHORT).show()
            }
            builder.setNegativeButton("No"){ dialogInterface,which->
                Toast.makeText(holder.itemView.context,"User Not Deleted...!",Toast.LENGTH_SHORT).show()
            }
            val alertDialog:AlertDialog=builder.create()
            alertDialog.setCancelable(true)
            alertDialog.show()
        }
    }
    fun refereshData(newite:List<Item>){
        ite=newite
        notifyDataSetChanged()
    }
}