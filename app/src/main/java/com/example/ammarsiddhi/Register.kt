package com.example.ammarsiddhi

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
import com.example.ammarsiddhi.model.UserModel
import com.example.ammarsiddhi.repo.UserRepoImpl
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme
import com.example.ammarsiddhi.ui.theme.GREEN

class Register : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RegisterScreen()
        }
    }
}

@Composable
fun RegisterScreen() {
    var fullName by remember { mutableStateOf(value = "") }
    var email by remember { mutableStateOf(value = "") }
    var phonenumber by remember { mutableStateOf(value = "") }
    var password by remember { mutableStateOf(value = "") }
    var ConfirmPassword by remember { mutableStateOf(value = "") }
    var visibility by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val activity = context.findActivity()
    val userViewModel=remember { UserViewModel(UserRepoImpl()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(top = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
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
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Create Account",
                style = TextStyle(
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    color = GREEN
                )
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 25.dp),
        ) {
            Text(
                "Register to get started", style = TextStyle(
                    fontSize = 18.sp,
                    color = Color.Gray
                )
            )
        }

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = fullName,
            onValueChange = { fullName = it },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 25.dp),
            placeholder = { Text(text = "Full Name") },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color.LightGray,
                focusedBorderColor = GREEN,
                unfocusedContainerColor = Color.White,
                focusedContainerColor = Color.White
            )
        )
        Spacer(modifier = Modifier.height(15.dp))
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 25.dp),
            placeholder = { Text(text = " Email") },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color.LightGray,
                focusedBorderColor = GREEN,
                unfocusedContainerColor = Color.White,
                focusedContainerColor = Color.White
            )
        )
        Spacer(modifier = Modifier.height(15.dp))
        OutlinedTextField(
            value = phonenumber,
            onValueChange = { phonenumber = it },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 25.dp),
            placeholder = { Text(text = "Phone Number") },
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
                            painterResource(R.drawable.baseline_visibility_24)
                        else
                            painterResource(R.drawable.baseline_visibility_off_24),
                        contentDescription = null,
                        tint = Color.LightGray
                    )
                }
            },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 25.dp),
            placeholder = { Text(text = " Password") },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color.LightGray,
                focusedBorderColor = GREEN,
                unfocusedContainerColor = Color.White,
                focusedContainerColor = Color.White
            )
        )
        Spacer(modifier = Modifier.height(15.dp))
        OutlinedTextField(
            value = ConfirmPassword,
            onValueChange = { ConfirmPassword = it },
            visualTransformation = if (visibility) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { visibility = !visibility }) {
                    Icon(
                        painter = if (visibility)
                            painterResource(R.drawable.baseline_visibility_24)
                        else
                            painterResource(R.drawable.baseline_visibility_off_24),
                        contentDescription = null,
                        tint = Color.LightGray
                    )
                }
            },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 25.dp),
            placeholder = { Text(text = "Confirm Password") },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color.LightGray,
                focusedBorderColor = GREEN,
                unfocusedContainerColor = Color.White,
                focusedContainerColor = Color.White
            )
        )
        var checked by remember { mutableStateOf(false) }

        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 25.dp),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = checked,
                onCheckedChange = { checked = it }
            )

            Text(
                text = "I agree to the"
            )
            Text(
                text = "Terms and Conditions",
                color = GREEN
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        ElevatedButton(
            onClick = {

                if (fullName.isEmpty() ||
                    email.isEmpty() ||
                    phonenumber.isEmpty() ||
                    password.isEmpty() ||
                    ConfirmPassword.isEmpty()
                ) {
                    Toast.makeText(
                        context,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@ElevatedButton
                }

                if (!checked) {
                    Toast.makeText(
                        context,
                        "Please accept Terms & Conditions",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@ElevatedButton
                }

                userViewModel.confirmPassword(
                    password,
                    ConfirmPassword
                ) { success, message ->

                    if (success) {

                        userViewModel.register(
                            email,
                            password
                        ) { registerSuccess, registerMessage, uid ->

                            if (registerSuccess) {

                                val user = UserModel(
                                    id = uid,
                                    fullName = fullName,
                                    email = email,
                                    phoneNumber = phonenumber,
                                    role = "user"
                                )

                                userViewModel.addUser(
                                    uid,
                                    user
                                ) { addSuccess, addMessage ->

                                    Toast.makeText(
                                        context,
                                        addMessage,
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    if (addSuccess) {
                                        context.startActivity(
                                            Intent(context, Login::class.java)
                                        )

                                        activity?.finish()
                                    }
                                }

                            } else {
                                Toast.makeText(
                                    context,
                                    registerMessage,
                                    Toast.LENGTH_SHORT
                                ).show()
                            }

                        }

                    } else {

                        Toast.makeText(
                            context,
                            message,
                            Toast.LENGTH_SHORT
                        ).show()

                    }

                }


            },
            modifier = Modifier.fillMaxWidth().padding(horizontal = 25.dp)
                .height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                containerColor = GREEN,

                )

        ) {

            Text("Register")
        }
        Spacer(modifier = Modifier.height(15.dp))
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 25.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Already have an account?", style = TextStyle(
                fontSize = 15.sp,
                color = Color.Black,
            ))
            Spacer(modifier = Modifier.width(5.dp))
            Text(text="Login",modifier=Modifier.clickable{
                activity?.finish()
            },
                style = TextStyle(color = GREEN, fontWeight = FontWeight.Bold))
        }
    }
}

fun Context.findActivity(): Activity? {
    var currentContext = this
    while (currentContext is ContextWrapper) {
        if (currentContext is Activity) return currentContext
        currentContext = currentContext.baseContext
    }
    return null
}

@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview() {
    AmmarsiddhiTheme {
        RegisterScreen()
    }
}
