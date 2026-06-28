package com.example.ammarsiddhi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme
import com.example.ammarsiddhi.ui.theme.GREEN

class Dashboard : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AmmarsiddhiTheme {
                DashboardScreen()
            }
        }

        }
    }


@Composable
fun DashboardScreen() {
    Column(modifier = Modifier.fillMaxSize()
        .padding(10.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,

        ) {
        Text(text="Welcome to Dashboard!", style = TextStyle(
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = GREEN
        ))
    }
}


@Preview(showBackground = true)
@Composable
fun DashboardScreenPreview() {
    AmmarsiddhiTheme {
        DashboardScreen()
    }
}
