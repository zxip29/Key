package com.our.key.fragment

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.our.key.Functions.loadFragment
import com.our.key.Functions.toastMessage
import com.our.key.Lists
import com.our.key.R
import com.our.key.ShareViewModel
import com.our.key.adapter.ColorAdapter
import com.our.key.adapter.KeycapAdapter
import com.our.key.adapter.SwitchAdapter


class CustomizeFragment : Fragment() {
    private val viewModel: ShareViewModel by lazy {
        ViewModelProvider(requireActivity())[ShareViewModel::class.java]
    }
    private lateinit var colorRec : RecyclerView
    private lateinit var colorAdapter: ColorAdapter

    private lateinit var switchRec : RecyclerView
    private lateinit var switchAdapter: SwitchAdapter

    private lateinit var keyRec : RecyclerView
    private lateinit var keyAdapter: KeycapAdapter

    private  var itemCount : Int = 1



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view=  inflater.inflate(R.layout.fragment_customize, container, false)


        colorRec = view.findViewById(R.id.frameColor)
        keyRec = view.findViewById(R.id.keycapsColor)
        switchRec = view.findViewById(R.id.switchColor)
        val keyBoardText = view.findViewById<TextView>(R.id.KeyBName)
        val backIcon = view.findViewById<ImageView>(R.id.backiconCus)
        val plusIcon = view.findViewById<TextView>(R.id.plusIcon)
        val minusIcon = view.findViewById<TextView>(R.id.minusIcon)

        val nextBtn = view.findViewById<Button>(R.id.NextBtn)
        val countEdText = view.findViewById<EditText>(R.id.countText)
        countEdText.isFocusable = false
        countEdText.isClickable = false



        plusIcon.setOnClickListener {
            itemCount++
            countEdText.setText(itemCount.toString())

        }
        minusIcon.setOnClickListener {
            if (itemCount > 1) {
                itemCount--
                countEdText.setText(itemCount.toString())
            }
        }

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
        val keycapList = listOf(
            Lists("MLX Red V2"),
            Lists("Cherry MX Speed"),
            Lists("MLX Red V2"),
            Lists("Cherry MX Speed"),
            Lists("MLX Red V2"),
        )
        viewModel.keyboardName.observe(viewLifecycleOwner){ name ->
            keyBoardText.text = name
        }
        backIcon.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
        // 🔹 Color
        colorAdapter = ColorAdapter(colorList) { select ->
            requestPreview(
                color = select,
                switch = switchAdapter.getSelectedString(),
                keycap = keyAdapter.getSelectedString()
            )
        }
        colorRec.layoutManager =
            StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.HORIZONTAL)
        colorRec.adapter = colorAdapter

        // 🔹 Switch
        switchAdapter = SwitchAdapter(switchList) { select ->
            requestPreview(
                color = colorAdapter.getSelectedString(),
                switch = select,
                keycap = keyAdapter.getSelectedString()
            )
        }
        switchRec.layoutManager =
            StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.HORIZONTAL)
        switchRec.adapter = switchAdapter

        // 🔹 Keycap
        keyAdapter = KeycapAdapter(keycapList) { select ->
            requestPreview(
                color = colorAdapter.getSelectedString(),
                switch = switchAdapter.getSelectedString(),
                keycap = select
            )
        }
        keyRec.layoutManager =
            StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.HORIZONTAL)
        keyRec.adapter = keyAdapter




        nextBtn.setOnClickListener {
            loadFragment(requireActivity(), ProductDetailFragment())
            viewModel.name(keyBoardText.text.toString())
            viewModel.setColor(colorAdapter.getSelectedString())
            viewModel.setSwitch(switchAdapter.getSelectedString())
            viewModel.setKeyCap(keyAdapter.getSelectedString())
            viewModel.setItemCount(itemCount.toString())

            //Log.d("debug","color = ${colorAdapter.getSelectedString()} and switch = ${switchAdapter.getSelectedString()} keycap = ${keyAdapter.getSelectedString()}")
            //toastMessage(requireActivity(),"color = ${colorAdapter.getSelectedString()} and switch = ${switchAdapter.getSelectedString()} keycap = ${keyAdapter.getSelectedString()}")
        }
        return view
    }
    fun requestPreview(color: String, switch: String,keycap : String) {
        toastMessage(requireActivity(),"color = $color and switch = $switch keycap = $keycap")
    }


}