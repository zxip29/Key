package com.our.key.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.our.key.Category
import com.our.key.R
import com.our.key.databinding.CategoryItemBinding


class categoryAdapter(private val categories : List<Category>, private val onClickCategory : (String) -> Unit)
    : RecyclerView.Adapter<categoryAdapter.categoryViewHolder>() {

    private var selectorPosition = 0

    inner class categoryViewHolder(val binding: CategoryItemBinding): RecyclerView.ViewHolder(binding.root){
        fun bind(category: Category, isSelector : Boolean){
            binding.categoryText.text = category.category

            binding.linear.setBackgroundResource(if (isSelector) R.drawable.bg_button_red else R.drawable.unselecct_category)

            binding.linear.setOnClickListener {
                val currentPosition = adapterPosition
                if (currentPosition != RecyclerView.NO_POSITION){
                    val previousPosition = selectorPosition
                    selectorPosition = currentPosition
                    notifyItemChanged(previousPosition)
                    notifyItemChanged(selectorPosition)
                    onClickCategory(categories[currentPosition].category)
                }
            }
        }
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): categoryViewHolder {
        val binding = CategoryItemBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return categoryViewHolder(binding)
    }
    override fun onBindViewHolder(holder: categoryViewHolder, position: Int) {
        val category = categories[position]
        holder.bind(category,position == selectorPosition)
    }

    override fun getItemCount() = categories.size




}