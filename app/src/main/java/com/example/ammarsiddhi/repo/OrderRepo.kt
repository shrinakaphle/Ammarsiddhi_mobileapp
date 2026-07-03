package com.example.ammarsiddhi.repo

import com.example.ammarsiddhi.model.OrderModel

interface OrderRepo {

    fun placeOrder(
        order: OrderModel,
        callback: (Boolean, String) -> Unit
    )

    fun getOrdersByUser(
        userId: String,
        callback: (Boolean, List<OrderModel>?) -> Unit
    )
    fun getOrderById(
        orderId: String,
        callback: (Boolean, OrderModel?) -> Unit

    )
    fun getAllOrders(
        callback: (Boolean, List<OrderModel>?) -> Unit
    )

}