package com.skidotrack.skidotrack.activities

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.RelativeLayout
import android.widget.Toast
import android.widget.VideoView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.android.play.core.appupdate.AppUpdateManager
import com.google.android.play.core.appupdate.AppUpdateManagerFactory
import com.google.android.play.core.appupdate.AppUpdateOptions
import com.google.android.play.core.install.model.AppUpdateType
import com.google.android.play.core.install.model.UpdateAvailability
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.skidotrack.skidotrack.R

class SplashActivity : AppCompatActivity() {

    private lateinit var appUpdateManager: AppUpdateManager
    private val updateType = AppUpdateType.IMMEDIATE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        val vid = findViewById<VideoView>(R.id.videoView)
        val videoAsi =
            Uri.parse("android.resource://" + packageName + "/" + R.raw.splash)
        vid.setVideoURI(videoAsi)

        vid.setOnPreparedListener { mediaPlayer ->
            mediaPlayer.isLooping = false
            mediaPlayer.start()
        }

        vid.setOnCompletionListener {
            checkForAppUpdates()
        }
    }

    private fun checkCurrentUser() {
        if (Firebase.auth.currentUser != null) {
            Firebase.firestore.collection("Users")
                .document(FirebaseAuth.getInstance().currentUser!!.uid)
                .get().addOnSuccessListener {
                    if (it.exists()) {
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
                    } else {
                        Firebase.auth.currentUser!!.delete().addOnSuccessListener {
                            val intent = Intent(this, MainActivity::class.java)
                            startActivity(intent)
                            finish()
                        }
                    }
                }
        } else {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun checkForAppUpdates() {
        appUpdateManager = AppUpdateManagerFactory.create(applicationContext)
        val appUpdateInfoTask = appUpdateManager.appUpdateInfo
        appUpdateInfoTask.addOnSuccessListener { info ->
            Log.d("MyActivity", "Update info retrieved successfully")
            if (info.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE &&
                info.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE)
            ) {
                Log.d("MyActivity", "Update available and allowed")
                appUpdateManager.startUpdateFlowForResult(
                    info,
                    activityResultLauncher,
                    AppUpdateOptions.newBuilder(AppUpdateType.IMMEDIATE).build()
                )
            } else {
                Log.v("MyActivity", "No Update Available!")
                checkCurrentUser()
            }
        }.addOnFailureListener { exception ->
            if (exception.message?.contains("Install Error(-10)") == true) {
                Log.e("MyActivity", "Failed to check for updates: ${exception.message}")
                Toast.makeText(this, "Aplikasi tidak Diinstal dari PlayStore.", Toast.LENGTH_LONG)
                    .show()
            } else {
                Log.e("MyActivity", "Failed to check for updates: ${exception.message}")
            }
            checkCurrentUser()
        }
    }

    private val activityResultLauncher =
        registerForActivityResult(ActivityResultContracts.StartIntentSenderForResult()) { result ->
            when (val resultCode = result.resultCode) {
                Activity.RESULT_OK -> {
                    Log.v("MyActivity", "Update flow completed!")
                    checkCurrentUser()
                }

                Activity.RESULT_CANCELED -> {
                    Log.v("MyActivity", "User cancelled Update flow!")
                    Toast.makeText(
                        this,
                        "Update Aplikasi Terlebih Dahulu!",
                        Toast.LENGTH_LONG
                    ).show()
                }

                else -> {
                    Log.v("MyActivity", "Update flow failed with resultCode:$resultCode")
                    Toast.makeText(
                        this,
                        "Update Aplikasi Terlebih Dahulu!",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
}