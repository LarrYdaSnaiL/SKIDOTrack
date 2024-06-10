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
    private lateinit var googleSignInClient: GoogleSignInClient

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

//        FirebaseApp.initializeApp(this)
//        val options = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
//            .requestIdToken(getString(R.string.web_client_id))
//            .requestEmail()
//            .build()
//        googleSignInClient = GoogleSignIn.getClient(this, options)
//
//        auth = FirebaseAuth.getInstance()

        binding.btnGoogle.setOnClickListener {
//            val intent = googleSignInClient.signInIntent
//            activityResultLauncher.launch(intent)
        }

        checkCurrentUser()
    }

//    private val activityResultLauncher =
//        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result: ActivityResult ->
//            if (result.resultCode == RESULT_OK) {
//                val accountTask = GoogleSignIn.getSignedInAccountFromIntent(result.data)
//                try {
//                    val signInAccount = accountTask.getResult(ApiException::class.java)
//                    val authCredential =
//                        GoogleAuthProvider.getCredential(signInAccount.idToken, null)
//                    auth.signInWithCredential(authCredential).addOnCompleteListener { task ->
//                        if (task.isSuccessful) {
//                            auth = FirebaseAuth.getInstance()
//                            Log.d("GoogleSignIn", "Success")
//                            Toast.makeText(
//                                this@MainActivity,
//                                "Signed in successfully!",
//                                Toast.LENGTH_SHORT
//                            ).show()
//                        } else {
//                            Log.d("GoogleSignIn", "Failed")
//                            Toast.makeText(
//                                this@MainActivity,
//                                "Failed to sign in: ${task.exception}",
//                                Toast.LENGTH_SHORT
//                            ).show()
//                        }
//                    }
//                } catch (e: ApiException) {
//                    e.printStackTrace()
//                }
//            }
//        }

    private fun checkCurrentUser() {
        if (auth.currentUser != null) {
            Firebase.firestore.collection("Users")
                .document(FirebaseAuth.getInstance().currentUser!!.uid)
                .get().addOnSuccessListener {
                    if (it.data?.get("isUser").toString().toBoolean()) {
                        val intent = Intent(this, DataAnakActivity::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        val intent = Intent(this, HomeActivity::class.java)
                        startActivity(intent)
                        finish()
                    }
                }
        }
    }

    override fun onBackPressed() {
        //        Do Nothing
    }
}