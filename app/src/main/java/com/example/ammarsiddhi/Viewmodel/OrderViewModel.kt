package com.example.ammarsiddhi.Viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.ammarsiddhi.model.OrderModel
import com.example.ammarsiddhi.repo.OrderRepo

class OrderViewModel(
    private val repo: OrderRepo
) : ViewModel() {

    // Loading
    private val _loading = MutableLiveData<Boolean>()
    val loading: MutableLiveData<Boolean> get() = _loading

    // Order List
    private val _orderList = MutableLiveData<List<OrderModel>>()
    val orderList: MutableLiveData<List<OrderModel>> get() = _orderList

    // Selected Order
    private val _selectedOrder = MutableLiveData<OrderModel?>()
    val selectedOrder: LiveData<OrderModel?> get() = _selectedOrder

    // Place Order
    fun placeOrder(
        order: OrderModel,
        callback: (Boolean, String) -> Unit
    ) {
        _loading.value = true
        repo.placeOrder(order) { success, message ->
            _loading.value = false
            callback(success, message)
        }
    }

    // Get User Orders
    fun getOrdersByUser(userId: String) {
        _loading.value = true
        repo.getOrdersByUser(userId) { success, data ->
            _loading.value = false
            if (success) {
                _orderList.value = data ?: emptyList()
            } else {
                _orderList.value = emptyList()
            }
        }
    }

    // Get Order By Id
    fun getOrderById(orderId: String) {
        repo.getOrderById(orderId) { success, data ->
            if (success) {
                _selectedOrder.value = data
            }
        }
    }
    fun getAllOrders() {

        _loading.value = true

        repo.getAllOrders { success, data ->

            _loading.value = false

            if (success) {

                _orderList.value = data ?: emptyList()

            } else {

                _orderList.value = emptyList()

            }

        }

    }
}
