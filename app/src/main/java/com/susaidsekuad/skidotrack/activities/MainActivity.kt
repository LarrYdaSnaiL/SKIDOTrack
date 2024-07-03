package com.susaidsekuad.skidotrack.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.firestore
import com.susaidsekuad.skidotrack.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    private var auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (auth.currentUser != null) {
            val intent = Intent(this, DataAnakActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.btnLogin.setOnClickListener {
            val intent = Intent(this, MasukActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.btnDaftar.setOnClickListener {
            val intent = Intent(this, DaftarActivity::class.java)
            startActivity(intent)
            finish()
        }

        checkCurrentUser()
    }

    private fun checkCurrentUser() {
        if (auth.currentUser != null) {
            Firebase.firestore.collection("Users")
                .document(FirebaseAuth.getInstance().currentUser!!.uid)
                .get().addOnSuccessListener {
                    val intent = Intent(this, DataAnakActivity::class.java)
                    startActivity(intent)
                    finish()

//                    if (it.data?.get("isUser").toString().toBoolean()) {
//                        val intent = Intent(this, DataAnakActivity::class.java)
//                        startActivity(intent)
//                        finish()
//                    } else {
//                        val intent = Intent(this, HomeAdminActivity::class.java)
//                        intent.putExtra("jkAnak", "Laki-Laki")
//                        startActivity(intent)
//                        finish()
//                    }
                }
        }
    }

    override fun onBackPressed() {
        //        Do Nothing
    }
}