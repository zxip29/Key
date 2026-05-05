package com.our.key.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.RecyclerView
import com.our.key.Functions.loadFragment
import com.our.key.Item
import com.our.key.databinding.ItemsBinding
import com.our.key.fragment.InStockFragment


class ItemAdapter(
    private val activity: FragmentActivity,
    private val itemList: List<Item>
) : RecyclerView.Adapter<ItemAdapter.ItemViewHolder>() {

    private var filteredList = itemList.toMutableList()

    inner class ItemViewHolder(val binding: ItemsBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val binding =
            ItemsBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = filteredList[position]
        holder.binding.productName.text = item.name
        holder.binding.price.text = item.price

        holder.binding.baseLayer.setOnClickListener {
            loadFragment(activity, InStockFragment())
        }
    }

    override fun getItemCount() = filteredList.size

    // 🔍 EditText search + category filter
    fun filter(search: String, category: String) {
        filteredList = itemList.filter { item ->

            val matchSearch =
                item.name.contains(search, ignoreCase = true)

            val matchCategory =
                category == "All" ||
                        item.category.contains(category, ignoreCase = true)

            matchSearch && matchCategory

        }.toMutableList()

        notifyDataSetChanged()
    }
}
