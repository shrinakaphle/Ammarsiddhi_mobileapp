package com.example.ammarsiddhi

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ammarsiddhi.Viewmodel.UserViewModel
import com.example.ammarsiddhi.repo.UserRepoImpl
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme
import com.example.ammarsiddhi.ui.theme.Black
import com.example.ammarsiddhi.ui.theme.GREEN
import com.google.firebase.auth.FirebaseAuth
import kotlin.jvm.java
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.getValue

class Login : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginScreen()

        }
    }
}

@Composable
fun LoginScreen() {
    var email by remember { mutableStateOf(value = "") }
    var password by remember { mutableStateOf(value = "") }
    var visibility by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val activity = context as? Activity
    val userViewModel = remember { UserViewModel(UserRepoImpl()) }
    val user by userViewModel.users.observeAsState()
    LaunchedEffect(user) {

        user?.let {
            Toast.makeText(
                context,
                "Role = ${it.role}",
                Toast.LENGTH_LONG
            ).show()
            if (it.role.trim().lowercase() == "admin") {
                context.startActivity(Intent(context, Dashboard::class.java))
            } else {


                context.startActivity(
                    Intent(context, UserHome::class.java)
                )
//                activity?.finish()

            }

        }

    }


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
                modifier = Modifier.size(100.dp),
            )
            Spacer(modifier = Modifier.height(8.dp))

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

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 25.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically // Aligns image with text center
            ) {
                Text(
                    text = "Welcome Back !",
                    style = TextStyle(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Black
                    )
                )
                Spacer(modifier = Modifier.width(5.dp))
                Image(
                    painter = painterResource(R.drawable.wave),
                    contentDescription = null,
                    modifier = Modifier.size(30.dp)
                )
            }
            Spacer(modifier = Modifier.height(5.dp))
            Row(
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 25.dp),
            ) {
                Text("Login to continue")
            }
            Spacer(modifier = Modifier.height(25.dp))
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 25.dp),
                placeholder = { Text(text = "Enter your Email") },
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color.LightGray,
                    focusedBorderColor = GREEN,
                    unfocusedContainerColor = Color.White,
                    focusedContainerColor = Color.White
                )
            )
            Spacer(modifier = Modifier.height(15.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                visualTransformation = if (visibility) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    IconButton(onClick = { visibility = !visibility }) {
                        Icon(
                            painter = if (visibility)
                                painterResource(id = R.drawable.baseline_visibility_24)
                            else
                                painterResource(id = R.drawable.baseline_visibility_off_24),
                            contentDescription = null,
                            tint = Color.LightGray
                        )
                    }
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 25.dp),
                placeholder = { Text(text = "Enter your password") },
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color.LightGray,
                    focusedBorderColor = GREEN,
                    unfocusedContainerColor = Color.White,
                    focusedContainerColor = Color.White
                )
            )
            Spacer(modifier = Modifier.height(15.dp))
            Row(
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 25.dp),
                horizontalArrangement = Arrangement.End
            ) {
                Text(
                    text = "Forgot Password?",
                    modifier = Modifier.clickable {
                        context.startActivity(
                            Intent(context, ForgotPasswordActivity::class.java)
                        )
                    },
                    style = TextStyle(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = GREEN,
                    )
                )
            }
            Spacer(modifier = Modifier.height(15.dp))
            ElevatedButton(
                onClick = {


                    if (email.isEmpty() || password.isEmpty()) {
                        Toast.makeText(
                            context,
                            "Please fill all fields",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@ElevatedButton
                    }
                    userViewModel.login(email, password) { success, message ->

                        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()

                        if (success) {

                            val uid = FirebaseAuth.getInstance().currentUser?.uid ?: ""



                            userViewModel.getUserById(uid)
                        }
                    }

//                    userViewModel.login(
//                        email,
//                        password
//                    ) { success, message ->
//
//                        if (success) {
//
//                            val uid = FirebaseAuth.getInstance().currentUser?.uid ?: ""
//
//                            userViewModel.getUserById(uid)
//
//                        } else {
//
//                            Toast.makeText(
//                                context,
//                                message,
//                                Toast.LENGTH_SHORT
//                            ).show()
//
//                        }
//
//                    }


                },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 25.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                    containerColor = GREEN,

                    )
            ) {
                Text(
                    text = "Login", style = TextStyle(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                    )
                )
            }
            Spacer(modifier = Modifier.height(15.dp))
            Row(
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 25.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                HorizontalDivider(modifier = Modifier.weight(1f), color = Color.LightGray)
                Text(
                    text = "OR L0GIN WITH",
                    modifier = Modifier.padding(horizontal = 16.dp),
                    style = TextStyle(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray,
                    )
                )
                HorizontalDivider(modifier = Modifier.weight(1f), color = Color.LightGray)


            }
            Spacer(modifier = Modifier.height(15.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
            ) {
                Card(
                    onClick = {},

                    modifier = Modifier.size(60.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(2.dp)


                )
                {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(R.drawable.google),
                            contentDescription = null,
                            modifier = Modifier.size(40.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop

                        )

                    }
                }
            }
            Spacer(modifier = Modifier.height(15.dp))
            Row(
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 25.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Don't have an account?", style = TextStyle(
                        fontSize = 15.sp,
                        color = Color.Black,
                    )
                )
                Spacer(modifier = Modifier.width(5.dp))
                Text(
                    text = "Sign Up", modifier = Modifier.clickable {
                        val intent = Intent(context, Register::class.java)
                        context.startActivity(intent)
                    },
                    style = TextStyle(color = GREEN, fontWeight = FontWeight.Bold)
                )
            }
        }
    }



@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    AmmarsiddhiTheme {
        LoginScreen()
    }
}
