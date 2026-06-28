package com.example.ammarsiddhi.model

data class CategoryModel(
    var categoryId: String = "",

    var categoryName: String = "",

    var description: String = "",

    var imageUrl: String = "",

    var isActive: Boolean = true
){
    fun toMap(): Map<String, Any> {
        return mapOf(

            "categoryId" to categoryId,

            "categoryName" to categoryName,

            "description" to description,

            "imageUrl" to imageUrl,

            "isActive" to isActive

        )
    }
}


