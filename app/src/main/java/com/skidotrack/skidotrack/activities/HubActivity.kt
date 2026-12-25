package com.skidotrack.skidotrack.activities

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.skidotrack.skidotrack.adapters.HubAdapter
import com.skidotrack.skidotrack.databinding.ActivityHubBinding
import com.skidotrack.skidotrack.datas.HUB
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.SessionManager
import com.skidotrack.skidotrack.network.toHub
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class HubActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHubBinding
    private lateinit var palette: ThemePalette
    private lateinit var hubAdapter: HubAdapter
    private val listHub = ArrayList<HUB>()

    override fun onCreate(savedInstanceState: Bundle?) {
        palette = AppTheme.applyActivityTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityHubBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyTheme()

        val isAdmin = !SessionManager(this).isUser()
        val jkAnak = intent.getStringExtra("jkAnak")

        if (isAdmin) {
            binding.fab.visibility = View.VISIBLE
            binding.fab.setOnClickListener {
                val intent = Intent(this, AddHubActivity::class.java)
                AppTheme.putThemeExtra(intent, palette.mode)
                startActivity(intent)
            }
        }

        binding.back.setOnClickListener { finish() }

        hubAdapter = HubAdapter(
            list = listHub,
            palette = palette,
            isAdmin = isAdmin,
            onItemClick = { data ->
                val intent = Intent(this@HubActivity, DetailHubActivity::class.java).apply {
                    putExtra("hubId", data.id)
                    AppTheme.putThemeExtra(this, palette.mode)
                    jkAnak?.let { putExtra("jkAnak", it) }
                }
                startActivity(intent)
            },
            onAdminAction = { data ->
                if (!isAdmin) return@HubAdapter
                showAdminOptionsDialog(data)
            },
        )
        binding.recyclerView.layoutManager = GridLayoutManager(this, 2)
        binding.recyclerView.adapter = hubAdapter
    }

    override fun onResume() {
        super.onResume()
        loadHubItems()
    }

    private fun showAdminOptionsDialog(data: HUB) {
        val options = arrayOf("Edit Bahan", "Hapus Bahan")
        AlertDialog.Builder(this)
            .setTitle(data.namaBahan ?: "Kelola Bahan")
            .setItems(options) { _, which ->
                when (which) {
                    0 -> {
                        val intent = Intent(this, EditHubActivity::class.java).apply {
                            putExtra("hubId", data.id)
                            AppTheme.putThemeExtra(this, palette.mode)
                        }
                        startActivity(intent)
                    }
                    1 -> {
                        AppTheme.confirmDialog(
                            context = this,
                            title = "Hapus Bahan",
                            message = "Yakin ingin menghapus \"${data.namaBahan}\"? Data nutrisi dan resep di dalamnya juga akan terhapus.",
                            positiveLabel = "Hapus",
                        ) {
                            deleteHubItem(data)
                        }
                    }
                }
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun deleteHubItem(data: HUB) {
        lifecycleScope.launch {
            try {
                ApiClient.getService(this@HubActivity).deleteHubItem(data.id)
                Toast.makeText(
                    this@HubActivity,
                    "Data Berhasil Dihapus!",
                    Toast.LENGTH_SHORT
                ).show()
                loadHubItems()
            } catch (e: Exception) {
                Log.e("HubActivity", "Failed to delete HUB item", e)
                Toast.makeText(
                    this@HubActivity,
                    ApiClient.extractErrorMessage(e, "Data Gagal Dihapus!"),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun loadHubItems() {
        if (listHub.isEmpty()) {
            binding.progressBar.visibility = View.VISIBLE
        }
        binding.emptyState.visibility = View.GONE
        lifecycleScope.launch {
            try {
                val items = ApiClient.getService(this@HubActivity).listHubItems().items
                listHub.clear()
                listHub.addAll(items.map { it.toHub() })
                hubAdapter.notifyDataSetChanged()
                binding.emptyState.visibility = if (listHub.isEmpty()) View.VISIBLE else View.GONE
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("HubActivity", "Failed to load HUB items", e)
                Toast.makeText(
                    this@HubActivity,
                    ApiClient.extractErrorMessage(e, "Gagal memuat data HUB"),
                    Toast.LENGTH_SHORT
                ).show()
                binding.emptyState.visibility = if (listHub.isEmpty()) View.VISIBLE else View.GONE
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    private fun applyTheme() {
        binding.main.setBackgroundColor(palette.bgColor(this))
        binding.back.setCardBackgroundColor(palette.darkColor(this))
        binding.title.setTextColor(palette.headerTextColor(this))
        binding.emptyState.setTextColor(palette.darkHintColor(this))
        binding.fab.backgroundTintList = palette.colorStateList(this, palette.primary)
    }
}
