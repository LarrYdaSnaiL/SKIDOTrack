package com.susaidsekuad.skidotrack.fragments

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isEmpty
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.firestore.DocumentChange
import com.google.firebase.firestore.firestore
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.activities.DetailOrtuActivity
import com.susaidsekuad.skidotrack.adapters.DataOrtuAdapter
import com.susaidsekuad.skidotrack.databinding.FragmentDataOrtuBinding
import com.susaidsekuad.skidotrack.datas.DataOrtu

class DataOrtuFragment : Fragment() {
    private lateinit var binding: FragmentDataOrtuBinding

    private var db = Firebase.firestore

    private lateinit var list: ArrayList<DataOrtu>
    private lateinit var adapter: DataOrtuAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentDataOrtuBinding.inflate(inflater, container, false)

        binding.recyclerView.layoutManager = LinearLayoutManager(context)
        binding.recyclerView.setHasFixedSize(true)
        list = ArrayList()
        adapter = DataOrtuAdapter(requireContext(), list)
        binding.recyclerView.adapter = adapter
        eventChangeListener()

        adapter.setOnCardClickCallback(object : DataOrtuAdapter.OnCardClickCallback {
            override fun onCardClicked(data: DataOrtu) {
                activity?.let {
                    val intent = Intent(context, DetailOrtuActivity::class.java)
                    intent.putExtra("docId", data.docId)
                    startActivity(intent)
                }
            }
        })

        return binding.root
    }

    private fun eventChangeListener() {
        db.collection("Users")
            .orderBy("namaLengkap")
            .addSnapshotListener { snapshots, e ->
                if (e != null) {
                    // Handle the error, possibly logging or showing a user-friendly message
                    return@addSnapshotListener
                }

                list.clear()
                for (dc in snapshots!!.documentChanges) {
                    if (dc.type == DocumentChange.Type.ADDED) {
                        val isUser = dc.document.getBoolean("isUser") ?: false
                        val isCheck = dc.document.getBoolean("isCheck") ?: false
                        if (isUser && isCheck) {
                            val ortu = dc.document.toObject(DataOrtu::class.java).apply {
                                docId = dc.document.id
                            }
                            list.add(ortu)
                        }
                    }
                }
                adapter.notifyDataSetChanged()
            }
    }
}