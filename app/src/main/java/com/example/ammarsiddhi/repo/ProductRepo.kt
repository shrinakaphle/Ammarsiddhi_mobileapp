package com.example.ammarsiddhi.repo

import com.example.ammarsiddhi.model.ProductModel

interface ProductRepo {

    fun addProduct(
        model: ProductModel,
        callback: (Boolean, String) -> Unit
    )

    fun updateProduct(
        model: ProductModel,
        callback: (Boolean, String) -> Unit
    )

    fun deleteProduct(
        id: String,
        callback: (Boolean, String) -> Unit
    )

    fun getProductById(
        id: String,
        callback: (Boolean, ProductModel?) -> Unit
    )

    fun getAllProducts(
        callback: (Boolean, List<ProductModel>?) -> Unit
    )
    fun getProductsByCategory(
        categoryId: String,
        callback: (Boolean, List<ProductModel>?) -> Unit
    )

}