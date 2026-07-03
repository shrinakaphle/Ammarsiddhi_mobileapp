package com.example.ammarsiddhi

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme
import com.example.ammarsiddhi.ui.theme.GREEN
import com.google.firebase.auth.FirebaseAuth

class UserProfileActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            AmmarsiddhiTheme {

                UserProfileScreen(

                    onOrders = {
                        startActivity(
                            Intent(this, MyOrdersActivity::class.java)
                        )
                    },

                    onAddress = {

                    },

                    onContact = {

                    },

                    onAbout = {
                        startActivity(
                            Intent(this, AboutUsActivity::class.java)
                        )
                    },

                    onLogout = {

                        FirebaseAuth.getInstance().signOut()

                        startActivity(
                            Intent(this, Login::class.java)
                        )

                        finish()

                    }

                )

            }

        }

    }

}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserProfileScreen(

    onOrders: () -> Unit,

    onAddress: () -> Unit,

    onContact: () -> Unit,

    onAbout: () -> Unit,

    onLogout: () -> Unit

) {

    val user = FirebaseAuth.getInstance().currentUser

    Scaffold(

        topBar = {

            CenterAlignedTopAppBar(

                title = {

                    Text(
                        "My Profile",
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

        ) {

            Box(

                modifier = Modifier
                    .size(90.dp)
                    .shadow(
                        elevation = 10.dp,
                        shape = CircleShape
                    )
                    .background(
                        GREEN,
                        CircleShape
                    )
                    .align(Alignment.CenterHorizontally),

                contentAlignment = Alignment.Center

            ) {

                Icon(

                    Icons.Default.Person,

                    null,

                    tint = Color.White,

                    modifier = Modifier.size(50.dp)

                )

            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(

                text = user?.displayName ?: "Customer",

                fontSize = 22.sp,

                fontWeight = FontWeight.Bold,

                modifier = Modifier.align(Alignment.CenterHorizontally)

            )

            Text(

                text = user?.email ?: "",

                color = Color.Gray,

                modifier = Modifier.align(Alignment.CenterHorizontally)

            )

            Spacer(modifier = Modifier.height(30.dp))
            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Welcome to Ammarsiddhi 🌾",
                color = GREEN,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(24.dp))

            ProfileItem(
                Icons.Default.ShoppingBag,
                "My Orders",
                onOrders
            )

            ProfileItem(
                Icons.Default.LocationOn,
                "My Address",
                onAddress
            )

            ProfileItem(
                Icons.Default.Phone,
                "Contact Us",
                onContact
            )

            ProfileItem(
                Icons.Default.Info,
                "About Ammarsiddhi",
                onClick = onAbout
            )

            ProfileItem(
                Icons.Default.Logout,
                "Logout",
                onLogout
            )

        }

    }

}
@Composable
fun ProfileItem(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit
) {

    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(
            1.dp,
            GREEN.copy(alpha = 0.25f)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 5.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF7FFF6)
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(
                        GREEN.copy(alpha = 0.12f),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = GREEN,
                    modifier = Modifier.size(24.dp)
                )

            }

            Spacer(modifier = Modifier.width(18.dp))

            Text(
                text = title,
                modifier = Modifier.weight(1f),
                fontWeight = FontWeight.SemiBold,
                fontSize = 17.sp,
                color = Color.Black
            )

            Icon(
                imageVector = Icons.Default.KeyboardArrowRight,
                contentDescription = null,
                tint = GREEN
            )

        }

    }

}
