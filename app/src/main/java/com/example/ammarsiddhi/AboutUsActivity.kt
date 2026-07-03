package com.example.ammarsiddhi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme
import com.example.ammarsiddhi.ui.theme.GREEN

class AboutUsActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            AmmarsiddhiTheme {
                AboutUsScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutUsScreen() {

    Scaffold(

        topBar = {

            CenterAlignedTopAppBar(

                title = {

                    Text(
                        "About Ammarsiddhi",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )

                },

                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = GREEN
                )

            )

        }

    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),

            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Box(

                modifier = Modifier
                    .size(100.dp)
                    .background(GREEN, CircleShape),

                contentAlignment = Alignment.Center

            ) {

                Icon(

                    Icons.Default.ShoppingCart,

                    null,

                    tint = Color.White,

                    modifier = Modifier.size(55.dp)

                )

            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                "Ammarsiddhi",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = GREEN
            )

            Text(
                "Fresh Products • Trusted Farmers",
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(25.dp))

            AboutCard(
                title = "Our Mission",
                body = "Ammarsiddhi connects farmers directly with customers through an easy-to-use digital marketplace, ensuring fresh, quality agricultural products at fair prices."
            )

            AboutCard(
                title = "Why Choose Us?",
                body =
                    "• Fresh Organic Products\n\n" +
                            "• Trusted Local Farmers\n\n" +
                            "• Secure Ordering\n\n" +
                            "• Fast Delivery\n\n" +
                            "• Easy Shopping Experience"
            )

            AboutCard(
                title = "Our Vision",
                body = "To become Nepal's most trusted digital agricultural marketplace by connecting local farmers and customers through technology, promoting fresh products, fair pricing, and sustainable farming."
            )

            Spacer(modifier = Modifier.height(25.dp))

            ContactItem(Icons.Default.Call, "98XXXXXXXX")

            ContactItem(Icons.Default.Email, "support@ammarsiddhi.com")

            ContactItem(Icons.Default.LocationOn, "Kathmandu, Nepal")

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                "Version 1.0",
                color = Color.Gray
            )

        }

    }

}

@Composable
fun AboutCard(
    title: String,
    body: String
) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF6FFF5)
        )

    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Text(
                title,
                fontWeight = FontWeight.Bold,
                color = GREEN,
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                body,
                lineHeight = 24.sp
            )

        }

    }

}

@Composable
fun ContactItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String
) {

    Row(

        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),

        verticalAlignment = Alignment.CenterVertically

    ) {

        Icon(
            icon,
            null,
            tint = GREEN
        )

        Spacer(modifier = Modifier.width(15.dp))

        Text(
            text,
            fontSize = 16.sp
        )

    }

}