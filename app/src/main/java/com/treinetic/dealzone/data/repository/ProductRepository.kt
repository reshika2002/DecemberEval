package com.treinetic.dealzone.data.repository

import com.treinetic.dealzone.data.remote.api.ProductApi
import com.treinetic.dealzone.model.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class ProductRepository @Inject constructor(
    private val productApi: ProductApi
) {

    suspend fun getProducts(): Result<List<Product>> = withContext(Dispatchers.IO) {
        try {
            val products = productApi.getProducts().mapNotNull { it.toProduct() }
            Result.success(products)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getProductById(id: Int): Result<Product> = withContext(Dispatchers.IO) {
        try {
            val response = productApi.getProductById(id)
            val product = response.body()?.toProduct()

            if (response.isSuccessful && product != null) {
                Result.success(product)
            } else {
                Result.failure(Exception("Product not found."))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
