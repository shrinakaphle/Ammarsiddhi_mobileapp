package com.example.ammarsiddhi.repo

import com.example.ammarsiddhi.model.CartModel

interface CartRepo {

    fun addToCart(
        cart: CartModel,
        callback: (Boolean, String) -> Unit
    )

    fun getCartItems(
        userId: String,
        callback: (Boolean, List<CartModel>?) -> Unit
    )

    fun updateCartItem(
        cart: CartModel,
        callback: (Boolean, String) -> Unit
    )

    fun removeCartItem(
        cartId: String,
        callback: (Boolean, String) -> Unit
    )
    fun clearCart(
        userId: String,
        callback: (Boolean, String) -> Unit
    )

}
