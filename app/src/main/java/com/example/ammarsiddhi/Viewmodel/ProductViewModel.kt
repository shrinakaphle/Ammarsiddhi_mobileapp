package com.example.ammarsiddhi.Viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.ammarsiddhi.model.ProductModel
import com.example.ammarsiddhi.repo.ProductRepo

class ProductViewModel(
    private val repo: ProductRepo
) : ViewModel() {

    // Loading
    private val _loading = MutableLiveData<Boolean>()
    val loading: MutableLiveData<Boolean> get() = _loading

    // Single Product
    private val _product = MutableLiveData<ProductModel?>()
    val product: MutableLiveData<ProductModel?> get() = _product

    // Product List
    private val _productList = MutableLiveData<List<ProductModel>>()
    val productList: MutableLiveData<List<ProductModel>> get() = _productList

    // Add Product
    fun addProduct(
        model: ProductModel,
        callback: (Boolean, String) -> Unit
    ) {
        repo.addProduct(model, callback)
    }

    // Update Product
    fun updateProduct(
        model: ProductModel,
        callback: (Boolean, String) -> Unit
    ) {
        repo.updateProduct(model, callback)
    }

    // Delete Product
    fun deleteProduct(
        id: String,
        callback: (Boolean, String) -> Unit
    ) {
        repo.deleteProduct(id, callback)
    }

    // Get Product By Id
    fun getProductById(id: String) {

        _loading.value = true

        repo.getProductById(id) { success, data ->

            _loading.value = false

            if (success) {
                _product.value = data
            } else {
                _product.value = null
            }
        }
    }

    // Get All Products
    fun getAllProducts() {

        _loading.value = true

        repo.getAllProducts { success, data ->

            _loading.value = false

            if (success) {
                _productList.value = data ?: emptyList()
            } else {
                _productList.value = emptyList()
            }


        }
    }

    fun getProductsByCategory(

        categoryId: String

    ) {

        _loading.value = true

        repo.getProductsByCategory(categoryId) { success, data ->

            _loading.value = false

            if (success) {

                _productList.value = data ?: emptyList()

            } else {

                _productList.value = emptyList()

            }

        }

    }
}