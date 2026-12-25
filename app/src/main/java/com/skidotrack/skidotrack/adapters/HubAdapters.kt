package com.skidotrack.skidotrack.adapters

import android.net.Uri
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.core.widget.doAfterTextChanged
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.android.material.card.MaterialCardView
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.datas.DetailHub
import com.skidotrack.skidotrack.datas.HUB
import com.skidotrack.skidotrack.datas.InputItem
import com.skidotrack.skidotrack.datas.InputMenu
import com.skidotrack.skidotrack.datas.MenuHub
import com.skidotrack.skidotrack.functions.loadYouTubeEmbed
import com.skidotrack.skidotrack.ui.AppTheme
import com.skidotrack.skidotrack.ui.ThemePalette

class HubAdapter(
    private val list: List<HUB>,
    private val palette: ThemePalette,
    private val isAdmin: Boolean,
    private val onItemClick: (HUB) -> Unit,
    private val onAdminAction: (HUB) -> Unit,
) : RecyclerView.Adapter<HubAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.list_hub, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val ctx = holder.itemView.context
        val item = list[position]

        holder.card.strokeColor = palette.borderColor(ctx)
        Glide.with(ctx).load(item.fotoBahan).into(holder.image)
        holder.text.text = item.namaBahan
        holder.text.setTextColor(palette.darkColor(ctx))
        holder.card.setOnClickListener { onItemClick(item) }

        if (isAdmin) {
            holder.btnAdminAction.visibility = View.VISIBLE
            holder.btnAdminAction.background = AppTheme.roundedFill(ctx, palette.softSurface, 10f)
            holder.btnAdminAction.setTextColor(palette.darkColor(ctx))
            holder.btnAdminAction.setOnClickListener { onAdminAction(item) }
            holder.card.setOnLongClickListener {
                onAdminAction(item)
                true
            }
        } else {
            holder.btnAdminAction.visibility = View.GONE
            holder.card.setOnLongClickListener(null)
        }
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val card: MaterialCardView = itemView.findViewById(R.id.card)
        val image: ImageView = itemView.findViewById(R.id.image)
        val text: TextView = itemView.findViewById(R.id.text)
        val btnAdminAction: TextView = itemView.findViewById(R.id.btnAdminAction)
    }
}

class DetailHubAdapter(
    private val list: List<DetailHub>,
    private val palette: ThemePalette,
) : RecyclerView.Adapter<DetailHubAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val itemView =
            LayoutInflater.from(parent.context).inflate(R.layout.table_nutrisi, parent, false)
        return ViewHolder(itemView)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val ctx = holder.itemView.context
        val detailHub = list[position]
        val darkColor = palette.darkColor(ctx)

        holder.kandungan.text = detailHub.kandungan
        holder.besaran.text = detailHub.jumlah
        holder.kandungan.setTextColor(darkColor)
        holder.besaran.setTextColor(darkColor)
        holder.kandungan.background = AppTheme.roundedOutline(ctx, palette.dark, radiusDp = 0f, strokeDp = 1f)
        holder.besaran.background = AppTheme.roundedOutline(ctx, palette.dark, radiusDp = 0f, strokeDp = 1f)
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val kandungan: TextView = itemView.findViewById(R.id.tvKandungan)
        val besaran: TextView = itemView.findViewById(R.id.tvBesaran)
    }
}

class MenuHubAdapter(
    private val list: List<MenuHub>,
    private val palette: ThemePalette,
) : RecyclerView.Adapter<MenuHubAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val itemView =
            LayoutInflater.from(parent.context).inflate(R.layout.list_menu, parent, false)
        return ViewHolder(itemView)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val ctx = holder.itemView.context
        val menuHub = list[position]
        holder.namaMasakan.setTextColor(palette.darkColor(ctx))
        holder.namaMasakan.text = "${menuHub.id}. ${menuHub.namaMasakan}"

        val videoId = extractYouTubeId(menuHub.linkYoutube.orEmpty())
        holder.videoYoutube.loadYouTubeEmbed(videoId)
    }

    private fun extractYouTubeId(url: String): String {
        val trimmed = url.trim()
        if (trimmed.contains("youtu.be/")) {
            return trimmed.substringAfter("youtu.be/").substringBefore("?").substringBefore("&")
        }
        val queryId = Uri.parse(trimmed).getQueryParameter("v")
        if (!queryId.isNullOrBlank()) return queryId
        if (trimmed.contains("/embed/")) {
            return trimmed.substringAfter("/embed/").substringBefore("?").substringBefore("&")
        }
        if (trimmed.contains("/shorts/")) {
            return trimmed.substringAfter("/shorts/").substringBefore("?").substringBefore("&")
        }
        return trimmed
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val namaMasakan: TextView = itemView.findViewById(R.id.title)
        val videoYoutube: WebView = itemView.findViewById(R.id.videoYoutube)
    }
}

class InputAdapter(
    private val items: MutableList<InputItem>,
    private val palette: ThemePalette,
) : RecyclerView.Adapter<InputAdapter.ViewHolder>() {

    fun addItem() {
        items.add(InputItem())
        notifyItemInserted(items.size - 1)
    }

    fun removeItem() {
        if (items.size > 1) {
            val lastIndex = items.size - 1
            items.removeAt(lastIndex)
            notifyItemRemoved(lastIndex)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(
            LayoutInflater.from(parent.context).inflate(R.layout.list_input_nutrisi, parent, false)
        )

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(items[position], palette)

    override fun getItemCount(): Int = items.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val kandungan: EditText = itemView.findViewById(R.id.kandungan)
        private val nilai: EditText = itemView.findViewById(R.id.jumlah)
        private var kandunganWatcher: TextWatcher? = null
        private var nilaiWatcher: TextWatcher? = null

        fun bind(item: InputItem, palette: ThemePalette) {
            val ctx = itemView.context
            val dark = palette.darkColor(ctx)
            val hint = palette.darkHintColor(ctx)
            kandungan.background = AppTheme.roundedOutline(ctx, palette.dark, 10f, 2f)
            nilai.background = AppTheme.roundedOutline(ctx, palette.dark, 10f, 2f)
            kandungan.setTextColor(dark)
            kandungan.setHintTextColor(hint)
            nilai.setTextColor(dark)
            nilai.setHintTextColor(hint)

            kandunganWatcher?.let { kandungan.removeTextChangedListener(it) }
            nilaiWatcher?.let { nilai.removeTextChangedListener(it) }

            kandungan.setText(item.kandungan)
            nilai.setText(item.jumlah)

            kandunganWatcher = kandungan.doAfterTextChanged { item.kandungan = it?.toString().orEmpty() }
            nilaiWatcher = nilai.doAfterTextChanged { item.jumlah = it?.toString().orEmpty() }
        }
    }
}

class RecipeAdapter(
    private val items: MutableList<InputMenu>,
    private val palette: ThemePalette,
) : RecyclerView.Adapter<RecipeAdapter.ViewHolder>() {

    fun addItem() {
        items.add(InputMenu())
        notifyItemInserted(items.size - 1)
    }

    fun removeItem() {
        if (items.size > 1) {
            val lastIndex = items.size - 1
            items.removeAt(lastIndex)
            notifyItemRemoved(lastIndex)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(
            LayoutInflater.from(parent.context).inflate(R.layout.list_input_menu, parent, false)
        )

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(items[position], palette)

    override fun getItemCount(): Int = items.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val labelMenu: TextView = itemView.findViewById(R.id.labelMenu)
        private val namaMasakan: EditText = itemView.findViewById(R.id.namaMasakan)
        private val linkYoutube: EditText = itemView.findViewById(R.id.linkYoutube)
        private var namaWatcher: TextWatcher? = null
        private var linkWatcher: TextWatcher? = null

        fun bind(item: InputMenu, palette: ThemePalette) {
            val ctx = itemView.context
            val dark = palette.darkColor(ctx)
            val hint = palette.darkHintColor(ctx)

            labelMenu.setTextColor(dark)
            namaMasakan.background = AppTheme.roundedOutline(ctx, palette.dark, 10f, 2f)
            linkYoutube.background = AppTheme.roundedOutline(ctx, palette.dark, 10f, 2f)
            namaMasakan.setTextColor(dark)
            namaMasakan.setHintTextColor(hint)
            linkYoutube.setTextColor(dark)
            linkYoutube.setHintTextColor(hint)

            namaWatcher?.let { namaMasakan.removeTextChangedListener(it) }
            linkWatcher?.let { linkYoutube.removeTextChangedListener(it) }

            namaMasakan.setText(item.namaMasakan)
            linkYoutube.setText(item.linkYoutube)

            namaWatcher = namaMasakan.doAfterTextChanged { item.namaMasakan = it?.toString().orEmpty() }
            linkWatcher = linkYoutube.doAfterTextChanged { item.linkYoutube = it?.toString().orEmpty() }
        }
    }
}
