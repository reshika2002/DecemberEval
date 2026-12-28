package com.treinetic.shopease.core.network.model

import com.treinetic.shopease.model.Product

data class ProductResponse(
    val id: Int?,
    val title: String?,
    val price: Double?,
    val description: String?,
    val category: String?,
    val image: String?
) {
    fun toProduct(): Product? {
        if (id == null) return null

        return Product(
            id = id,
            name = if (title.isNullOrBlank()) "Unnamed product" else title,
            category = if (category.isNullOrBlank()) "Other" else category.replaceFirstChar { it.uppercase() },
            price = price ?: 0.0,
            description = if (description.isNullOrBlank()) "No description available." else description,
            imageUrl = image.orEmpty()
        )
    }
}
