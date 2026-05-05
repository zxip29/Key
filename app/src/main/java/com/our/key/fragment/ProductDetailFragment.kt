package com.our.key.fragment

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import com.our.key.Functions.toastMessage
import com.our.key.R
import com.our.key.ShareViewModel


class ProductDetailFragment : Fragment() {
    private val viewModel: ShareViewModel by lazy {
        ViewModelProvider(requireActivity())[ShareViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_product_detail, container, false)

        val productName = view.findViewById<TextView>(R.id.KeyBoardName)
        val productColor = view.findViewById<TextView>(R.id.KeyboardColor)
        val productKeycap = view.findViewById<TextView>(R.id.KeyboardKeycaps)
        val productSwitch = view.findViewById<TextView>(R.id.KeyBoardSwitch)

        val backIcon =view.findViewById<ImageView>(R.id.iconBack)
        val addToCardBtn = view.findViewById<Button>(R.id.addToCartButton)


        backIcon.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        addToCardBtn.setOnClickListener {
            viewModel.addToCart()
            toastMessage(requireActivity(),"Added To Cart")
            Log.d("CART", "Added to cart")
        }





        viewModel.keyboardName.observe(viewLifecycleOwner){name ->
            productName.text = name
        }
        viewModel.keyBoardColor.observe(viewLifecycleOwner){color ->

            productColor.text = color
        }
        viewModel.keyBoardKeycap.observe(viewLifecycleOwner){keycap ->
            productKeycap.text = keycap
        }
        viewModel.keyBoardSwitch.observe(viewLifecycleOwner){switch ->
            productSwitch.text = switch
        }



        return view
    }



}