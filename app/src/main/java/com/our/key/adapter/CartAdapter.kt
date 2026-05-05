package com.our.key.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.our.key.CartItem
import com.our.key.databinding.YourOrderCardUiBinding

class CartAdapter(
    private var cartItems: List<CartItem>,
    private val onRemoveClick: (CartItem) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(val binding: YourOrderCardUiBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val binding = YourOrderCardUiBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CartViewHolder(binding)
    }

    override fun getItemCount() = cartItems.size

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = cartItems[position]

        holder.binding.itemNames.text = item.name

        holder.binding.remove.setOnClickListener {
            onRemoveClick(item) // 🔥 Fragment ကိုပြန်ပြော
        }
        holder.binding.itemCount.text = item.itemCount
    }

    fun updateList(newList: MutableList<CartItem>?) {
        if (newList != null) {
            cartItems = newList
        }
        notifyDataSetChanged()
    }
}

