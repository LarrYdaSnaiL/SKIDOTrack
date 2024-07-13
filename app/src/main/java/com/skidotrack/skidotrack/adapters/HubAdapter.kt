package com.skidotrack.skidotrack.adapters

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.datas.HUB

class HubAdapter(
    private var context: Context,
    private var list: ArrayList<HUB>,
    private var jkAnak: String
) : BaseAdapter() {

    private lateinit var onItemClickCallback: OnItemClickCallback
    private lateinit var onLongItemClickCallback: OnLongItemClickCallback

    override fun getCount(): Int {
        return list.size
    }

    override fun getItem(position: Int): Any {
        return list[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View = View.inflate(context, R.layout.list_hub, null)

        var card: CardView = view.findViewById(R.id.card)
        val image = view.findViewById<ImageView>(R.id.image)
        val text = view.findViewById<TextView>(R.id.text)

        Glide.with(context).load(list[position].fotoBahan).into(image)
        text.text = list[position].namaBahan

        card.setOnClickListener {
            onItemClickCallback.onItemClicked(list[position])
        }

        card.setOnLongClickListener {
            onLongItemClickCallback.onItemLongClicked(list[position])
            true
        }

        if (jkAnak != "Laki-Laki") {
            card.setCardBackgroundColor(
                ContextCompat.getColor(
                    context, R.color.pink
                )
            )
        }

        return view
    }

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    interface OnItemClickCallback {
        fun onItemClicked(data: HUB)
    }

    fun setOnItemLongClickCallback(onLongItemClickCallback: OnLongItemClickCallback) {
        this.onLongItemClickCallback = onLongItemClickCallback
    }

    interface OnLongItemClickCallback {
        fun onItemLongClicked(data: HUB)
    }
}