package com.example.ammarsiddhi

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ammarsiddhi.Viewmodel.CartViewModel
import com.example.ammarsiddhi.Viewmodel.OrderViewModel
import com.example.ammarsiddhi.model.OrderModel
import com.example.ammarsiddhi.repo.CartRepoImpl
import com.example.ammarsiddhi.repo.OrderRepoImpl
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme
import com.example.ammarsiddhi.ui.theme.GREEN
import com.google.firebase.auth.FirebaseAuth

class CheckoutActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val total = intent.getDoubleExtra("total", 0.0)

        setContent {

            AmmarsiddhiTheme {

                CheckoutScreen(total)

            }

        }

    }

}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    total: Double
) {

    var name by remember { mutableStateOf("") }

    var phone by remember { mutableStateOf("") }

    var address by remember { mutableStateOf("") }

    var paymentMethod by remember {
        mutableStateOf("Cash on Delivery")
    }
    val context = LocalContext.current

    val orderViewModel = remember {
        OrderViewModel(
            OrderRepoImpl()
        )
    }

    val cartViewModel = remember {
        CartViewModel(
            CartRepoImpl()
        )
    }

    val userId = FirebaseAuth.getInstance().currentUser?.uid ?: ""

    val cartList by cartViewModel.cartList.observeAsState(emptyList())

    LaunchedEffect(Unit) {
        cartViewModel.getCartItems(userId)
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        "Checkout",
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
                .padding(20.dp),

            verticalArrangement = Arrangement.spacedBy(15.dp)

        ) {

            OutlinedTextField(

                value = name,

                onValueChange = {
                    name = it
                },

                modifier = Modifier.fillMaxWidth(),

                label = {
                    Text("Customer Name")
                }

            )

            OutlinedTextField(

                value = phone,

                onValueChange = {
                    phone = it
                },

                modifier = Modifier.fillMaxWidth(),

                label = {
                    Text("Phone Number")
                }

            )

            OutlinedTextField(

                value = address,

                onValueChange = {
                    address = it
                },

                modifier = Modifier.fillMaxWidth(),

                label = {
                    Text("Delivery Address")
                }

            )

            Text(

                "Payment Method",

                fontWeight = FontWeight.Bold

            )

            Row {

                RadioButton(

                    selected = paymentMethod == "Cash on Delivery",

                    onClick = {

                        paymentMethod = "Cash on Delivery"

                    }

                )

                Text(
                    "Cash on Delivery"
                )

            }

            Row {

                RadioButton(

                    selected = paymentMethod == "eSewa",

                    onClick = {

                        paymentMethod = "eSewa"

                    }

                )

                Text(
                    "eSewa"
                )

            }

            Row {

                RadioButton(

                    selected = paymentMethod == "Khalti",

                    onClick = {

                        paymentMethod = "Khalti"

                    }

                )

                Text(
                    "Khalti"
                )

            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(

                "Total Amount",

                fontWeight = FontWeight.Bold,

                fontSize = 18.sp

            )

            Text(

                "Rs. $total",

                color = GREEN,

                fontWeight = FontWeight.Bold,

                fontSize = 28.sp

            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {

                    if (
                        name.isBlank() ||
                        phone.isBlank() ||
                        address.isBlank()
                    ) {

                        Toast.makeText(
                            context,
                            "Please fill all fields",
                            Toast.LENGTH_SHORT
                        ).show()

                        return@Button
                    }

                    val order = OrderModel(

                        userId = userId,

                        customerName = name,

                        phone = phone,

                        address = address,

                        paymentMethod = paymentMethod,

                        totalAmount = total,

                        items = cartList

                    )

                    orderViewModel.placeOrder(order) { success, message ->

                        Toast.makeText(
                            context,
                            message,
                            Toast.LENGTH_SHORT
                        ).show()

                        if (success) {
                            cartViewModel.clearCart(userId) { _, _ ->

                                Toast.makeText(
                                    context,
                                    "Order Placed Successfully",
                                    Toast.LENGTH_SHORT
                                ).show()

                                // Since MyOrdersActivity is not found, navigating back to UserHome
                                context.startActivity(
                                    Intent(
                                        context,
                                        UserHome::class.java
                                    )
                                )

                                (context as? android.app.Activity)?.finish()

                            }

                        }

                    }

                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = GREEN
                )

            ) {

                Text(
                    "Place Order"
                )

            }

        }

    }

}
