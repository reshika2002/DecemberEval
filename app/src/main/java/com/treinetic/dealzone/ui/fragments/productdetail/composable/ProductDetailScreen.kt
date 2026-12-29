package com.treinetic.dealzone.ui.fragments.productdetail.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.treinetic.dealzone.model.Product
import com.treinetic.dealzone.ui.components.EmptyStateView
import com.treinetic.dealzone.ui.components.LoadingView
import com.treinetic.dealzone.ui.components.ProductImage
import com.treinetic.dealzone.ui.components.TopHeader
import com.treinetic.dealzone.ui.fragments.productdetail.ProductDetailViewModel
import com.treinetic.dealzone.ui.fragments.productdetail.model.ProductDetailUiState

@Composable
fun ProductDetailScreen(
    viewModel: ProductDetailViewModel,
    onBackClick: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val submittedReview by viewModel.submittedReview.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopHeader(title = "Product Details", onBackClick = onBackClick)

        when (val state = uiState) {
            is ProductDetailUiState.Loading -> {
                LoadingView(message = "Loading product...")
            }

            is ProductDetailUiState.Error -> {
                EmptyStateView(
                    title = "Couldn't load product",
                    message = state.message,
                    icon = Icons.Filled.CloudOff,
                    buttonText = "Retry",
                    onButtonClick = { viewModel.loadProduct() }
                )
            }

            is ProductDetailUiState.Success -> {
                ProductDetailContent(
                    product = state.product,
                    submittedReview = submittedReview,
                    onSubmitReview = { viewModel.submitReview(it) }
                )
            }
        }
    }
}

@Composable
private fun ProductDetailContent(
    product: Product,
    submittedReview: String,
    onSubmitReview: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        ProductImage(
            imageUrl = product.imageUrl,
            contentDescription = product.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .background(Color.White, RoundedCornerShape(12.dp))
                .padding(24.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Product ID: ${product.id}", color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = product.name, style = MaterialTheme.typography.titleLarge)
        Text(text = product.category, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(
            text = "$" + String.format("%.2f", product.price),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = product.description, style = MaterialTheme.typography.bodyMedium)
        Spacer(modifier = Modifier.height(16.dp))
        ReviewForm(submittedReview = submittedReview, onSubmitReview = onSubmitReview)
    }
}

@Composable
private fun ReviewForm(
    submittedReview: String,
    onSubmitReview: (String) -> Unit
) {
    var review by rememberSaveable { mutableStateOf("") }

    Text(text = "Write a review", style = MaterialTheme.typography.titleMedium)
    OutlinedTextField(
        value = review,
        onValueChange = { review = it },
        placeholder = { Text(text = "Your review") },
        modifier = Modifier.fillMaxWidth()
    )
    Spacer(modifier = Modifier.height(8.dp))
    Button(
        onClick = {
            onSubmitReview(review.trim())
            review = ""
        },
        enabled = review.isNotBlank(),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = "Submit review")
    }

    if (submittedReview.isNotEmpty()) {
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Your review: $submittedReview")
    }
}
