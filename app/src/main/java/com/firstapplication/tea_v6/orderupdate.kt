package com.firstapplication.tea_v6

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.view.Gravity
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContextCompat
import com.firstapplication.tea_v6.databinding.ActivityOrderupdateBinding

/*class orderupdate : AppCompatActivity() {
    private lateinit var binding:ActivityOrderupdateBinding
    private lateinit var db:DbHelper
    private var orderid:Int=1
    //val uswe=db.getOrderbi(orderid)
    private var grandTotal = 0.0
    var final=0

    private fun calculateTotal(quantity: Int, price: String): String {
        val priceValue = price.toDoubleOrNull() ?: 0.0
        return (quantity * priceValue).toString()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityOrderupdateBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db=DbHelper(this@orderupdate)
        orderid=intent.getIntExtra("orderid",-1)
        if(orderid==-1){
            finish()
            return
        }
        val allItems = db.getAllitem()
        val uswe=db.getOrderbi(orderid)
        binding.customeName.text = uswe.name
        binding.odate.text=uswe.date
        val totalPriceTextView = findViewById<TextView>(R.id.totalPriceTextViewone)
        val itemNames=uswe.oitname.split(",").map { it.trim() }
        val itemPric=uswe.oip.split(",").map { it.trim() }
        val qun=uswe.qun.split(",").map { it.trim().toIntOrNull() ?: 0 }
        val scrollView = findViewById<ScrollView>(R.id.scrollone)
        val scrollContainer = scrollView.getChildAt(0) as LinearLayout
        for(item in allItems) {
            val index = itemNames.indexOf(item.title)
            if (index != -1) {
                qun.getOrNull(index) ?: 0
            } else {
                0
            }
            val itemprice = itemPric.getOrNull(index)?.toDoubleOrNull() ?: 0.0
            val qunn = qun.getOrNull(index) ?: 0

            val itemLayout = LinearLayout(this)  // or getContext() if you're in a fragment
            itemLayout.orientation = LinearLayout.HORIZONTAL
            itemLayout.setPadding(8, 8, 8, 8)  // Add padding around the row
            itemLayout.weightSum = 4f

            val itemNameTextView = TextView(this)
            itemNameTextView.layoutParams =
                LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.5f)
            itemNameTextView.text = item.price
            itemNameTextView.gravity = Gravity.START
            itemNameTextView.textSize = 16f
            itemNameTextView.setTypeface(itemNameTextView.typeface, android.graphics.Typeface.BOLD)
            itemNameTextView.setTextColor(ContextCompat.getColor(this, R.color.blue))
            itemNameTextView.setPadding(8, 4, 8, 12)

            val itemQuantityEditText = EditText(this)
            itemQuantityEditText.layoutParams =
                LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1f)
            itemQuantityEditText.inputType = InputType.TYPE_CLASS_NUMBER
            itemQuantityEditText.setText(qunn.toString())
            itemQuantityEditText.gravity = Gravity.CENTER
            itemQuantityEditText.textSize = 16f
            // itemQuantityEditText.setBackgroundColor(ContextCompat.getColor(this,R.color.lavender))
            itemQuantityEditText.setBackgroundResource(R.drawable.border)
            itemQuantityEditText.setPadding(8, 4, 8, 12)

            val itemPriceTextView = TextView(this)
            itemPriceTextView.layoutParams =
                LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 0.5f)
            itemPriceTextView.text = item.price
            itemPriceTextView.gravity = Gravity.CENTER
            itemPriceTextView.textSize = 16f
            itemPriceTextView.setTextColor(ContextCompat.getColor(this, R.color.blue))
            itemPriceTextView.setPadding(8, 4, 8, 12)

            val initialTotalPrice = qunn * itemprice
            val itemTotalPriceTextView = TextView(this)
            itemTotalPriceTextView.layoutParams =
                LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 0.5f)
            itemTotalPriceTextView.text =String.format("%.2f", initialTotalPrice)
            //calculateTotal(0, item.itp)  // Default quantity to 1 for now
            itemTotalPriceTextView.gravity = Gravity.CENTER
            itemTotalPriceTextView.textSize = 16f
            itemTotalPriceTextView.setTextColor(ContextCompat.getColor(this, R.color.blue))
            itemTotalPriceTextView.setPadding(8, 0, 0, 0)

            grandTotal += initialTotalPrice

            itemLayout.addView(itemNameTextView)
            itemLayout.addView(itemQuantityEditText)
            itemLayout.addView(itemPriceTextView)
            itemLayout.addView(itemTotalPriceTextView)

            val scrollContainer = scrollView.getChildAt(0) as LinearLayout
            scrollContainer.addView(itemLayout)
            itemQuantityEditText.addTextChangedListener(object : TextWatcher {
                override fun afterTextChanged(s: Editable?) {
                    // When the user changes the quantity, update the total price
                    val quantityText = s.toString()
                    val quantity =
                        quantityText.toIntOrNull() ?: 0  // Default to 1 if input is invalid
                    val totalPrice = calculateTotal(quantity, item.price)
                    itemTotalPriceTextView.text = totalPrice

                    grandTotal = 0.0
                    for (i in 0 until scrollContainer.childCount) {
                        val childLayout = scrollContainer.getChildAt(i) as LinearLayout
                        val totalTextView = childLayout.getChildAt(3) as TextView
                        val itemTotal = totalTextView.text.toString().toDoubleOrNull() ?: 0.0
                        grandTotal += itemTotal
                    }
                    totalPriceTextView.text = String.format("%.2f", grandTotal)

                    // Update the total price TextView

                }

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                    // No action needed here
                }

                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    // No action needed here
                }
            })
        }
        totalPriceTextView.text = String.format("%.2f", grandTotal)
        binding.u1.setOnClickListener {
            val updatedItemNames = mutableListOf<String>()
            val updatedItemPrices = mutableListOf<String>()
            val updatedQuantities = mutableListOf<String>()
            var grandTotal = 0.0
            val scrollContainer = findViewById<ScrollView>(R.id.scrollone).getChildAt(0) as LinearLayout
            for (i in 0 until scrollContainer.childCount) {
                val itemLayout = scrollContainer.getChildAt(i) as LinearLayout
                val itemNameTextView = itemLayout.getChildAt(0) as TextView
                updatedItemNames.add(itemNameTextView.text.toString())

                val quantityEditText = itemLayout.getChildAt(1) as EditText
                val quantity = quantityEditText.text.toString().toIntOrNull() ?: 0
                updatedQuantities.add(quantity.toString())

                val priceTextView = itemLayout.getChildAt(2) as TextView
                val price = priceTextView.text.toString().toDoubleOrNull() ?: 0.0
                updatedItemPrices.add(price.toString())

                grandTotal += quantity * price
            }
            val updateorder=ordersone(
                id=orderid,
                name=binding.customeName.text.toString(),
                oitname = updatedItemNames.joinToString(","),
                oip=updatedItemPrices.joinToString(","),
                qun=updatedQuantities.joinToString(","),
                Totala = grandTotal,
                finalp=grandTotal,
                date=binding.odate.text.toString(),
                status = "Y"
            )
            val builder= AlertDialog.Builder(this@orderupdate)
            builder.setTitle("ALERT....!")
            builder.setMessage("Are You Sure You Want Update To This Order?")
            builder.setIcon(android.R.drawable.ic_dialog_alert)
            builder.setPositiveButton("Yes"){dialogInterface , which ->
                val intent= Intent(this,History::class.java)
                startActivity(intent)
                db.updateorder(updateorder)
                finish()
            }
            builder.setNegativeButton("No"){ dialogInterface,which->

            }
            val alertDialog: AlertDialog =builder.create()
            alertDialog.setCancelable(true)
            alertDialog.show()
        }
    }
}*/
class orderupdate : AppCompatActivity() {
    private lateinit var binding:ActivityOrderupdateBinding
    private lateinit var db:DbHelper
    private var orderid:Int=1
    //val uswe=db.getOrderbi(orderid)
    private var grandTotal = 0.0
    var final=0

    private fun calculateTotal(quantity: Int, price: String): String {
        val priceValue = price.toDoubleOrNull() ?: 0.0
        return (quantity * priceValue).toString()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityOrderupdateBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db=DbHelper(this@orderupdate)
        orderid=intent.getIntExtra("orderid",-1)
        if(orderid==-1){
            finish()
            return
        }
        val allItems = db.getAllitem()
        val uswe=db.getOrderbi(orderid)
        binding.customeName.text = uswe.name
        binding.odate.text=uswe.date
        val totalPriceTextView = findViewById<TextView>(R.id.totalPriceTextViewone)
        val itemNames=uswe.oitname.split(",").map { it.trim() }
        val itemPric=uswe.oip.split(",").map { it.trim() }
        val qun=uswe.qun.split(",").map { it.trim().toIntOrNull() ?: 0 }

        val scrollView = findViewById<ScrollView>(R.id.scrollone)
        for(item in allItems){
            val index=itemNames.indexOf(item.title)
            if(index != -1){
                qun.getOrNull(index) ?: 0
            }
            else{
                0
            }

            val itemprice=itemPric.getOrNull(index)?.toDoubleOrNull() ?: 0.0
            val qunn=qun.getOrNull(index) ?: 0

            val itemLayout = LinearLayout(this)  // or getContext() if you're in a fragment
            itemLayout.orientation = LinearLayout.HORIZONTAL
            itemLayout.setPadding(8, 8, 8, 8)  // Add padding around the row
            itemLayout.weightSum = 4f

            val itemNameTextView = TextView(this)
            itemNameTextView.layoutParams =
                LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.5f)
            itemNameTextView.text = item.title
            itemNameTextView.gravity = Gravity.START
            itemNameTextView.textSize = 18f
            itemNameTextView.setTypeface(itemNameTextView.typeface, android.graphics.Typeface.BOLD)
            itemNameTextView.setTextColor(ContextCompat.getColor(this, R.color.lavender))
            itemNameTextView.setPadding(8, 4, 8, 12)

            // Create and configure Quantity EditText
            val itemQuantityEditText = EditText(this)
            itemQuantityEditText.layoutParams =
                LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1f)
            itemQuantityEditText.inputType = InputType.TYPE_CLASS_NUMBER
            itemQuantityEditText.setText(qunn.toString())
            itemQuantityEditText.gravity = Gravity.END
            itemQuantityEditText.textSize = 16f
            // itemQuantityEditText.setBackgroundColor(ContextCompat.getColor(this,R.color.lavender))
            itemQuantityEditText.setBackgroundResource(R.drawable.border)
            itemQuantityEditText.setPadding(8, 4, 8, 12)

            // Create and configure Item Price TextView
            val itemPriceTextView = TextView(this)
            itemPriceTextView.layoutParams =
                LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 0.5f)
            itemPriceTextView.text = item.price
            itemPriceTextView.gravity = Gravity.END
            itemPriceTextView.textSize = 16f
            itemPriceTextView.setTextColor(ContextCompat.getColor(this, R.color.lavender))
            itemPriceTextView.setPadding(8, 4, 8, 12)

            // Create and configure Item Total Price TextView
            val initialTotalPrice = qunn * itemprice
            val itemTotalPriceTextView = TextView(this)
            itemTotalPriceTextView.layoutParams =
                LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            itemTotalPriceTextView.text =String.format("%.2f", initialTotalPrice)
            //calculateTotal(0, item.itp)  // Default quantity to 1 for now
            itemTotalPriceTextView.gravity = Gravity.END
            itemTotalPriceTextView.textSize = 16f
            itemTotalPriceTextView.setTextColor(ContextCompat.getColor(this, R.color.lavender))
            itemTotalPriceTextView.setPadding(8, 4, 8, 12)

            // Add all the views to the itemLayout (which is a horizontal LinearLayout)
            grandTotal += initialTotalPrice

            itemLayout.addView(itemNameTextView)
            itemLayout.addView(itemQuantityEditText)
            itemLayout.addView(itemPriceTextView)
            itemLayout.addView(itemTotalPriceTextView)
            // Finally, add the itemLayout (the row) directly into the ScrollView
            // Note: ScrollView can only have one child, so we need to add views to its direct child (a LinearLayout)
            val scrollContainer = scrollView.getChildAt(0) as LinearLayout
            scrollContainer.addView(itemLayout)

            itemQuantityEditText.addTextChangedListener(object : TextWatcher {
                override fun afterTextChanged(s: Editable?) {
                    // When the user changes the quantity, update the total price
                    val quantityText = s.toString()
                    val quantity =
                        quantityText.toIntOrNull() ?: 0  // Default to 1 if input is invalid
                    val totalPrice = calculateTotal(quantity, item.price)
                    itemTotalPriceTextView.text = totalPrice

                    grandTotal = 0.0
                    for (i in 0 until scrollContainer.childCount) {
                        val childLayout = scrollContainer.getChildAt(i) as LinearLayout
                        val totalTextView = childLayout.getChildAt(3) as TextView
                        val itemTotal = totalTextView.text.toString().toDoubleOrNull() ?: 0.0
                        grandTotal += itemTotal
                    }
                    totalPriceTextView.text = String.format("%.2f", grandTotal)

                    // Update the total price TextView

                }

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                    // No action needed here
                }

                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    // No action needed here
                }
            })
        }
        totalPriceTextView.text = String.format("%.2f", grandTotal)
        binding.u1.setOnClickListener {
            val updatedItemNames = mutableListOf<String>()
            val updatedItemPrices = mutableListOf<String>()
            val updatedQuantities = mutableListOf<String>()
            var grandTotal = 0.0
            val scrollContainer = findViewById<ScrollView>(R.id.scrollone).getChildAt(0) as LinearLayout
            for (i in 0 until scrollContainer.childCount) {
                val itemLayout = scrollContainer.getChildAt(i) as LinearLayout
                val itemNameTextView = itemLayout.getChildAt(0) as TextView
                updatedItemNames.add(itemNameTextView.text.toString())

                val quantityEditText = itemLayout.getChildAt(1) as EditText
                val quantity = quantityEditText.text.toString().toIntOrNull() ?: 0
                updatedQuantities.add(quantity.toString())

                val priceTextView = itemLayout.getChildAt(2) as TextView
                val price = priceTextView.text.toString().toDoubleOrNull() ?: 0.0
                updatedItemPrices.add(price.toString())

                grandTotal += quantity * price
            }
            val updateorder=ordersone(
                id=orderid,
                name=binding.customeName.text.toString(),
                oitname = updatedItemNames.joinToString(","),
                oip=updatedItemPrices.joinToString(","),
                qun=updatedQuantities.joinToString(","),
                Totala = grandTotal.toDouble(),
                finalp=grandTotal.toDouble(),
                date=binding.odate.text.toString(),
                status = "Y"
            )

            //Toast.makeText(this, "Order updated successfully!", Toast.LENGTH_SHORT).show()
            val builder= AlertDialog.Builder(this@orderupdate)
            builder.setTitle("ALERT....!")
            builder.setMessage("Are You Sure You Want Update To This Order?")
            builder.setIcon(android.R.drawable.ic_dialog_alert)
            builder.setPositiveButton("Yes"){dialogInterface , which ->
                val intent = Intent(this@orderupdate, History::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
                db.updateorder(updateorder)
                finish()
            }
            builder.setNegativeButton("No"){ dialogInterface,which->

            }
            val alertDialog: AlertDialog =builder.create()
            alertDialog.setCancelable(true)
            alertDialog.show()

        }
    }
}


