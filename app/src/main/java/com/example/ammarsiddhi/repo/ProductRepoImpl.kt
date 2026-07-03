package com.example.ammarsiddhi.repo



import com.example.ammarsiddhi.model.ProductModel
import com.google.firebase.database.*

class ProductRepoImpl : ProductRepo {

    private val database by lazy {
        FirebaseDatabase.getInstance()
    }

    private val ref by lazy {
        database.getReference("Products")
    }

    override fun addProduct(
        model: ProductModel,
        callback: (Boolean, String) -> Unit
    ) {

        val id = ref.push().key.toString()

        model.productId = id

        ref.child(id)
            .setValue(model)
            .addOnCompleteListener {

                if (it.isSuccessful) {

                    callback(true, "Product Added Successfully")

                } else {

                    callback(false, it.exception?.message ?: "Error")

                }

            }

    }

    override fun updateProduct(
        model: ProductModel,
        callback: (Boolean, String) -> Unit
    ) {

        ref.child(model.productId)
            .updateChildren(model.toMap())
            .addOnCompleteListener {

                if (it.isSuccessful) {

                    callback(true, "Product Updated Successfully")

                } else {

                    callback(false, it.exception?.message ?: "Error")

                }

            }

    }

    override fun deleteProduct(
        id: String,
        callback: (Boolean, String) -> Unit
    ) {

        ref.child(id)
            .removeValue()
            .addOnCompleteListener {

                if (it.isSuccessful) {

                    callback(true, "Product Deleted Successfully")

                } else {

                    callback(false, it.exception?.message ?: "Error")

                }

            }

    }

    override fun getProductById(
        id: String,
        callback: (Boolean, ProductModel?) -> Unit
    ) {

        ref.child(id)
            .addListenerForSingleValueEvent(object : ValueEventListener {

                override fun onDataChange(snapshot: DataSnapshot) {

                    if (snapshot.exists()) {

                        val product =
                            snapshot.getValue(ProductModel::class.java)

                        callback(true, product)

                    } else {

                        callback(false, null)

                    }

                }

                override fun onCancelled(error: DatabaseError) {

                    callback(false, null)

                }

            })

    }

    override fun getAllProducts(
        callback: (Boolean, List<ProductModel>?) -> Unit
    ) {

        ref.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                val list = mutableListOf<ProductModel>()

                for (child in snapshot.children) {

                    val product =
                        child.getValue(ProductModel::class.java)

                    product?.let {

                        list.add(it)

                    }

                }

                callback(true, list)

            }

            override fun onCancelled(error: DatabaseError) {

                callback(false, null)

            }

        })

    }


    override fun getProductsByCategory(

        categoryId: String,

        callback: (Boolean, List<ProductModel>?) -> Unit

    ) {

        ref

            .orderByChild("categoryId")

            .equalTo(categoryId)

            .addListenerForSingleValueEvent(

                object : ValueEventListener {

                    override fun onDataChange(snapshot: DataSnapshot) {

                        val list = mutableListOf<ProductModel>()

                        for (child in snapshot.children) {

                            child.getValue(ProductModel::class.java)?.let {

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
}