package org.example

fun Any.print() {
    println(this)
}

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val samsung = Supplier(name = "Samsung", supportEmail = "support@samsungGhana.com")
    val genericSupplier = Supplier(name = "Local WholeSale Supplier", supportEmail = null)
    val itel = Supplier(name = "Itel", supportEmail = "info@itel.org")

    /*Carton or boxes containing product we received*/
    val cartonX1 = listOf(
        Product(
            productID = "PO1",
            productName = "Rice-cooker",
            productCategory = "Appliances",
            productPrice = 59.5,
            productStockCount = 1,
            productSupplier = genericSupplier
        ),
        Product(
            productID = "PO2",
            productName = "Sandwich-maker",
            productCategory = "Appliances",
            productPrice = 15.5,
            productStockCount = 12,
            productSupplier = genericSupplier
        ),
        Product(
            productID = "PO3",
            productName = "Samsung A07",
            productCategory = "Phones",
            productPrice = 59.5,
            productStockCount = 19,
            productSupplier = samsung
        )
    )

    val cartonX2 = listOf(
        Product(
            productID = "NF-56L",
            productName = "Ntempa-56l",
            productCategory = "Refrigerators",
            productPrice = 5_400.00,
            productStockCount = 34,
            productSupplier = genericSupplier
        ),
        Product(
            productID = "Itel-64+4",
            productName = "Itel a70",
            productCategory = "Phones",
            productPrice = 2_100.00,
            productStockCount = 18,
            productSupplier = itel
        ),
        Product(
            "P04",
            "Laptop Core i5",
            "Computing",
            5500.0,
            0,
            null
        ),
    )

    /*Unpack the shipment, combine two list and make them one using flatten */
    val allInventory: List<Product> = listOf(cartonX1, cartonX2).flatten()
    allInventory.print()

    "-----For Each Inventory-----".print()
    allInventory.forEach { it.print() } // this one strips them one by one.

    "-----Safe Supplier Audit-----".print()
    allInventory.forEach {
        "Name : ${it.productName} -  ${it.productSupplier?.supportEmail ?: "No e-mail"}".print()
    }


    "-----Stock Checking by splitting-----".print()
    val (outOfStock, availableStock) = allInventory.partition {
        it.productStockCount <= 0
    }


    "-----Out Of date Stocks-----".print()
    "Name: ${
        outOfStock.map { it.productName }.joinToString()
    } Stock Balance: ${outOfStock.map { it.productStockCount }}".print()

    "-----Available Stocks-----".print()
    "Name: ${availableStock.map { it.productName }},Stock: ${availableStock.map { it.productStockCount }} ".print()


    "----------Storefront Display & Pagination----------".print()
    "-----Front Window Display-----".print()
    availableStock.take(2).forEach { it.print() }

    "-----Main Shelf-----".print()
    availableStock.drop(2).forEach { it.print() }

    "-----Flash Sales Products-----".print()
    allInventory.slice(listOf(0, 2, 1)).forEach { it.print() } // This chooses specific
    "-----Flash Sales Products-----".print()
    allInventory.slice(0..2).forEach { it.print() }

    "----------Fast SKU Lookup & Existence----------".print()
    "-----ID to Products-----".print()
    val productCatalogue: Map<String, Product> = allInventory.associate { it.productID to it }
    productCatalogue.forEach {
        "ID: ${it.key}  Product:    ````````````````````````````${it.value}".print()
    }

    "````````Stock Map`````````".print()
    val stockStatusMap: Map<Product, Boolean> = allInventory.associateWith { it.productStockCount > 0 }
    stockStatusMap.forEach { (product, bool) ->
        "$product ``````````````` $bool".print()
    }

    "````````Price and Name`````````".print()
    productCatalogue["P04"]?.let { product ->
        "Price of P04: ${product.productPrice}".print()
    } ?: "Product P04 not found.".print()


    /*outOfStock.map { it.productName }.print()
    outOfStock.map { it.productStockCount }.print()


    outOfStock.print()
    availableStock.print()*/

}