package com.susaidsekuad.skidotrack.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.databinding.ActivityHomeBinding
import com.susaidsekuad.skidotrack.fragments.EduFragment
import com.susaidsekuad.skidotrack.fragments.ForumFragment
import com.susaidsekuad.skidotrack.fragments.GrafikFragment
import com.susaidsekuad.skidotrack.fragments.ProfilFragment
import nl.joery.animatedbottombar.AnimatedBottomBar

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        if (intent.extras?.getString("jkAnak") == "Laki-Laki") {
            setTheme(R.style.Boy)
        } else {
            setTheme(R.style.Girl)
        }
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        replaceFragment(GrafikFragment())
        if (intent.extras?.getString("jkAnak") == "Laki-Laki") themeCowo() else themeCewe()

        binding.botnav.setOnTabSelectListener(object : AnimatedBottomBar.OnTabSelectListener {
            override fun onTabSelected(
                lastIndex: Int,
                lastTab: AnimatedBottomBar.Tab?,
                newIndex: Int,
                newTab: AnimatedBottomBar.Tab
            ) {
                when (newIndex) {
                    0 -> replaceFragment(ForumFragment())
                    1 -> replaceFragment(GrafikFragment())
                    2 -> replaceFragment(EduFragment())
                    3 -> replaceFragment(ProfilFragment())
                }
            }
        })
    }

    private fun replaceFragment(fragment: Fragment) {
        val fragmentManager = supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()

        fragmentTransaction.replace(R.id.FrameLayout, fragment)
        fragmentTransaction.commit()
    }

    private fun themeCowo() {
        binding.main.setBackgroundColor(getColor(R.color.bgCowo))

        binding.fab.backgroundTintList = getColorStateList(R.color.blue)
        binding.fab.imageTintList = getColorStateList(R.color.bgCowo)

        binding.botnav.setBackgroundColor(getColor(R.color.lightBlue))
        binding.botnav.indicatorColor = getColor(R.color.bgCowo)
        binding.botnav.tabColor = getColor(R.color.white)
        binding.botnav.tabColorSelected = getColor(R.color.darkBlue)
    }

    private fun themeCewe() {
        binding.main.setBackgroundColor(getColor(R.color.bgCewe))

        binding.fab.backgroundTintList = getColorStateList(R.color.pink)
        binding.fab.imageTintList = getColorStateList(R.color.bgCewe)

        binding.botnav.setBackgroundColor(getColor(R.color.lightPink))
        binding.botnav.indicatorColor = getColor(R.color.bgCewe)
        binding.botnav.tabColor = getColor(R.color.white)
        binding.botnav.tabColorSelected = getColor(R.color.darkPink)

    }
}