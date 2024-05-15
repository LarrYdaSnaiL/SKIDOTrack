package com.susaidsekuad.skidotrack.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.databinding.FragmentEduBinding

class EduFragment : Fragment() {
    private lateinit var binding: FragmentEduBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentEduBinding.inflate(inflater, container, false)
        theme()
        return binding.root
    }

    private fun theme() {
        if (requireActivity().intent.extras?.getString("jkAnak").toString() != "Laki-Laki") {
            binding.cardMalnutrisi.setCardBackgroundColor(
                ContextCompat.getColor(
                    requireContext(),
                    R.color.pink
                )
            )
            binding.cardASI.setCardBackgroundColor(
                ContextCompat.getColor(
                    requireContext(),
                    R.color.pink
                )
            )
            binding.cardIP.setCardBackgroundColor(
                ContextCompat.getColor(
                    requireContext(),
                    R.color.pink
                )
            )
            binding.cardHUB.setCardBackgroundColor(
                ContextCompat.getColor(
                    requireContext(),
                    R.color.pink
                )
            )
        }
    }
}