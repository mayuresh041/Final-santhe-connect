package com.santheconnect.app.data.model

data class Location(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val category: String = "", // food, market, craft, stay
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val village: String = "",
    val district: String = "",
    val santheDays: List<String> = emptyList(), // Monday, Tuesday, etc.
    val tags: List<String> = emptyList(),
    val imageUrls: List<String> = emptyList(),
    val addedBy: String = "",
    val timing: String = "",
    val rating: Float = 0f,
    val reviewCount: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)
