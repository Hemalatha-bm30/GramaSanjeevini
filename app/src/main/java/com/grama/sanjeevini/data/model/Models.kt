package com.grama.sanjeevini.data.model

data class Medicine(
    val name: String = "",
    val genericName: String = "",
    val shopName: String = "",
    val villageName: String = "",
    val distanceInfo: String = "",
    val isEmergency: Boolean = false,
    val inStock: Boolean = true,
    val quantity: Int = 0,
    val expiryDate: String? = null,
    val price: Double = 0.0,
    val description: String = ""
)

data class User(
    val uid: String = "",
    val name: String = "",
    val phone: String = "",
    val role: String = "Villager"
)
