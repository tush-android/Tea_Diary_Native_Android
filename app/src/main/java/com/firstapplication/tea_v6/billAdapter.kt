package com.firstapplication.tea_v6

import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import java.io.File

class billAdapter(private var bi:List<bills>,context:Context):RecyclerView.Adapter<billAdapter.ViewHolder>() {
    private val db:DbHelper= DbHelper(context)
    class ViewHolder(itemView: View):RecyclerView.ViewHolder(itemView){
        val nameone: TextView =itemView.findViewById(R.id.dateoforder2)
        val between:TextView=itemView.findViewById(R.id.between)
        val amount:TextView=itemView.findViewById(R.id.amount)
        val paidamount:TextView=itemView.findViewById(R.id.paidamount)
        val remaining:TextView=itemView.findViewById(R.id.remaining)
        val cramo:TextView=itemView.findViewById(R.id.creamount)
        val upd: ImageView =itemView.findViewById(R.id.up4)
        val delete: ImageView =itemView.findViewById(R.id.de4)
        val viewb:Button=itemView.findViewById(R.id.v4)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view= LayoutInflater.from(parent.context).inflate(R.layout.bill_his,parent,false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return bi.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val bills=bi[position]
        holder.nameone.text=bills.name
        holder.between.text=bills.date
        holder.amount.text=bills.pay.toString()
        holder.paidamount.text=bills.paid.toString()
        holder.remaining.text=bills.baki.toString()
        val credit=db.getcreditbycrname(bills.name)
        holder.cramo.text="$credit"
        holder.upd.setOnClickListener {
            val intent= Intent(holder.itemView.context,billupdate::class.java).apply {
                putExtra("billid",bills.id)
            }
            holder.itemView.context.startActivity(intent)
        }
        holder.delete.setOnClickListener {
            if (bills.baki > 0) {
                Toast.makeText(
                    holder.itemView.context,
                    "This Bill Not Delete Due To Remaining Amount is Not Paid",
                    Toast.LENGTH_LONG
                ).show()
            } else {
                val builder = AlertDialog.Builder(holder.itemView.context)
                builder.setTitle("ALERT....!")
                builder.setMessage("Are You Sure You Want To Delete This Order?")
                builder.setIcon(android.R.drawable.ic_dialog_alert)
                builder.setPositiveButton("Yes") { dialogInterface, which ->
                    db.deletebill(bills.id)
                    //refreshData(db.getbills())
                    Toast.makeText(holder.itemView.context, "Bill Deleted...!", Toast.LENGTH_SHORT)
                        .show()
                    // removeOrderAt(position)
                }
                builder.setNegativeButton("No") { dialogInterface, which ->
                    Toast.makeText(
                        holder.itemView.context,
                        "Bill Not Deleted...!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                val alertDialog: AlertDialog = builder.create()
                alertDialog.setCancelable(true)
                alertDialog.show()
            }
        }
        holder.viewb.setOnClickListener {
            /* val pdfData = db.getPdfByBillId(bills.id)
             if (pdfData != null) {
                 val pdfFile = File(holder.itemView.context.getExternalFilesDir(null), "temp_bill.pdf")
                 pdfFile.writeBytes(pdfData)
                /* val intent=Intent(Intent.ACTION_VIEW)
                 intent.setDataAndType(pdfFile.toUri(),"application/pdf")
                 intent.flags=Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION
                 try {
                     holder.itemView.context.startActivity(intent)
                 } catch (e: Exception) {
                     Toast.makeText(holder.itemView.context, "No PDF Viewer found.", Toast.LENGTH_SHORT).show()
                 }*/
                 val intent=Intent(holder.itemView.context,viewPdf::class.java).apply {
                     putExtra("billid",pdfFile.absolutePath)
                 }
                 holder.itemView.context.startActivity(intent)
             }
             else {
                 Toast.makeText(holder.itemView.context, "No PDF found for this bill.", Toast.LENGTH_SHORT).show()
             }*/
            val pdfData = db.getPdfByBillId(bills.id) // Retrieve PDF bytes from database
            if (pdfData != null) {
                val pdfFile = File(holder.itemView.context.getExternalFilesDir(null), "temp_bill.pdf")

                try {
                    pdfFile.writeBytes(pdfData) // Save the PDF to a file
                    Log.d("PDF_DEBUG", "PDF saved to: ${pdfFile.absolutePath}")
                    Toast.makeText(holder.itemView.context,"save==$pdfFile",Toast.LENGTH_LONG).show()// Debugging Log

                    if (pdfFile.exists()) {
                        Log.d("PDF_DEBUG", "PDF file exists!")
                    } else {
                        Log.e("PDF_DEBUG", "PDF file was NOT saved properly!")
                    }

                    val intent = Intent(holder.itemView.context, viewPdf::class.java).apply {
                        putExtra("billid", pdfFile.absolutePath)
                    }
                    holder.itemView.context.startActivity(intent)

                } catch (e: Exception) {
                    Log.e("PDF_DEBUG", "Error saving PDF: ${e.message}")
                    Toast.makeText(holder.itemView.context, "Failed to save PDF.", Toast.LENGTH_SHORT).show()
                }

            } else {
                Toast.makeText(holder.itemView.context, "No PDF found for this bill.", Toast.LENGTH_SHORT).show()
            }
    }

    }
    fun refreshData(newcus:List<bills>){
        bi=newcus
        notifyDataSetChanged()
    }

}

