package com.skidotrack.skidotrack.fragments

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.skidotrack.skidotrack.activities.DataAnakActivity
import com.skidotrack.skidotrack.activities.MainActivity
import com.skidotrack.skidotrack.activities.PengaturanAkunActivity
import com.skidotrack.skidotrack.adapters.ProfilAnakAdapter
import com.skidotrack.skidotrack.databinding.FragmentProfilBinding
import com.skidotrack.skidotrack.datas.ProfilAnak
import com.skidotrack.skidotrack.network.ApiClient
import com.skidotrack.skidotrack.network.SessionManager
import com.skidotrack.skidotrack.network.toProfilAnak
import com.skidotrack.skidotrack.ui.AppNavigator
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette
import kotlinx.coroutines.launch

class ProfilFragment : Fragment() {
    private lateinit var binding: FragmentProfilBinding
    private lateinit var palette: ThemePalette

    private lateinit var listProfilAnak: ArrayList<ProfilAnak>
    private lateinit var adapter: ProfilAnakAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProfilBinding.inflate(inflater, container, false)
        palette = AppTheme.resolve(requireActivity().intent)
        applyTheme()

        val session = SessionManager(requireContext())
        if (!session.isUser()) {
            binding.sectionAnak.visibility = View.GONE
        }

        binding.recyclerView.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        listProfilAnak = ArrayList()
        adapter = ProfilAnakAdapter(
            requireContext(),
            listProfilAnak,
            requireActivity().intent.extras?.getString("namaAnak").toString()
        )
        binding.recyclerView.adapter = adapter

        if (session.isUser()) {
            loadChildren()
        }

        adapter.setOnItemClickCallback(object : ProfilAnakAdapter.OnItemClickCallback {
            override fun onItemClicked(data: ProfilAnak) {
                activity?.let { act ->
                    session.saveSelectedChildId(data.id)
                    val intent = AppNavigator.childHomeIntent(
                        context = act,
                        childId = data.id,
                        namaAnak = data.namaLengkap,
                        jkAnak = data.jenisKelamin,
                    )
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                    startActivity(intent)
                    act.finish()
                }
            }
        })

        binding.tvAnak.setOnClickListener {
            activity?.let { act ->
                val intent = Intent(act, DataAnakActivity::class.java)
                intent.putExtra(DataAnakActivity.EXTRA_FROM_HOME, true)
                startActivity(intent)
            }
        }

        binding.pengaturanAkun.setOnClickListener {
            activity?.let { act ->
                val intent = Intent(act, PengaturanAkunActivity::class.java)
                AppTheme.putThemeExtra(intent, palette.mode)
                intent.putExtra("jkAnak", act.intent.getStringExtra("jkAnak"))
                startActivity(intent)
            }
        }

        binding.bantuan.setOnClickListener {
            activity?.let { act ->
                val intent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:")
                    putExtra(Intent.EXTRA_EMAIL, arrayOf("skidotrack@gmail.com"))
                    putExtra(Intent.EXTRA_SUBJECT, "Bantuan Aplikasi SKiDOTrack")
                }
                runCatching { act.startActivity(intent) }.onFailure {
                    Toast.makeText(
                        act,
                        "Tidak ada aplikasi email. Hubungi kami di skidotrack@gmail.com",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }

        binding.keluar.setOnClickListener {
            activity?.let { act ->
                AppTheme.confirmDialog(
                    context = act,
                    title = "Keluar dari Akun?",
                    message = "Apakah Bunda yakin ingin keluar dari akun ini?",
                    positiveLabel = "Keluar"
                ) {
                    session.clear()
                    val intent = Intent(act, MainActivity::class.java)
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
                    startActivity(intent)
                    act.finish()
                }
            }
        }

        binding.privacy.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.termsfeed.com/live/45031875-414e-4234-9f6b-7dec9b679c1a")
            )
            runCatching { startActivity(intent) }
        }
        return binding.root
    }

    override fun onResume() {
        super.onResume()
        if (SessionManager(requireContext()).isUser()) {
            loadChildren()
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun loadChildren() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val children = ApiClient.getService(requireContext()).listChildren().children
                listProfilAnak.clear()
                listProfilAnak.addAll(children.map { it.toProfilAnak() })

                val activeChildId = requireActivity().intent.getStringExtra("childId")
                val activeName = requireActivity().intent.getStringExtra("namaAnak")
                val currentIndex = listProfilAnak.indexOfFirst {
                    (!activeChildId.isNullOrBlank() && it.id == activeChildId) ||
                        it.namaLengkap == activeName
                }

                if (currentIndex > 0) {
                    val currentAnak = listProfilAnak.removeAt(currentIndex)
                    listProfilAnak.add(0, currentAnak)
                }
                adapter.notifyDataSetChanged()
            } catch (e: Exception) {
                Log.e("ProfilFragment", "Failed to load children", e)
                Toast.makeText(
                    requireContext(),
                    ApiClient.extractErrorMessage(e, "Gagal memuat profil anak"),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun applyTheme() {
        val ctx = requireContext()
        val dark = palette.darkColor(ctx)
        val hint = palette.darkHintColor(ctx)
        val primary = palette.primaryColor(ctx)
        val border = palette.borderColor(ctx)
        val iconTint = palette.colorStateList(ctx, palette.primary)

        binding.tvSectionAnak.setTextColor(dark)
        binding.tvSectionMenu.setTextColor(dark)
        binding.tvAnak.background = AppTheme.roundedFill(ctx, palette.softSurface, 10f)
        binding.tvAnak.setTextColor(dark)

        binding.cardMenu.strokeColor = border
        binding.div1.setBackgroundColor(border)
        binding.div2.setBackgroundColor(border)

        listOf(binding.icPengaturan, binding.icBantuan, binding.icPrivacy).forEach { ic ->
            ic.background = AppTheme.roundedFill(ctx, palette.softSurface, 12f)
            ic.imageTintList = iconTint
        }
        listOf(binding.tvPengaturanTitle, binding.tvBantuanTitle, binding.tvPrivacyTitle).forEach {
            it.setTextColor(dark)
        }
        listOf(binding.tvPengaturanSub, binding.tvBantuanSub, binding.tvPrivacySub).forEach {
            it.setTextColor(hint)
        }
        listOf(binding.chev1, binding.chev2, binding.chev3).forEach {
            it.setTextColor(primary)
        }
    }
}
