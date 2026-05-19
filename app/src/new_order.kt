package com.firstapplication.tea_v6

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ListView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.firstapplication.tea_v6.databinding.ActivityNewOrderBinding

class new_order : AppCompatActivity() {
    private lateinit var binding:ActivityNewOrderBinding
    private lateinit var db:DbHelper
    private lateinit var itemAdapter:orderAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityNewOrderBinding.inflate(layoutInflater)
        val listview:RecyclerView=findViewById(R.id.recycler_view)
        db= DbHelper(this@new_order)
        val itemList=db.getAllitem()
     //  itemAdapter= orderAdapter(this@new_order,itemList)
      //  listview.adapter=itemAdapter
       // listview.layoutManager=LinearLayoutManager(this@new_order)
    }

}