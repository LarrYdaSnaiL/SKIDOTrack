package com.skidotrack.skidotrack.activities

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.skidotrack.skidotrack.adapters.HistoriAdapter
import com.skidotrack.skidotrack.databinding.ActivityGrafikHistoriBinding
import com.skidotrack.skidotrack.datas.Histori
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.toHistori
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette
import kotlinx.coroutines.launch

class GrafikHistoriActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGrafikHistoriBinding
    private lateinit var palette: ThemePalette

    private lateinit var data: ArrayList<Histori>
    private lateinit var adapter: HistoriAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        palette = AppTheme.applyActivityTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityGrafikHistoriBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyTheme()

        binding.back.setOnClickListener { finish() }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.setHasFixedSize(true)
        data = ArrayList()
        adapter = HistoriAdapter(this, data, intent.extras?.getString("jkAnak").toString())
        binding.recyclerView.adapter = adapter

        val childId = intent.getStringExtra("childId").orEmpty()
        if (childId.isNotBlank()) {
            loadHistory(childId)
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun loadHistory(childId: String) {
        binding.progressBar.visibility = View.VISIBLE
        binding.emptyState.visibility = View.GONE
        lifecycleScope.launch {
            try {
                val records = ApiClient.getService(this@GrafikHistoriActivity)
                    .listGrowthRecords(childId, "desc").records
                data.clear()
                data.addAll(records.map { it.toHistori() })
                adapter.notifyDataSetChanged()
                binding.emptyState.visibility = if (data.isEmpty()) View.VISIBLE else View.GONE
            } catch (e: Exception) {
                Log.e("GrafikHistoriActivity", "Failed to load growth history", e)
                Toast.makeText(
                    this@GrafikHistoriActivity,
                    ApiClient.extractErrorMessage(e, "Gagal memuat riwayat"),
                    Toast.LENGTH_SHORT
                ).show()
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    private fun applyTheme() {
        val darkColor = palette.darkColor(this)
        binding.main.setBackgroundColor(palette.bgColor(this))
        binding.back.setCardBackgroundColor(darkColor)
        binding.tvDialog.setTextColor(darkColor)
        binding.emptyState.setTextColor(palette.darkHintColor(this))
    }
}
