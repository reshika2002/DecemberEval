package com.treinetic.dealzone.ui.fragments.profile

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor() : ViewModel() {

    private val _orderUpdates = MutableStateFlow(true)
    val orderUpdates: StateFlow<Boolean> = _orderUpdates

    private val _promotions = MutableStateFlow(false)
    val promotions: StateFlow<Boolean> = _promotions

    fun onOrderUpdatesChange(enabled: Boolean) {
        _orderUpdates.value = enabled
    }

    fun onPromotionsChange(enabled: Boolean) {
        _promotions.value = enabled
    }
}
