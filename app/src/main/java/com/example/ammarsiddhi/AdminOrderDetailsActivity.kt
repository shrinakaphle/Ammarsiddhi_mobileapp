package com.example.ammarsiddhi

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ammarsiddhi.Viewmodel.OrderViewModel
import com.example.ammarsiddhi.repo.OrderRepoImpl
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme
import com.example.ammarsiddhi.ui.theme.GREEN

class AdminOrderDetailsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val orderId = intent.getStringExtra("orderId") ?: ""
        setContent {
            AmmarsiddhiTheme {
                AdminOrderDetailsScreen(orderId)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminOrderDetailsScreen(orderId: String) {
    val viewModel = remember { OrderViewModel(OrderRepoImpl()) }
    val order by viewModel.selectedOrder.observeAsState()

    LaunchedEffect(orderId) {
        viewModel.getOrderById(orderId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Order Details", fontWeight = FontWeight.Bold) }
            )
        }
    ) { padding ->
        order?.let { o ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF9F9F9))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Customer Info", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = GREEN)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Name: ${o.customerName}")
                        Text("Phone: ${o.phone}")
                        Text("Address: ${o.address}")
                        Spacer(modifier = Modifier.height(12.dp))
                        Text("Order Summary", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = GREEN)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Status: ${o.status}")
                        Text("Payment: ${o.paymentMethod}")
                        Text("Total Amount: Rs. ${o.totalAmount}", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
                Text("Items Ordered", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))

                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(o.items) { item ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(item.productName, fontWeight = FontWeight.Medium)
                                Text("Qty: ${item.quantity}", color = Color.Gray, fontSize = 14.sp)
                            }
                            Text("Rs. ${item.totalPrice}", fontWeight = FontWeight.Bold)
                        }
                        HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))
                    }
                }
            }
        } ?: Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = GREEN)
        }
    }
}
