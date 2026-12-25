package com.skidotrack.skidotrack.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.skidotrack.skidotrack.activities.AsiActivity
import com.skidotrack.skidotrack.activities.HubActivity
import com.skidotrack.skidotrack.activities.MpasiActivity
import com.skidotrack.skidotrack.activities.StuntingActivity
import com.skidotrack.skidotrack.databinding.FragmentEduBinding
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette

class EduFragment : Fragment() {
    private lateinit var binding: FragmentEduBinding
    private lateinit var palette: ThemePalette

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        binding = FragmentEduBinding.inflate(inflater, container, false)
        palette = AppTheme.resolve(requireActivity().intent)
        applyTheme()

        binding.cardStunting.setOnClickListener { openEdu(StuntingActivity::class.java) }
        binding.cardASI.setOnClickListener { openEdu(AsiActivity::class.java) }
        binding.cardIP.setOnClickListener { openEdu(MpasiActivity::class.java) }
        binding.cardHUB.setOnClickListener { openEdu(HubActivity::class.java) }
        return binding.root
    }

    private fun openEdu(target: Class<*>) {
        val host = activity ?: return
        val intent = Intent(host, target).apply {
            AppTheme.putThemeExtra(this, palette.mode)
            host.intent.getStringExtra("jkAnak")?.let { putExtra("jkAnak", it) }
        }
        host.startActivity(intent)
    }

    private fun applyTheme() {
        val ctx = requireContext()
        val dark = palette.darkColor(ctx)
        val hint = palette.darkHintColor(ctx)
        val primary = palette.primaryColor(ctx)
        val border = palette.borderColor(ctx)
        val soft = palette.softSurfaceColor(ctx)

        binding.tvEduTitle.setTextColor(dark)
        binding.tvEduSub.setTextColor(hint)

        listOf(binding.cardStunting, binding.cardASI, binding.cardIP, binding.cardHUB).forEach {
            it.strokeColor = border
        }
        listOf(binding.imgStunting, binding.imgASI, binding.imgIP, binding.imgHUB).forEach {
            it.setBackgroundColor(soft)
        }
        listOf(binding.titleStunting, binding.titleASI, binding.titleIP, binding.titleHUB).forEach {
            it.setTextColor(dark)
        }
        listOf(binding.descStunting, binding.descASI, binding.descIP, binding.descHUB).forEach {
            it.setTextColor(hint)
        }
        listOf(binding.chevStunting, binding.chevASI, binding.chevIP, binding.chevHUB).forEach {
            it.setTextColor(primary)
        }
    }
}
