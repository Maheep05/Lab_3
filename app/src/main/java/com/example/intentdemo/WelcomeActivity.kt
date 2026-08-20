package com.example.intentdemo

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_welcome)

        val nameText = findViewById<TextView>(R.id.nameText)
        val usnText = findViewById<TextView>(R.id.usnText)
        val continueButton = findViewById<Button>(R.id.continueButton)

        val name = intent.getStringExtra("USER_NAME")
        val usn = intent.getStringExtra("USER_USN")

        nameText.text = "Hello, $name 👋"
        usnText.text = "USN: $usn"

        continueButton.setOnClickListener {
            finish()
        }
    }
}