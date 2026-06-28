package com.example.ammarsiddhi.repo

import com.example.ammarsiddhi.model.CategoryModel

interface CategroyRepo {

    fun addCategory(
        model: CategoryModel,
        callback: (Boolean, String) -> Unit
    )

    fun updateCategory(
        model: CategoryModel,
        callback: (Boolean, String) -> Unit
    )

    fun deleteCategory(
        id: String,
        callback: (Boolean, String) -> Unit
    )

    fun getCategoryById(
        id: String,
        callback: (Boolean, CategoryModel?) -> Unit
    )

    fun getAllCategory(
        callback: (Boolean, List<CategoryModel>?) -> Unit
    )
}
