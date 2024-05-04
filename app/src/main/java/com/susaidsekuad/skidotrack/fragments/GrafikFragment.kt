package com.susaidsekuad.skidotrack.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.susaidsekuad.skidotrack.R
import com.susaidsekuad.skidotrack.databinding.FragmentGrafikBinding

class GrafikFragment : Fragment() {
    private lateinit var binding: FragmentGrafikBinding
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentGrafikBinding.inflate(inflater, container, false)

        return binding.root
    }
}