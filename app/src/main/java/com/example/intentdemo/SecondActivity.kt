package com.example.intentdemo

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_second)

        val welcomeText = findViewById<TextView>(R.id.welcomeText)
        val backButton = findViewById<Button>(R.id.backButton)

        val name = intent.getStringExtra("USER_NAME")

        welcomeText.text = "Welcome, $name!"

        backButton.setOnClickListener {
            finish()
        }
    }
}