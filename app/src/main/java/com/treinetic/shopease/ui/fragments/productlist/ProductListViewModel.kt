package com.treinetic.shopease.ui.fragments.productlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.treinetic.shopease.core.utils.toErrorMessage
import com.treinetic.shopease.data.repository.ProductRepository
import com.treinetic.shopease.model.Product
import com.treinetic.shopease.ui.fragments.productlist.model.ProductListUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductListViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : ViewModel() {

    private var allProducts: List<Product> = emptyList()

    private val _uiState = MutableStateFlow<ProductListUiState>(ProductListUiState.Loading)
    val uiState: StateFlow<ProductListUiState> = _uiState

    private val _categories = MutableStateFlow(listOf(ALL))
    val categories: StateFlow<List<String>> = _categories

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _selectedCategory = MutableStateFlow(ALL)
    val selectedCategory: StateFlow<String> = _selectedCategory

    init {
        loadProducts()
    }

    fun loadProducts() {
        _uiState.value = ProductListUiState.Loading

        viewModelScope.launch {
            productRepository.getProducts()
                .onSuccess { products ->
                    allProducts = products
                    _categories.value = listOf(ALL) + products.map { it.category }.distinct()
                    _uiState.value = ProductListUiState.Success(products)
                    filterProducts()
                }
                .onFailure { error ->
                    _uiState.value = ProductListUiState.Error(error.toErrorMessage())
                }
        }
    }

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
        if (_uiState.value !is ProductListUiState.Success) return

        val query = _searchQuery.value.trim()
        val category = _selectedCategory.value

        val filtered = allProducts.filter { product ->
            val matchesCategory = category == ALL || product.category == category
            val matchesSearch = product.name.contains(query, ignoreCase = true)
            matchesCategory && matchesSearch
        }
        _uiState.value = ProductListUiState.Success(filtered)
    }

    companion object {
        const val ALL = "All"
    }
}
