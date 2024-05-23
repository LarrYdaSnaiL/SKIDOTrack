package com.susaidsekuad.skidotrack.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.databinding.ActivityGrafikHistoriBinding

class GrafikHistoriActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGrafikHistoriBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGrafikHistoriBinding.inflate(layoutInflater)
        setContentView(binding.root)

    }
}