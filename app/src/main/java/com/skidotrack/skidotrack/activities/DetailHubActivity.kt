package com.skidotrack.skidotrack.activities

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.skidotrack.skidotrack.adapters.DetailHubAdapter
import com.skidotrack.skidotrack.adapters.MenuHubAdapter
import com.skidotrack.skidotrack.databinding.ActivityDetailHubBinding
import com.skidotrack.skidotrack.datas.DetailHub
import com.skidotrack.skidotrack.datas.MenuHub
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.SessionManager
import com.skidotrack.skidotrack.network.toDetailHub
import com.skidotrack.skidotrack.network.toMenuHub
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette
import kotlinx.coroutines.launch

class DetailHubActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailHubBinding
    private lateinit var palette: ThemePalette

    private val listTabel = ArrayList<DetailHub>()
    private lateinit var adapterTabel: DetailHubAdapter

    private val listMenu = ArrayList<MenuHub>()
    private lateinit var adapterMenu: MenuHubAdapter

    private var hubId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        palette = AppTheme.applyActivityTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityDetailHubBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyTheme()

        hubId = intent.getIntExtra("hubId", -1)

        if (!SessionManager(this).isUser()) {
            binding.fab.visibility = View.VISIBLE
            binding.fab.setOnClickListener {
                val intent = Intent(this, AddRecipeActivity::class.java).apply {
                    putExtra("hubId", hubId)
                    AppTheme.putThemeExtra(this, palette.mode)
                }
                startActivity(intent)
            }
        }

        binding.back.setOnClickListener { finish() }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.isNestedScrollingEnabled = false
        adapterTabel = DetailHubAdapter(listTabel, palette)
        binding.recyclerView.adapter = adapterTabel

        binding.recyclerView2.layoutManager = LinearLayoutManager(this)
        binding.recyclerView2.isNestedScrollingEnabled = false
        adapterMenu = MenuHubAdapter(listMenu, palette)
        binding.recyclerView2.adapter = adapterMenu
    }

    override fun onResume() {
        super.onResume()
        if (hubId > 0) {
            loadHubDetail()
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun loadHubDetail() {
        if (listTabel.isEmpty() && listMenu.isEmpty()) {
            binding.progressBar.visibility = View.VISIBLE
        }
        lifecycleScope.launch {
            try {
                val item = ApiClient.getService(this@DetailHubActivity).getHubDetail(hubId).item
                binding.title.text = item.namaBahan

                listTabel.clear()
                listTabel.addAll(item.nutrisi.map { it.toDetailHub() })
                adapterTabel.notifyDataSetChanged()
                binding.emptyNutrisi.visibility = if (listTabel.isEmpty()) View.VISIBLE else View.GONE

                listMenu.clear()
                listMenu.addAll(item.recipes.mapIndexed { idx, recipe -> recipe.toMenuHub(idx + 1) })
                adapterMenu.notifyDataSetChanged()
                binding.emptyResep.visibility = if (listMenu.isEmpty()) View.VISIBLE else View.GONE
            } catch (e: Exception) {
                Log.e("DetailHubActivity", "Failed to load HUB detail", e)
                Toast.makeText(
                    this@DetailHubActivity,
                    ApiClient.extractErrorMessage(e, "Gagal memuat detail HUB"),
                    Toast.LENGTH_SHORT
                ).show()
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }

    private fun applyTheme() {
        val header = palette.headerTextColor(this)
        val hint = palette.darkHintColor(this)
        binding.main.setBackgroundColor(palette.bgColor(this))
        binding.back.setCardBackgroundColor(palette.darkColor(this))
        binding.title.setTextColor(header)
        binding.nutrisi.setTextColor(header)
        binding.resep.setTextColor(header)
        binding.emptyNutrisi.setTextColor(hint)
        binding.emptyResep.setTextColor(hint)
        binding.fab.backgroundTintList = palette.colorStateList(this, palette.primary)
    }
}
