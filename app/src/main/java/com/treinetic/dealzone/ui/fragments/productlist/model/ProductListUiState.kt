package com.treinetic.dealzone.ui.fragments.productlist.model

import com.treinetic.dealzone.model.Product

sealed class ProductListUiState {
    data object Loading : ProductListUiState()
    data class Success(val products: List<Product>) : ProductListUiState()
    data class Error(val message: String) : ProductListUiState()
}
