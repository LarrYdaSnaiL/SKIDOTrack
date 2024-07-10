package com.skidotrack.skidotrack.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.databinding.ActivityHomeAdminBinding
import com.skidotrack.skidotrack.fragments.DataOrtuFragment
import com.skidotrack.skidotrack.fragments.EduFragment
import com.skidotrack.skidotrack.fragments.ForumFragment
import com.skidotrack.skidotrack.fragments.ProfilFragment
import nl.joery.animatedbottombar.AnimatedBottomBar

class HomeAdminActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeAdminBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Boy)
        super.onCreate(savedInstanceState)
        binding = ActivityHomeAdminBinding.inflate(layoutInflater)
        setContentView(binding.root)
        replaceFragment(DataOrtuFragment())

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
}