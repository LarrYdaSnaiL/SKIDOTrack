package com.skidotrack.skidotrack.activities

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.databinding.ActivityHomeAdminBinding
import com.skidotrack.skidotrack.fragments.DataOrtuFragment
import com.skidotrack.skidotrack.fragments.EduFragment
import com.skidotrack.skidotrack.fragments.ForumFragment
import com.skidotrack.skidotrack.fragments.ProfilFragment
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.SessionManager
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.AppThemeMode
import kotlinx.coroutines.launch

class HomeAdminActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeAdminBinding
    private var currentTabId = R.id.grafik

    override fun onCreate(savedInstanceState: Bundle?) {
        AppTheme.putThemeExtra(intent, AppThemeMode.NEUTRAL)
        setTheme(R.style.Theme_SKIDOTrack)
        super.onCreate(savedInstanceState)
        binding = ActivityHomeAdminBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val palette = AppTheme.NEUTRAL_PALETTE
        AppTheme.styleBottomNav(binding.botnav, palette)
        AppTheme.loadAvatar(binding.foto, null, palette, paddingDp = 11f)
        binding.status.background = AppTheme.roundedFill(this, palette.softSurface, 10f)

        if (savedInstanceState == null) {
            binding.botnav.selectedItemId = R.id.grafik
            switchTab(R.id.grafik)
        }

        val session = SessionManager(this)
        lifecycleScope.launch {
            try {
                val user = ApiClient.getService(this@HomeAdminActivity).getMyProfile().user
                session.updateUser(user)
                AppTheme.loadAvatar(binding.foto, user.fotoOrtu, palette, paddingDp = 11f)
                binding.namaAdmin.text = user.namaLengkap
                binding.status.text = user.status?.takeIf { it.isNotBlank() } ?: "Admin"
            } catch (e: Exception) {
                Log.e("HomeAdminActivity", "Failed to load admin profile", e)
                Toast.makeText(
                    this@HomeAdminActivity,
                    ApiClient.extractErrorMessage(e, "Gagal memuat profil admin"),
                    Toast.LENGTH_SHORT
                ).show()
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
        val tag = "admin_tab_$menuItemId"
        val fm = supportFragmentManager
        val tx = fm.beginTransaction()
            .setCustomAnimations(android.R.anim.fade_in, android.R.anim.fade_out)

        fm.fragments.forEach { if (it.isVisible) tx.hide(it) }

        val existing = fm.findFragmentByTag(tag)
        if (existing != null) {
            tx.show(existing)
        } else {
            val fragment: Fragment = when (menuItemId) {
                R.id.grafik -> DataOrtuFragment()
                R.id.edunutri -> EduFragment()
                R.id.forum -> ForumFragment()
                else -> ProfilFragment()
            }
            tx.add(R.id.FrameLayout, fragment, tag)
        }
        tx.commit()
    }
}
