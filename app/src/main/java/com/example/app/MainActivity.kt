package com.example.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnShare = findViewById<Button>(R.id.btnShare)
        val btnWeb = findViewById<Button>(R.id.btnWeb)
        val btnEmail = findViewById<Button>(R.id.btnEmail)

        // Share text
        btnShare.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, "Hello! This text is shared using implicit intent.")
            startActivity(Intent.createChooser(intent, "Share via"))
        }

        // Open website
        btnWeb.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.google.com")
            )
            startActivity(intent)
        }

        // Send email
        btnEmail.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO)
            intent.data = Uri.parse("mailto:example@gmail.com")
            intent.putExtra(Intent.EXTRA_SUBJECT, "Implicit Intent Demo")
            intent.putExtra(Intent.EXTRA_TEXT, "This email is sent using implicit intent.")
            startActivity(intent)
        }
    }
}
