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
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.firestore
import com.google.firebase.storage.storage
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.adapters.CommentAdapter
import com.susaidsekuad.skidotrack.databinding.ActivityForumBinding
import com.susaidsekuad.skidotrack.datas.Comment
import java.time.LocalTime

class ForumActivity : AppCompatActivity() {
    private lateinit var binding: ActivityForumBinding

    private var db = Firebase.firestore
    private var str = Firebase.storage.reference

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
        eventChangeListener()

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

        Firebase.firestore.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser!!.uid)
            .collection("Bookmark")
            .document(intent.extras?.getString("idForum").toString())
            .get().addOnSuccessListener {
                if (intent.extras?.getString("idForum") == it.data?.get("id")?.toString()) {
                    binding.bookmark.setImageResource(R.drawable.forum_bookmark_on)
                } else {
                    binding.bookmark.setImageResource(R.drawable.forum_bookmark_off)
                }
            }

        binding.bookmark.setOnClickListener {
            Firebase.firestore.collection("Users")
                .document(FirebaseAuth.getInstance().currentUser!!.uid)
                .collection("Bookmark")
                .document(intent.extras?.getString("idForum").toString())
                .get().addOnSuccessListener {
                    if (intent.extras?.getString("idForum") == it.data?.get("id")?.toString()) {
                        Firebase.firestore.collection("Users")
                            .document(FirebaseAuth.getInstance().currentUser!!.uid)
                            .collection("Bookmark")
                            .document(intent.extras?.getString("idForum").toString())
                            .delete()
                            .addOnCompleteListener {
                                binding.bookmark.setImageResource(R.drawable.forum_bookmark_off)
                            }
                    } else {
                        Firebase.firestore.collection("Users")
                            .document(FirebaseAuth.getInstance().currentUser!!.uid)
                            .collection("Bookmark")
                            .document(intent.extras?.getString("idForum").toString())
                            .set("idForum" to intent.extras?.getString("idForum").toString())
                            .addOnCompleteListener {
                                binding.bookmark.setImageResource(R.drawable.forum_bookmark_on)
                            }
                    }
                }
        }

        val ref = Firebase.firestore.collection("Forum")
            .document(intent.extras?.getString("idForum").toString())
            .get()

        ref.addOnSuccessListener {
            Glide.with(this).load(it.data?.get("fotoOrtu").toString()).into(binding.fotoOrtu)
            binding.namaOrtu.text = it.data?.get("namaOrtu").toString()

            binding.jam.text = it.data?.get("jam").toString()
            binding.tanggal.text = it.data?.get("tanggal").toString()

            binding.isiPesan.text = it.data?.get("isiPesan").toString()
            Glide.with(this).load(it.data?.get("fotoPesan").toString()).into(binding.fotoPesan)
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

        val repliedIdTask = Firebase.firestore.collection("Forum")
            .document(intent.extras?.getString("idForum").toString())
            .collection("Comment")
            .document(id.toString())
            .get()

        val namaOrtuTask = Firebase.firestore.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser!!.uid)
            .get()

        val fotoOrtuTask = Firebase.firestore.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser!!.uid)
            .get()

        repliedIdTask.addOnSuccessListener { rep ->
            namaOrtuTask.addOnSuccessListener { nama ->
                fotoOrtuTask.addOnSuccessListener { foto ->
                    val repliedId = rep.data?.get("namaOrtu").toString()
                    val namaOrtu = nama.data?.get("namaLengkap").toString()
                    val fotoOrtu = foto.data?.get("fotoOrtu").toString()

                    val comment = binding.message.text.toString()
                    val idComment = getRandomString()

                    val currentTime = LocalTime.now()
                    val formatterTime = java.time.format.DateTimeFormatter.ofPattern("HH:mm")

                    val currentDate = java.time.LocalDate.now()
                    val formatterDate = java.time.format.DateTimeFormatter.ofPattern("dd MMMM yyyy")

                    if (comment.isNotEmpty() && !value) {
                        val data = hashMapOf(
                            "idComment" to idComment,
                            "namaOrtu" to namaOrtu,
                            "fotoOrtu" to fotoOrtu,
                            "isiComment" to comment,
                            "fotoComment" to null,
                            "tanggal" to currentDate.format(formatterDate),
                            "jam" to currentTime.format(formatterTime),
                            "repliedName" to repliedId,
                        )
                        Firebase.firestore.collection("Forum")
                            .document(intent.extras?.getString("idForum").toString())
                            .collection("Comment")
                            .document(idComment)
                            .set(data)
                            .addOnCompleteListener {
                                binding.inpComment.visibility = View.GONE
                                binding.message.text.clear()

                                adapter.notifyDataSetChanged()

                                hideKeyboard()
                                binding.fotoReply.visibility = View.GONE
                                binding.inpComment.visibility = View.GONE
                                binding.btnSend.isEnabled = true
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
                                    "tanggal" to currentDate.format(formatterDate),
                                    "jam" to currentTime.format(formatterTime),
                                    "repliedId" to repliedId,
                                )
                                Firebase.firestore.collection("Forum")
                                    .document(intent.extras?.getString("idForum").toString())
                                    .collection("Comment")
                                    .document(idComment)
                                    .set(data)
                                    .addOnCompleteListener {
                                        binding.inpComment.visibility = View.GONE
                                        binding.message.text.clear()

                                        adapter.notifyDataSetChanged()

                                        hideKeyboard()
                                        binding.fotoReply.visibility = View.GONE
                                        binding.inpComment.visibility = View.GONE
                                        binding.btnSend.isEnabled = true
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
        val repliedIdTask = Firebase.firestore.collection("Forum")
            .document(intent.extras?.getString("idForum").toString())
            .get()

        val namaOrtuTask = Firebase.firestore.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser!!.uid)
            .get()

        val fotoOrtuTask = Firebase.firestore.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser!!.uid)
            .get()

        repliedIdTask.addOnSuccessListener { rep ->
            namaOrtuTask.addOnSuccessListener { nama ->
                fotoOrtuTask.addOnSuccessListener { foto ->
                    val repliedId = rep.data?.get("namaOrtu").toString()
                    val namaOrtu = nama.data?.get("namaLengkap").toString()
                    val fotoOrtu = foto.data?.get("fotoOrtu").toString()

                    val comment = binding.message.text.toString()
                    val idComment = getRandomString()

                    val currentTime = LocalTime.now()
                    val formatterTime = java.time.format.DateTimeFormatter.ofPattern("HH:mm")

                    val currentDate = java.time.LocalDate.now()
                    val formatterDate = java.time.format.DateTimeFormatter.ofPattern("dd MMMM yyyy")

                    if (comment.isNotEmpty() && !value) {
                        val data = hashMapOf(
                            "idComment" to idComment,
                            "namaOrtu" to namaOrtu,
                            "fotoOrtu" to fotoOrtu,
                            "isiComment" to comment,
                            "fotoComment" to null,
                            "tanggal" to currentDate.format(formatterDate),
                            "jam" to currentTime.format(formatterTime),
                            "repliedName" to repliedId,
                        )
                        Firebase.firestore.collection("Forum")
                            .document(intent.extras?.getString("idForum").toString())
                            .collection("Comment")
                            .document(idComment)
                            .set(data)
                            .addOnCompleteListener {
                                binding.inpComment.visibility = View.GONE
                                binding.message.text.clear()

                                adapter.notifyDataSetChanged()

                                hideKeyboard()
                                binding.fotoReply.visibility = View.GONE
                                binding.inpComment.visibility = View.GONE
                                binding.btnSend.isEnabled = true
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
                                    "tanggal" to currentDate.format(formatterDate),
                                    "jam" to currentTime.format(formatterTime),
                                    "repliedId" to repliedId,
                                )
                                Firebase.firestore.collection("Forum")
                                    .document(intent.extras?.getString("idForum").toString())
                                    .collection("Comment")
                                    .document(idComment)
                                    .set(data)
                                    .addOnCompleteListener {
                                        binding.inpComment.visibility = View.GONE
                                        binding.message.text.clear()

                                        adapter.notifyDataSetChanged()

                                        hideKeyboard()
                                        binding.fotoReply.visibility = View.GONE
                                        binding.inpComment.visibility = View.GONE
                                        binding.btnSend.isEnabled = true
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
        //        Do Nothing
    }
}