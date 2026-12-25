package com.skidotrack.skidotrack.activities

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.databinding.ActivityHomeBinding
import com.skidotrack.skidotrack.fragments.EduFragment
import com.skidotrack.skidotrack.fragments.ForumFragment
import com.skidotrack.skidotrack.fragments.GrafikFragment
import com.skidotrack.skidotrack.fragments.ProfilFragment
import com.skidotrack.skidotrack.functions.calculateAge
import com.skidotrack.skidotrack.functions.calculateAge24
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.SessionManager
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette
import kotlinx.coroutines.launch

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding
    private lateinit var palette: ThemePalette
    private var currentTabId = R.id.grafik

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        palette = AppTheme.applyActivityTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        applyTheme()

        val childId = intent.getStringExtra("childId").orEmpty()
        if (childId.isNotBlank()) {
            SessionManager(this).saveSelectedChildId(childId)
        }

        if (savedInstanceState == null) {
            binding.botnav.selectedItemId = R.id.grafik
            switchTab(R.id.grafik)
        }

        val openChildPicker = {
            val intent = Intent(this, DataAnakActivity::class.java)
            intent.putExtra(DataAnakActivity.EXTRA_FROM_HOME, true)
            startActivity(intent)
        }
        binding.atas.setOnClickListener { openChildPicker() }
        binding.btnGantiAnak.setOnClickListener { openChildPicker() }

        binding.namaAnak.text = intent.getStringExtra("namaAnak").orEmpty()
        AppTheme.loadAvatar(binding.foto, null, palette, paddingDp = 11f)

        if (childId.isNotBlank()) {
            lifecycleScope.launch {
                try {
                    val child = ApiClient.getService(this@HomeActivity).getChild(childId).child
                    AppTheme.loadAvatar(binding.foto, child.fotoAnak, palette, paddingDp = 11f)
                    binding.namaAnak.text = child.namaLengkap

                    val umur = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
                        calculateAge24(child.tanggalLahir, this@HomeActivity)
                    } else {
                        calculateAge(child.tanggalLahir)
                    }
                    binding.umurAnak.text = AppTheme.formatFriendlyAge(umur[0], umur[1], umur[2])
                } catch (e: Exception) {
                    Log.e("HomeActivity", "Failed to load child header", e)
                    Toast.makeText(
                        this@HomeActivity,
                        ApiClient.extractErrorMessage(e, "Gagal memuat data anak"),
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        binding.botnav.setOnItemSelectedListener { item ->
            if (item.itemId != currentTabId) {
                switchTab(item.itemId)
            }
            true
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (currentTabId != R.id.grafik) {
                    binding.botnav.selectedItemId = R.id.grafik
                } else {
                    finish()
                }
            }
        })
    }

    private fun switchTab(menuItemId: Int) {
        currentTabId = menuItemId
        val tag = "tab_$menuItemId"
        val fm = supportFragmentManager
        val tx = fm.beginTransaction()
            .setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out)

        fm.fragments.forEach { if (it.isVisible) tx.hide(it) }

        val existing = fm.findFragmentByTag(tag)
        if (existing != null) {
            tx.show(existing)
        } else {
            val fragment: Fragment = when (menuItemId) {
                R.id.grafik -> GrafikFragment()
                R.id.edunutri -> EduFragment()
                R.id.forum -> ForumFragment()
                else -> ProfilFragment()
            }
            tx.add(R.id.FrameLayout, fragment, tag)
        }
        tx.commit()
    }

    private fun applyTheme() {
        val dark = palette.darkColor(this)
        val hint = palette.darkHintColor(this)
        val border = palette.borderColor(this)

        binding.main.setBackgroundColor(palette.bgColor(this))
        binding.headerDivider.setBackgroundColor(border)
        binding.navDivider.setBackgroundColor(border)
        binding.namaAnak.setTextColor(dark)
        binding.umurAnak.setTextColor(hint)
        binding.btnGantiAnak.background = AppTheme.roundedFill(this, palette.softSurface, 12f)
        binding.btnGantiAnak.setTextColor(dark)

        AppTheme.styleBottomNav(binding.botnav, palette)
    }
}
