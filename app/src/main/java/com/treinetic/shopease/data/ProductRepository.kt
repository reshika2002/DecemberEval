package com.treinetic.shopease.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material.icons.filled.Laptop
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.Speaker
import androidx.compose.material.icons.filled.Tablet
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material.icons.filled.Watch
import com.treinetic.shopease.model.Product
import javax.inject.Inject

class ProductRepository @Inject constructor() {

    private val products = listOf(
        Product(1, "Wireless Headphones", "Audio", 59.99, "Bluetooth headphones with long battery life.", Icons.Filled.Headphones),
        Product(2, "Smart Watch", "Wearables", 120.00, "Track your steps, heart rate and sleep.", Icons.Filled.Watch),
        Product(3, "Laptop", "Computers", 850.00, "Light laptop for work and study.", Icons.Filled.Laptop),
        Product(4, "Smartphone", "Phones", 499.00, "Phone with a good camera and big screen.", Icons.Filled.Smartphone),
        Product(5, "Camera", "Cameras", 640.00, "Digital camera for photos and videos.", Icons.Filled.PhotoCamera),
        Product(6, "Speaker", "Audio", 45.50, "Small portable speaker with loud sound.", Icons.Filled.Speaker),
        Product(7, "Tablet", "Computers", 329.00, "10 inch tablet for movies and reading.", Icons.Filled.Tablet),
        Product(8, "Keyboard", "Computers", 35.00, "Wireless keyboard with quiet keys.", Icons.Filled.Keyboard),
        Product(9, "Action Camera", "Cameras", 210.00, "Small waterproof camera for travel.", Icons.Filled.Videocam)
    )

    fun getProducts(): List<Product> = products

    fun getProductById(id: Int): Product? = products.find { it.id == id }
}
