package com.our.key

import android.graphics.drawable.Drawable
import androidx.annotation.DrawableRes


data class Item(
    val price : String,
    val name : String,
    val category : String
)
data class Category(
    val category : String
)
data class Lists(
    val item: String
)
data class ImageList(
    val image : Int
)
data class CartItem(
    val name: String,
    val color: String,
    val switchType: String,
    val keycap: String,
    val itemCount : String
)

