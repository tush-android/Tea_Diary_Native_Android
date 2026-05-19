package com.firstapplication.tea_v6

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class Adapternew(private val context: Context, private var orderList: List<Item>) : RecyclerView.Adapter<Adapternew.ViewHolder>() {

    class ViewHolder(itemView: View):RecyclerView.ViewHolder(itemView){
        val itemNameTextView: TextView = itemView.findViewById(R.id.itemName11)
        val quantityEditText: EditText = itemView.findViewById(R.id.quantity11)
        val priceTextView: TextView = itemView.findViewById(R.id.price11)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Adapternew.ViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_layout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: Adapternew.ViewHolder, position: Int) {
        val item = orderList[position]
        holder.itemNameTextView.text = item.title
        holder.priceTextView.text = item.price
    }

    override fun getItemCount(): Int {
        return orderList.size
    }
    fun refreshData(neworder:List<Item>){
        orderList=neworder
        notifyDataSetChanged()
    }
}