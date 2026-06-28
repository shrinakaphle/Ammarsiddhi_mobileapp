package com.example.ammarsiddhi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme
import com.example.ammarsiddhi.ui.theme.GREEN
import kotlinx.coroutines.delay
import androidx.compose.ui.platform.LocalContext
import android.content.Intent

class Splashscreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AmmarsiddhiTheme {
                SplashScreen()
            }

        }
    }
}

@Composable
fun SplashScreen() {
   val context= LocalContext.current
////   val activity =context.findActivity()
    LaunchedEffect(key1 = Unit) {
        delay(3000)

        context.startActivity(
            Intent(context, Login::class.java)
        )

        (context as ComponentActivity).finish()

    }
    Column(modifier=Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally)
    {
        Image(
            painter = painterResource(R.drawable.feedlogo),
            contentDescription =null,
            modifier= Modifier.height(200.dp).width(200.dp))
        CircularProgressIndicator()

        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "AMMARSIDDHI",
            style = TextStyle(
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = GREEN
            )
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = "Krishi Udhyog",
            style = TextStyle(
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = GREEN
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

    }
}


@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    AmmarsiddhiTheme {
        SplashScreen()
    }
}
