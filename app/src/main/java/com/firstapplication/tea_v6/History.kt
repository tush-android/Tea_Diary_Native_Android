package com.firstapplication.tea_v6

import android.app.DatePickerDialog
import android.icu.util.Calendar
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Environment
import android.util.Log
import android.view.View
import android.widget.ArrayAdapter
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.firstapplication.tea_v6.databinding.ActivityHistoryBinding
import com.itextpdf.text.Document
import com.itextpdf.text.Element
import com.itextpdf.text.Paragraph
import com.itextpdf.text.Phrase
import com.itextpdf.text.pdf.PdfPCell
import com.itextpdf.text.pdf.PdfPTable
import com.itextpdf.text.pdf.PdfWriter
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.IOException
import java.io.InputStream
import java.text.SimpleDateFormat
import java.util.Locale

class History : AppCompatActivity() {
    lateinit var startDateTextView: TextView
    lateinit var endDateTextView: TextView
    private lateinit var binding: ActivityHistoryBinding
    private lateinit var recyclerView1: RecyclerView
    private lateinit var db: DbHelper
    private lateinit var Ada: HisAdapter
    private  lateinit var Ada2: byuserAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)
        startDateTextView = findViewById(R.id.stattdate)
        endDateTextView = findViewById(R.id.enddate)

        db = DbHelper(this@History)
        val userList = db.getallusername()
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, userList)
        binding.cusspinnerone.setAdapter(adapter)
      /*  val adapter =
            ArrayAdapter(this@History, android.R.layout.simple_spinner_item, userList)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        //binding..adapter = adapter
        binding.cusspinnerone.adapter = adapter*/
        binding.pay.visibility= View.INVISIBLE
        binding.payable.visibility=View.INVISIBLE
        binding.cusspinnerone.setOnClickListener {
            binding.cusspinnerone.showDropDown()
        }
        binding.cusspinnerone.setOnItemClickListener { parent, view, position, id ->
            val selectedUser = parent.getItemAtPosition(position).toString()
            binding.cusspinnerone.setText(selectedUser, false) // Prevents manual typing after selection
        }

        // Validate input when losing focus
        binding.cusspinnerone.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) { // Only validate when focus is lost
                val enteredText = binding.cusspinnerone.text.toString()
                if (!userList.contains(enteredText)) {
                    binding.cusspinnerone.error = "Invalid customer! Please select from the list."
                    binding.cusspinnerone.setText("") // Clear the input
                }
            }
        }

        val calendar = Calendar.getInstance()
        calendar.set(Calendar.DAY_OF_MONTH, 1)
        val startDate = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(calendar.time)
        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH))
        val endDate = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(calendar.time)
        startDateTextView.text = startDate
        endDateTextView.text = endDate
        //  displayOrders()


        // Set OnClickListener for start date TextView
        startDateTextView.setOnClickListener {
            showDatePickerDialog { selectedDate ->
                startDateTextView.text = selectedDate
                //displayOrders()
            }
        }

        // Set OnClickListener for end date TextView
        endDateTextView.setOnClickListener {
            showDatePickerDialog { selectedDate ->
                endDateTextView.text = selectedDate
                //displayOrders()
            }
            /*    binding.cusspinnerone.onItemClickListener=object :AdapterView.OnItemSelectedListener,
                AdapterView.OnItemClickListener {
                override fun onItemSelected(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {
                    displayOrders()
                }

                override fun onNothingSelected(p0: AdapterView<*>?) {
                    TODO("Not yet implemented")
                }

                override fun onItemClick(p0: AdapterView<*>?, p1: View?, p2: Int, p3: Long) {
                    TODO("Not yet implemented")
                }

            }*/
        }
        binding.v1.setOnClickListener {
            val selectedUser = binding.cusspinnerone.text.toString()
            if(selectedUser=="" || selectedUser == " "){
                Toast.makeText(this, "Please First Enter Customer Name!", Toast.LENGTH_SHORT).show()
            }
            else{
                binding.pay.visibility=View.VISIBLE
                binding.payable.visibility=View.VISIBLE
                displayorders()
            }

        }
        binding.do1.setOnClickListener {
            val selectedUser = binding.cusspinnerone.text.toString()
            if(selectedUser=="---select customer---")
            {
                Toast.makeText(this@History,"Please Select Particular Customer First",Toast.LENGTH_LONG).show()
            }
            else {
                generatePDF()

                val start = startDateTextView.text.toString()
                val end = endDateTextView.text.toString()
                val mix = "$start" + " " + "to" + " " + "$end"
                val toatall = binding.payable.text.toString()

                val pdfFile = File(
                    getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS),
                    "$selectedUser+$start to $end.pdf"
                )
                val pdfData = fileToByteArray(pdfFile)
                val crt=db.getcreditbycrname(selectedUser)
                val currentCredit = crt ?: 0.0
                val newTotal: Double
                val remainingCredit: Double
                if(currentCredit > 0){
                    if(currentCredit >= toatall.toDouble()){
                        newTotal=0.0
                        remainingCredit=currentCredit-toatall.toDouble()
                        val b=bills(0,selectedUser,mix,toatall.toDouble(),toatall.toDouble(),0.0)
                        db.inserthis(b,pdfData)
                        db.updatecr(selectedUser,remainingCredit)
                    } else{
                        newTotal=toatall.toDouble()-currentCredit
                        remainingCredit=0.0
                        val b=bills(0,selectedUser,mix,toatall.toDouble(),currentCredit,newTotal)
                        db.inserthis(b,pdfData)
                        db.updatecr(selectedUser,remainingCredit)
                    }
                } else {
                    newTotal=toatall.toDouble()
                    val b=bills(0,selectedUser,mix,toatall.toDouble(),0.0,toatall.toDouble())
                    db.inserthis(b,pdfData)
                }
                db.updateStatusByUsernameAnddate(selectedUser, start, end)
                finish()
            }
        }
    }
    private fun showDatePickerDialog(onDateSelected: (String) -> Unit) {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)
        val datePickerDialog =
            DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
                // Format the selected date
                val selectedDate =
                    String.format("%02d-%02d-%04d", selectedDay, selectedMonth + 1, selectedYear)
                onDateSelected(selectedDate)
            }, year, month, day)

        datePickerDialog.show()
    }



    private fun generatePDF() {
        val selectedUser = binding.cusspinnerone.text.toString()
        val startone = startDateTextView.text.toString()
        val endone = endDateTextView.text.toString()

        val orders = db.getOrderByUsernameAnddate(selectedUser, startone, endone)
        val pdfFile = File(getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), "$selectedUser+$startone to $endone.pdf")
        //val pdfData = fileToByteArray(pdfFile)
        val document = Document()
        val writer = PdfWriter.getInstance(document, FileOutputStream(pdfFile))
        document.open()
        val title = Paragraph("Order History for $selectedUser\nFrom $startone to $endone\n\n")
        title.alignment = Element.ALIGN_CENTER
        document.add(title)
        val table = PdfPTable(6) // 6 columns: ID, Item Name, Price, Quantity, Total, Date
        table.widthPercentage = 100f
        table.setWidths(floatArrayOf(1f, 3f, 2f, 2f, 2f, 3f))
        // Add table headers
        val headers = arrayOf("Order ID", "Item Name", "Price", "Quantity", "Total", "Order Date")
        headers.forEach { header ->
            val cell = PdfPCell(Phrase(header))
            cell.horizontalAlignment = Element.ALIGN_CENTER
            table.addCell(cell)
        }
        // Process each order
        for (order in orders) {
            table.addCell(order.id.toString())
            table.addCell(order.oitname)
            table.addCell(order.oip)
            table.addCell(order.qun)
            table.addCell(order.Totala.toString())
            table.addCell(order.date)
        }
        document.add(table)
        val payable_amount= binding.payable.text.toString()
        val pay = Paragraph("Payable Amount=Rs.$payable_amount\n\n")
        title.alignment = Element.ALIGN_CENTER
        document.add(pay)
        document.close()
        Toast.makeText(this, "PDF generated successfully: ${pdfFile.absolutePath}", Toast.LENGTH_LONG).show()
    }
    private fun fileToByteArray(pdfFile: File): ByteArray {
        return pdfFile.readBytes()
    }

    fun displayorders() {
        val selectedUser = binding.cusspinnerone.text.toString()
        val start = startDateTextView.text.toString()
        val end = endDateTextView.text.toString()
        if (selectedUser == "---select customer---") {
                // Fetch orders for all users within the date range
                val orders = db.getOrdersByDateRange(start, end)
                // Update the Ada adapter with the new orders
                if (::Ada.isInitialized) {
                    Ada.updateOrders(orders)
                    Ada = HisAdapter(orders, this@History)
                    binding.orderdetail1.layoutManager = LinearLayoutManager(this@History)
                    binding.orderdetail1.adapter = Ada
                } else {
                    Ada = HisAdapter(orders, this@History)
                    binding.orderdetail1.layoutManager = LinearLayoutManager(this@History)
                    binding.orderdetail1.adapter = Ada
                }
                // Update the total amount
                val totalAmount = Ada.getTotalAmount()
                binding.payable.text = String.format("%.2f", totalAmount)
            } else {

                val orders = db.getOrderByUsernameAnddate(selectedUser, start, end)
                if (::Ada2.isInitialized) {
                    Ada2.updateOrders(orders)
                    Ada2 = byuserAdapter(orders, this@History)
                    binding.orderdetail1.layoutManager = LinearLayoutManager(this@History)
                    binding.orderdetail1.adapter = Ada2
                } else {
                    Ada2 = byuserAdapter(orders, this@History)
                    binding.orderdetail1.layoutManager = LinearLayoutManager(this@History)
                    binding.orderdetail1.adapter = Ada2
                }
                val totalAmount = Ada2.getTotalAmount()
                binding.payable.text = String.format("%.2f", totalAmount)
        }
    }

}

