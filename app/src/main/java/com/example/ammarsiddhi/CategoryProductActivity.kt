package com.example.ammarsiddhi

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ammarsiddhi.Viewmodel.CartViewModel
import com.example.ammarsiddhi.Viewmodel.ProductViewModel
import com.example.ammarsiddhi.model.CartModel
import com.example.ammarsiddhi.model.ProductModel
import com.example.ammarsiddhi.repo.CartRepoImpl
import com.example.ammarsiddhi.repo.ProductRepoImpl
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme
import com.example.ammarsiddhi.ui.theme.GREEN
import com.google.firebase.auth.FirebaseAuth

class CategoryProductActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val categoryId = intent.getStringExtra("categoryId") ?: ""

        val categoryName = intent.getStringExtra("categoryName") ?: ""

        setContent {

            AmmarsiddhiTheme {

                CategoryProductScreen(
                    categoryId,
                    categoryName
                )

            }

        }

    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryProductScreen(

    categoryId: String,

    categoryName: String

) {
    val context = LocalContext.current
    val viewModel = remember {

        ProductViewModel(
            ProductRepoImpl()
        )

    }
    val cartViewModel = remember {
        CartViewModel(
            CartRepoImpl()
        )
    }

    val products by viewModel.productList.observeAsState(emptyList())

    LaunchedEffect(Unit) {

        viewModel.getProductsByCategory(categoryId)

    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(

                        text = categoryName,

                        fontWeight = FontWeight.Bold

                    )

                }

            )

        }

    ) { padding ->

        Surface(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)

        ) {
            LazyColumn {

                items(products) { product ->

                    ProductCard(
                        product = product,
                        cartViewModel = cartViewModel,
                        onClick = {

                            val intent = Intent(
                                context,
                                ProductDetailsActivity::class.java
                            )

                            intent.putExtra(
                                "productId",
                                product.productId
                            )

                            context.startActivity(intent)

                        }
                    )

                }

            }
        }

    }

}
@Composable
fun ProductCard(
    product: ProductModel,
    cartViewModel: CartViewModel,
    onClick: () -> Unit
) {
    val context = LocalContext.current
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp)
        ) {
            Card(
                modifier = Modifier.size(110.dp),
                shape = RoundedCornerShape(15.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFF5F5F5)
                )
            ) {

                AsyncImage(
                    model = product.imageUrl,
                    contentDescription = product.productName,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp),
                    contentScale = ContentScale.Fit
                )

            }

            Spacer(modifier = Modifier.width(15.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = product.productName,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = product.categoryName,
                    color = GREEN,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Rs. ${product.price}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = GREEN
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        val userId = FirebaseAuth.getInstance().currentUser?.uid
                        if (userId == null) {
                            Toast.makeText(context, "Please login first", Toast.LENGTH_SHORT).show()
                            return@Button
                        }

                        val cart = CartModel(
                            userId = userId,
                            productId = product.productId,
                            productName = product.productName,
                            productImage = product.imageUrl,
                            categoryName = product.categoryName,
                            price = product.price,
                            quantity = 1,
                            totalPrice = product.price
                        )

                        cartViewModel.addToCart(cart) { _, message ->
                            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = GREEN),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Add to Cart")
                }
            }
        }
    }
}
