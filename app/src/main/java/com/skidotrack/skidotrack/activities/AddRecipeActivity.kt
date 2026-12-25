package com.skidotrack.skidotrack.activities

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.skidotrack.skidotrack.adapters.InputAdapter
import com.skidotrack.skidotrack.adapters.RecipeAdapter
import com.skidotrack.skidotrack.databinding.ActivityAddRecipeBinding
import com.skidotrack.skidotrack.datas.InputItem
import com.skidotrack.skidotrack.datas.InputMenu
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.ReplaceHubDetailsRequest
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette
import kotlinx.coroutines.launch

class AddRecipeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddRecipeBinding
    private lateinit var palette: ThemePalette

    @SuppressLint("NotifyDataSetChanged")
    override fun onCreate(savedInstanceState: Bundle?) {
        palette = AppTheme.applyActivityTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityAddRecipeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyTheme()

        val hubId = intent.getIntExtra("hubId", -1)
        val api = ApiClient.getService(this)

        binding.back.setOnClickListener { finish() }

        val inputItems = mutableListOf(InputMenu())
        val adapter = RecipeAdapter(inputItems, palette)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.isNestedScrollingEnabled = false
        binding.recyclerView.adapter = adapter

        binding.addButton.setOnClickListener { adapter.addItem() }
        binding.removeButton.setOnClickListener { adapter.removeItem() }

        val inputNutrisi = mutableListOf(InputItem())
        val adapterNutrisi = InputAdapter(inputNutrisi, palette)
        binding.nutrisiRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.nutrisiRecyclerView.isNestedScrollingEnabled = false
        binding.nutrisiRecyclerView.adapter = adapterNutrisi

        binding.addNutrisi.setOnClickListener { adapterNutrisi.addItem() }
        binding.removeNutrisi.setOnClickListener { adapterNutrisi.removeItem() }

        if (hubId > 0) {
            binding.progressBar.visibility = View.VISIBLE
            lifecycleScope.launch {
                try {
                    val item = api.getHubDetail(hubId).item
                    if (item.recipes.isNotEmpty()) {
                        inputItems.clear()
                        inputItems.addAll(
                            item.recipes.map { InputMenu(it.namaMasakan, it.linkYoutube) }
                        )
                        adapter.notifyDataSetChanged()
                    }
                    if (item.nutrisi.isNotEmpty()) {
                        inputNutrisi.clear()
                        inputNutrisi.addAll(
                            item.nutrisi.map { InputItem(it.kandungan, it.jumlah) }
                        )
                        adapterNutrisi.notifyDataSetChanged()
                    }
                } catch (e: Exception) {
                    Log.e("AddRecipeActivity", "Failed to load HUB details", e)
                    Toast.makeText(
                        this@AddRecipeActivity,
                        ApiClient.extractErrorMessage(e, "Gagal memuat resep dan nutrisi"),
                        Toast.LENGTH_SHORT
                    ).show()
                } finally {
                    binding.progressBar.visibility = View.GONE
                }
            }
        }

        binding.kirim.setOnClickListener {
            if (hubId <= 0) {
                Toast.makeText(this, "ID bahan HUB tidak valid.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (inputNutrisi.any { it.kandungan.isBlank() != it.jumlah.isBlank() }) {
                Toast.makeText(this, "Lengkapi semua kolom kandungan dan nilai gizi!", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            val validNutrisi = inputNutrisi
                .filter { it.kandungan.isNotBlank() && it.jumlah.isNotBlank() }
                .map { InputItem(it.kandungan.trim(), it.jumlah.trim()) }

            if (validNutrisi.isEmpty()) {
                Toast.makeText(this, "Mohon isi minimal satu kandungan nutrisi!", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            if (inputItems.any { it.namaMasakan.isBlank() != it.linkYoutube.isBlank() }) {
                Toast.makeText(
                    this,
                    "Lengkapi nama masakan dan link YouTube pada baris resep!",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val validRecipes = inputItems
                .filter { it.namaMasakan.isNotBlank() && it.linkYoutube.isNotBlank() }
                .map { InputMenu(it.namaMasakan.trim(), it.linkYoutube.trim()) }

            if (validRecipes.any { !isValidYouTubeUrl(it.linkYoutube) }) {
                Toast.makeText(this, "Mohon masukkan link YouTube yang valid!", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            binding.kirim.isEnabled = false
            lifecycleScope.launch {
                try {
                    api.replaceHubDetails(
                        hubId = hubId,
                        request = ReplaceHubDetailsRequest(
                            nutrisi = validNutrisi,
                            recipes = validRecipes
                        )
                    )
                    Toast.makeText(
                        this@AddRecipeActivity,
                        "Data nutrisi & menu MPASI berhasil disimpan!",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                } catch (e: Exception) {
                    Log.e("AddRecipeActivity", "Failed to save HUB details", e)
                    Toast.makeText(
                        this@AddRecipeActivity,
                        ApiClient.extractErrorMessage(e, "Gagal menyimpan resep dan nutrisi"),
                        Toast.LENGTH_SHORT
                    ).show()
                    binding.kirim.isEnabled = true
                }
            }
        }
    }

    private fun isValidYouTubeUrl(url: String): Boolean {
        val u = url.trim()
        return u.startsWith("https://youtu.be/") ||
            u.startsWith("http://youtu.be/") ||
            u.startsWith("https://www.youtube.com/watch?v=") ||
            u.startsWith("https://youtube.com/watch?v=") ||
            u.startsWith("https://m.youtube.com/watch?v=") ||
            u.startsWith("https://www.youtube.com/shorts/")
    }

    private fun applyTheme() {
        val dark = palette.darkColor(this)
        val darkTint = palette.colorStateList(this, palette.dark)

        binding.main.setBackgroundColor(palette.bgColor(this))
        binding.back.setCardBackgroundColor(dark)
        binding.kirim.background = AppTheme.roundedFill(this, palette.primary, 10f)
        binding.labelNutrisi.setTextColor(dark)
        binding.labelResep.setTextColor(dark)

        listOf(
            binding.addNutrisi,
            binding.removeNutrisi,
            binding.addButton,
            binding.removeButton,
        ).forEach { btn ->
            btn.background = AppTheme.roundedOutline(this, palette.dark, 10f, 2f)
            btn.imageTintList = darkTint
        }
    }
}
