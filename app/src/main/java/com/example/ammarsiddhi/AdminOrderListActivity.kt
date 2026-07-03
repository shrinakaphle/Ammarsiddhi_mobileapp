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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ammarsiddhi.Viewmodel.OrderViewModel
import com.example.ammarsiddhi.model.OrderModel
import com.example.ammarsiddhi.repo.OrderRepoImpl
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme
import com.example.ammarsiddhi.ui.theme.GREEN
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AdminOrderListActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AmmarsiddhiTheme {
                AdminOrderListScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminOrderListScreen() {
    val context = LocalContext.current
    val viewModel = remember {
        OrderViewModel(OrderRepoImpl())
    }
    val orders by viewModel.orderList.observeAsState(emptyList())
    val loading by viewModel.loading.observeAsState(false)

    LaunchedEffect(Unit) {
        viewModel.getAllOrders()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Manage Orders", fontWeight = FontWeight.Bold)
                }
            )
        }
    ) { padding ->
        when {
            loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = GREEN)
                }
            }
            orders.isEmpty() -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No orders available", color = Color.Gray)
                }
            }
            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentPadding = PaddingValues(15.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(orders) { order ->
                        AdminOrderCard(
                            order = order,
                            onClick = {
                                val intent = Intent(context, AdminOrderDetailsActivity::class.java)
                                intent.putExtra("orderId", order.orderId)
                                context.startActivity(intent)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AdminOrderCard(
    order: OrderModel,
    onClick: () -> Unit
) {
    val formatter = remember { SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault()) }

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Order ID: ${order.orderId.takeLast(8).uppercase()}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    Text(
                        text = formatter.format(Date(order.orderDate)),
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }
                
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = when (order.status) {
                        "Pending" -> Color(0xFFFFF3E0)
                        "Delivered" -> Color(0xFFE8F5E9)
                        else -> Color(0xFFE3F2FD)
                    }
                ) {
                    Text(
                        text = order.status,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        color = when (order.status) {
                            "Pending" -> Color(0xFFFF9800)
                            "Delivered" -> GREEN
                            else -> Color(0xFF2196F3)
                        },
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text(text = "Customer", color = Color.Gray, fontSize = 12.sp)
                    Text(text = order.customerName, fontWeight = FontWeight.Medium)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(text = "Total Amount", color = Color.Gray, fontSize = 12.sp)
                    Text(
                        text = "Rs. ${order.totalAmount}",
                        color = GREEN,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 18.sp
                    )
                }
            }
        }
    }
}
