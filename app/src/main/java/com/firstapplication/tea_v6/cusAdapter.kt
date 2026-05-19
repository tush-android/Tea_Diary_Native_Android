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
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class cusAdapter(private var cus:List<customer>,context: Context):RecyclerView.Adapter<cusAdapter.CusViewHolder>() {
    private val db:DbHelper= DbHelper(context)
    class CusViewHolder(itemView: View):RecyclerView.ViewHolder(itemView){
        val cname:TextView=itemView.findViewById(R.id.cusname)
        val mobile:TextView=itemView.findViewById(R.id.cusmobile)
        val addr:TextView=itemView.findViewById(R.id.cusaddr)
        val upd:ImageView=itemView.findViewById(R.id.updateButton)
        val del:ImageView=itemView.findViewById(R.id.deleteButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CusViewHolder {
       val view=LayoutInflater.from(parent.context).inflate(R.layout.cust_list,parent,false)
        return CusViewHolder(view)
    }

    override fun getItemCount(): Int=cus.size

    override fun onBindViewHolder(holder: CusViewHolder, position: Int) {
        val cus=cus[position]
        holder.cname.text=cus.name
        holder.mobile.text=cus.mob
        holder.addr.text=cus.addr
        holder.upd.setOnClickListener {
            val intent= Intent(holder.itemView.context,activityupdate::class.java).apply{
                putExtra("user_id",cus.id)
            }
            holder.itemView.context.startActivity(intent)
        }
        holder.del.setOnClickListener {
           val builder= AlertDialog.Builder(holder.itemView.context)
            builder.setTitle("ALERT....!")
            builder.setMessage("Are You Sure You Want To Delete This User?")
            builder.setIcon(android.R.drawable.ic_dialog_alert)
            builder.setPositiveButton("Yes"){dialogInterface , which ->
               db.deleteuser(cus.id)
                refreshData(db.getAllUser())
                Toast.makeText(holder.itemView.context,"User Deleted...!",Toast.LENGTH_SHORT).show()
            }
            builder.setNegativeButton("No"){ dialogInterface,which->
                Toast.makeText(holder.itemView.context,"User Not Deleted...!",Toast.LENGTH_SHORT).show()
            }
            val alertDialog:AlertDialog=builder.create()
            alertDialog.setCancelable(true)
            alertDialog.show()
        }
    }
    fun refreshData(newcus:List<customer>){
        cus=newcus
        notifyDataSetChanged()
    }

}

