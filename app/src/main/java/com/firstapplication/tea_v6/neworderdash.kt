package com.firstapplication.tea_v6

import android.icu.util.Calendar
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.InputType
import android.text.TextWatcher
import android.util.Log
import android.view.Gravity
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContextCompat
import com.firstapplication.tea_v6.databinding.ActivityNeworderdashBinding

class neworderdash : AppCompatActivity() {
    private lateinit var binding: ActivityNeworderdashBinding
    private lateinit var db: DbHelper
    private lateinit var placeOrder: Button
    var grandTotal = 0.0
    private fun calculateTotal(quantity: Int, price: String): String {
        val priceValue = price.toDoubleOrNull() ?: 0.0
        return (quantity * priceValue).toString()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNeworderdashBinding.inflate(layoutInflater)
        setContentView(binding.root)
        db = DbHelper(this@neworderdash)
        val items = db.getAllitem()
        val linearLayout = findViewById<LinearLayout>(R.id.linear_layout)
        val scrollView = findViewById<ScrollView>(R.id.scroll)
        val totalPriceTextView = findViewById<TextView>(R.id.totalPriceTextView)
        val textViewDate = findViewById<TextView>(R.id.textViewDate)
        val calendar = Calendar.getInstance()
        val todayYear = calendar.get(Calendar.YEAR)
        val todayMonth = calendar.get(Calendar.MONTH) + 1 // Months are 0-indexed
        val todayDay = calendar.get(Calendar.DAY_OF_MONTH)
        textViewDate.text = String.format("%02d/%02d/%d", todayDay, todayMonth, todayYear)

        val userList = db.getallusername()
       /* val adapter =
            ArrayAdapter(this@neworderdash, android.R.layout.simple_spinner_item, userList)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.cusspinner.adapter = adapter*/
        val adapter=ArrayAdapter<String>(this@neworderdash,android.R.layout.simple_spinner_dropdown_item,userList)
        binding.cusspinner.setAdapter(adapter)

        val scrollContainer = scrollView.getChildAt(0) as LinearLayout
        for (item in items) {
            // Create a new LinearLayout for each item
            val itemLayout = LinearLayout(this)  // or getContext() if you're in a fragment
            itemLayout.orientation = LinearLayout.HORIZONTAL
            itemLayout.setPadding(8, 8, 8, 8)  // Add padding around the row
            itemLayout.weightSum = 4f

            // Create and configure Item Name TextView
            /*val itemNameTextView = TextView(this)
            itemNameTextView.layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            itemNameTextView.text = item.ina
            itemNameTextView.gravity = Gravity.START
            itemNameTextView.textSize = 14f*/
            val itemNameTextView = TextView(this)
            itemNameTextView.layoutParams =
                LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.5f)
            itemNameTextView.text = item.title
            itemNameTextView.gravity = Gravity.START
            itemNameTextView.textSize = 18f
            itemNameTextView.setTypeface(itemNameTextView.typeface, android.graphics.Typeface.BOLD)
            itemNameTextView.setTextColor(ContextCompat.getColor(this, R.color.blue))
            itemNameTextView.setPadding(8, 4, 8, 12)

            // Create and configure Quantity EditText
            val itemQuantityEditText = EditText(this)
            itemQuantityEditText.layoutParams =
                LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1f)
            itemQuantityEditText.inputType = InputType.TYPE_CLASS_NUMBER
            itemQuantityEditText.hint = "Qty"
            itemQuantityEditText.gravity = Gravity.CENTER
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
            itemPriceTextView.setTextColor(ContextCompat.getColor(this, R.color.blue))
            itemPriceTextView.setPadding(8, 4, 8, 12)

            // Create and configure Item Total Price TextView
            val itemTotalPriceTextView = TextView(this)
            itemTotalPriceTextView.layoutParams =
                LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            itemTotalPriceTextView.text =
                calculateTotal(0, item.price)  // Default quantity to 1 for now
            itemTotalPriceTextView.gravity = Gravity.END
            itemTotalPriceTextView.textSize = 16f
            itemTotalPriceTextView.setTextColor(ContextCompat.getColor(this, R.color.blue))
            itemTotalPriceTextView.setPadding(8, 4, 8, 12)

            // Add all the views to the itemLayout (which is a horizontal LinearLayout)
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
            /*binding.placeOrderButton.setOnClickListener {
                /* val itemName = itemNameTextView.text.toString()  // Assuming itemNameTextView is the TextView for item name
                val quantity = itemQuantityEditText.text.toString().toIntOrNull() ?: 0  // Getting the quantity from EditText
                val price = itemPriceTextView.text.toString().toDoubleOrNull() ?: 0.0  // Getting the item price
                val total = (price * quantity).toInt()  // Calculate total price
                val finalTotal = total  // Assuming finalTotal is the same as the total in this case
               // val orderDate = // Assuming todayDate is a string containing the current date
                val orderStatus = "Pending"*/

                val selectedUsername =
                    binding.cusspinner.selectedItem.toString() // Get selected username
                val orderDate = textViewDate.text.toString() // Get current date
                val orderTime = Calendar.getInstance().time.toString() // Get current time
                val itemNames = StringBuilder()
                val quantities = StringBuilder()
                val prices = StringBuilder()
                var grandTotal = 0.0


                val selectedCustomer = binding.cusspinner.selectedItem.toString()
                var isQuantityFilled = false

                // Check if at least one quantity EditText is filled
                for (i in 0 until scrollContainer.childCount) {
                    val childLayout = scrollContainer.getChildAt(i) as LinearLayout
                    val itemQuantityEditText =
                        childLayout.getChildAt(1) as EditText // Assuming it's the second child
                    if (itemQuantityEditText.text.isNotEmpty() && itemQuantityEditText.text.toString() != "0") {
                        isQuantityFilled = true
                        break
                    }
                }
                if (selectedCustomer == "---select customer---" || !isQuantityFilled) {
                    // Show alert dialog
                    AlertDialog.Builder(this)
                        .setTitle("Input Error")
                        .setMessage("Please insert correct data: select a customer and fill at least one quantity.")
                        .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
                        .show()
                } else {
                    val orderItems = mutableListOf<OrderItem>()
                    var grandTotal = 0.0
                    for (i in 0 until scrollContainer.childCount) {
                        val childLayout = scrollContainer.getChildAt(i) as LinearLayout
                        val itemName = (childLayout.getChildAt(0) as TextView).text.toString()
                        val quantity =
                            (childLayout.getChildAt(1) as EditText).text.toString().toIntOrNull()
                                ?: 0
                        val price =
                            (childLayout.getChildAt(2) as TextView).text.toString().toDoubleOrNull()
                                ?: 0.0
                        val total = price * quantity

                        if (quantity > 0) { // Only add items with a quantity greater than 0
                            orderItems.add(OrderItem(itemName, quantity, price, total))
                            itemNames.append("$itemName, ")
                            quantities.append("$quantity, ")
                            prices.append("$price, ")

                            // Calculate total for this item and add to grand total
                            grandTotal += total
                        }
                    }
                    if (itemNames.isNotEmpty()) itemNames.setLength(itemNames.length - 2)
                    if (quantities.isNotEmpty()) quantities.setLength(quantities.length - 2)
                    if (prices.isNotEmpty()) prices.setLength(prices.length - 2)
                }
                try {
                    val dbHelper = DbHelper(this)
                    dbHelper.insertOrder(
                        selectedUsername,
                        orderDate,
                        itemNames.toString(),
                        prices.toString(),
                        quantities.toString(),
                        grandTotal, // Use grandTotal here
                        0.0, // Assuming finalTotal is the same as grandTotal
                        "Y"
                    )
                } catch (e: Exception) {
                    Log.e("OrderApp", "Database error: ${e.message}")
                    // Show an error dialog to the user
                    AlertDialog.Builder(this)
                        .setTitle("Error")
                        .setMessage("Failed to place order: ${e.message}")
                        .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
                        .show()
                }
                binding.cusspinner.setSelection(0)
                for (i in 0 until scrollContainer.childCount) {
                    val childLayout = scrollContainer.getChildAt(i) as LinearLayout
                    val itemQuantityEditText = childLayout.getChildAt(1) as EditText
                    itemQuantityEditText.setText("0") // Set quantity to 0
                }
            }*/
            binding.cusspinner.setHint("select customer")
            binding.cusspinner.setOnClickListener {
                binding.cusspinner.showDropDown()
            }


            binding.cusspinner.setOnItemClickListener { parent, view, position, id ->
                val selectedUsername = parent.getItemAtPosition(position).toString()
                binding.cusspinner.setText(selectedUsername, false)

            }

            binding.cusspinner.setOnFocusChangeListener { _, hasFocus ->
                if (!hasFocus) { // Only validate when focus is lost
                    val enteredText = binding.cusspinner.text.toString()
                    if (!userList.contains(enteredText)) {
                        binding.cusspinner.error = "Invalid customer! Please select from the list."
                        binding.cusspinner.setText("") // Clear the input
                    }
                }
            }
            binding.cusspinner.addTextChangedListener(object : TextWatcher {
                override fun afterTextChanged(s: Editable?) {
                    val enteredText = s.toString().trim()
                    val isValidCustomer = userList.contains(enteredText)
                    if (!isValidCustomer) {
                        binding.cusspinner.error = "Please select a valid customer"
                    }
                }
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            })
            binding.placeOrderButton.setOnClickListener {
                val selectedUsername = binding.cusspinner.text.toString().trim() // Get selected username
                val orderDate = textViewDate.text.toString() // Get current date
                val orderTime = Calendar.getInstance().time.toString() // Get current time
                val itemNames = StringBuilder()
                val quantities = StringBuilder()
                val prices = StringBuilder()
                var grandTotal = 0.0 //

                val selectedCustomer = binding.cusspinner.text.toString()
                var isQuantityFilled = false

                for (i in 0 until scrollContainer.childCount) {
                    val childLayout = scrollContainer.getChildAt(i) as LinearLayout
                    val itemQuantityEditText = childLayout.getChildAt(1) as EditText // Assuming it's the second child
                    if (itemQuantityEditText.text.isNotEmpty() && itemQuantityEditText.text.toString() != "0") {
                        isQuantityFilled = true
                        break
                    }
                }

                if(selectedUsername=="---select customer---" || selectedUsername=="" || !isQuantityFilled){
                    AlertDialog.Builder(this)
                        .setTitle("Input Error")
                        .setMessage("Please insert correct data: select a customer and fill at least one quantity.")
                        .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
                        .show()
                }
                else
                {
                    val orderItems = mutableListOf<OrderItem>()
                    for (i in 0 until scrollContainer.childCount) {
                        val childLayout = scrollContainer.getChildAt(i) as LinearLayout
                        val itemName = (childLayout.getChildAt(0) as TextView).text.toString()
                        val quantity = (childLayout.getChildAt(1) as EditText).text.toString().toIntOrNull() ?: 0
                        val price = (childLayout.getChildAt(2) as TextView).text.toString().toDoubleOrNull() ?: 0.0

                        if (quantity > 0) { // Only add items with a quantity greater than 0
                            val total = price * quantity // Calculate total for this item
                            grandTotal += total // Add to grand total
                            orderItems.add(OrderItem(itemName, quantity, price, total))
                            itemNames.append("$itemName, ")
                            quantities.append("$quantity, ")
                            prices.append("$price, ")
                        }
                    }
                    if (itemNames.isNotEmpty()) itemNames.setLength(itemNames.length - 2)
                    if (quantities.isNotEmpty()) quantities.setLength(quantities.length - 2)
                    if (prices.isNotEmpty()) prices.setLength(prices.length - 2)
                    if (!userList.contains(selectedUsername)) {
                        binding.cusspinner.error = "Please select a valid customer from the list."
                        return@setOnClickListener
                    }

                    // Insert order into the database
                    db.insertOrder(
                        selectedUsername,
                        orderDate,
                        itemNames.toString(),
                        prices.toString(),
                        quantities.toString(),
                        grandTotal, // Pass the grand total
                        grandTotal, // Pass the final total (same as grand total)
                        "Y" // Default status
                    )
                    binding.cusspinner.setText("")
                    binding.cusspinner.setSelection(0)
                    for (i in 0 until scrollContainer.childCount) {
                        val childLayout = scrollContainer.getChildAt(i) as LinearLayout
                        val itemQuantityEditText = childLayout.getChildAt(1) as EditText // Assuming it's the second child
                        itemQuantityEditText.setText("0") // Set quantity to 0
                    }
                    val alertDialogBuilder = AlertDialog.Builder(this)
                    alertDialogBuilder.setTitle("Order Summary")

                    // Build the message
                    val message = StringBuilder()
                    message.append("Username: $selectedUsername\n")
                    message.append("Order Date: $orderDate\n")
                    message.append("Order Time: $orderTime\n\n")
                    message.append("Ordered Items:\n")

                    for (item in orderItems) {
                        message.append("${item.name} - Qty: ${item.quantity}, Price: ${item.price}, Total: ${item.total}\n")
                    }

                    message.append("\nGrand Total: $grandTotal") // Display the grand total

                    alertDialogBuilder.setMessage(message.toString())
                        .setCancelable(true)
                    alertDialogBuilder.show()
                }
            }
        }
    }
}

