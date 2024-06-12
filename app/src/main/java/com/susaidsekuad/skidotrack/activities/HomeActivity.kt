package com.susaidsekuad.skidotrack.activities

import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.databinding.ActivityHomeBinding
import com.susaidsekuad.skidotrack.fragments.EduFragment
import com.susaidsekuad.skidotrack.fragments.ForumFragment
import com.susaidsekuad.skidotrack.fragments.GrafikFragment
import com.susaidsekuad.skidotrack.fragments.ProfilFragment
import com.susaidsekuad.skidotrack.functions.calculateAge
import com.susaidsekuad.skidotrack.functions.calculateAge24
import nl.joery.animatedbottombar.AnimatedBottomBar

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        if (intent.extras?.getString("jkAnak") == "Laki-Laki") {
            setTheme(R.style.Boy)
        } else {
            setTheme(R.style.Girl)
        }
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        theme()

        replaceFragment(GrafikFragment())

        Firebase.firestore.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser?.uid!!)
            .collection("DataAnak")
            .document(intent.extras?.getString("namaAnak").toString())
            .get().addOnSuccessListener {
                Glide.with(this)
                    .load(it.data?.get("fotoAnak").toString())
                    .into(binding.foto)
                binding.namaAnak.text = it.data?.get("namaLengkap").toString()

                val tanggalLahir = it.data?.get("tanggalLahir").toString()
                val umur = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
                    calculateAge24(tanggalLahir, this)
                } else {
                    calculateAge(tanggalLahir)
                }
                binding.tahunAnak.text = "${umur[0]} Tahun"
                binding.bulanAnak.text = "${umur[1]} Bulan"
                binding.hariAnak.text = "${umur[2]} Hari"
            }
            .addOnFailureListener { exception ->
                Log.w("SKiRROR", "Error getting documents: ", exception)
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

    private fun theme() {
        if (intent.extras?.getString("jkAnak") != "Laki-Laki") {
            binding.main.setBackgroundColor(getColor(R.color.bgCewe))

            binding.botnav.setBackgroundColor(getColor(R.color.lightPink))
            binding.botnav.indicatorColor = getColor(R.color.bgCewe)
            binding.botnav.tabColor = getColor(R.color.white)
            binding.botnav.tabColorSelected = getColor(R.color.darkPink)

            binding.atas.setBackgroundResource(R.drawable.home_user_cewe)
            binding.namaAnak.setTextColor(getColor(R.color.darkPink))
            binding.tahunAnak.setTextColor(getColor(R.color.darkPink))
            binding.garis1.setTextColor(getColor(R.color.darkPink))
            binding.bulanAnak.setTextColor(getColor(R.color.darkPink))
            binding.garis2.setTextColor(getColor(R.color.darkPink))
            binding.hariAnak.setTextColor(getColor(R.color.darkPink))
        }
    }

    override fun onBackPressed() {
        //        Do Nothing
    }
}