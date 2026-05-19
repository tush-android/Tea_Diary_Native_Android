package com.firstapplication.tea_v6

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.firstapplication.tea_v6.databinding.ActivityAddcusactBinding

class addcusact : AppCompatActivity() {
    private lateinit var binding:ActivityAddcusactBinding
    private lateinit var db:DbHelper
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       binding= ActivityAddcusactBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db= DbHelper(this@addcusact)

        binding.add1.setOnClickListener {
            val name=binding.cusname.text.toString()
            val mob=binding.cusmob.text.toString()
            val addr=binding.cusaddr.text.toString()
            if (name.isEmpty() || mob.isEmpty() || addr.isEmpty()) {
                Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (mob.length != 10 || !mob.all { it.isDigit() }) {
                Toast.makeText(this, "Enter a valid 10-digit mobile number!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val check=db.getallusername()

            if (db.isCustomerExists(name)) {
                Toast.makeText(this, "Customer already exists!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val cus=customer(0,name,mob,addr)
            db.insertuser(cus)
            finish()
            Toast.makeText(this,"User Saved...!",Toast.LENGTH_SHORT).show()
        }
    }
}