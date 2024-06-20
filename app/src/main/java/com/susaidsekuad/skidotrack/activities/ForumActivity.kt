package com.susaidsekuad.skidotrack.activities

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.res.ColorStateList
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.documentfile.provider.DocumentFile
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.database
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.firestore
import com.google.firebase.storage.storage
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.adapters.CommentAdapter
import com.susaidsekuad.skidotrack.databinding.ActivityForumBinding
import com.susaidsekuad.skidotrack.datas.Comment
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Date
import java.util.Locale

class ForumActivity : AppCompatActivity() {
    private lateinit var binding: ActivityForumBinding

    private var db = Firebase.firestore
    private var str = Firebase.storage.reference
    private var dbRef = Firebase.database.reference

    private lateinit var pUri: Uri
    private var value = false
    private var namaFile: String? = null

    private lateinit var adapter: CommentAdapter
    private lateinit var data: ArrayList<Comment>

    private var reply = false
    private var id: String? = null

    @SuppressLint("NotifyDataSetChanged")
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        if (intent.extras?.getString("jkAnak") == "Laki-Laki") {
            setTheme(R.style.Boy)
        } else {
            setTheme(R.style.Girl)
        }
        super.onCreate(savedInstanceState)
        binding = ActivityForumBinding.inflate(layoutInflater)
        setContentView(binding.root)
        theme()

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.setHasFixedSize(true)
        data = ArrayList()
        adapter = CommentAdapter(
            this,
            data,
            intent.extras?.getString("jkAnak").toString()
        )

        binding.recyclerView.adapter = adapter
        onRealtimeDatabase()

        adapter.setOnClickCallback(object : CommentAdapter.OnItemClickCallback {
            override fun onItemClicked(data: Comment) {
                reply = true

                id = data.idComment.toString()
                val nama = data.namaOrtu.toString()

                binding.inpComment.visibility = View.VISIBLE
                binding.message.requestFocus()
                binding.message.isFocusableInTouchMode = true

                val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                imm.showSoftInput(binding.message, InputMethodManager.SHOW_IMPLICIT)

                binding.idOrtu.text = "@${nama}"
            }
        })

        binding.back.setOnClickListener {
            finish()
        }

        var saved = dbRef.child("Forum")
            .child(intent.extras?.getString("idForum").toString())
            .child("BookmarkedBy")
            .child(FirebaseAuth.getInstance().currentUser!!.uid)

        saved.get().addOnSuccessListener {
            if (it.exists()) {
                binding.bookmark.setImageResource(R.drawable.forum_bookmark_on)
            } else {
                binding.bookmark.setImageResource(R.drawable.forum_bookmark_off)
            }
        }

        binding.bookmark.setOnClickListener {
            Firebase.firestore.collection("Users")
            saved = dbRef.child("Forum")
                .child(intent.extras?.getString("idForum").toString())
                .child("BookmarkedBy")
                .child(FirebaseAuth.getInstance().currentUser!!.uid)
            saved.get().addOnSuccessListener {
                if (it.exists()) {
                    saved.removeValue().addOnSuccessListener {
                        binding.bookmark.setImageResource(R.drawable.forum_bookmark_off)
                    }
                } else {
                    saved.setValue(
                        hashMapOf(
                            "id" to FirebaseAuth.getInstance().currentUser!!.uid
                        )
                    ).addOnSuccessListener {
                        binding.bookmark.setImageResource(R.drawable.forum_bookmark_on)
                    }
                }
            }
        }

        dbRef.child("Forum/${intent.extras?.getString("idForum")}")
            .get().addOnSuccessListener {
                binding.namaOrtu.text = it.child("namaOrtu").value.toString()
                binding.jam.text = it.child("jam").value.toString()
                binding.tanggal.text = it.child("tanggal").value.toString()
                binding.isiPesan.text = it.child("isiPesan").value.toString()

                if (it.child("status").exists()) {
                    binding.status.text = "Status: ${it.child("status").value.toString()}"
                } else {
                    binding.status.visibility = View.GONE
                }

                Glide.with(this)
                    .load(it.child("fotoOrtu").value.toString())
                    .into(binding.fotoOrtu)

                if (it.child("fotoPesan").exists()) {
                    Glide.with(this)
                        .load(it.child("fotoPesan").value.toString())
                        .into(binding.fotoPesan)
                } else {
                    binding.fotoPesan.visibility = View.GONE
                }
            }

        binding.comment.setOnClickListener {
            reply = false
            binding.inpComment.visibility = View.VISIBLE
            binding.message.requestFocus()
            binding.message.isFocusableInTouchMode = true

            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showSoftInput(binding.message, InputMethodManager.SHOW_IMPLICIT)

            binding.idOrtu.text = "@${binding.namaOrtu.text}"
        }

        binding.batal.setOnClickListener {
            hideKeyboard()
            binding.inpComment.visibility = View.GONE
        }

        binding.btnPicture.setOnClickListener {
            value = false
            picker.launch("image/*")
        }

        binding.btnSend.setOnClickListener {
            hideKeyboard()
            binding.btnSend.isEnabled = false
            if (reply) {
                replyComment()
            } else {
                sendComment()
            }
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    @RequiresApi(Build.VERSION_CODES.O)
    private fun replyComment() {
        val repliedIdTask = Firebase.database.reference.child("Forum")
            .child(intent.extras?.getString("idForum").toString())
            .child("Comments")
            .child(id.toString())

        val namaOrtuTask = Firebase.firestore.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser!!.uid)

        val fotoOrtuTask = Firebase.firestore.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser!!.uid)

        repliedIdTask.get().addOnSuccessListener { rep ->
            namaOrtuTask.get().addOnSuccessListener { nama ->
                fotoOrtuTask.get().addOnSuccessListener { foto ->
                    val repliedName = rep.child("namaOrtu").value.toString()
                    val namaOrtu = nama.data?.get("namaLengkap").toString()
                    val fotoOrtu = foto.data?.get("fotoOrtu").toString()

                    val comment = binding.message.text.toString()
                    val idComment = getRandomString()

                    val currentTime = SimpleDateFormat("HH:mm", Locale("in", "ID"))
                    val formattedTime = currentTime.format(Date())

                    val currentDate = SimpleDateFormat("dd MMMM yyyy", Locale("in", "ID"))
                    val formattedDate = currentDate.format(Date())
                    if (comment.isNotEmpty() && !value) {
                        val data = hashMapOf(
                            "idComment" to idComment,
                            "namaOrtu" to namaOrtu,
                            "fotoOrtu" to fotoOrtu,
                            "isiComment" to comment,
                            "fotoComment" to null,
                            "tanggal" to formattedDate,
                            "jam" to formattedTime,
                            "repliedName" to repliedName,
                        )
                        Firebase.database.reference.child("Forum")
                            .child(intent.extras?.getString("idForum").toString())
                            .child("Comments")
                            .child(idComment)
                            .setValue(data)
                            .addOnCompleteListener {
                                binding.message.text.clear()

                                binding.inpComment.visibility = View.GONE
                                binding.fotoReply.visibility = View.GONE
                                binding.inpComment.visibility = View.GONE
                                binding.btnSend.isEnabled = true
                                adapter.notifyDataSetChanged()
                            }
                    } else if (comment.isNotEmpty() && value) {
                        val storage = str.child(
                            "Forum/${intent.extras?.getString("idForum")}/Comment/$namaFile"
                        )
                        storage.putFile(pUri).addOnCompleteListener {
                            storage.downloadUrl.addOnCompleteListener { task ->
                                val data = hashMapOf(
                                    "idComment" to idComment,
                                    "namaOrtu" to namaOrtu,
                                    "fotoOrtu" to fotoOrtu,
                                    "isiComment" to comment,
                                    "fotoComment" to task.result.toString(),
                                    "tanggal" to formattedDate,
                                    "jam" to formattedTime,
                                    "repliedName" to repliedName,
                                )
                                Firebase.database.reference.child("Forum")
                                    .child(intent.extras?.getString("idForum").toString())
                                    .child("Comments")
                                    .child(idComment)
                                    .setValue(data)
                                    .addOnCompleteListener {
                                        binding.message.text.clear()

                                        binding.inpComment.visibility = View.GONE
                                        binding.fotoReply.visibility = View.GONE
                                        binding.inpComment.visibility = View.GONE
                                        binding.btnSend.isEnabled = true
                                        adapter.notifyDataSetChanged()
                                    }
                            }
                        }
                    } else {
                        Toast.makeText(this, "Isi Pesan Terlebih Dahulu", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    @RequiresApi(Build.VERSION_CODES.O)
    private fun sendComment() {
        val repliedIdTask = Firebase.database.reference.child("Forum")
            .child(intent.extras?.getString("idForum").toString())

        val namaOrtuTask = Firebase.firestore.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser!!.uid)

        val fotoOrtuTask = Firebase.firestore.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser!!.uid)

        repliedIdTask.get().addOnSuccessListener { rep ->
            namaOrtuTask.get().addOnSuccessListener { nama ->
                fotoOrtuTask.get().addOnSuccessListener { foto ->
                    val repliedName = rep.child("namaOrtu").value.toString()
                    val namaOrtu = nama.data?.get("namaLengkap").toString()
                    val fotoOrtu = foto.data?.get("fotoOrtu").toString()

                    val comment = binding.message.text.toString()
                    val idComment = getRandomString()

                    val currentTime = LocalTime.now()
                    val formatterTime = DateTimeFormatter.ofPattern("HH:mm")

                    val currentDate = LocalDate.now()
                    val formatterDate = DateTimeFormatter.ofPattern("dd MMMM yyyy")

                    Firebase.database.reference.child("Forum")
                        .child(intent.extras?.getString("idForum").toString())
                        .child("Comments")
                        .addListenerForSingleValueEvent(object : ValueEventListener {
                            override fun onDataChange(snapshot: DataSnapshot) {
                                if (snapshot.exists()) {
                                    val id = snapshot.childrenCount.toInt()

                                    if (comment.isNotEmpty() && !value) {
                                        val data = hashMapOf(
                                            "id" to id,
                                            "idComment" to idComment,
                                            "namaOrtu" to namaOrtu,
                                            "fotoOrtu" to fotoOrtu,
                                            "isiComment" to comment,
                                            "fotoComment" to null,
                                            "tanggal" to currentDate.format(formatterDate),
                                            "jam" to currentTime.format(formatterTime),
                                            "repliedName" to repliedName,
                                        )
                                        Firebase.database.reference.child("Forum")
                                            .child(intent.extras?.getString("idForum").toString())
                                            .child("Comments")
                                            .child(idComment)
                                            .setValue(data)
                                            .addOnCompleteListener {
                                                binding.message.text.clear()

                                                binding.inpComment.visibility = View.GONE
                                                binding.fotoReply.visibility = View.GONE
                                                binding.inpComment.visibility = View.GONE
                                                binding.btnSend.isEnabled = true
                                                adapter.notifyDataSetChanged()
                                            }
                                    } else if (comment.isNotEmpty() && value) {
                                        val storage = str.child(
                                            "Forum/${intent.extras?.getString("idForum")}/Comment/$namaFile"
                                        )
                                        storage.putFile(pUri).addOnCompleteListener {
                                            storage.downloadUrl.addOnCompleteListener { task ->
                                                val data = hashMapOf(
                                                    "id" to id,
                                                    "idComment" to idComment,
                                                    "namaOrtu" to namaOrtu,
                                                    "fotoOrtu" to fotoOrtu,
                                                    "isiComment" to comment,
                                                    "fotoComment" to task.result.toString(),
                                                    "tanggal" to currentDate.format(formatterDate),
                                                    "jam" to currentTime.format(formatterTime),
                                                    "repliedName" to repliedName,
                                                )
                                                Firebase.database.reference.child("Forum")
                                                    .child(
                                                        intent.extras?.getString("idForum")
                                                            .toString()
                                                    )
                                                    .child("Comments")
                                                    .child(idComment)
                                                    .setValue(data)
                                                    .addOnCompleteListener {
                                                        binding.message.text.clear()

                                                        binding.inpComment.visibility = View.GONE
                                                        binding.fotoReply.visibility = View.GONE
                                                        binding.inpComment.visibility = View.GONE
                                                        binding.btnSend.isEnabled = true
                                                        adapter.notifyDataSetChanged()
                                                    }
                                            }
                                        }
                                    } else {
                                        Toast.makeText(
                                            applicationContext,
                                            "Pesan Tidak Boleh Kosong!",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                } else {
                                    if (comment.isNotEmpty() && !value) {
                                        val data = hashMapOf(
                                            "id" to 0,
                                            "idComment" to idComment,
                                            "namaOrtu" to namaOrtu,
                                            "fotoOrtu" to fotoOrtu,
                                            "isiComment" to comment,
                                            "fotoComment" to null,
                                            "tanggal" to currentDate.format(formatterDate),
                                            "jam" to currentTime.format(formatterTime),
                                            "repliedName" to repliedName,
                                        )
                                        Firebase.database.reference.child("Forum")
                                            .child(intent.extras?.getString("idForum").toString())
                                            .child("Comments")
                                            .child(idComment)
                                            .setValue(data)
                                            .addOnCompleteListener {
                                                binding.message.text.clear()

                                                binding.inpComment.visibility = View.GONE
                                                binding.fotoReply.visibility = View.GONE
                                                binding.inpComment.visibility = View.GONE
                                                binding.btnSend.isEnabled = true
                                                adapter.notifyDataSetChanged()
                                            }
                                    } else if (comment.isNotEmpty() && value) {
                                        val storage = str.child(
                                            "Forum/${intent.extras?.getString("idForum")}/Comment/$namaFile"
                                        )
                                        storage.putFile(pUri).addOnCompleteListener {
                                            storage.downloadUrl.addOnCompleteListener { task ->
                                                val data = hashMapOf(
                                                    "id" to 0,
                                                    "idComment" to idComment,
                                                    "namaOrtu" to namaOrtu,
                                                    "fotoOrtu" to fotoOrtu,
                                                    "isiComment" to comment,
                                                    "fotoComment" to task.result.toString(),
                                                    "tanggal" to currentDate.format(formatterDate),
                                                    "jam" to currentTime.format(formatterTime),
                                                    "repliedName" to repliedName,
                                                )
                                                Firebase.database.reference.child("Forum")
                                                    .child(
                                                        intent.extras?.getString("idForum")
                                                            .toString()
                                                    )
                                                    .child("Comments")
                                                    .child(idComment)
                                                    .setValue(data)
                                                    .addOnCompleteListener {
                                                        binding.message.text.clear()

                                                        binding.inpComment.visibility = View.GONE
                                                        binding.fotoReply.visibility = View.GONE
                                                        binding.inpComment.visibility = View.GONE
                                                        binding.btnSend.isEnabled = true
                                                        adapter.notifyDataSetChanged()
                                                    }
                                            }
                                        }
                                    } else {
                                        Toast.makeText(
                                            applicationContext,
                                            "Pesan Tidak Boleh Kosong!",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                }
                            }

                            override fun onCancelled(error: DatabaseError) {
                                Log.e("DataAnak", "Error: ${error.message}")
                            }

                        })
                }
            }
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun onRealtimeDatabase() {
        dbRef.child("Forum")
            .child(intent.extras?.getString("idForum").toString())
            .child("Comments")
            .orderByChild("id")
            .addValueEventListener(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        data.clear()
                        for (postSnapshot in snapshot.children) {
                            val message = postSnapshot.getValue(Comment::class.java)
                            if (message != null) {
                                data.add(message)
                            }
                        }
                        adapter.notifyDataSetChanged()
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    Log.e("DataAnak", "Error: ${error.message}")
                }
            })
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun eventChangeListener() {
        db.collection("Forum")
            .document(intent.extras?.getString("idForum").toString())
            .collection("Comment")
            .addSnapshotListener { value, error ->
                if (error != null) {
                    Log.e("Error", error.message.toString())
                    return@addSnapshotListener
                }

                for (dc in value!!.documentChanges) {
                    if (dc.type == DocumentChange.Type.ADDED) {
                        data.add(dc.document.toObject(Comment::class.java))
                    }
                }
                adapter.notifyDataSetChanged()
            }
    }

    private val picker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                pUri = uri
                value = true

                namaFile = uri.let { DocumentFile.fromSingleUri(this, it)?.name }

                binding.fotoReply.visibility = View.VISIBLE
                binding.fotoReply.setImageURI(uri)
            }
        }

    //    Bikin Random String
    private fun getRandomString(): String {
        val allowedChars = ('A'..'Z') + ('a'..'z') + ('0'..'9')
        return (1..20)
            .map { allowedChars.random() }
            .joinToString("")
    }

    //    Untuk Menyembunyikan Keyboard
    private fun hideKeyboard() {
        hideKeyboard(currentFocus ?: View(this))
    }

    private fun Context.hideKeyboard(view: View) {
        val imm = getSystemService(Activity.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(view.windowToken, 0)
    }

    private fun theme() {
        if (intent.extras?.getString("jkAnak") != "Laki-Laki") {
            binding.garis.setTextColor(getColor(R.color.darkPink))
            binding.garis2.setBackgroundColor(getColor(R.color.darkPink))
            binding.garis3.setBackgroundColor(getColor(R.color.darkPink))
            binding.garis4.setBackgroundColor(getColor(R.color.darkPink))

            binding.back.setCardBackgroundColor(getColor(R.color.darkPink))
            binding.namaOrtu.setTextColor(getColor(R.color.darkPink))
            binding.jam.setTextColor(getColor(R.color.darkPink))
            binding.tanggal.setTextColor(getColor(R.color.darkPink))
            binding.isiPesan.setTextColor(getColor(R.color.darkPink))
            binding.comment.imageTintList = ColorStateList.valueOf(getColor(R.color.darkPink))
            binding.bookmark.imageTintList = ColorStateList.valueOf(getColor(R.color.darkPink))

            binding.inpComment.setBackgroundColor(getColor(R.color.bgCewe))
            binding.main.setBackgroundColor(getColor(R.color.bgCewe))
            binding.message.background =
                AppCompatResources.getDrawable(this, R.drawable.comment_inp_cewe)
            binding.message.setTextColor(getColor(R.color.darkPink))
            binding.message.setHintTextColor(getColor(R.color.darkPink))
            binding.tvIdOrtu.setTextColor(getColor(R.color.darkPink))
            binding.idOrtu.setTextColor(getColor(R.color.darkPink))
            binding.batal.setTextColor(getColor(R.color.darkPink))
            binding.btnPicture.imageTintList = ColorStateList.valueOf(getColor(R.color.darkPink))
            binding.btnSend.imageTintList = ColorStateList.valueOf(getColor(R.color.darkPink))
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}