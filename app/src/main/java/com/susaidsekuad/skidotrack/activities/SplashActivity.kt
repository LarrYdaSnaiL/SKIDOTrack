package com.susaidsekuad.skidotrack.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.RelativeLayout
import android.widget.VideoView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.susaidsekuad.skidotrack.R

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        val vid = findViewById<VideoView>(R.id.videoView)
        val main = findViewById<RelativeLayout>(R.id.main)
        val videoAsi =
            Uri.parse("android.resource://" + packageName + "/" + R.raw.splash)
        vid.setVideoURI(videoAsi)

        vid.setOnPreparedListener { mediaPlayer ->
            mediaPlayer.isLooping = false
            mediaPlayer.start()
        }

        vid.setOnCompletionListener {
            checkCurrentUser()
        }
    }

    private fun checkCurrentUser() {
        if (Firebase.auth.currentUser != null) {
            Firebase.firestore.collection("Users")
                .document(FirebaseAuth.getInstance().currentUser!!.uid)
                .get().addOnSuccessListener {
                    if (it.data?.get("isUser").toString().toBoolean()) {
                        if (it.getBoolean("isCheck") == false) {
                            val intent = Intent(this, IsiDataActivity::class.java)
                            startActivity(intent)
                            finish()
                        } else {
                            val intent = Intent(this, DataAnakActivity::class.java)
                            startActivity(intent)
                            finish()
                        }
                    } else if (!it.data?.get("isUser").toString().toBoolean()) {
                        val intent = Intent(this, HomeAdminActivity::class.java)
                        intent.putExtra("jkAnak", "Laki-Laki")
                        startActivity(intent)
                        finish()
                    } else {
                        val intent = Intent(this, MainActivity::class.java)
                        startActivity(intent)
                        finish()
                    }
                }
        } else {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}