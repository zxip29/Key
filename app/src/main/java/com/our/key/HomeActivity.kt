package com.our.key

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.ViewModelProvider
import com.our.key.Functions.loadFragment
import com.our.key.databinding.ActivityHomeBinding
import com.our.key.fragment.HomeFragment
import com.our.key.fragment.InStockFragment
import com.our.key.fragment.KeyboardFragment
import com.our.key.fragment.OderFragment
import com.our.key.fragment.ProfileFragment
import com.our.key.fragment.ToolsFragment

class HomeActivity : AppCompatActivity() {
    private val viewModel: ShareViewModel by lazy {
        ViewModelProvider(this)[ShareViewModel::class.java]
    }

    private val homeFragment = HomeFragment()
    private val toolsFragment = ToolsFragment()
    private val orderFragment = OderFragment()
    private val profileFragment = ProfileFragment()

    private lateinit var binding : ActivityHomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHomeBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)




        if (savedInstanceState == null) {
            loadFragment(this, homeFragment)
        }

        var show = false


        binding.searchBar.addTextChangedListener { text ->

            homeFragment.onSearch(text.toString())
        }


        binding.SearchImage.setOnClickListener {
            show = !show

            binding.searchBar.visibility = if (show) View.VISIBLE else View.GONE

        }
        binding.bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.home -> loadFragment(this, homeFragment)
                R.id.tools -> loadFragment(this, toolsFragment)
                R.id.shop -> {
                    loadFragment(this, orderFragment)
                    binding.bottomNav.removeBadge(R.id.shop)
                }
                R.id.profile -> loadFragment(this, profileFragment)
            }
            true
        }

        binding.notificationICon.setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java))
        }
        viewModel.cartCount.observe(this) { count ->
            if (count > 0) {
                val badge = binding.bottomNav.getOrCreateBadge(R.id.shop)
                badge.isVisible = true
                badge.number = count
                badge.backgroundColor = ContextCompat.getColor(this,R.color.red)
                badge.badgeTextColor = ContextCompat.getColor(this,R.color.white)
            } else {
                binding.bottomNav.removeBadge(R.id.shop)
            }
        }




    }
}