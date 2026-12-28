package com.treinetic.shopease.ui.fragments.productdetail.model

import com.treinetic.shopease.model.Product

sealed class ProductDetailUiState {
    data object Loading : ProductDetailUiState()
    data class Success(val product: Product) : ProductDetailUiState()
    data class Error(val message: String) : ProductDetailUiState()
}
