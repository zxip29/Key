package com.our.key.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.our.key.Category
import com.our.key.ImageList
import com.our.key.Lists
import com.our.key.R
import com.our.key.adapter.ColorAdapter.ColorViewHolder
import com.our.key.databinding.InStorkImageBinding
import com.our.key.databinding.ListCustomUiBinding

class ColorAdapter(private val colorList : List<Lists>,private val onSelected: (String) -> Unit): RecyclerView.Adapter<ColorAdapter.ColorViewHolder>() {

    private var selectorPosition = 0



    inner class ColorViewHolder(val binding: ListCustomUiBinding)
        : RecyclerView.ViewHolder(binding.root) {

        fun bind(isSelector: Boolean) {

            binding.listLayer.setBackgroundResource(
                if (isSelector) R.drawable.white_button_bg
                else R.drawable.white_stoke_conner
            )

            binding.textView12.setTextColor(
                ContextCompat.getColor(
                    binding.root.context,
                    if (isSelector) R.color.black else R.color.white
                )
            )

            binding.listLayer.setOnClickListener {
                val currentPosition = adapterPosition
                if (currentPosition != RecyclerView.NO_POSITION) {

                    if (selectorPosition == currentPosition) return@setOnClickListener
                    // ⬆️ same item click → request မခေါ်

                    val previousPosition = selectorPosition
                    selectorPosition = currentPosition

                    notifyItemChanged(previousPosition)
                    notifyItemChanged(selectorPosition)

                    // 🔥 select တစ်ခါ = request တစ်ခါ
                    onSelected(colorList[selectorPosition].item)
                }
            }
        }
    }


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ColorViewHolder {
        val binding = ListCustomUiBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ColorViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ColorViewHolder,
        position: Int
    ) {
        val item = colorList[position]
        holder.binding.textView12.text = item.item
        holder.bind(position == selectorPosition)
    }

    override fun getItemCount() = colorList.size

    fun getSelectedString(): String {
        return colorList[selectorPosition].item
    }


}