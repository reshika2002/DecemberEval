package com.treinetic.shopease.ui.fragments.productlist.model

import com.treinetic.shopease.model.Product

sealed class ProductListUiState {
    data object Loading : ProductListUiState()
    data class Success(val products: List<Product>) : ProductListUiState()
    data class Error(val message: String) : ProductListUiState()
}
