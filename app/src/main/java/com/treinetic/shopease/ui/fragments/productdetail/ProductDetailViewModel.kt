package com.treinetic.shopease.ui.fragments.productdetail

import androidx.lifecycle.ViewModel
import com.treinetic.shopease.data.ProductRepository
import com.treinetic.shopease.model.Product
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : ViewModel() {

    private val _product = MutableStateFlow<Product?>(null)
    val product: StateFlow<Product?> = _product

    fun loadProduct(productId: Int) {
        _product.value = productRepository.getProductById(productId)
    }
}
