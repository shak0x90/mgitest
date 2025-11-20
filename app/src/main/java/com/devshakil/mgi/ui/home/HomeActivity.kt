package com.devshakil.mgi.ui.home

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.devshakil.mgi.R
import com.devshakil.mgi.base.BaseActivity
import com.devshakil.mgi.databinding.ActivityHomeBinding

class HomeActivity : BaseActivity() {
    private lateinit var binding: ActivityHomeBinding
   // private val viewModel: HomeViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityHomeBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setUpView(savedInstanceState)


    }

    override fun observeClickEvents() {

    }

    override fun setUpView(savedInstanceState: Bundle?) {

    }

    override fun observeViewModelEvents() {

    }
}