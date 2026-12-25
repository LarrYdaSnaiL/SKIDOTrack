package com.skidotrack.skidotrack.fragments

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.skidotrack.skidotrack.activities.DetailOrtuActivity
import com.skidotrack.skidotrack.adapters.DataOrtuAdapter
import com.skidotrack.skidotrack.databinding.FragmentDataOrtuBinding
import com.skidotrack.skidotrack.datas.DataOrtu
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.toDataOrtu
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.AppThemeMode
import kotlinx.coroutines.launch
import java.util.Locale

class DataOrtuFragment : Fragment() {
    private lateinit var binding: FragmentDataOrtuBinding

    private lateinit var list: ArrayList<DataOrtu>
    private lateinit var adapter: DataOrtuAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentDataOrtuBinding.inflate(inflater, container, false)
        Locale.setDefault(Locale.US)
        binding.recyclerView.layoutManager = LinearLayoutManager(context)
        binding.recyclerView.setHasFixedSize(true)
        list = ArrayList()
        adapter = DataOrtuAdapter(requireContext(), list)
        binding.recyclerView.adapter = adapter
        loadParents()

        adapter.setOnCardClickCallback(object : DataOrtuAdapter.OnCardClickCallback {
            override fun onCardClicked(data: DataOrtu) {
                activity?.let { act ->
                    val intent = Intent(act, DetailOrtuActivity::class.java)
                    intent.putExtra("parentId", data.id)
                    intent.putExtra("parentName", data.namaLengkap)
                    AppTheme.putThemeExtra(intent, AppThemeMode.NEUTRAL)
                    startActivity(intent)
                }
            }
        })

        return binding.root
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun loadParents() {
        binding.progressBar.visibility = View.VISIBLE
        binding.emptyState.visibility = View.GONE
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val parents = ApiClient.getService(requireContext()).listParents().parents
                list.clear()
                list.addAll(parents.map { it.toDataOrtu() })
                adapter.notifyDataSetChanged()
                binding.emptyState.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
            } catch (e: Exception) {
                Log.e("DataOrtuFragment", "Failed to load parents", e)
                Toast.makeText(
                    context,
                    ApiClient.extractErrorMessage(e, "Gagal memuat data orang tua"),
                    Toast.LENGTH_SHORT
                ).show()
            } finally {
                binding.progressBar.visibility = View.GONE
            }
        }
    }
}
