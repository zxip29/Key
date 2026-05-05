package com.our.key.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.ViewModelProvider
import com.our.key.Functions.loadFragment
import com.our.key.R
import com.our.key.ShareViewModel
import kotlin.getValue

class ToolsFragment : Fragment() {

    private lateinit var keyboard : String
    private val viewModel: ShareViewModel by lazy {
        ViewModelProvider(requireActivity())[ShareViewModel::class.java]
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_tools, container, false)



        val linearLayout = view.findViewById<LinearLayout>(R.id.linearLayout3)
        val textView = view.findViewById<TextView>(R.id.textViewItem)
        val items = listOf("Corsair K65 Plus Wireless", "Corsair K70 RGB", "Corsair K95")

        textView.text = items.first()

        linearLayout.setOnClickListener {
            val builder = androidx.appcompat.app.AlertDialog.Builder(requireContext())
            builder.setTitle("Choose Keyboard")
            builder.setItems(items.toTypedArray()) { dialog, which ->
                textView.text = items[which]
                keyboard = items[which]
                Toast.makeText(requireContext(), "Selected: ${items[which]}", Toast.LENGTH_SHORT).show()
            }
            builder.show()
        }

        val cusBtn = view.findViewById<Button>(R.id.CusBtn)

        cusBtn.setOnClickListener {
            loadFragment(requireActivity(), CustomizeFragment())
            viewModel.name(textView.text.toString())
        }

        // StaggeredGridLayoutManager







        return view
    }

}
