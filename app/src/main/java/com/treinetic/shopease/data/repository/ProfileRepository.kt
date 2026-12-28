package com.treinetic.shopease.data.repository

import com.treinetic.shopease.model.UserProfile
import javax.inject.Inject

class ProfileRepository @Inject constructor() {

    fun getUserProfile(): UserProfile {
        return UserProfile(
            fullName = "Kasun Perera",
            email = "kasun.perera@example.com",
            phone = "+94 77 123 4567",
            address = "No. 25, Galle Road, Colombo 03",
            memberSince = "January 2024"
        )
    }
}
