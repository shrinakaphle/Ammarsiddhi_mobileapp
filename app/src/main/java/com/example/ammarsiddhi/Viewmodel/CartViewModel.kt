package com.example.ammarsiddhi.Viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.ammarsiddhi.model.CartModel
import com.example.ammarsiddhi.repo.CartRepo

class CartViewModel(
    private val repo: CartRepo
) : ViewModel() {

    // Loading
    private val _loading = MutableLiveData<Boolean>()
    val loading: MutableLiveData<Boolean> get() = _loading

    // Cart List
    private val _cartList = MutableLiveData<List<CartModel>>()
    val cartList: MutableLiveData<List<CartModel>> get() = _cartList

    // Add to Cart
    fun addToCart(
        cart: CartModel,
        callback: (Boolean, String) -> Unit
    ) {
        repo.addToCart(cart, callback)
    }

    // Get Cart Items
    fun getCartItems(userId: String) {

        _loading.value = true

        repo.getCartItems(userId) { success, data ->

            _loading.value = false

            if (success) {

                _cartList.value = data ?: emptyList()

            } else {

                _cartList.value = emptyList()

            }

        }

    }

    // Update Cart
    fun updateCartItem(
        cart: CartModel,
        callback: (Boolean, String) -> Unit
    ) {

        repo.updateCartItem(cart, callback)

    }

    // Remove Item
    fun removeCartItem(
        cartId: String,
        callback: (Boolean, String) -> Unit
    ) {

        repo.removeCartItem(cartId, callback)

    }
    fun clearCart(
        userId: String,
        callback: (Boolean, String) -> Unit
    ) {

        repo.clearCart(userId) { success, message ->

            callback(success, message)

        }

    }

}