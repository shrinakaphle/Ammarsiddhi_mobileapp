package com.example.ammarsiddhi.model


data class ProductModel(

    var productId: String = "",

    var productName: String = "",

    var description: String = "",

    var price: Double = 0.0,

    var stock: Int = 0,

    var imageUrl: String = "",

    var categoryId: String = "",

    var categoryName: String = "",

    var isActive: Boolean = true

) {

    fun toMap(): Map<String, Any> {

        return mapOf(

            "productId" to productId,

            "productName" to productName,

            "description" to description,

            "price" to price,

            "stock" to stock,

            "imageUrl" to imageUrl,

            "categoryId" to categoryId,

            "categoryName" to categoryName,

            "isActive" to isActive

        )

    }

}
