package com.treinetic.dealzone.ui.fragments.productdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.treinetic.dealzone.core.constants.NavigationStrings
import com.treinetic.dealzone.core.utils.toErrorMessage
import com.treinetic.dealzone.data.repository.ProductRepository
import com.treinetic.dealzone.ui.fragments.productdetail.model.ProductDetailUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    val productId: Int = savedStateHandle.get<Int>(NavigationStrings.PRODUCT_ID) ?: 0

    private val _uiState = MutableStateFlow<ProductDetailUiState>(ProductDetailUiState.Loading)
    val uiState: StateFlow<ProductDetailUiState> = _uiState

    private val _submittedReview = MutableStateFlow("")
    val submittedReview: StateFlow<String> = _submittedReview

    init {
        loadProduct()
    }

    fun submitReview(review: String) {
        _submittedReview.value = review
    }

    fun loadProduct() {
        _uiState.value = ProductDetailUiState.Loading

        viewModelScope.launch {
            productRepository.getProductById(productId)
                .onSuccess { product ->
                    _uiState.value = ProductDetailUiState.Success(product)
                }
                .onFailure { error ->
                    _uiState.value = ProductDetailUiState.Error(error.toErrorMessage())
                }
        }
    }
}
