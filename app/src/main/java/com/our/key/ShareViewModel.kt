package com.our.key

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ShareViewModel : ViewModel(){

    val keyboardName = MutableLiveData<String>()

    val keyBoardColor = MutableLiveData<String>()
    val keyBoardSwitch = MutableLiveData<String>()
    val keyBoardKeycap = MutableLiveData<String>()
    val itemCount = MutableLiveData<String>()

    val cartList = MutableLiveData<MutableList<CartItem>?>(mutableListOf())

    val cartCount = MutableLiveData<Int>()

    fun addToCart(){
        val list = cartList.value

        val items = CartItem(
            name = keyboardName.value ?: "",
            color = keyBoardColor.value ?: "",
            switchType = keyBoardSwitch.value ?: "",
            keycap = keyBoardKeycap.value ?: "",
            itemCount = itemCount.value ?: ""
        )
        list?.add(items)
        cartList.value = list

        cartCount.value = list?.size
    }
    fun removeCart(item : CartItem){
        val list = cartList.value ?: return
        list.remove(item)
        cartList.value = list
    }



    fun name(name : String){
        keyboardName.value = name
    }

    fun setColor(color: String) {
        keyBoardColor.value = color
    }

    fun setSwitch(switch: String) {
        keyBoardSwitch.value = switch
    }

    fun setKeyCap(keyCap: String) {
        keyBoardKeycap.value = keyCap
    }
    fun setItemCount(count : String){
        itemCount.value = count
    }


}