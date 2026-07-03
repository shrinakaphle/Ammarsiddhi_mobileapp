package com.example.ammarsiddhi

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ammarsiddhi.Viewmodel.CategoryViewModel
import com.example.ammarsiddhi.repo.CategoryRepoImpl
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ammarsiddhi.model.CategoryModel
import com.example.ammarsiddhi.ui.theme.GREEN

class CategoryListActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AmmarsiddhiTheme {
                CategoryListScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryListScreen() {
    val context = LocalContext.current
    val viewModel = remember {
        CategoryViewModel(CategoryRepoImpl())
    }

    val categoryList by viewModel.categoryList.observeAsState(emptyList())

    val loading by viewModel.loading.observeAsState(false)

    LaunchedEffect(Unit) {
        viewModel.getAllCategory()
    }

    Scaffold(
        floatingActionButton = {

            FloatingActionButton(

                onClick = {
                    context.startActivity(
                        Intent(
                            context,
                            AddCategoryActivity::class.java
                        )
                    )

                },

                containerColor = GREEN

            ) {

                Icon(
                    Icons.Default.Add,
                    contentDescription = null,
                    tint = Color.White
                )

            }

        },

        topBar = {

            CenterAlignedTopAppBar(

                title = {

                    Text(
                        "Manage Categories",
                        fontWeight = FontWeight.Bold
                    )

                },

                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = GREEN,
                    titleContentColor = Color.White
                )

            )

        }

    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            when {

                loading -> {

                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )

                }

                categoryList.isEmpty() -> {

                    Text(
                        text = "No Categories Found",
                        modifier = Modifier.align(Alignment.Center)
                    )

                }

                else -> {

                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(15.dp),
                        verticalArrangement = Arrangement.spacedBy(15.dp)
                    ) {

                        items(categoryList) { category ->

                            CategoryCard(

                                category = category,

                                onDelete = {

                                    viewModel.deleteCategory(
                                        category.categoryId
                                    ) { success, message ->

                                        Toast.makeText(
                                            context,
                                            message,
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        if (success) {
                                            viewModel.getAllCategory()
                                        }

                                    }

                                },

                                onEdit = {

                                    val intent = Intent(
                                        context,
                                        EditCategoryActivity::class.java
                                    )

                                    intent.putExtra(
                                        "categoryId",
                                        category.categoryId
                                    )

                                    context.startActivity(intent)

                                }
                            )

                        }

                    }

                }

            }

        }

    }

}

@Composable
fun CategoryCard(
    category: CategoryModel,
    onDelete: () -> Unit,
    onEdit: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column {

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp),
                shape = RoundedCornerShape(
                    topStart = 20.dp,
                    topEnd = 20.dp
                ),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFF5F5F5)
                )
            ) {

                AsyncImage(
                    model = category.imageUrl,
                    contentDescription = category.categoryName,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    contentScale = ContentScale.Fit
                )

            }

            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = category.categoryName,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = category.description,
                    fontSize = 15.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(15.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .background(
                                if (category.isActive)
                                    Color(0xFF4CAF50)
                                else
                                    Color.Red,
                                CircleShape
                            )
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = if (category.isActive)
                            "Active"
                        else
                            "Inactive",
                        fontWeight = FontWeight.SemiBold
                    )

                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {

                    OutlinedButton(
                        onClick = onEdit


                    ) {

                        Text("✏ Edit")

                    }

                    Button(
                        onClick = onDelete,


                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Red
                        )
                    ) {

                        Text("🗑 Delete")

                    }

                }

            }

        }

    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    AmmarsiddhiTheme {
        CategoryListScreen()
    }
}
