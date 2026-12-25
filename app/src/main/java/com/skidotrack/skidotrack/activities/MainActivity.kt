package com.skidotrack.skidotrack.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.skidotrack.skidotrack.databinding.ActivityMainBinding
import com.skidotrack.skidotrack.network.SessionManager
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.AppThemeMode

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val session = SessionManager(this)
        if (session.isLoggedIn()) {
            val nextIntent = when {
                !session.isUser() -> Intent(this, HomeAdminActivity::class.java).also {
                    AppTheme.putThemeExtra(it, AppThemeMode.NEUTRAL)
                }
                !session.isCheck() -> Intent(this, IsiDataActivity::class.java)
                else -> Intent(this, DataAnakActivity::class.java)
            }
            startActivity(nextIntent)
            finish()
            return
        }

        binding.btnLogin.setOnClickListener {
            startActivity(Intent(this, MasukActivity::class.java))
        }

        binding.btnDaftar.setOnClickListener {
            startActivity(Intent(this, DaftarActivity::class.java))
        }
    }
}
