package org.example

data class Supplier(val name: String, val supportEmail: String?)
data class Product(
    val productID: String,
    val productName: String,
    val productCategory: String,
    val productPrice: Double,
    val productStockCount: Int,
    val productSupplier: Supplier?
)

data class CustomerOrder(
    val oderID: String,
    val itemsOrdered: List<Product>,
    val deliveryCity: String?,
    val promoCode: String?
)