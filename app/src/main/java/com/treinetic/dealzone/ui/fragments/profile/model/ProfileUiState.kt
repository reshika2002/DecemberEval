package com.treinetic.dealzone.ui.fragments.profile.model

import com.treinetic.dealzone.model.UserProfile

data class ProfileUiState(
    val user: UserProfile,
    val orderUpdatesEnabled: Boolean = true,
    val promotionsEnabled: Boolean = false,
    val newsletterEnabled: Boolean = false
)
