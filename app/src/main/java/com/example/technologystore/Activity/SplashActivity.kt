package com.example.technologystore.Activity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.technologystore.Helper.SessionManager

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val session = SessionManager(this)

        when {
            !session.isIntroSeen() -> {
                startActivity(Intent(this, IntroActivity::class.java))
            }

            session.isLoggedIn() -> {
                startActivity(Intent(this, MainActivity::class.java))
            }

            else -> {
                startActivity(Intent(this, LoginActivity::class.java))
            }
        }

        finish()
    }
}