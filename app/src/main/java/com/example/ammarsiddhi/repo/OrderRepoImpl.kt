package com.example.ammarsiddhi.repo

import com.example.ammarsiddhi.model.OrderModel
import com.google.firebase.database.*

class OrderRepoImpl : OrderRepo {

    private val database =
        FirebaseDatabase.getInstance().getReference("Orders")

    override fun placeOrder(
        order: OrderModel,
        callback: (Boolean, String) -> Unit
    ) {

        val id = database.push().key!!

        val newOrder = order.copy(
            orderId = id
        )

        database.child(id)
            .setValue(newOrder)
            .addOnSuccessListener {

                callback(
                    true,
                    "Order Placed Successfully"
                )

            }
            .addOnFailureListener {

                callback(
                    false,
                    it.message ?: "Error"
                )

            }

    }

    override fun getOrdersByUser(
        userId: String,
        callback: (Boolean, List<OrderModel>?) -> Unit
    ) {

        database
            .orderByChild("userId")
            .equalTo(userId)
            .addListenerForSingleValueEvent(
                object : ValueEventListener {
                    override fun onDataChange(snapshot: DataSnapshot) {
                        val list = mutableListOf<OrderModel>()
                        for (child in snapshot.children) {
                            child.getValue(OrderModel::class.java)?.let {
                                list.add(it)
                            }
                        }
                        callback(
                            true,
                            list
                        )
                    }

                    override fun onCancelled(error: DatabaseError) {
                        callback(
                            false,
                            null
                        )
                    }
                }
            )
    }

    override fun getOrderById(
        orderId: String,
        callback: (Boolean, OrderModel?) -> Unit
    ) {
        database.child(orderId)
            .get()
            .addOnSuccessListener {
                callback(
                    true,
                    it.getValue(OrderModel::class.java)
                )
            }
            .addOnFailureListener {
                callback(false, null)
            }
    }

    override fun getAllOrders(
        callback: (Boolean, List<OrderModel>?) -> Unit
    ) {
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<OrderModel>()
                for (child in snapshot.children) {
                    val order = child.getValue(OrderModel::class.java)
                    order?.let {
                        list.add(it)
                    }
                }
                callback(true, list)
            }

            override fun onCancelled(error: DatabaseError) {
                callback(false, null)
            }
        })
    }
}
