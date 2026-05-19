package com.firstapplication.tea_v6

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView

class byuserAdapter(private var oby:List<ordersone>, context: Context): RecyclerView.Adapter<byuserAdapter.ViewHolder>() {
    private val db:DbHelper= DbHelper(context)
    class ViewHolder(itemView: View):RecyclerView.ViewHolder(itemView){
        val dateon:TextView=itemView.findViewById(R.id.dateoforder1)
        val total: TextView =itemView.findViewById(R.id.totalPri1)
        val updtwo: ImageView =itemView.findViewById(R.id.up2)
        val deltwo:ImageView=itemView.findViewById(R.id.de2)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view= LayoutInflater.from(parent.context).inflate(R.layout.byuser,parent,false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val orrd = oby[position]
        holder.dateon.text = orrd.date
        holder.total.text = orrd.Totala.toString()
        holder.updtwo.setOnClickListener {
            val intent = Intent(holder.itemView.context, orderupdate::class.java).apply {
                putExtra("orderid", orrd.id)
            }
            holder.itemView.context.startActivity(intent)
        }
        holder.deltwo.setOnClickListener {
            val builder = AlertDialog.Builder(holder.itemView.context)
            builder.setTitle("ALERT....!")
            builder.setMessage("Are You Sure You Want To Delete This Order?")
            builder.setIcon(android.R.drawable.ic_dialog_alert)
            builder.setPositiveButton("Yes") { dialogInterface, which ->
                db.deleteorder(orrd.id)
                Toast.makeText(holder.itemView.context, "Order Deleted...!", Toast.LENGTH_SHORT)
                    .show()
                removeOrderAt(position)
            }
            builder.setNegativeButton("No") { dialogInterface, which ->
                Toast.makeText(holder.itemView.context, "Order Not Deleted...!", Toast.LENGTH_SHORT)
                    .show()
            }
            val alertDialog: AlertDialog = builder.create()
            alertDialog.setCancelable(true)
            alertDialog.show()
        }
    }

    fun updateOrders(newOrders: List<ordersone>) {
        oby = newOrders
        notifyDataSetChanged()
    }
    private fun removeOrderAt(position: Int) {
        oby = oby.toMutableList().apply { removeAt(position) }
        notifyItemRemoved(position)
    }
    override fun getItemCount(): Int {
        return oby.size
    }
    fun getTotalAmount(): Double {
        return oby.sumOf { it.Totala }
    }


}