package com.example.bankingapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.bankingapp.domain.Profile
import com.example.bankingapp.reposetory.ProfileRepository

class ProfileViewModel : ViewModel() {
    private val repository: ProfileRepository= ProfileRepository()
    val profileLiveData: LiveData<Profile> = repository.getProfileLiveData()
}