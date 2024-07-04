package com.susaidsekuad.skidotrack.fragments

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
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
                    intent.putExtra("jk", data.jenisKelamin)
                    startActivity(intent)
                }
            }
        })

        return binding.root
    }

    private fun eventChangeListener() {
        db.collection("Users").addSnapshotListener { value, error ->
            if (error != null) {
                return@addSnapshotListener
            }
            for (dc in value!!.documentChanges) {
                if (dc.type == DocumentChange.Type.ADDED) {
                    if (dc.document["isUser"] == true && dc.document["isCheck"] == true) {
                        val ortu = dc.document.toObject(DataOrtu::class.java)
                        ortu.docId = dc.document.id
                        list.add(ortu)
                    }
                }
            }
            adapter.notifyDataSetChanged()
        }
    }
}