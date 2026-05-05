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

class SwitchAdapter(private val switchList : List<Lists>,private val onSelect : (String) -> Unit): RecyclerView.Adapter<SwitchAdapter.SwitchViewHolder>() {

    private var selectorPosition = 0


    inner class SwitchViewHolder(val binding: ListCustomUiBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(isSelector: Boolean) {


            binding.listLayer.setBackgroundResource(if (isSelector) R.drawable.white_button_bg else R.drawable.white_stoke_conner)
            binding.textView12.setTextColor(
                ContextCompat.getColor(
                    binding.root.context,
                    if (isSelector) R.color.black else R.color.white
                )
            )

            binding.listLayer.setOnClickListener {
                val currentPosition = adapterPosition
                if (currentPosition != RecyclerView.NO_POSITION) {
                    val previousPosition = selectorPosition
                    selectorPosition = currentPosition
                    notifyItemChanged(previousPosition)
                    notifyItemChanged(selectorPosition)
                    onSelect(switchList[selectorPosition].item)

                }
            }
        }

    }


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SwitchViewHolder {
        val binding =
            ListCustomUiBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SwitchViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: SwitchViewHolder,
        position: Int
    ) {
        val item = switchList[position]
        holder.binding.textView12.text = item.item
        holder.bind(position == selectorPosition)
    }

    override fun getItemCount() = switchList.size

    fun getSelectedString(): String {
        return switchList[selectorPosition].item
    }

}