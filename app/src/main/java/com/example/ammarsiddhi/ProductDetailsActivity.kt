package com.example.ammarsiddhi

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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

class ProductDetailsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val productId = intent.getStringExtra("productId") ?: ""
        setContent {
            AmmarsiddhiTheme {
                ProductDetailsScreen(
                    productId = productId
                )
            }
        }
    }

    @Composable
    fun ProductDetailsScreen(
        productId: String
    ) {

        val viewModel = remember {

            ProductViewModel(
                ProductRepoImpl()
            )

        }

        val product by viewModel.product.observeAsState()

        LaunchedEffect(Unit) {

            viewModel.getProductById(productId)

        }

        product?.let {

            ProductDetailsContent(it)

        }

    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun ProductDetailsContent(
        product: ProductModel
    ) {
        val context = LocalContext.current

        val cartViewModel = remember {
            CartViewModel(
                CartRepoImpl()
            )
        }

        var quantity by remember {
            mutableStateOf(1)
        }

        Scaffold(

            topBar = {

                TopAppBar(

                    title = {

                        Text(
                            "Product Details",
                            fontWeight = FontWeight.Bold
                        )

                    }

                )

            }

        ) { padding ->

            Column(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())

            ) {

                Card(

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(320.dp)
                        .padding(16.dp),

                    shape = RoundedCornerShape(20.dp),

                    elevation = CardDefaults.cardElevation(8.dp)

                ) {

                    AsyncImage(

                        model = product.imageUrl,

                        contentDescription = null,

                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),

                        contentScale = ContentScale.Fit

                    )

                }

                Column(

                    modifier = Modifier.padding(horizontal = 20.dp)

                ) {

                    Text(

                        text = product.productName,

                        fontSize = 28.sp,

                        fontWeight = FontWeight.Bold

                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(

                        text = product.categoryName,

                        color = GREEN,

                        fontWeight = FontWeight.Medium,

                        fontSize = 16.sp

                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Text(

                        text = "Rs. ${product.price}",

                        color = GREEN,

                        fontSize = 30.sp,

                        fontWeight = FontWeight.Bold

                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Card(

                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFFF5FFF4)
                        )

                    ) {

                        Text(

                            text = "Stock Available : ${product.stock}",

                            modifier = Modifier.padding(14.dp),

                            color = GREEN,

                            fontWeight = FontWeight.Bold

                        )

                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(

                        "Description",

                        fontWeight = FontWeight.Bold,

                        fontSize = 20.sp

                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(

                        text = product.description,

                        color = Color.Gray,

                        lineHeight = 24.sp

                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        "Quantity",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        IconButton(
                            onClick = {
                                if (quantity > 1)
                                    quantity--
                            }
                        ) {

                            Icon(
                                Icons.Default.Remove,
                                null
                            )

                        }

                        Text(
                            text = quantity.toString(),
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 18.dp)
                        )

                        IconButton(
                            onClick = {

                                if (quantity < product.stock)
                                    quantity++

                            }
                        ) {

                            Icon(
                                Icons.Default.Add,
                                null
                            )

                        }

                    }

                    Spacer(modifier = Modifier.height(25.dp))

                    Button(

                        onClick = {

                            val userId =
                                FirebaseAuth.getInstance().currentUser?.uid

                            if (userId == null) {

                                Toast.makeText(
                                    context,
                                    "Please Login",
                                    Toast.LENGTH_SHORT
                                ).show()

                                return@Button

                            }

                            val cart = CartModel(

                                userId = userId,

                                productId = product.productId,

                                productName = product.productName,

                                productImage = product.imageUrl,

                                categoryName = product.categoryName,

                                price = product.price,

                                quantity = quantity,

                                totalPrice = product.price * quantity

                            )

                            cartViewModel.addToCart(cart) { success, message ->

                                Toast.makeText(
                                    context,
                                    message,
                                    Toast.LENGTH_SHORT
                                ).show()

                            }

                        },

                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),

                        colors = ButtonDefaults.buttonColors(
                            containerColor = GREEN
                        ),

                        shape = RoundedCornerShape(15.dp)

                    ) {

                        Icon(
                            Icons.Default.ShoppingCart,
                            null
                        )

                        Spacer(modifier = Modifier.width(8.dp))

                        Text(
                            "Add To Cart"
                        )

                    }

                    Spacer(modifier = Modifier.height(20.dp))

                }

            }

        }

    }
}
