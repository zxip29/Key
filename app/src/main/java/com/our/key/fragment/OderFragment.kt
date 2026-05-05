package com.our.key.fragment

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.our.key.Functions.deliPick
import com.our.key.R
import com.our.key.ShareViewModel
import com.our.key.adapter.CartAdapter
import kotlin.getValue
import kotlin.properties.Delegates


class OderFragment : Fragment() {

    private val viewModel: ShareViewModel by lazy {
        ViewModelProvider(requireActivity())[ShareViewModel::class.java]
    }
    private lateinit var deliBtn  : Button
    private lateinit var pickBtn : Button

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CartAdapter

    private lateinit var deliLayout : LinearLayout
    private lateinit var pickLayout : LinearLayout



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_oder, container, false)

        recyclerView = view.findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(context)
        deliBtn = view.findViewById(R.id.button6)
        pickBtn = view.findViewById(R.id.button7)
        deliLayout= view.findViewById(R.id.deliveryLinear)
        pickLayout = view.findViewById(R.id.pickUpLinear)

        deliPick(requireActivity(),0,deliBtn,pickBtn)
        pickLayout.visibility = View.GONE
        deliLayout.visibility = View.VISIBLE


        deliBtn.setOnClickListener {
            deliPick(requireActivity(),0,deliBtn,pickBtn)
            pickLayout.visibility = View.GONE
            deliLayout.visibility = View.VISIBLE
        }
        pickBtn.setOnClickListener {
            deliPick(requireActivity(),1,deliBtn,pickBtn)
            pickLayout.visibility = View.VISIBLE
            deliLayout.visibility = View.GONE
        }







        adapter = CartAdapter(emptyList()){
            item -> viewModel.removeCart(item)
        }
        recyclerView.adapter = adapter  // ✅ assign adapter to RecyclerView

        // Observe cartList LiveData
        viewModel.cartList.observe(viewLifecycleOwner) { list ->
            list?.forEach {
                Log.d("CART", "Cart size = ${it}")
            }


            // Update RecyclerView adapter
            adapter.updateList(list) // ✅ this will refresh the UI
        }

        return view
    }
}
