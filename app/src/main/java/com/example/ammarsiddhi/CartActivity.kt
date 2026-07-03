package com.example.ammarsiddhi

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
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
import com.example.ammarsiddhi.model.CartModel
import com.example.ammarsiddhi.repo.CartRepoImpl
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme
import com.example.ammarsiddhi.ui.theme.GREEN
import com.google.firebase.auth.FirebaseAuth

class CartActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AmmarsiddhiTheme {
                CartScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen() {
    val viewModel = remember {
        CartViewModel(CartRepoImpl())
    }
    val cartList by viewModel.cartList.observeAsState(emptyList())
    val total = cartList.sumOf { it.totalPrice }
    val uid = FirebaseAuth.getInstance().currentUser?.uid

    LaunchedEffect(Unit) {
        uid?.let {
            viewModel.getCartItems(it)
        }
    }
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("My Cart")
                }
            )
        },
        bottomBar = {

            Surface(
                shadowElevation = 10.dp,
                color = Color.White
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 20.dp, vertical = 15.dp),

                    horizontalArrangement = Arrangement.SpaceBetween,

                    verticalAlignment = Alignment.CenterVertically

                ) {

                    Column {

                        Text(
                            text = "Total Amount",
                            color = Color.Gray,
                            fontSize = 14.sp
                        )

                        Text(
                            text = "Rs. $total",
                            color = GREEN,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold
                        )

                    }
                    val totalPrice = cartList.sumOf { it.totalPrice }
                    Button(
                        onClick = {

                            val intent = Intent(
                                context,
                                CheckoutActivity::class.java
                            )

                            intent.putExtra(
                                "total",
                                totalPrice
                            )

                            context.startActivity(intent)

                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GREEN
                        )
                    ) {
                        Text("Checkout")
                    }
                }

            }

        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = if (cartList.isEmpty()) Alignment.Center else Alignment.TopCenter
        ) {
            if (cartList.isEmpty()) {
                Text("No Items Yet")
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(cartList) { cart ->
                        CartItem(cart, viewModel)
                    }
                }
            }
        }
    }
}

@Composable
fun CartItem(
    cart: CartModel,
    viewModel: CartViewModel
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(15.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = cart.productImage,
                contentDescription = null,
                modifier = Modifier
                    .size(90.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(15.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = cart.productName,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = cart.categoryName,
                    color = GREEN,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(5.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Rs. ${cart.price}",
                        fontWeight = FontWeight.SemiBold
                    )

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = {
                                if (cart.quantity > 1) {
                                    val updated = cart.copy(
                                        quantity = cart.quantity - 1,
                                        totalPrice = (cart.quantity - 1) * cart.price
                                    )
                                    viewModel.updateCartItem(updated) { success, _ ->
                                        if (success) viewModel.getCartItems(cart.userId)
                                    }
                                }
                            }
                        ) {
                            Icon(Icons.Default.Remove, contentDescription = null, tint = GREEN)
                        }

                        Text(
                            text = cart.quantity.toString(),
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )

                        IconButton(
                            onClick = {
                                val updated = cart.copy(
                                    quantity = cart.quantity + 1,
                                    totalPrice = (cart.quantity + 1) * cart.price
                                )
                                viewModel.updateCartItem(updated) { success, _ ->
                                    if (success) viewModel.getCartItems(cart.userId)
                                }
                            }
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null, tint = GREEN)
                        }
                    }
                }

                TextButton(
                    onClick = {
                        viewModel.removeCartItem(cart.cartId) { success, _ ->
                            if (success) viewModel.getCartItems(cart.userId)
                        }
                    },
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = null,
                        tint = Color.Red,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Remove", color = Color.Red, fontSize = 14.sp)
                }
            }
        }
    }
}
