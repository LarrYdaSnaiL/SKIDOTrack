package com.skidotrack.skidotrack.adapters

import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.recyclerview.widget.RecyclerView
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.datas.InputItem

class InputAdapter(private var items: MutableList<InputItem>) :
    RecyclerView.Adapter<InputAdapter.ViewHolder>() {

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

    fun removeAt(position: Int) {
        items.removeAt(position)
        notifyItemRemoved(position)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.list_input_nutrisi, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val kandungan: EditText = itemView.findViewById(R.id.kandungan)
        private val nilai: EditText = itemView.findViewById(R.id.jumlah)

        fun bind(item: InputItem) {
            kandungan.setText(item.kandungan)
            kandungan.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    item.kandungan = s.toString()
                }
            })

            nilai.setText(item.jumlah)
            nilai.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    item.jumlah = s.toString()
                }
            })
        }
    }
}