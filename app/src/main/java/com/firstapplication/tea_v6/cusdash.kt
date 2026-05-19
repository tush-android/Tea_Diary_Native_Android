package com.firstapplication.tea_v6

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import com.firstapplication.tea_v6.databinding.ActivityCusdashBinding

class cusdash : AppCompatActivity() {
    private lateinit var binding:ActivityCusdashBinding
    private lateinit var db:DbHelper
    private lateinit var Useradapter:cusAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       binding=ActivityCusdashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db= DbHelper(this@cusdash)
        Useradapter= cusAdapter(db.getAllUser(),this@cusdash)
        binding.noteRecyclerview.layoutManager=LinearLayoutManager(this)
        binding.noteRecyclerview.adapter=Useradapter
        binding.addc.setOnClickListener {
            val intent= Intent(this,addcusact::class.java)
            startActivity(intent)
        }
        checkData()
    }

    private fun checkData() {
        val customers=db.getAllUser()
        if(customers.isEmpty()){
            binding.noteRecyclerview.visibility = View.GONE
            binding.noDataImage.visibility=View.VISIBLE
            binding.nomessage.visibility=View.VISIBLE
        }
        else{
            binding.noteRecyclerview.visibility = View.VISIBLE
            binding.noDataImage.visibility = View.GONE
            binding.nomessage.visibility=View.GONE
        }
    }

    override fun onResume(){
        super.onResume()
        checkData()
        Useradapter.refreshData(db.getAllUser())
    }
}