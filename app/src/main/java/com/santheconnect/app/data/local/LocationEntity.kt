package com.santheconnect.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.santheconnect.app.data.model.Location

@Entity(tableName = "locations")
data class LocationEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String,
    val category: String,
    val latitude: Double,
    val longitude: Double,
    val village: String,
    val district: String,
    val santheDays: String, // Comma separated
    val tags: String, // Comma separated
    val imageUrls: String, // Comma separated
    val addedBy: String,
    val timing: String,
    val rating: Float,
    val reviewCount: Int,
    val createdAt: Long
)

fun LocationEntity.toLocation() = Location(
    id = id,
    name = name,
    description = description,
    category = category,
    latitude = latitude,
    longitude = longitude,
    village = village,
    district = district,
    santheDays = if (santheDays.isNotEmpty()) santheDays.split(",") else emptyList(),
    tags = if (tags.isNotEmpty()) tags.split(",") else emptyList(),
    imageUrls = if (imageUrls.isNotEmpty()) imageUrls.split(",") else emptyList(),
    addedBy = addedBy,
    timing = timing,
    rating = rating,
    reviewCount = reviewCount,
    createdAt = createdAt
)

fun Location.toEntity() = LocationEntity(
    id = id,
    name = name,
    description = description,
    category = category,
    latitude = latitude,
    longitude = longitude,
    village = village,
    district = district,
    santheDays = santheDays.joinToString(","),
    tags = tags.joinToString(","),
    imageUrls = imageUrls.joinToString(","),
    addedBy = addedBy,
    timing = timing,
    rating = rating,
    reviewCount = reviewCount,
    createdAt = createdAt
)
