package com.example.ammarsiddhi.repo

import com.example.ammarsiddhi.model.CartModel
import com.google.firebase.database.*

class CartRepoImpl : CartRepo {

    private val database =
        FirebaseDatabase.getInstance().getReference("Cart")

    override fun addToCart(
        cart: CartModel,
        callback: (Boolean, String) -> Unit
    ) {

        val id = database.push().key ?: return

        cart.cartId = id

        database.child(id)
            .setValue(cart)
            .addOnSuccessListener {

                callback(true, "Added to Cart")

            }
            .addOnFailureListener {

                callback(false, it.message ?: "Error")

            }

    }

    override fun getCartItems(
        userId: String,
        callback: (Boolean, List<CartModel>?) -> Unit
    ) {

        database.orderByChild("userId")
            .equalTo(userId)
            .addListenerForSingleValueEvent(

                object : ValueEventListener {

                    override fun onDataChange(snapshot: DataSnapshot) {

                        val list = mutableListOf<CartModel>()

                        for (child in snapshot.children) {

                            child.getValue(CartModel::class.java)
                                ?.let {

                                    list.add(it)

                                }

                        }

                        callback(true, list)

                    }

                    override fun onCancelled(error: DatabaseError) {

                        callback(false, null)

                    }

                }

            )

    }

    override fun updateCartItem(
        cart: CartModel,
        callback: (Boolean, String) -> Unit
    ) {

        database.child(cart.cartId)
            .setValue(cart)
            .addOnSuccessListener {

                callback(true, "Updated")

            }
            .addOnFailureListener {

                callback(false, it.message ?: "Error")

            }

    }

    override fun removeCartItem(
        cartId: String,
        callback: (Boolean, String) -> Unit
    ) {

        database.child(cartId)
            .removeValue()
            .addOnSuccessListener {

                callback(true, "Deleted")

            }
            .addOnFailureListener {

                callback(false, it.message ?: "Error")

            }

    }
    override fun clearCart(
        userId: String,
        callback: (Boolean, String) -> Unit
    ) {

        database
            .orderByChild("userId")
            .equalTo(userId)
            .addListenerForSingleValueEvent(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    snapshot.children.forEach {

                        it.ref.removeValue()

                    }

                    callback(true, "Cart Cleared")

                }

                override fun onCancelled(error: DatabaseError) {

                    callback(false, error.message)

                }

            })

    }


}