package com.susaidsekuad.skidotrack.activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.databinding.ActivityHomeAdminBinding
import com.susaidsekuad.skidotrack.fragments.DataOrtuFragment
import com.susaidsekuad.skidotrack.fragments.EduFragment
import com.susaidsekuad.skidotrack.fragments.ForumFragment
import com.susaidsekuad.skidotrack.fragments.GrafikFragment
import com.susaidsekuad.skidotrack.fragments.ProfilAdminFragment
import com.susaidsekuad.skidotrack.fragments.ProfilFragment
import nl.joery.animatedbottombar.AnimatedBottomBar

class HomeAdminActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeAdminBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Boy)
        super.onCreate(savedInstanceState)
        binding = ActivityHomeAdminBinding.inflate(layoutInflater)
        setContentView(binding.root)

        Firebase.firestore.collection("Users")
            .document(Firebase.auth.currentUser!!.uid)
            .get().addOnSuccessListener {
                Glide.with(this)
                    .load(it.data?.get("fotoOrtu").toString())
                    .into(binding.foto)
                binding.namaAdmin.text = it.data?.get("namaLengkap").toString()
                binding.status.text = "Status: " + it.data?.get("status").toString()
            }

        binding.botnav.setOnTabSelectListener(object : AnimatedBottomBar.OnTabSelectListener {
            override fun onTabSelected(
                lastIndex: Int,
                lastTab: AnimatedBottomBar.Tab?,
                newIndex: Int,
                newTab: AnimatedBottomBar.Tab
            ) {
                when (newIndex) {
                    0 -> replaceFragment(ForumFragment())
                    1 -> replaceFragment(DataOrtuFragment())
                    2 -> replaceFragment(EduFragment())
                    3 -> replaceFragment(ProfilAdminFragment())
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
}