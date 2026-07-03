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
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ammarsiddhi.Viewmodel.OrderViewModel
import com.example.ammarsiddhi.model.OrderModel
import com.example.ammarsiddhi.repo.OrderRepoImpl
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme
import com.example.ammarsiddhi.ui.theme.GREEN
import com.google.firebase.auth.FirebaseAuth

class MyOrdersActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            AmmarsiddhiTheme {

                MyOrdersScreen()

            }

        }

    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyOrdersScreen() {

    val context = LocalContext.current

    val viewModel = remember {

        OrderViewModel(
            OrderRepoImpl()
        )

    }

    val uid = FirebaseAuth
        .getInstance()
        .currentUser
        ?.uid ?: ""

    val orders by viewModel.orderList.observeAsState(emptyList())

    LaunchedEffect(Unit) {

        viewModel.getOrdersByUser(uid)

    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        "My Orders",
                        fontWeight = FontWeight.Bold
                    )

                }

            )

        }

    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(15.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(orders) { order ->

                OrderCard(
                    order = order,
                    onClick = {

                        val intent = Intent(
                            context,
                            OrderDetailsActivity::class.java
                        )

                        intent.putExtra(
                            "orderId",
                            order.orderId
                        )

                        context.startActivity(intent)

                    }
                )

            }

        }

    }

}

@Composable
fun OrderCard(
    order: OrderModel,
    onClick: () -> Unit
) {

    val configuration = LocalConfiguration.current
    val locale = configuration.locales[0]
    val formatter = remember(locale) {
        java.text.SimpleDateFormat("dd MMM yyyy", locale)
    }

    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Column {

                    Text(
                        text = "My Order",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = GREEN
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = formatter.format(
                            java.util.Date(order.orderDate)
                        ),
                        color = Color.Gray,
                        fontSize = 13.sp
                    )

                }

                Surface(
                    shape = RoundedCornerShape(50),
                    color = when (order.status) {

                        "Pending" -> Color(0xFFFFF3E0)

                        "Delivered" -> Color(0xFFE8F5E9)

                        else -> Color(0xFFE3F2FD)

                    }
                ) {

                    Text(
                        text = order.status,
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 6.dp
                        ),
                        color = when (order.status) {

                            "Pending" -> Color(0xFFFF9800)

                            "Delivered" -> GREEN

                            else -> Color.Blue

                        },
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )

                }

            }

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 14.dp),
                color = Color(0xFFEAEAEA)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Column {

                    Text(
                        text = "Items",
                        color = Color.Gray,
                        fontSize = 13.sp
                    )

                    Text(
                        text = "${order.items.size}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )

                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "Payment",
                        color = Color.Gray,
                        fontSize = 13.sp
                    )

                    Text(
                        text = order.paymentMethod,
                        fontWeight = FontWeight.SemiBold
                    )

                }

                Column(
                    horizontalAlignment = Alignment.End
                ) {

                    Text(
                        text = "Total",
                        color = Color.Gray,
                        fontSize = 13.sp
                    )

                    Text(
                        text = "Rs. ${order.totalAmount}",
                        color = GREEN,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )

                }

            }

            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = onClick,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = GREEN
                )
            ) {

                Text(
                    "View Order Details",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )

            }

        }

    }

}
