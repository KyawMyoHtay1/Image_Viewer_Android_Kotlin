package uk.ac.greenwich.kyawmyohtay.imageviewer

import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView
    private lateinit var imageCounter: TextView
    private val images = arrayOf(
        R.drawable.image1,
        R.drawable.image2,
        R.drawable.image3,
        R.drawable.image4,
        R.drawable.image5,
        R.drawable.image6,
        R.drawable.image7,
        R.drawable.image8,
        R.drawable.image9,
        R.drawable.image10,
        R.drawable.image11,
        R.drawable.image12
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
        // Add fade out animation
        val fadeOut = AnimationUtils.loadAnimation(this, android.R.anim.fade_out)
        imageView.startAnimation(fadeOut)
        
        // Update image and counter after animation
        fadeOut.setAnimationListener(object : android.view.animation.Animation.AnimationListener {
            override fun onAnimationStart(animation: android.view.animation.Animation?) {}
            
            override fun onAnimationEnd(animation: android.view.animation.Animation?) {
                imageView.setImageResource(images[currentIndex])
                imageCounter.text = getString(R.string.image_counter, currentIndex + 1, images.size)
                
                // Add fade in animation
                val fadeIn = AnimationUtils.loadAnimation(this@MainActivity, android.R.anim.fade_in)
                imageView.startAnimation(fadeIn)
            }
            
            override fun onAnimationRepeat(animation: android.view.animation.Animation?) {}
        })
    }
}