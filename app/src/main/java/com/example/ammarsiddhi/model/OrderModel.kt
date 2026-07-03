package com.example.ammarsiddhi.model

data class OrderModel(

    var orderId: String = "",

    var userId: String = "",

    var customerName: String = "",

    var phone: String = "",

    var address: String = "",

    var paymentMethod: String = "Cash on Delivery",

    var totalAmount: Double = 0.0,

    var status: String = "Pending",

    var orderDate: Long = System.currentTimeMillis(),

    var items: List<CartModel> = emptyList()

) {

    fun toMap(): Map<String, Any> {

        return mapOf(

            "orderId" to orderId,

            "userId" to userId,

            "customerName" to customerName,

            "phone" to phone,

            "address" to address,

            "paymentMethod" to paymentMethod,

            "totalAmount" to totalAmount,

            "status" to status,

            "orderDate" to orderDate,

            "items" to items

        )

    }

}