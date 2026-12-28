package com.treinetic.shopease.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage

@Composable
fun ProductImage(
    imageUrl: String,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    val fallback = rememberVectorPainter(Icons.Outlined.Image)

    AsyncImage(
        model = imageUrl,
        contentDescription = contentDescription,
        placeholder = fallback,
        error = fallback,
        contentScale = ContentScale.Fit,
        modifier = modifier
    )
}
