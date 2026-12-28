package com.treinetic.shopease.ui.fragments.productlist.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.treinetic.shopease.model.Product
import com.treinetic.shopease.ui.components.CategoryChip
import com.treinetic.shopease.ui.components.EmptyStateView
import com.treinetic.shopease.ui.components.LoadingView
import com.treinetic.shopease.ui.components.ProductCard
import com.treinetic.shopease.ui.components.SearchBar
import com.treinetic.shopease.ui.components.TopHeader
import com.treinetic.shopease.ui.fragments.productlist.ProductListViewModel
import com.treinetic.shopease.ui.fragments.productlist.model.ProductListUiState

@Composable
fun ProductListScreen(
    viewModel: ProductListViewModel,
    onProductClick: (Int) -> Unit,
    onProfileClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val categories by viewModel.categories.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .imePadding()
    ) {
        TopHeader(
            title = "ShopEase",
            actions = {
                IconButton(onClick = onProfileClick) {
                    Icon(imageVector = Icons.Outlined.Person, contentDescription = "Profile")
                }
            }
        )

        SearchBar(
            query = searchQuery,
            onQueryChange = { viewModel.onSearchQueryChange(it) },
            onClear = { viewModel.clearSearch() },
            placeholder = "Search products",
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(categories) { category ->
                CategoryChip(
                    text = category,
                    selected = category == selectedCategory,
                    onClick = { viewModel.onCategorySelected(category) }
                )
            }
        }

        when (val state = uiState) {
            is ProductListUiState.Loading -> {
                LoadingView(message = "Loading products...")
            }

            is ProductListUiState.Error -> {
                EmptyStateView(
                    title = "Couldn't load products",
                    message = state.message,
                    icon = Icons.Filled.CloudOff,
                    buttonText = "Retry",
                    onButtonClick = { viewModel.loadProducts() }
                )
            }

            is ProductListUiState.Success -> {
                val hasFilters = searchQuery.isNotBlank() || selectedCategory != ProductListViewModel.ALL

                if (state.products.isEmpty() && hasFilters) {
                    EmptyStateView(
                        title = "No products found",
                        message = getEmptyMessage(searchQuery, selectedCategory),
                        buttonText = "Clear filters",
                        onButtonClick = { viewModel.clearFilters() }
                    )
                } else if (state.products.isEmpty()) {
                    EmptyStateView(
                        title = "No products yet",
                        message = "There are no products available right now.",
                        icon = Icons.Filled.Inventory2,
                        buttonText = "Refresh",
                        onButtonClick = { viewModel.loadProducts() }
                    )
                } else {
                    ProductList(products = state.products, onProductClick = onProductClick)
                }
            }
        }
    }
}

@Composable
private fun ProductList(
    products: List<Product>,
    onProductClick: (Int) -> Unit
) {
    Text(
        text = "${products.size} products",
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.padding(horizontal = 16.dp)
    )
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(products, key = { it.id }) { product ->
            ProductCard(
                name = product.name,
                price = product.price,
                imageUrl = product.imageUrl,
                onClick = { onProductClick(product.id) }
            )
        }
    }
}

private fun getEmptyMessage(searchQuery: String, category: String): String {
    val query = searchQuery.trim()
    return if (category == ProductListViewModel.ALL) {
        "We couldn't find anything for \"$query\". Try a different word."
    } else if (query.isEmpty()) {
        "There are no products in $category right now."
    } else {
        "We couldn't find \"$query\" in $category. Try a different word or category."
    }
}
