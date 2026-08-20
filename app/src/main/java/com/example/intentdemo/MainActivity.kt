package com.example.intentdemo

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        requestNotificationPermission()

        val nameInput = findViewById<EditText>(
            R.id.nameInput
        )

        val usnInput = findViewById<EditText>(
            R.id.usnInput
        )

        val openButton = findViewById<Button>(
            R.id.openButton
        )

        openButton.setOnClickListener {

            val name = nameInput.text.toString().trim()
            val usn = usnInput.text.toString().trim()

            if (name.isEmpty() || usn.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please enter both Name and USN",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val intent = Intent(
                    this,
                    SecondActivity::class.java
                )

                intent.putExtra(
                    "USER_NAME",
                    name
                )

                intent.putExtra(
                    "USER_USN",
                    usn
                )

                startActivity(intent)
            }
        }
    }

    private fun requestNotificationPermission() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

            if (
                checkSelfPermission(
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {

                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(
                        Manifest.permission.POST_NOTIFICATIONS
                    ),
                    101
                )
            }
        }
    }
}