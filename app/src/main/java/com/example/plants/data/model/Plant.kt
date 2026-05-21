package com.example.plants.data.model

import androidx.annotation.DrawableRes

data class Plant(
    val id: String,
    val name: String,
    val scientificName: String,
    val description: String,
    @DrawableRes val imageResId: Int,
    val needsWaterToday: Boolean,
    val waterIntervalDays: String,
    val lightRequirement: String
)
