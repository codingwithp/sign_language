package com.example.signlanguage

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainMenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_menu)

        val btnMuteHelper = findViewById<Button>(R.id.btnMuteHelper)
        val btnSpeechToText = findViewById<Button>(R.id.btnSpeechToText)
        val backArrow = findViewById<ImageView>(R.id.backArrow)

        btnMuteHelper.setOnClickListener {
            startActivity(Intent(this, MuteHelperActivity::class.java))
        }

        btnSpeechToText.setOnClickListener {
            startActivity(Intent(this, SpeechToTextActivity::class.java))
        }

        backArrow.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish() // optional to remove this activity from back stack
        }
    }
}
