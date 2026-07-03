package com.example.ammarsiddhi.model

data class CartModel(

    var cartId: String = "",

    var userId: String = "",

    var productId: String = "",

    var productName: String = "",

    var productImage: String = "",

    var categoryName: String = "",

    var price: Double = 0.0,

    var quantity: Int = 1,

    var totalPrice: Double = 0.0

) {

    fun toMap(): Map<String, Any> {

        return mapOf(

            "cartId" to cartId,

            "userId" to userId,

            "productId" to productId,

            "productName" to productName,

            "productImage" to productImage,

            "categoryName" to categoryName,

            "price" to price,

            "quantity" to quantity,

            "totalPrice" to totalPrice

        )

    }

}