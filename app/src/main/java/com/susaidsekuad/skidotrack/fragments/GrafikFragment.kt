package com.susaidsekuad.skidotrack.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.content.res.AppCompatResources
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.databinding.FragmentGrafikBinding

class GrafikFragment : Fragment() {
    private lateinit var binding: FragmentGrafikBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentGrafikBinding.inflate(inflater, container, false)
        theme()
        
        return binding.root
    }

    private fun theme() {
        if (requireActivity().intent.extras?.getString("jkAnak").toString() != "Laki-Laki") {
            binding.main.background =
                AppCompatResources.getDrawable(requireContext(), R.color.bgCewe)

            binding.llTMU.setBackgroundResource(R.drawable.grafik_bg_cewe)
            binding.llBBMU.setBackgroundResource(R.drawable.grafik_bg_cewe)
            binding.llBBMT.setBackgroundResource(R.drawable.grafik_bg_cewe)
            binding.llIMTMU.setBackgroundResource(R.drawable.grafik_bg_cewe)

            binding.tvTMU.setBackgroundResource(R.drawable.grafik_tv_cewe)
            binding.tvBBMU.setBackgroundResource(R.drawable.grafik_tv_cewe)
            binding.tvBBMT.setBackgroundResource(R.drawable.grafik_tv_cewe)
            binding.tvIMTMU.setBackgroundResource(R.drawable.grafik_tv_cewe)

            binding.statusTMU.setBackgroundResource(R.drawable.grafik_tv_cewe)
            binding.statusBBMU.setBackgroundResource(R.drawable.grafik_tv_cewe)
            binding.statusBBMU.setBackgroundResource(R.drawable.grafik_tv_cewe)
            binding.statusIMTMU.setBackgroundResource(R.drawable.grafik_tv_cewe)
        }
    }
}