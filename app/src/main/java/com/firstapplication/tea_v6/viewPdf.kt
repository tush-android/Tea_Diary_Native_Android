package com.firstapplication.tea_v6

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.pdf.PdfRenderer
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.ParcelFileDescriptor
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.core.content.FileProvider
import com.firstapplication.tea_v6.databinding.ActivityHistoryBinding
import com.firstapplication.tea_v6.databinding.ActivityViewPdfBinding
import com.github.chrisbanes.photoview.PhotoView
import java.io.File
import java.io.IOException

class viewPdf : AppCompatActivity() {
    /*private lateinit var pdfImageView: PhotoView
    private lateinit var binding: ActivityViewPdfBinding


    private var pdfFile: File? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityViewPdfBinding.inflate(layoutInflater)
        setContentView(binding.root)

        pdfImageView = findViewById(R.id.pdffhai)


        val pdfPath = intent.getStringExtra("billid")
        if (pdfPath != null) {
            displayPDF(pdfPath)
        } else {
            Toast.makeText(this, "Error: No PDF file found.", Toast.LENGTH_SHORT).show()
        }
        binding.shareButton.setOnClickListener {
            val pdfPath = intent.getStringExtra("billid") // Get the path of the PDF file
            if (pdfPath != null) {
                sharePdf(pdfPath)
            } else {
                Toast.makeText(this, "Error: No PDF file found.", Toast.LENGTH_SHORT).show()
            }

        }
    }

    private fun displayPDF(pdfPath: String) {
        try {
            val file = File(pdfPath)
            val fileDescriptor = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
            val pdfRenderer = PdfRenderer(fileDescriptor)
            val page = pdfRenderer.openPage(0) // Open the first page

            // Create bitmap to render PDF page
            val bitmap = Bitmap.createBitmap(page.width, page.height, Bitmap.Config.ARGB_8888)
            page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
            pdfImageView.setImageBitmap(bitmap)
            page.close()
            pdfRenderer.close()
            fileDescriptor.close()
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Failed to load PDF", Toast.LENGTH_SHORT).show()
        }
    }
    private fun sharePdf(pdfPath: String) {
        try {
            // Create a file object from the provided PDF path
            val file = File(pdfPath)
            if (!file.exists()) {
                Toast.makeText(this, "File does not exist", Toast.LENGTH_SHORT).show()
                return
            }

            // Create a URI for the file (you may need to use FileProvider if targeting Android 7.0 or higher)
            val fileUri = Uri.fromFile(file)

            // Create an intent to share the file
            val shareIntent = Intent(Intent.ACTION_SEND)
            shareIntent.type = "application/pdf" // Set MIME type for PDF
            shareIntent.putExtra(Intent.EXTRA_STREAM, fileUri) // Attach the file URI to the intent
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Share PDF") // Optional: Add a subject
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Sharing a PDF file") // Optional: Add a message
            startActivity(Intent.createChooser(shareIntent, "Share PDF via"))
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Failed to share PDF", Toast.LENGTH_SHORT).show()
        }
    }*/
    private lateinit var pdfImageView: PhotoView
    private lateinit var shareButton: Button
    private lateinit var scrollViewContainer: LinearLayout


    private var pdfFile: File? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_pdf)

        pdfImageView = findViewById(R.id.pdffhai)
        shareButton = findViewById(R.id.shareButton)
        scrollViewContainer = findViewById(R.id.scrollViewcontainer)


        val pdfPath = intent.getStringExtra("billid")
        Log.d("PDF_PATH", "Received PDF path: $pdfPath")
        Toast.makeText(this,"pdf path=$pdfPath", Toast.LENGTH_LONG).show()
        if (pdfPath != null) {
            //displayPDF(pdfPath)
            loadPdf(pdfPath)
        } else {
            Toast.makeText(this, "Error: No PDF file found.", Toast.LENGTH_SHORT).show()
        }
      shareButton.setOnClickListener {
            pdfFile = File(pdfPath)
            pdfFile?.let { file ->
                sharePdf(file)
            } ?: Toast.makeText(this, "No PDF to share", Toast.LENGTH_SHORT).show()
        }

    }

    private fun sharePdf(file: File) {
        /*try {
          if (pdfFile!!.exists()) {
                Toast.makeText(this, "PDF exists: ${pdfFile!!.absolutePath}", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "PDF file does NOT exist!", Toast.LENGTH_LONG).show()
            }

            val uri: Uri = FileProvider.getUriForFile(this, "${packageName}.provider", file)
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "application/pdf"
                putExtra(Intent.EXTRA_STREAM, uri)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            startActivity(Intent.createChooser(shareIntent, "Share PDF via"))

        }
        catch (e:Exception){
            e.printStackTrace()
            Toast.makeText(this, "Failed to share PDF", Toast.LENGTH_SHORT).show()
        }*/
        /*  if (!file.exists()) {
              Toast.makeText(this, "PDF file does not exist!", Toast.LENGTH_SHORT).show()
              return
          }

          try {
              val uri: Uri = FileProvider.getUriForFile(this, "${packageName}.provider", file)
              Toast.makeText(this, "Sharing PDF: $uri", Toast.LENGTH_LONG).show() // Debugging Toast

              val shareIntent = Intent(Intent.ACTION_SEND).apply {
                  type = "application/pdf"
                  putExtra(Intent.EXTRA_STREAM, uri)
                  addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION) // Allows access to the file
              }
              startActivity(Intent.createChooser(shareIntent, "Share PDF via"))
          } catch (e: Exception) {
              e.printStackTrace()
              //Toast.makeText(this, "Failed to share PDF", Toast.LENGTH_SHORT).show()
              Toast.makeText(this, "Failed to share PDF: ${e.message}", Toast.LENGTH_LONG).show()
          }*/

        if (!file.exists()) {
            Toast.makeText(this, "PDF file does not exist!", Toast.LENGTH_SHORT).show()
            Log.e("PDF_DEBUG", "PDF file does NOT exist at: ${file.absolutePath}")
            return
        }

        try {
            val uri: Uri = FileProvider.getUriForFile(this, "${packageName}.provider", file)
            Log.d("PDF_DEBUG", "Generated URI: $uri") // Debug log

            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "application/pdf"
                putExtra(Intent.EXTRA_STREAM, uri)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION) // Required for sharing
            }
            startActivity(Intent.createChooser(shareIntent, "Share PDF via"))

        } catch (e: Exception) {
            Log.e("PDF_DEBUG", "Error sharing PDF: ${e.message}")
            e.printStackTrace()
            Toast.makeText(this, "Failed to share PDF: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun displayPDF(pdfPath: String) {
        try {
            val file = File(pdfPath)
            val fileDescriptor = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
            val pdfRenderer = PdfRenderer(fileDescriptor)
            val page = pdfRenderer.openPage(0) // Open the first page
            // Create bitmap to render PDF page
            val bitmap = Bitmap.createBitmap(page.width, page.height, Bitmap.Config.ARGB_8888)
            page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
            pdfImageView.setImageBitmap(bitmap)
            page.close()
            pdfRenderer.close()
            fileDescriptor.close()
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Failed to load PDF", Toast.LENGTH_SHORT).show()
        }

    }
    private fun loadPdf(pdfPath: String) {
        try {
            val file = File(pdfPath)
            val fileDescriptor = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
            val pdfRenderer = PdfRenderer(fileDescriptor)

            // Render the first page into the initial PhotoView
            if (pdfRenderer.pageCount > 0) {
                val page = pdfRenderer.openPage(0)

                // Create a bitmap for the page
                val bitmap = Bitmap.createBitmap(page.width, page.height, Bitmap.Config.ARGB_8888)
                page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)

                // Set the first page in the PhotoView
                val photoView = findViewById<PhotoView>(R.id.pdffhai)
                photoView.setImageBitmap(bitmap)
                photoView.visibility = View.VISIBLE // Make it visible if you want to show the first page initially

                // Close the page after rendering
                page.close()
            }

            // Now render all the other pages in the scrollable LinearLayout
            for (i in 1 until pdfRenderer.pageCount) {
                val page = pdfRenderer.openPage(i)

                // Create a bitmap for the page
                val bitmap = Bitmap.createBitmap(page.width, page.height, Bitmap.Config.ARGB_8888)
                page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)

                // Create a PhotoView for each page
                val photoView = PhotoView(this)
                photoView.setImageBitmap(bitmap)

                // Add the PhotoView to the LinearLayout inside the ScrollView
                scrollViewContainer.addView(photoView)

                page.close()
            }

            pdfRenderer.close()
            fileDescriptor.close()

        } catch (e: IOException) {
            e.printStackTrace()
            Toast.makeText(this, "Failed to load PDF", Toast.LENGTH_SHORT).show()
        }
    }
}
