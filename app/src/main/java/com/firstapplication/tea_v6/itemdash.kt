package com.firstapplication.tea_v6

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.firstapplication.tea_v6.databinding.ActivityItemdashBinding

class itemdash : AppCompatActivity() {
    private lateinit var binding: ActivityItemdashBinding
    private lateinit var db:DbHelper
    private lateinit var iteadapter:itemAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityItemdashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db= DbHelper(this@itemdash)
        iteadapter=itemAdapter(db.getAllitem(),this@itemdash)
        binding.noteitemRecyclerview.layoutManager=LinearLayoutManager(this@itemdash)
        binding.noteitemRecyclerview.adapter=iteadapter
        binding.addb.setOnClickListener{
            val intent=Intent(this,itemaddact::class.java)
            startActivity(intent)
        }
        checkData()
    }

    private fun checkData() {
        val items=db.getAllitem()
        if(items.isEmpty()){
            binding.noteitemRecyclerview.visibility= View.GONE
            binding.noitemImage.visibility=View.VISIBLE
            binding.noitemmessage.visibility=View.VISIBLE
        }
        else
        {
            binding.noteitemRecyclerview.visibility= View.VISIBLE
            binding.noitemImage.visibility=View.GONE
            binding.noitemmessage.visibility=View.GONE
        }
    }

    override fun onResume() {
        super.onResume()
        checkData()
        iteadapter.refereshData(db.getAllitem())
    }
}