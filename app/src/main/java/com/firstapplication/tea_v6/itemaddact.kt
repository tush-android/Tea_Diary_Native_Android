package com.firstapplication.tea_v6

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.firstapplication.tea_v6.databinding.ActivityAddcusactBinding
import com.firstapplication.tea_v6.databinding.ActivityItemaddactBinding
import com.firstapplication.tea_v6.databinding.ActivityItemdashBinding

class itemaddact : AppCompatActivity() {
    private lateinit var binding:ActivityItemaddactBinding
    private lateinit var db:DbHelper
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityItemaddactBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db= DbHelper(this@itemaddact)
        binding.add2.setOnClickListener {
            val title=binding.itname.text.toString()
            val price=binding.itprice.text.toString()
            if (title.isEmpty() || price.isEmpty()) {
                Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (db.isItemExists(title)) {
                Toast.makeText(this, "Item already exists!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val it=Item(0,title,price)
            db.additem(it)
            finish()
            Toast.makeText(this,"Item Saved...!",Toast.LENGTH_SHORT).show()
        }
    }
}