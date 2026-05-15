package com.santheconnect.app.data.model

data class Review(
    val id: String = "",
    val userId: String = "",
    val userName: String = "",
    val userPhoto: String = "",
    val text: String = "",
    val imageUrl: String? = null,
    val rating: Float = 0f,
    val createdAt: Long = System.currentTimeMillis()
)
