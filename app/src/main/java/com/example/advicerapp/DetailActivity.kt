package com.example.advicerapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val title: TextView = findViewById(R.id.detailTitle)
        val text: TextView = findViewById(R.id.detailText)
        val image: ImageView = findViewById(R.id.detailImage)

        val titleRes = intent.getIntExtra("title", 0)
        val textRes = intent.getIntExtra("text", 0)
        val imageRes = intent.getIntExtra("image", 0)

        title.setText(titleRes)
        text.setText(textRes)
        image.setImageResource(imageRes)
    }
}
