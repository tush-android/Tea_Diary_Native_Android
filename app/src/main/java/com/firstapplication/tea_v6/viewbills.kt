package com.firstapplication.tea_v6

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.firstapplication.tea_v6.databinding.ActivityViewbillsBinding

class viewbills : AppCompatActivity() {
    private lateinit var binding:ActivityViewbillsBinding
    private lateinit var db:DbHelper
    private lateinit var bAda:billAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityViewbillsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db= DbHelper(this@viewbills)
        bAda= billAdapter(db.getbills(),this@viewbills)
        binding.bills1.layoutManager= LinearLayoutManager(this)
        binding.bills1.adapter=bAda
    }
    override fun onResume() {
        super.onResume()
        bAda.refreshData(db.getbills())
    }
}