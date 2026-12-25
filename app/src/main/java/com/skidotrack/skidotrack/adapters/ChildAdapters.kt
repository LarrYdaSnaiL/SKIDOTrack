package com.skidotrack.skidotrack.adapters

import android.content.Context
import android.os.Build
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.core.widget.TextViewCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.datas.DataAnak
import com.skidotrack.skidotrack.datas.DataOrtu
import com.skidotrack.skidotrack.datas.Histori
import com.skidotrack.skidotrack.datas.ProfilAnak
import com.skidotrack.skidotrack.functions.calculateAge
import com.skidotrack.skidotrack.functions.calculateAge24
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ChartUtils

class DataAnakAdapter(
    private val context: Context,
    private val dataAnakList: ArrayList<DataAnak>,
    private val showDelete: Boolean = true,
) : RecyclerView.Adapter<DataAnakAdapter.ViewHolder>() {

    private var onItemClickCallback: OnItemClickCallback? = null
    private lateinit var onCardClickCallback: OnCardClickCallback

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.list_anak, parent, false))

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val anak = dataAnakList[position]
        val palette = AppTheme.palette(AppTheme.fromChildGender(anak.jenisKelamin))
        val tanggalLahir = anak.tanggalLahir.orEmpty()
        val arrayUmur = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) {
            calculateAge24(tanggalLahir, context)
        } else {
            calculateAge(tanggalLahir)
        }

        holder.namaLengkap.text = anak.namaLengkap
        holder.namaLengkap.setTextColor(palette.darkColor(context))
        holder.umur.text = AppTheme.formatFriendlyAge(arrayUmur[0], arrayUmur[1], arrayUmur[2])
        holder.umur.setTextColor(palette.darkHintColor(context))
        holder.jenisKelamin.text = anak.jenisKelamin
        holder.jenisKelamin.background = AppTheme.roundedFill(context, palette.softSurface, 10f)
        holder.jenisKelamin.setTextColor(palette.darkColor(context))
        holder.chevron.setTextColor(palette.primaryColor(context))
        holder.card.strokeColor = palette.borderColor(context)

        AppTheme.loadAvatar(holder.fotoAnak, anak.fotoAnak, palette, paddingDp = 12f)

        holder.hapus.visibility = if (showDelete) View.VISIBLE else View.GONE
        holder.hapus.background = AppTheme.roundedFill(context, R.color.redSoftBg, 10f)

        holder.hapus.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                onItemClickCallback?.onItemClicked(dataAnakList[pos])
            }
        }
        holder.click.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                onCardClickCallback.onCardClicked(dataAnakList[pos])
            }
        }
    }

    override fun getItemCount(): Int = dataAnakList.size

    fun setOnClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    fun setOnCardClickCallback(onCardClickCallback: OnCardClickCallback) {
        this.onCardClickCallback = onCardClickCallback
    }

    interface OnItemClickCallback {
        fun onItemClicked(data: DataAnak)
    }

    interface OnCardClickCallback {
        fun onCardClicked(data: DataAnak)
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val card: MaterialCardView = itemView.findViewById(R.id.card)
        val click: LinearLayout = itemView.findViewById(R.id.clickMe)
        val namaLengkap: TextView = itemView.findViewById(R.id.namaLengkap)
        val fotoAnak: ImageView = itemView.findViewById(R.id.fotoAnak)
        val umur: TextView = itemView.findViewById(R.id.umur)
        val jenisKelamin: TextView = itemView.findViewById(R.id.jenisKelamin)
        val chevron: TextView = itemView.findViewById(R.id.tvChevron)
        val hapus: ImageView = itemView.findViewById(R.id.hapus)
    }
}

class DataOrtuAdapter(
    private val context: Context,
    private val list: ArrayList<DataOrtu>,
) : RecyclerView.Adapter<DataOrtuAdapter.ViewHolder>() {

    private lateinit var onCardClickCallback: OnCardClickCallback

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.list_ortu, parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val ortu = list[position]
        val palette = AppTheme.NEUTRAL_PALETTE
        holder.namaLengkap.text = ortu.namaLengkap
        holder.jenisKelamin.text = ortu.jenisKelamin.orEmpty()
        holder.totalAnak.text = "${ortu.totalAnak} Anak"
        holder.totalAnak.background = AppTheme.roundedFill(context, palette.softSurface, 10f)
        AppTheme.loadAvatar(holder.foto, ortu.fotoOrtu, palette, paddingDp = 12f)

        holder.click.setOnClickListener {
            val pos = holder.bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                onCardClickCallback.onCardClicked(list[pos])
            }
        }
    }

    override fun getItemCount(): Int = list.size

    fun setOnCardClickCallback(onCardClickCallback: OnCardClickCallback) {
        this.onCardClickCallback = onCardClickCallback
    }

    interface OnCardClickCallback {
        fun onCardClicked(data: DataOrtu)
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val card: MaterialCardView = itemView.findViewById(R.id.card)
        val click: LinearLayout = itemView.findViewById(R.id.clickMe)
        val namaLengkap: TextView = itemView.findViewById(R.id.namaLengkap)
        val foto: ImageView = itemView.findViewById(R.id.foto)
        val jenisKelamin: TextView = itemView.findViewById(R.id.jenisKelamin)
        val totalAnak: TextView = itemView.findViewById(R.id.totalAnak)
    }
}

class ProfilAnakAdapter(
    private val context: Context,
    private val list: ArrayList<ProfilAnak>,
    private val currentAnak: String,
) : RecyclerView.Adapter<ProfilAnakAdapter.ViewHolder>() {

    private lateinit var onItemClickCallback: OnItemClickCallback

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.list_profil, parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val profilAnak = list[position]
        val palette = AppTheme.palette(AppTheme.fromChildGender(profilAnak.jenisKelamin))
        val isCurrent = profilAnak.namaLengkap == currentAnak

        AppTheme.loadAvatar(holder.fotoAnak, profilAnak.fotoAnak, palette, paddingDp = 12f)
        holder.namaLengkap.text = profilAnak.namaLengkap
        holder.namaLengkap.setTextColor(palette.darkColor(context))
        holder.jenisKelamin.text = profilAnak.jenisKelamin

        if (isCurrent) {
            holder.card.strokeColor = palette.primaryColor(context)
            holder.card.setCardBackgroundColor(palette.softSurfaceColor(context))
            holder.badgeAktif.text = "Aktif"
            holder.badgeAktif.background = AppTheme.roundedFill(context, palette.primary, 10f)
            holder.badgeAktif.setTextColor(context.getColor(R.color.white))
            holder.card.setOnClickListener(null)
        } else {
            holder.card.strokeColor = palette.borderColor(context)
            holder.card.setCardBackgroundColor(context.getColor(R.color.white))
            holder.badgeAktif.text = "Buka"
            holder.badgeAktif.background = AppTheme.roundedFill(context, palette.softSurface, 10f)
            holder.badgeAktif.setTextColor(palette.darkColor(context))
            holder.card.setOnClickListener {
                val pos = holder.bindingAdapterPosition
                if (pos != RecyclerView.NO_POSITION) {
                    onItemClickCallback.onItemClicked(list[pos])
                }
            }
        }
    }

    override fun getItemCount(): Int = list.size

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    interface OnItemClickCallback {
        fun onItemClicked(data: ProfilAnak)
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val card: MaterialCardView = itemView.findViewById(R.id.card)
        val namaLengkap: TextView = itemView.findViewById(R.id.namaAnak)
        val fotoAnak: ImageView = itemView.findViewById(R.id.fotoAnak)
        val jenisKelamin: TextView = itemView.findViewById(R.id.jenisKelamin)
        val badgeAktif: TextView = itemView.findViewById(R.id.badgeAktif)
    }
}

class HistoriAdapter(
    private val context: Context,
    private val historiList: ArrayList<Histori>,
    private val jkAnak: String,
) : RecyclerView.Adapter<HistoriAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.list_histori, parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val histori = historiList[position]
        val palette = AppTheme.palette(AppTheme.fromChildGender(jkAnak))
        val darkColor = palette.darkColor(context)
        val primaryTint = palette.colorStateList(context, palette.primary)

        holder.card.strokeColor = palette.borderColor(context)
        holder.tanggal.text = ChartUtils.friendlyDateLabel(histori.tanggal.orEmpty())
        holder.tanggal.setTextColor(darkColor)
        holder.umur.text = histori.umur
        holder.umur.background = AppTheme.roundedFill(context, palette.softSurface, 10f)
        holder.umur.setTextColor(darkColor)

        holder.beratBadan.text = "Berat: ${histori.beratBadan} kg"
        holder.beratBadan.setTextColor(darkColor)
        TextViewCompat.setCompoundDrawableTintList(holder.beratBadan, primaryTint)

        holder.tinggiBadan.text = "Tinggi: ${histori.tinggiBadan} cm"
        holder.tinggiBadan.setTextColor(darkColor)
        TextViewCompat.setCompoundDrawableTintList(holder.tinggiBadan, primaryTint)

        AppTheme.loadAvatar(holder.fotoAnak, histori.fotoAnak, palette, paddingDp = 12f)
    }

    override fun getItemCount(): Int = historiList.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val card: MaterialCardView = itemView.findViewById(R.id.card)
        val tanggal: TextView = itemView.findViewById(R.id.tanggal)
        val fotoAnak: ImageView = itemView.findViewById(R.id.fotoAnak)
        val beratBadan: TextView = itemView.findViewById(R.id.beratBadan)
        val tinggiBadan: TextView = itemView.findViewById(R.id.tinggiBadan)
        val umur: TextView = itemView.findViewById(R.id.umur)
    }
}
