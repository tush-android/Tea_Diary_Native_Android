package com.firstapplication.tea_v6

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.firstapplication.tea_v6.databinding.ActivityNeworderdashBinding

class order_dash : AppCompatActivity() {
    private lateinit var binding: ActivityNeworderdashBinding
    private lateinit var db:DbHelper
    private lateinit var Orderadapter:orderAdapter
    private lateinit var recycle: RecyclerView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityNeworderdashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db=DbHelper(this@order_dash)
        val itemList = db.getAllitem()
        recycle=findViewById(R.id.recycler_view)
       // Orderadapter=orderAdapter(this@order_dash,itemList)
        //recycle.adapter=Orderadapter
        //recycle.layoutManager= LinearLayoutManager(this@order_dash)
    }
}