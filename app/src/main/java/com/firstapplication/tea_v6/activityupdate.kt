package com.firstapplication.tea_v6

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.firstapplication.tea_v6.databinding.ActivityActivityupdateBinding

class activityupdate : AppCompatActivity() {
    private lateinit var binding: ActivityActivityupdateBinding
    private lateinit var db:DbHelper
    private var userid:Int=1
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityActivityupdateBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db=DbHelper(this@activityupdate)
        userid=intent.getIntExtra("user_id",-1)
        if(userid == -1){
            finish()
            return
        }
        val user1=db.getuserbyId(userid)
        binding.editname.setText(user1.name)
        binding.editmob.setText(user1.mob)
        binding.editaddr.setText(user1.addr)

        binding.edit1.setOnClickListener {

            val newname=binding.editname.text.toString()
            val newmob=binding.editmob.text.toString()
            val newaddr=binding.editaddr.text.toString()
            if (newname.isEmpty() || newmob.isEmpty() || newaddr.isEmpty()) {
                Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (newmob.length != 10 || !newmob.all { it.isDigit() }) {
                Toast.makeText(this, "Enter a valid 10-digit mobile number!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            val updateuser=customer(userid,newname,newmob,newaddr)
            db.update(updateuser)
            finish()
            Toast.makeText(this,"Changes Are Done....!", Toast.LENGTH_SHORT).show()
        }
    }
}