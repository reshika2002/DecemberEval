package com.treinetic.dealzone.model

data class UserProfile(
    val fullName: String,
    val email: String,
    val phone: String,
    val address: String,
    val memberSince: String
) {
    val initials: String
        get() = fullName
            .split(" ")
            .filter { it.isNotBlank() }
            .take(2)
            .joinToString("") { it.first().uppercase() }
}
