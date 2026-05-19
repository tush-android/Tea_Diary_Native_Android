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

class HisAdapter(private var or: List<ordersone>, context: Context): RecyclerView.Adapter<HisAdapter.ViewHolder>() {
    private val db:DbHelper= DbHelper(context)
    private var startDate: String = ""
    private var endDate: String = ""
    class ViewHolder(itemView: View):RecyclerView.ViewHolder(itemView){
        val ordname: TextView =itemView.findViewById(R.id.cusnameone)
        val dateon:TextView=itemView.findViewById(R.id.dateoforder)
        val total:TextView=itemView.findViewById(R.id.totalPri)
        val upd: ImageView =itemView.findViewById(R.id.up1)
        val delete:ImageView=itemView.findViewById(R.id.de1)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view= LayoutInflater.from(parent.context).inflate(R.layout.or_tab,parent,false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val ord=or[position]
        holder.ordname.text=ord.name
        holder.dateon.text=ord.date
        holder.total.text=String.format("%.2f", ord.Totala)
        holder.upd.setOnClickListener {
            Toast.makeText(holder.itemView.context,"Order ID: ${ord.id}",Toast.LENGTH_LONG).show()
            val intent= Intent(holder.itemView.context,orderupdate::class.java).apply {
                putExtra("orderid",ord.id)
            }
            holder.itemView.context.startActivity(intent)
        }
        holder.delete.setOnClickListener {
            val builder= AlertDialog.Builder(holder.itemView.context)
            builder.setTitle("ALERT....!")
            builder.setMessage("Are You Sure You Want To Delete This Order?")
            builder.setIcon(android.R.drawable.ic_dialog_alert)
            builder.setPositiveButton("Yes"){dialogInterface , which ->
                db.deleteorder(ord.id)
                Toast.makeText(holder.itemView.context,"Order Deleted...!",Toast.LENGTH_SHORT).show()
                removeOrderAt(position)
            }
            builder.setNegativeButton("No"){ dialogInterface,which->
                Toast.makeText(holder.itemView.context,"Order Not Deleted...!",Toast.LENGTH_SHORT).show()
            }
            val alertDialog: AlertDialog =builder.create()
            alertDialog.setCancelable(true)
            alertDialog.show()
        }
    }
    fun updateOrders(newOrders: List<ordersone>) {
        or = newOrders
        notifyDataSetChanged()
    }
    private fun removeOrderAt(position: Int) {
        or = or.toMutableList().apply { removeAt(position) }
        notifyItemRemoved(position)
    }

    fun getTotalAmount(): Double {
        return or.sumOf { it.Totala }
    }

    /*fun setFilterParameter(startDate:String,endDate:String){
        this.startDate=startDate
        this.endDate=endDate
        refreshOrders()
    }*/


    //String.format("%2.f",ord.Totala)


    override fun getItemCount(): Int {
        return or.size
    }
}