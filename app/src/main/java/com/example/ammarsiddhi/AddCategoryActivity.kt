package com.example.ammarsiddhi

import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ammarsiddhi.Viewmodel.CategoryViewModel
import com.example.ammarsiddhi.model.CategoryModel
import com.example.ammarsiddhi.repo.CategoryRepoImpl
import com.example.ammarsiddhi.repo.ImageRepoImpl
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme
import com.example.ammarsiddhi.ui.theme.GREEN
import com.example.ammarsiddhi.utils.ImageUtils


class AddCategoryActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AmmarsiddhiTheme {
                AddCategoryScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCategoryScreen(){
    val context = LocalContext.current
    val categoryViewModel = remember {
        CategoryViewModel(CategoryRepoImpl())
    }
    val imageRepo = remember {
        ImageRepoImpl()
    }
    val activity = context as? ComponentActivity
    var imageUri by remember {
        mutableStateOf<Uri?>(null)
    }

    val imageUtils = remember(activity) {
        activity?.let {
            ImageUtils(it, it).apply {
                registerLaunchers { uri ->
                     imageUri = uri
                }
            }
        }
    }
    LaunchedEffect(Unit) {
        android.util.Log.d("TEST", "Activity = $activity")
        android.util.Log.d("TEST", "ImageUtils = $imageUtils")
    }

    var categoryName by remember {
        mutableStateOf("")
    }

    var description by remember {
        mutableStateOf("")
    }



    var isActive by remember {
        mutableStateOf(true)
    }


    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Add Category",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {
                        activity?.finish()
                    }) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(180.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .border(
                        1.dp,
                        Color.Gray,
                        RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (imageUri == null) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Default.Image,
                            contentDescription = null,
                            modifier = Modifier.size(70.dp),
                            tint = Color.Gray
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text("No Image Selected")
                    }
                } else {
                    AsyncImage(
                        model = imageUri,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            OutlinedButton(
                onClick = {


                    imageUtils?.launchImagePicker()
                }
            ) {
                Text("Select Image")
            }

            Spacer(modifier = Modifier.height(25.dp))

            OutlinedTextField(
                value = categoryName,
                onValueChange = {
                    categoryName = it
                },
                label = {
                    Text("Category Name")
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(15.dp))

            OutlinedTextField(
                value = description,
                onValueChange = {
                    description = it
                },
                label = {
                    Text("Description")
                },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Spacer(modifier = Modifier.height(15.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Checkbox(
                    checked = isActive,
                    onCheckedChange = {
                        isActive = it
                    }
                )
                Text("Active Category")
            }

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = {
                    

                        if (categoryName.isEmpty() ||
                            description.isEmpty() ||
                            imageUri == null
                        ) {

                            Toast.makeText(
                                context,
                                "Please fill all fields",
                                Toast.LENGTH_SHORT
                            ).show()

                            return@Button
                        }

                        imageRepo.uploadImage(
                            context,
                            imageUri!!
                        ) { imageUrl ->

                            if (imageUrl != null) {

                                val category = CategoryModel(
                                    categoryName = categoryName,
                                    description = description,
                                    imageUrl = imageUrl,
                                    isActive = isActive
                                )

                                categoryViewModel.addCategory(category) { success, message ->

                                    Toast.makeText(
                                        context,
                                        message,
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    if (success) {
                                        activity?.finish()
                                    }

                                }

                            } else {

                                Toast.makeText(
                                    context,
                                    "Image Upload Failed",
                                    Toast.LENGTH_SHORT
                                ).show()

                            }

                        }

                    },
                
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = GREEN
                )
            ) {
                Text(
                    "Add Category",
                    fontSize = 18.sp
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AmmarsiddhiTheme {
        AddCategoryScreen()
    }
}
