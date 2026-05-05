package com.our.key.adapter

import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.our.key.ImageList
import com.our.key.Lists
import com.our.key.databinding.InStorkImageBinding



class ImageListAdapter(private val imageList : List<ImageList>): RecyclerView.Adapter<ImageListAdapter.ImageViewHolder>() {

    inner class ImageViewHolder(val binding : InStorkImageBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ImageListAdapter.ImageViewHolder {
        val binding = InStorkImageBinding.inflate(LayoutInflater.from(parent.context),parent,false)

        return ImageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ImageListAdapter.ImageViewHolder, position: Int) {
        val item = imageList[position]
        holder.binding.instorkImage.setImageResource(item.image)

    }

    override fun getItemCount() = imageList.size


}