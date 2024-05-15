package com.susaidsekuad.skidotrack.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.content.res.AppCompatResources
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.components.YAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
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

        binding.fab.setOnClickListener {

        }
        val entries = ArrayList<Entry>()

        entries.add(Entry(0f, 0f))
        entries.add(Entry(1f, 0f))
        entries.add(Entry(2f, 2f))
        entries.add(Entry(3f, 1f))
        entries.add(Entry(4f, 3f))
        entries.add(Entry(6f, -2f))

        val dataset = LineDataSet(entries, "Berat Badan")
        dataset.color = requireContext().getColor(R.color.darkBlue)
        dataset.valueTextColor = requireContext().getColor(R.color.lightBlue)

        val lineData = LineData(dataset)
        lineData.setValueTextColor(requireContext().getColor(R.color.darkBlue))
        lineData.setValueTextSize(12f)
        lineData.setDrawValues(false)
        lineData.setValueTextColor(requireContext().getColor(R.color.darkBlue))

        binding.chartTMU.isDoubleTapToZoomEnabled = false
        binding.chartTMU.description.isEnabled = false
        binding.chartTMU.xAxis.isEnabled = false

        binding.chartTMU.data = lineData
        binding.chartTMU.xAxis.position = XAxis.XAxisPosition.BOTTOM
        binding.chartTMU.axisRight.isEnabled = false
        binding.chartTMU.setTouchEnabled(true)
        binding.chartTMU.setPinchZoom(true)

        val yAxis: YAxis = binding.chartTMU.axisLeft
        yAxis.textColor = requireContext().getColor(R.color.darkBlue)
        yAxis.gridColor = requireContext().getColor(R.color.white)
        yAxis.axisLineColor = requireContext().getColor(R.color.darkBlue)
        yAxis.axisLineWidth = 1f
        yAxis.axisMinimum = -3f
        yAxis.axisMaximum = 3f

        binding.chartTMU.invalidate()

        return binding.root
    }

    private fun theme() {
        if (requireActivity().intent.extras?.getString("jkAnak").toString() != "Laki-Laki") {
            binding.main.background =
                AppCompatResources.getDrawable(requireContext(), R.color.bgCewe)

            binding.fab.backgroundTintList =
                AppCompatResources.getColorStateList(requireContext(), R.color.lightPink)

            binding.histori.backgroundTintList =
                AppCompatResources.getColorStateList(requireContext(), R.color.lightPink)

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
            binding.statusBBMT.setBackgroundResource(R.drawable.grafik_tv_cewe)
            binding.statusIMTMU.setBackgroundResource(R.drawable.grafik_tv_cewe)

            binding.infoTMU.imageTintList =
                AppCompatResources.getColorStateList(requireContext(), R.color.lightPink)
            binding.infoBBMU.imageTintList =
                AppCompatResources.getColorStateList(requireContext(), R.color.lightPink)
            binding.infoBBMT.imageTintList =
                AppCompatResources.getColorStateList(requireContext(), R.color.lightPink)
            binding.infoIMTMU.imageTintList =
                AppCompatResources.getColorStateList(requireContext(), R.color.lightPink)
        }
    }
}