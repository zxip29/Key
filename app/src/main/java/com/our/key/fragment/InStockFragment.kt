package com.our.key.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.our.key.Functions.toastMessage
import com.our.key.ImageList
import com.our.key.Lists
import com.our.key.R
import com.our.key.adapter.ColorAdapter
import com.our.key.adapter.ImageListAdapter
import com.our.key.adapter.SwitchAdapter

class InStockFragment : Fragment() {

    private lateinit var imageRec : RecyclerView
    private lateinit var imageAdapter : ImageListAdapter
    private lateinit var colorRec : RecyclerView
    private lateinit var colorAdapter: ColorAdapter
    private lateinit var switchRec : RecyclerView
    private lateinit var switchAdapter: SwitchAdapter
    private lateinit var colortext : TextView
    private lateinit var addToCartBtn : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔥 Back Press Handle
        requireActivity().onBackPressedDispatcher.addCallback(
            this,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {

                    if (parentFragmentManager.backStackEntryCount > 0) {
                        parentFragmentManager.popBackStack()
                    } else {
                        // ❌ Activity မပိတ်
                        // ဘာမှမလုပ်
                    }
                }
            }
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_in_stock, container, false)

        imageRec = view.findViewById(R.id.imageRec)
        colorRec = view.findViewById(R.id.colorRec)
        switchRec = view.findViewById(R.id.switchRec)
        colortext = view.findViewById(R.id.colorTitle)
        addToCartBtn = view.findViewById(R.id.AddToCartBtn)

        val imageList = listOf(
            ImageList(R.drawable.keybord_item),
            ImageList(R.drawable.keybord_item),
            ImageList(R.drawable.keybord_item),
            ImageList(R.drawable.keybord_item),
            ImageList(R.drawable.keybord_item),
        )

        val colorList = listOf(
            Lists("White"),
            Lists("Black"),
            Lists("Blue"),
        )

        val switchList = listOf(
            Lists("Violet"),
            Lists("WOB"),
            Lists("Cocoa"),
        )

        imageAdapter = ImageListAdapter(imageList)
        imageRec.layoutManager =
            LinearLayoutManager(requireActivity(), LinearLayoutManager.HORIZONTAL, false)
        imageRec.adapter = imageAdapter

        colorAdapter = ColorAdapter(colorList) {
            selectColor ->
            requestPreview(
                color = selectColor,
                switch = switchAdapter.getSelectedString()
            )
        }
        colorRec.layoutManager =
            LinearLayoutManager(requireActivity(), LinearLayoutManager.HORIZONTAL, false)
        colorRec.adapter = colorAdapter

        switchAdapter = SwitchAdapter(switchList){
            switch->
            requestPreview(
                color = colorAdapter.getSelectedString(),
                switch = switch
            )

        }
        switchRec.layoutManager =
            LinearLayoutManager(requireActivity(), LinearLayoutManager.HORIZONTAL, false)
        switchRec.adapter = switchAdapter





        return view
    }

    fun requestPreview(color: String, switch: String) {
        toastMessage(requireActivity(),"color = $color and switch = $switch")
    }
}
