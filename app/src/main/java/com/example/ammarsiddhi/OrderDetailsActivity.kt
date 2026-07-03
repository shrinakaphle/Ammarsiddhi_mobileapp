package com.example.ammarsiddhi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ammarsiddhi.Viewmodel.OrderViewModel
import com.example.ammarsiddhi.repo.OrderRepoImpl
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme

class OrderDetailsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        val orderId = intent.getStringExtra("orderId") ?: ""

        setContent {

            AmmarsiddhiTheme {

                OrderDetailsScreen(
                    orderId = orderId
                )

            }

        }

    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrderDetailsScreen(
    orderId: String
) {

    val viewModel = remember {

        OrderViewModel(
            OrderRepoImpl()
        )

    }

    val order by viewModel.selectedOrder.observeAsState()

    LaunchedEffect(Unit) {

        viewModel.getOrderById(orderId)

    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        "Order Details",
                        fontWeight = FontWeight.Bold
                    )

                }

            )

        }

    ) { padding ->

        order?.let {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
            ) {

                Text("Order ID: ${it.orderId}")
                Text("Status: ${it.status}")
                Text("Total: Rs. ${it.totalAmount}")
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text("Items:", fontWeight = FontWeight.Bold)
                
                LazyColumn {
                    items(it.items) { item ->
                        Text("${item.productName} x ${item.quantity}")
                    }
                }

            }

        }

    }

}
