package com.firstapplication.tea_v6

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {
    private lateinit var addcus:CardView
    private lateinit var additem:CardView
    private lateinit var addorder:CardView
    private lateinit var history1:CardView
    private lateinit var billing:CardView
    private lateinit var developby:CardView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        addcus=findViewById(R.id.addcus)
        additem=findViewById(R.id.adding_item)
        addorder=findViewById(R.id.add_new_order)
        history1=findViewById(R.id.addbill)
        billing=findViewById(R.id.bill_history)
        developby=findViewById(R.id.developed_by)
        additem.setOnClickListener {
            val inten=Intent(this,itemdash::class.java)
            startActivity(inten)
        }
        addcus.setOnClickListener {
            val inte=Intent(this,cusdash::class.java)
            startActivity(inte)
        }
        addorder.setOnClickListener {
            val inv=Intent(this,neworderdash::class.java)
            startActivity(inv)
        }
        history1.setOnClickListener {
            val his=Intent(this,History::class.java)
            startActivity(his)
        }
        billing.setOnClickListener {
            val inrb=Intent(this,viewbills::class.java)
            startActivity(inrb)
        }
        developby.setOnClickListener {
            val indevlop=Intent(this,dinfo::class.java)
            startActivity(indevlop)
        }
    }
}