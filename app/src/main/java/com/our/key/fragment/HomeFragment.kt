package com.our.key.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.our.key.Category
import com.our.key.Item
import com.our.key.adapter.ItemAdapter
import com.our.key.adapter.categoryAdapter

import com.our.key.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var itmAdapter: ItemAdapter
    private lateinit var catAdapter: categoryAdapter

    private var selectedCategory = "All"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentHomeBinding.inflate(inflater, container, false)

        // ---------- Category List ----------
        val categoryList = listOf(
            Category("All"),
            Category("Favorite"),
            Category("Keyboard"),
            Category("Switch"),
            Category("KeyCap"),
            Category("Accessories")
        )

        // ---------- Item List ----------
        val itemList = listOf(
            Item("$129.99", "Wobkey Rainy 75 Keyboard", "Keyboard"),
            Item("$129.99", "Keychron K Pro", "Keyboard"),
            Item("$39.99", "Gateron Yellow Switch", "Switch"),
            Item("$49.99", "PBT Keycaps Set", "KeyCap"),
            Item("$19.99", "Keyboard Wrist Rest", "Accessories"),
            Item("$129.99", "Wobkey Rainy 75 Keyboard", "Keyboard")
        )

        // ---------- Item Adapter ----------
        itmAdapter = ItemAdapter(requireActivity(), itemList)

        binding.ItemRec.apply {
            layoutManager = GridLayoutManager(requireActivity(), 2)
            adapter = itmAdapter
        }

        // ---------- Category Adapter ----------
        catAdapter = categoryAdapter(categoryList) { category ->
            selectedCategory = category
            itmAdapter.filter("", selectedCategory)
        }

        binding.recyclerViewCategory.apply {
            layoutManager =
                LinearLayoutManager(requireActivity(), LinearLayoutManager.HORIZONTAL, false)
            adapter = catAdapter
        }

        return binding.root
    }

    // 🔍 HomeActivity ကနေ search text လက်ခံမယ့် function
    fun onSearch(text: String) {
        itmAdapter.filter(text, selectedCategory)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
