package com.skidotrack.skidotrack.fragments

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.activities.AsiActivity
import com.skidotrack.skidotrack.activities.HubActivity
import com.skidotrack.skidotrack.activities.MpasiActivity
import com.skidotrack.skidotrack.activities.StuntingActivity
import com.skidotrack.skidotrack.databinding.FragmentEduBinding

class EduFragment : Fragment() {
    private lateinit var binding: FragmentEduBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentEduBinding.inflate(inflater, container, false)
        theme()
        binding.cardStunting.setOnClickListener {
            activity?.let {
                val intent = Intent(it, StuntingActivity::class.java)
                intent.putExtra("jkAnak", requireActivity().intent.extras?.getString("jkAnak"))
                it.startActivity(intent)
            }
        }

        binding.cardASI.setOnClickListener {
            activity?.let {
                val intent = Intent(it, AsiActivity::class.java)
                intent.putExtra("jkAnak", requireActivity().intent.extras?.getString("jkAnak"))
                it.startActivity(intent)
            }
        }

        binding.cardIP.setOnClickListener {
            activity?.let {
                val intent = Intent(it, MpasiActivity::class.java)
                intent.putExtra("jkAnak", requireActivity().intent.extras?.getString("jkAnak"))
                it.startActivity(intent)
            }
        }

        binding.cardHUB.setOnClickListener {
            //   Toast.makeText(context, "Sedang Dalam Pengerjaan 😊", Toast.LENGTH_SHORT).show()
            activity?.let {
                val intent = Intent(it, HubActivity::class.java)
                intent.putExtra("jkAnak", requireActivity().intent.extras?.getString("jkAnak").toString())
                it.startActivity(intent)
            }
        }
        return binding.root
    }

    private fun theme() {
        if (requireActivity().intent.extras?.getString("jkAnak").toString() != "Laki-Laki") {
            binding.cardStunting.setCardBackgroundColor(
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