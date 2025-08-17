package com.example.bankingapp.activity

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.bankingapp.FriendsAdapter
import com.example.bankingapp.R
import com.example.bankingapp.databinding.ActivityMainBinding
import com.example.bankingapp.domain.Profile
import com.example.bankingapp.viewmodel.ProfileViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initPopular()
    }

    private fun initPopular() {
        binding.progressBar.visibility= View.VISIBLE
        binding.scrollView.visibility=View.GONE
        val viewModel= ViewModelProvider(this)[ProfileViewModel::class.java]
        viewModel.profileLiveData.observe(this){profile->

            if (profile!=null){
                binding.progressBar.visibility= View.GONE
                binding.scrollView.visibility= View.VISIBLE
                binding.nametx.text=profile.profileName
                binding.totaltx.text=profile.totalbalance
                binding.incometx.text=profile.income
                binding.outcometx.text=profile.outcome
                Glide.with(this@MainActivity)
                    .load(profile.profileImage)
                    .into(binding.profileim)
                Glide.with(this@MainActivity)
                    .load(profile.banner)
                    .into(binding.banner)
                binding.friendsList.layoutManager= LinearLayoutManager(this,
                    LinearLayoutManager.HORIZONTAL,false)
                binding.friendsList.adapter=(FriendsAdapter(profile.friend))
            }

        }
    }
}