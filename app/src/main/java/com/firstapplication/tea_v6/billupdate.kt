package com.firstapplication.tea_v6

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.firstapplication.tea_v6.databinding.ActivityBillupdateBinding

class billupdate : AppCompatActivity() {
    private lateinit var binding:ActivityBillupdateBinding
    private lateinit var db:DbHelper
    private var billid:Int=1
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityBillupdateBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db=DbHelper(this@billupdate)
        billid=intent.getIntExtra("billid",-1)
        if(billid==-1){
            finish()
            return
        }
        val bill1=db.getbibyid(billid)
        val dateq=bill1.date
        binding.cust.setText(bill1.name)
        binding.Amount.setText(bill1.pay.toString())
        binding.paAmount.setText(bill1.paid.toString())
        binding.rrAmount.setText(bill1.baki.toString())
        val unameone = binding.cust.text.toString()
        val credit=db.getcreditbycrname(unameone)
        binding.cr.setText("$credit")
        ///binding.crAmount.setText(bill1.cr.toString())
        binding.paying.setOnClickListener {
            val paidamount = binding.abuser.text.toString()
            val Total = binding.Amount.text.toString()
            val uname = binding.cust.text.toString()
            if (paidamount.isEmpty() || Total.isEmpty()) {
                Toast.makeText(this@billupdate, "Please fill in all fields.", Toast.LENGTH_LONG)
                    .show()
                return@setOnClickListener
            }
            val paid = paidamount.toDouble()
            val totala = Total.toDouble()
            var cr:Double
            var newrama:Double
            val currentPaid = bill1.paid
            val currentCredit = db.getcreditbycrname(uname) ?: 0.0

            val totalPayable = totala - currentCredit
            //val totalpaid=currentPaid + paid
            var finalPaid: Double
            var remaining: Double
            var newCredit: Double
            val totalpaid=currentPaid + paid
            if (totalpaid <= totala) {
                newrama = totala - totalpaid
                val updatedbill = bills(billid, uname, dateq, totala, totalpaid, newrama)
                db.updbill(updatedbill)
            } else {
                val amountToCredit = totalpaid - totala
                val updatedbill = bills(billid, uname, dateq, totala, totalpaid, 0.0)
                db.updbill(updatedbill)
                val crd = db.getcreditbycrname(uname)
                if (crd != null) {
                    val newcreditAmount = crd + amountToCredit
                    db.updatecr(uname, newcreditAmount)
                } else {
                    val ins = crs(0, uname, amountToCredit)
                    db.insertcredit(ins)
                }
            }
            finish()
            //val cr = bill1.cr
            /* if (cr > 0.0) {
                val newrama = totala - (currentPaid + paid) // Remaining amount after adding payment
                val updatedbill = bills(billid, uname, dateq, totala, currentPaid + paid, newrama,cr)
                db.updbill(updatedbill)
                finish()
            } else {
                Toast.makeText(
                    this@billupdate,
                    "Please Enter a Valid Amount....!",
                    Toast.LENGTH_LONG
                ).show()
            }*/
         /*   if (paid > totala) {
                val newCredit = paid - totala // Update the credit
                val updatedBill =
                    bills(billid, uname, dateq, totala, currentPaid + totala, 0.0)
                db.updbill(updatedBill)
                finish()
            } else if (paid < totala) {
                val newRemaining = totala - (currentPaid + paid) // Calculate remaining balance
                val updatedBill =
                    bills(billid, uname, dateq, totala, currentPaid + paid, newRemaining)
                db.updbill(updatedBill)
                finish()
            }
            else {
                // Case when paid amount equals total, remaining balance becomes 0
                val updatedBill = bills(billid, uname, dateq, totala, currentPaid + paid, 0.0)
                db.updbill(updatedBill)
                finish()
            }*/
        }
    }
}