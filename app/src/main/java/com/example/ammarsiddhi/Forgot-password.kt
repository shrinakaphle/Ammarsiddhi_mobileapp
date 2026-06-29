package com.example.ammarsiddhi

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ammarsiddhi.Viewmodel.UserViewModel
import com.example.ammarsiddhi.repo.UserRepoImpl
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme
import com.example.ammarsiddhi.ui.theme.GREEN

class ForgotPasswordActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AmmarsiddhiTheme {
                ForgotPasswordScreen()
            }
        }
    }

    @Composable
    fun ForgotPasswordScreen() {
        var email by remember { mutableStateOf(value = "") }
        val context = LocalContext.current
        val activity = context as? Activity
        val userViewModel = remember { UserViewModel(UserRepoImpl()) }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(top = 20.dp), // Short distance from top
            horizontalAlignment = Alignment.CenterHorizontally // Centers top section
        ) {
            Image(
                painter = painterResource(R.drawable.feedlogo),
                contentDescription = "Logo",
                modifier = Modifier.size(80.dp),
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "AMMARSIDDHI",
                style = TextStyle(
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = GREEN
                )
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "Krishi Udhyog",
                style = TextStyle(
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = GREEN
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 25.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = "Forgot Password?",
                    style = TextStyle(
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = GREEN
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Don't worry! It happens. Please enter the email address associated with your account.",
                    style = TextStyle(
                        fontSize = 16.sp,
                        color = Color.Gray
                    )
                )
                Spacer(modifier = Modifier.height(30.dp))

                Text(
                    text = "Email Address",
                    style = TextStyle(
                        fontSize = 16.sp,
                        color = Color.Black,
                        fontWeight = FontWeight.Bold
                    )
                )

                Spacer(modifier = Modifier.height(5.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(0.9f), // Shortened width and aligned perfectly with text
                    placeholder = { Text(text = "Enter your Email address") },
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color.LightGray,
                        focusedBorderColor = GREEN,
                        unfocusedContainerColor = Color.White,
                        focusedContainerColor = Color.White
                    )
                )

                Spacer(modifier = Modifier.height(25.dp))

                Image(
                    painter = painterResource(R.drawable.forgot),
                    contentDescription = null,
                    modifier = Modifier.size(200.dp)
                        .align(Alignment.CenterHorizontally)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop

                )

                Spacer(modifier = Modifier.height(25.dp))

                ElevatedButton(
                    onClick = {

                        if (email.isEmpty()) {
                            Toast.makeText(
                                context,
                                "Please enter your email",
                                Toast.LENGTH_SHORT
                            ).show()
                            return@ElevatedButton
                        }

                        userViewModel.forgetPassword(email) { success, message ->

                            Toast.makeText(
                                context,
                                message,
                                Toast.LENGTH_LONG
                            ).show()

                            if (success) {
                                context.startActivity(
                                    Intent(context, Login::class.java)
                                )
                                activity?.finish()
                            }

                        }

                    },

                    modifier = Modifier.fillMaxWidth().padding(horizontal = 25.dp)
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GREEN,
                    )
                ) {
                    Text(
                        text = "Send Reset Link", style = TextStyle(
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                        )
                    )

                }
                Spacer(modifier = Modifier.height(25.dp))
                Row(
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 25.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically

                ) {
                    Text(
                        text = "Remember your password?", style = TextStyle(
                            fontSize = 15.sp,
                            color = Color.DarkGray,
                        )
                    )
                    Text(
                        text = "Login", modifier = Modifier.padding(start = 5.dp),
                        fontWeight = FontWeight.Bold,
                        color = GREEN
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ForgotPasswordScreenPreview() {
    AmmarsiddhiTheme {
        ForgotPasswordActivity().ForgotPasswordScreen()

    }
}
