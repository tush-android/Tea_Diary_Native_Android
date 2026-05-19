package com.firstapplication.tea_v6

import android.content.Context
import android.icu.text.Transliterator.Position
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.ViewParent
import android.widget.BaseAdapter
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class orderAdapter(private val context: Context,private var orderList: List<Item>):RecyclerView.Adapter<orderAdapter.ViewHolder>(){
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): orderAdapter.ViewHolder {
        val view=LayoutInflater.from(context).inflate(R.layout.order_list,parent,false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: orderAdapter.ViewHolder, position: Int) {
        val item=orderList[position]
        holder.itemNameTextView.text=item.title
        holder.itemPriceTextView.text=item.price
        holder.quantityEditText.setText("0")
        holder.quantityEditText.addTextChangedListener(object :TextWatcher{
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                if (s?.toString() != "") {
                    val quantity = s.toString().toInt()
                    val totalPrice = quantity * item.price.toInt()
                    holder.totalPriceTextView.text = totalPrice.toString()
                } else {
                    holder.totalPriceTextView.text = "0"
                }
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    override fun getItemCount(): Int =orderList.size
    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val itemNameTextView: TextView = view.findViewById(R.id.item_name)
        val itemPriceTextView: TextView = view.findViewById(R.id.item_price)
        val quantityEditText: EditText = view.findViewById(R.id.quantity_edit_text)
      //  val decreaseButton: ImageButton = view.findViewById(R.id.decrease_button)
       // val increaseButton: ImageButton = view.findViewById(R.id.increase_button)
        val totalPriceTextView: TextView = view.findViewById(R.id.total_price)
    }
    fun calculateTotalPrice(): Int {
        var totalPrice = 0
        for (i in 0 until orderList.size) {
            val view = LayoutInflater.from(context).inflate(R.layout.order_list, null)
            val quantityEditText = view.findViewById<EditText>(R.id.quantity_edit_text)
            val item = orderList[i]
            val quantity = quantityEditText.text.toString().toInt()
            totalPrice += quantity * item.price.toInt()
        }
        return totalPrice
    }
}


