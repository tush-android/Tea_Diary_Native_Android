package com.firstapplication.tea_v6

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.firstapplication.tea_v6.databinding.ActivityOrderDashBinding

class order_dash : AppCompatActivity() {
    private lateinit var binding:ActivityOrderDashBinding
    private lateinit var db:DbHelper
    private lateinit var recycle: RecyclerView
    private lateinit var itemview:orderAdapter
    private lateinit var totalTextView:TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityOrderDashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db= DbHelper(this@order_dash)
        val itemlist=db.getAllitem()
        recycle=findViewById(R.id.recycler_view)
        itemview= orderAdapter(this@order_dash,itemlist)
        recycle.adapter=itemview
        recycle.layoutManager=LinearLayoutManager(this@order_dash)
        totalTextView=findViewById(R.id.title_total_ans)
        //val totalprice=itemview.calculateTotalPrice()
        //totalTextView.text=totalprice.toString()
    }
}