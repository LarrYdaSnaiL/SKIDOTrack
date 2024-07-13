package com.skidotrack.skidotrack.adapters

import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.recyclerview.widget.RecyclerView
import com.skidotrack.skidotrack.R
import com.skidotrack.skidotrack.datas.InputMenu

class RecipeAdapter(private var items: MutableList<InputMenu>) :
    RecyclerView.Adapter<RecipeAdapter.ViewHolder>() {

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

    fun removeAt(position: Int) {
        items.removeAt(position)
        notifyItemRemoved(position)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.list_input_menu, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val namaMasakan: EditText = itemView.findViewById(R.id.namaMasakan)
        private val linkYoutube: EditText = itemView.findViewById(R.id.linkYoutube)

        fun bind(item: InputMenu) {
            namaMasakan.setText(item.namaMasakan)
            namaMasakan.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    item.namaMasakan = s.toString()
                }
            })

            linkYoutube.setText(item.linkYoutube)
            linkYoutube.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    item.linkYoutube = s.toString()
                }
            })
        }
    }
}