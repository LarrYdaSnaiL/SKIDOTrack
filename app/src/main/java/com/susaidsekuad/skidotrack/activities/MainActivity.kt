package com.susaidsekuad.skidotrack.activities

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintSet
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private var jk: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {
            val cons: ConstraintSet = ConstraintSet()

            login.setOnClickListener {
                login.background = ContextCompat.getDrawable(this@MainActivity, R.drawable.main_active)
                daftar.background = ContextCompat.getDrawable(this@MainActivity, R.drawable.main_inactive)
                loginForm.isVisible = true
                daftarForm.isVisible = false

                cons.clone(main)
                cons.connect(R.id.appLogo, ConstraintSet.TOP, R.id.guideline, ConstraintSet.BOTTOM, 0)
                cons.applyTo(main)
            }
            daftar.setOnClickListener {
                daftar.background = ContextCompat.getDrawable(this@MainActivity, R.drawable.main_active)
                login.background = ContextCompat.getDrawable(this@MainActivity, R.drawable.main_inactive)
                loginForm.isVisible = false
                daftarForm.isVisible = true

                cons.clone(main)
                cons.connect(R.id.appLogo, ConstraintSet.TOP, R.id.guideline2, ConstraintSet.BOTTOM, 0)
                cons.applyTo(main)
            }
        }

        val item = arrayOf("Pilih Jenis Kelamin", "Pria", "Wanita")
        val arrayAdapter =
            ArrayAdapter(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                item
            )
        binding.jeniskelamin.adapter = arrayAdapter
        binding.jeniskelamin.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                jk = when (id) {
                    1L -> "Pria"
                    2L -> "Wanita"

                    else -> {
                        "tidakValid"
                    }
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                TODO("Not yet implemented")
            }
        }
    }
}