package uk.ac.greenwich.kyawmyohtay.imageviewer

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView
    private lateinit var imageCounter: TextView
    private val images = arrayOf(
        R.drawable.image1,    // Keep existing images
        R.drawable.image2,    // Keep existing images
        R.drawable.image3,    // Replace with: nature1.jpg
        R.drawable.image4,    // Replace with: nature2.jpg  
        R.drawable.image5     // Replace with: nature3.jpg
    )
    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imageView = findViewById(R.id.imageView)
        imageCounter = findViewById(R.id.imageCounter)
        val btnNext: Button = findViewById(R.id.btnNext)
        val btnPrev: Button = findViewById(R.id.btnPrev)

        updateImageDisplay()

        btnNext.setOnClickListener {
            currentIndex = (currentIndex + 1) % images.size
            updateImageDisplay()
        }

        btnPrev.setOnClickListener {
            currentIndex = if (currentIndex - 1 < 0) images.size - 1 else currentIndex - 1
            updateImageDisplay()
        }
    }

    private fun updateImageDisplay() {
        imageView.setImageResource(images[currentIndex])
        imageCounter.text = getString(R.string.image_counter, currentIndex + 1, images.size)
    }
}