package com.example.ammarsiddhi

import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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

class EditCategoryActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val categoryId = intent.getStringExtra("categoryId") ?: ""
        setContent {
            AmmarsiddhiTheme {
                EditCategoryScreen(categoryId)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditCategoryScreen(categoryId: String) {
    val context = LocalContext.current
    val categoryViewModel = remember {
        CategoryViewModel(CategoryRepoImpl())
    }
    val imageRepo = remember {
        ImageRepoImpl()
    }
    val activity = context as? ComponentActivity
    
    val category by categoryViewModel.category.observeAsState()
    
    var imageUri by remember {
        mutableStateOf<Uri?>(null)
    }
    
    var existingImageUrl by remember {
        mutableStateOf("")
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

    var categoryName by remember {
        mutableStateOf("")
    }

    var description by remember {
        mutableStateOf("")
    }

    var isActive by remember {
        mutableStateOf(true)
    }
    var imageUrl by remember {
        mutableStateOf("")
    }



    LaunchedEffect(categoryId) {
        if (categoryId.isNotEmpty()) {
            categoryViewModel.getCategoryById(categoryId)
        }
    }
    
    LaunchedEffect(category) {
        category?.let {
            categoryName = it.categoryName
            description = it.description
            existingImageUrl = it.imageUrl
            isActive = it.isActive
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Edit Category",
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
                if (imageUri == null && existingImageUrl.isEmpty()) {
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
                        model = imageUri ?: existingImageUrl,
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
                Text("Change Image")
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
                    if (categoryName.isEmpty() || description.isEmpty()) {
                        Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    if (imageUri != null) {
                        imageRepo.uploadImage(context, imageUri!!) { imageUrl ->
                            if (imageUrl != null) {
                                val updatedCategory = CategoryModel(
                                    categoryId = categoryId,
                                    categoryName = categoryName,
                                    description = description,
                                    imageUrl = imageUrl,
                                    isActive = isActive
                                )
                                categoryViewModel.updateCategory(updatedCategory) { success, message ->
                                    Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                                    if (success) activity?.finish()
                                }
                            } else {
                                Toast.makeText(context, "Image Upload Failed", Toast.LENGTH_SHORT).show()
                            }
                        }
                    } else {
                        val updatedCategory = CategoryModel(
                            categoryId = categoryId,
                            categoryName = categoryName,
                            description = description,
                            imageUrl = existingImageUrl,
                            isActive = isActive
                        )
                        categoryViewModel.updateCategory(updatedCategory) { success, message ->
                            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                            if (success) activity?.finish()
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = GREEN)
            ) {
                Text("Update Category", fontSize = 18.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview3() {
    AmmarsiddhiTheme {
        EditCategoryScreen("")
    }
}
