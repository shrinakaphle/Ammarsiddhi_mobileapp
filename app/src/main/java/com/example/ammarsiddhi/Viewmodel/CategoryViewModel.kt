package com.example.ammarsiddhi.Viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.ammarsiddhi.model.CategoryModel
import com.example.ammarsiddhi.repo.CategoryRepo

class CategoryViewModel(
    private val repo: CategoryRepo
) : ViewModel() {

    // Add Category
    fun addCategory(
        model: CategoryModel,
        callback: (Boolean, String) -> Unit
    ) {
        repo.addCategory(model, callback)
    }

    // Update Category
    fun updateCategory(
        model: CategoryModel,
        callback: (Boolean, String) -> Unit
    ) {
        repo.updateCategory(model, callback)
    }

    // Delete Category
    fun deleteCategory(
        id: String,
        callback: (Boolean, String) -> Unit
    ) {
        repo.deleteCategory(id, callback)
    }

    // Loading
    private val _loading = MutableLiveData<Boolean>()
    val loading: MutableLiveData<Boolean> get() = _loading

    // Single Category
    private val _category = MutableLiveData<CategoryModel?>()
    val category: MutableLiveData<CategoryModel?> get() = _category

    fun getCategoryById(id: String) {

        _loading.value = true

        repo.getCategoryById(id) { success, data ->

            _loading.value = false

            if (success) {
                _category.value = data
            } else {
                _category.value = null
            }
        }
    }

    // All Categories
    private val _categoryList = MutableLiveData<List<CategoryModel>>()
    val categoryList: MutableLiveData<List<CategoryModel>> get() = _categoryList

    fun getAllCategory() {

        _loading.value = true

        repo.getAllCategory { success, data ->

            _loading.value = false

            if (success) {
                _categoryList.value = data ?: emptyList()
            } else {
                _categoryList.value = emptyList()
            }
        }
    }
}