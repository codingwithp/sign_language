package com.example.signlanguage



import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val btnGetStarted = findViewById<Button>(R.id.getStartedBtn)
        btnGetStarted.setOnClickListener {
            startActivity(Intent(this, MainMenuActivity::class.java))
        }
    }
}
