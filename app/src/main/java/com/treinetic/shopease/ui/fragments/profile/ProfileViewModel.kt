package com.treinetic.shopease.ui.fragments.profile

import androidx.lifecycle.ViewModel
import com.treinetic.shopease.data.repository.ProfileRepository
import com.treinetic.shopease.ui.fragments.profile.model.ProfileUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    profileRepository: ProfileRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState(user = profileRepository.getUserProfile()))
    val uiState: StateFlow<ProfileUiState> = _uiState

    fun onOrderUpdatesChange(enabled: Boolean) {
        _uiState.update { it.copy(orderUpdatesEnabled = enabled) }
    }

    fun onPromotionsChange(enabled: Boolean) {
        _uiState.update { it.copy(promotionsEnabled = enabled) }
    }

    fun onNewsletterChange(enabled: Boolean) {
        _uiState.update { it.copy(newsletterEnabled = enabled) }
    }
}
