package com.firstapplication.tea_v6

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.firstapplication.tea_v6.databinding.ActivityItemupdateBinding

class itemupdate : AppCompatActivity() {
    private lateinit var binding:ActivityItemupdateBinding
    private lateinit var db:DbHelper
    private var itemId:Int=1
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityItemupdateBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db=DbHelper(this@itemupdate)
        itemId=intent.getIntExtra("itemId",-1)
        if(itemId==-1){
            finish()
            return
        }
        val item1=db.getitemById(itemId)
        binding.edititemname.setText(item1.title)
        binding.edititemprice.setText(item1.price)
        binding.edit1.setOnClickListener {
            val newitem=binding.edititemname.text.toString()
            val newprice=binding.edititemprice.text.toString()
            val updateitem=Item(itemId,newitem,newprice)
            if (newitem.isEmpty() || newprice.isEmpty()) {
                Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            db.updateitem(updateitem)
            finish()
            Toast.makeText(this,"Changes Are Done....!", Toast.LENGTH_SHORT).show()
        }
    }
}