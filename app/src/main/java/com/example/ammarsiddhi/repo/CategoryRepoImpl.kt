package com.example.ammarsiddhi.repo
import com.google.firebase.database.FirebaseDatabase
import com.example.ammarsiddhi.model.CategoryModel
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.ValueEventListener

class CategoryRepoImpl: CategroyRepo {
    private val database: FirebaseDatabase? by lazy {
        try {
            FirebaseDatabase.getInstance()
        } catch(e: Exception){
            null
        }
    }
    private val ref: DatabaseReference? by lazy {
        database?.getReference("Categories")
    }
    override fun addCategory(
        model: CategoryModel,
        callback: (Boolean, String) -> Unit
    ) {
        val currentRef = ref
        if (currentRef == null){
            callback(false,"Firebase not initialized")
            return
        }
        val id = currentRef.push().key.toString()
        model.categoryId = id
        currentRef.child(id).setValue(model).addOnCompleteListener {
            if (it.isSuccessful){
                callback(true,"Category added successfully")
            }else{
                callback(false,"${it.exception?.message}")
            }
        }

    }

    override fun updateCategory(
        model: CategoryModel,
        callback: (Boolean, String) -> Unit
    ) {
        ref?.child(model.categoryId)?.updateChildren(model.toMap())
            ?.addOnCompleteListener {

                if (it.isSuccessful) {
                    callback(true, "Category updated successfully")
                } else {
                    callback(false, "${it.exception?.message}")
                }

            }
    }

    override fun deleteCategory(
        id: String,
        callback: (Boolean, String) -> Unit
    ) {
        ref?.child(id)?.removeValue()?.addOnCompleteListener {

            if (it.isSuccessful) {
                callback(true, "Category deleted successfully")
            } else {
                callback(false, "${it.exception?.message}")
            }

        }

    }

    override fun getCategoryById(
        id: String,
        callback: (Boolean, CategoryModel?) -> Unit
    ) {
        ref?.child(id)?.addValueEventListener(
            object : ValueEventListener {
                override fun onDataChange(p0: DataSnapshot) {

                    if (p0.exists()){
                        val category = p0.getValue(CategoryModel::class.java)
                        category.let {
                            callback(true, it)
                        }
                    }
                    else{
                        callback(false,null)
                    }
                }
                override fun onCancelled(p0: DatabaseError) {
                    callback(false,null)
                }
            }
        )
    }

    override fun getAllCategory(callback: (Boolean, List<CategoryModel>?) -> Unit) {
        TODO("Not yet implemented")
    }
}