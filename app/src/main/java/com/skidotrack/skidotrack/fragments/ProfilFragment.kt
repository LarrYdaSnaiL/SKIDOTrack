package com.skidotrack.skidotrack.fragments

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.firestore
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.activities.DataAnakActivity
import com.skidotrack.skidotrack.activities.HomeActivity
import com.skidotrack.skidotrack.activities.MainActivity
import com.skidotrack.skidotrack.activities.PengaturanAkunActivity
import com.skidotrack.skidotrack.activities.PrivacyPolicyActivity
import com.skidotrack.skidotrack.adapters.ProfilAnakAdapter
import com.skidotrack.skidotrack.databinding.FragmentProfilBinding
import com.skidotrack.skidotrack.datas.ProfilAnak

class ProfilFragment : Fragment() {
    private lateinit var binding: FragmentProfilBinding

    private var db = Firebase.firestore
    private lateinit var listProfilAnak: ArrayList<ProfilAnak>
    private lateinit var adapter: ProfilAnakAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProfilBinding.inflate(inflater, container, false)
        theme()

        Firebase.firestore.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser!!.uid)
            .get()
            .addOnSuccessListener {
                if (!it.getBoolean("isUser").toString().toBoolean()) {
                    binding.recyclerView.visibility = View.GONE
                    binding.tvAnak.visibility = View.GONE
                }
            }

        binding.recyclerView.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerView.setHasFixedSize(true)
        listProfilAnak = ArrayList()
        adapter = ProfilAnakAdapter(
            requireContext(),
            listProfilAnak,
            requireActivity().intent.extras?.getString("jkAnak").toString(),
            requireActivity().intent.extras?.getString("namaAnak").toString()
        )
        binding.recyclerView.adapter = adapter
        eventChangeListener()

        adapter.setOnItemClickCallback(object : ProfilAnakAdapter.OnItemClickCallback {
            override fun onItemClicked(data: ProfilAnak) {
                activity?.let {
                    val intent = Intent(it, HomeActivity::class.java)
                    intent.putExtra("namaAnak", data.namaLengkap)
                    intent.putExtra("jkAnak", data.jenisKelamin)
                    startActivity(intent)
                }
            }
        })

        binding.tvAnak.setOnClickListener {
            activity?.let {
                val intent = Intent(it, DataAnakActivity::class.java)
                intent.removeExtra("namaAnak")
                intent.removeExtra("jkAnak")
                startActivity(intent)
            }
        }

        binding.pengaturanAkun.setOnClickListener {
            activity?.let {
                val intent = Intent(it, PengaturanAkunActivity::class.java)
                intent.putExtra(
                    "jkAnak",
                    requireActivity().intent.extras?.getString("jkAnak").toString()
                )
                startActivity(intent)
            }
        }

        binding.privacyPolicy.setOnClickListener {
            activity?.let {
                val intent = Intent(it, PrivacyPolicyActivity::class.java)
                intent.putExtra(
                    "jkAnak",
                    requireActivity().intent.extras?.getString("jkAnak").toString()
                )
            }
        }

        binding.bantuan.setOnClickListener {
            activity?.let {
                val intent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:")
                    putExtra(Intent.EXTRA_EMAIL, arrayOf("skidotrack@gmail.com"))
                    putExtra(Intent.EXTRA_SUBJECT, "Bantuan Aplikasi SKiDOTrack")
                }
                startActivity(intent)
            }
        }

        binding.keluar.setOnClickListener {
            activity?.let {
                FirebaseAuth.getInstance().signOut()
                val intent = Intent(it, MainActivity::class.java)
                intent.extras?.clear()
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
                it.finish()
            }
        }

        binding.privacy.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.termsfeed.com/live/45031875-414e-4234-9f6b-7dec9b679c1a")
            )
            startActivity(intent)
        }
        return binding.root
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun eventChangeListener() {
        db.collection("Users")
            .document(FirebaseAuth.getInstance().currentUser!!.uid)
            .collection("DataAnak")
            .addSnapshotListener { value, error ->
                if (error != null) {
                    Log.e("Error", error.message.toString())
                    return@addSnapshotListener
                }

                for (dc in value!!.documentChanges) {
                    if (dc.type == DocumentChange.Type.ADDED) {
                        listProfilAnak.add(dc.document.toObject(ProfilAnak::class.java))
                    }
                }

                val currentIndex = listProfilAnak.indexOfFirst {
                    it.namaLengkap == requireActivity().intent.extras?.getString("namaAnak")
                }

                if (currentIndex != -1) {
                    val currentAnak = listProfilAnak.removeAt(currentIndex)
                    listProfilAnak.add(0, currentAnak)
                }
                adapter.notifyDataSetChanged()
            }
    }

    private fun theme() {
        if (requireActivity().intent.extras?.getString("jkAnak").toString() != "Laki-Laki") {
            binding.tvAnak.setBackgroundResource(R.drawable.profil_tv_cewe)
            binding.pengaturanAkun.setBackgroundResource(R.drawable.profil_tv_cewe)
            binding.bantuan.setBackgroundResource(R.drawable.profil_tv_cewe)
            binding.keluar.setBackgroundResource(R.drawable.profil_tv_cewe)
        }
    }
}