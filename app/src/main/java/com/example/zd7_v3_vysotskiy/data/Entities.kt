package com.example.zd7_v3_vysotskiy.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class FurnitureType(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val imageUrl: String = ""
)

@Entity
data class FurnitureItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val typeId: Int,
    val name: String,
    val description: String = "",
    val price: Double = 0.0,
    val imageUrl: String = ""
)

@Entity
data class PartType(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String
)

@Entity
data class Part(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val typeId: Int,
    val name: String,
    val weight: Double,
    val metal: String,
    val diameter: Double
)

@Entity
data class Supplier(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val email: String,
    val phone: String
)

@Entity(primaryKeys = ["supplierId", "partId"])
data class SupplierPart(
    val supplierId: Int,
    val partId: Int,
    val purchasePrice: Double
)

@Entity(primaryKeys = ["furnitureId", "partId"])
data class FurniturePart(
    val furnitureId: Int,
    val partId: Int,
    val quantity: Int
)

@Entity
data class Client(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val email: String,
    val discount: Int
)

@Entity
data class FurnitureOrder(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val clientId: Int,
    val orderDate: String,
    val status: String,
    val totalPrice: Double
)

@Entity(primaryKeys = ["orderId", "furnitureId"])
data class OrderFurniture(
    val orderId: Int,
    val furnitureId: Int,
    val quantity: Int
)
