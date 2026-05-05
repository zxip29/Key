package com.our.key

import android.content.Context
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity

object Functions {
    fun loadFragment(
        activity: FragmentActivity,
        fragment: Fragment
    ) {
        activity.supportFragmentManager
            .beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }

    var visibility = false

    fun visibilityFunction(imageView: ImageView,editText: EditText){
        visibility = !visibility
        imageView.setImageResource(
            if (visibility){
                editText.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_NORMAL
                editText.setSelection(editText.text.length)
                R.drawable.visibility_off
            } else {
                editText.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                editText.setSelection(editText.text.length)
                R.drawable.visibility
            }
        )
    }


    fun deliPick(context: Context,key : Int,deli : Button,pick : Button){
        if (key == 0){
            deli.setBackgroundResource(R.drawable.white_button_bg)
            deli.setTextColor(ContextCompat.getColor(context,R.color.black))
            pick.setBackgroundResource(R.drawable.white_stoke_conner)
            pick.setTextColor(ContextCompat.getColor(context,R.color.white))
        }else {
            deli.setBackgroundResource(R.drawable.white_stoke_conner)
            deli.setTextColor(ContextCompat.getColor(context,R.color.white))
            pick.setBackgroundResource(R.drawable.white_button_bg)
            pick.setTextColor(ContextCompat.getColor(context,R.color.black))

        }

    }

    fun toastMessage(context: Context,message : String){
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }
}