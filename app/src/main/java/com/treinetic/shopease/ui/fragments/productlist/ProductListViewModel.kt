package com.treinetic.shopease.ui.fragments.productlist

import androidx.lifecycle.ViewModel
import com.treinetic.shopease.data.ProductRepository
import com.treinetic.shopease.model.Product
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class ProductListViewModel @Inject constructor(
    productRepository: ProductRepository
) : ViewModel() {

    private val allProducts = productRepository.getProducts()

    val categories: List<String> = listOf(ALL) + allProducts.map { it.category }.distinct()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _selectedCategory = MutableStateFlow(ALL)
    val selectedCategory: StateFlow<String> = _selectedCategory

    private val _products = MutableStateFlow(allProducts)
    val products: StateFlow<List<Product>> = _products

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
        filterProducts()
    }

    fun onCategorySelected(category: String) {
        _selectedCategory.value = category
        filterProducts()
    }

    fun clearSearch() {
        onSearchQueryChange("")
    }

    fun clearFilters() {
        _searchQuery.value = ""
        _selectedCategory.value = ALL
        filterProducts()
    }

    private fun filterProducts() {
        val query = _searchQuery.value.trim()
        val category = _selectedCategory.value

        _products.value = allProducts.filter { product ->
            val matchesCategory = category == ALL || product.category == category
            val matchesSearch = product.name.contains(query, ignoreCase = true)
            matchesCategory && matchesSearch
        }
    }

    companion object {
        const val ALL = "All"
    }
}
