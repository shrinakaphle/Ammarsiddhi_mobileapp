package com.example.ammarsiddhi

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.remember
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
import com.example.ammarsiddhi.Viewmodel.CartViewModel
import com.example.ammarsiddhi.Viewmodel.CategoryViewModel
import com.example.ammarsiddhi.Viewmodel.ProductViewModel
import com.example.ammarsiddhi.model.CartModel
import com.example.ammarsiddhi.model.CategoryModel
import com.example.ammarsiddhi.model.ProductModel
import com.example.ammarsiddhi.repo.CartRepoImpl
import com.example.ammarsiddhi.repo.CategoryRepoImpl
import com.example.ammarsiddhi.repo.ProductRepoImpl
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme
import com.example.ammarsiddhi.ui.theme.GREEN
import com.google.firebase.auth.FirebaseAuth

class UserHome : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AmmarsiddhiTheme {
                UserHomeScreen()
            }
        }
    }
}

@Composable
fun UserHomeScreen() {
    val categoryViewModel = remember { CategoryViewModel(CategoryRepoImpl()) }
    val productViewModel = remember { ProductViewModel(ProductRepoImpl()) }
    val cartViewModel = remember { CartViewModel(CartRepoImpl()) }

    val productList by productViewModel.productList.observeAsState(emptyList())
    val categoryList by categoryViewModel.categoryList.observeAsState(emptyList())

    LaunchedEffect(Unit) {
        categoryViewModel.getAllCategory()
        productViewModel.getAllProducts()
    }

    Scaffold(
        containerColor = Color(0xFFF6F8F5),
        bottomBar = {
            BottomNavigationBar()
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            item {
                HomeHeader()
            }
            item {
                SearchBar()
            }
            item {
                CategoryTitle()
            }
            item {
                CategoryGrid(categoryList)
            }
            item {
                ProductTitle()
            }
            item {
                ProductList(
                    productList = productList,
                    cartViewModel = cartViewModel
                )
            }
        }
    }
}

@Composable
fun BottomNavigationBar() {

    val context = LocalContext.current

    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 8.dp
    ) {

        NavigationBarItem(
            selected = true,
            onClick = { },
            icon = {
                Icon(Icons.Default.Home, contentDescription = null)
            },
            label = {
                Text("Home")
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = GREEN,
                selectedTextColor = GREEN,
                indicatorColor = GREEN.copy(alpha = 0.1f)
            )
        )

        NavigationBarItem(
            selected = false,
            onClick = {

                context.startActivity(

                    Intent(
                        context,
                        UserProfileActivity::class.java
                    )

                )

            },
            icon = {
                Icon(Icons.Default.Person, contentDescription = null)
            },
            label = {
                Text("Profile")
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = GREEN,
                selectedTextColor = GREEN,
                indicatorColor = GREEN.copy(alpha = 0.1f)
            )
        )

        NavigationBarItem(
            selected = false,
            onClick = {

                context.startActivity(
                    Intent(
                        context,
                        CartActivity::class.java
                    )
                )

            },
            icon = {
                Icon(Icons.Default.ShoppingCart, contentDescription = null)
            },
            label = {
                Text("Cart")
            }
        )

    }

}

@Composable
fun CategoryGrid(
    categoryList: List<CategoryModel>
) {
    val context = LocalContext.current
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier
            .height(380.dp)
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        items(categoryList) { category ->
            CategoryItem(
                category = category,
                onClick = {
                    val intent = Intent(context, CategoryProductActivity::class.java)
                    intent.putExtra("categoryId", category.categoryId)
                    intent.putExtra("categoryName", category.categoryName)
                    context.startActivity(intent)
                }
            )
        }
    }
}

@Composable
fun CategoryItem(category: CategoryModel, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(15.dp),
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AsyncImage(
                model = category.imageUrl,
                contentDescription = null,
                modifier = Modifier
                    .size(50.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = category.categoryName,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun UserProductCard(
    product: ProductModel,
    cartViewModel: CartViewModel
) {
    val context = LocalContext.current
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp)
        ) {
            AsyncImage(
                model = product.imageUrl,
                contentDescription = product.productName,
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(15.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(15.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = product.productName,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = product.categoryName,
                    color = GREEN,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Rs. ${product.price}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = GREEN
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        val userId = FirebaseAuth.getInstance().currentUser?.uid
                        if (userId == null) {
                            Toast.makeText(context, "Please login first", Toast.LENGTH_SHORT).show()
                            return@Button
                        }

                        val cart = CartModel(
                            userId = userId,
                            productId = product.productId,
                            productName = product.productName,
                            productImage = product.imageUrl,
                            categoryName = product.categoryName,
                            price = product.price,
                            quantity = 1,
                            totalPrice = product.price
                        )

                        cartViewModel.addToCart(cart) { _, message ->
                            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = GREEN),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.ShoppingCart, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Add to Cart")
                }
            }
        }
    }
}

@Composable
fun ProductList(
    productList: List<ProductModel>,
    cartViewModel: CartViewModel
) {
    Column {
        productList.forEach { product ->
            UserProductCard(
                product = product,
                cartViewModel = cartViewModel
            )
        }
    }
}

@Composable
fun HomeHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clip(RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp))
            .background(GREEN)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "👋 Hello!",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Welcome to Ammarsiddhi Feed Store",
                color = Color.White,
                fontSize = 17.sp
            )
        }
    }
}

@Composable
fun SearchBar() {
    OutlinedTextField(
        value = "",
        onValueChange = {},
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
        placeholder = { Text("Search feed...") },
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        shape = RoundedCornerShape(15.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = GREEN,
            unfocusedBorderColor = Color.LightGray,
            unfocusedContainerColor = Color.White,
            focusedContainerColor = Color.White
        )
    )
}

@Composable
fun CategoryTitle() {
    Text(
        text = "Categories",
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(horizontal = 20.dp)
    )
}

@Composable
fun ProductTitle() {
    Text(
        text = "Popular Products",
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun UserHomePreview() {
    AmmarsiddhiTheme {
        UserHomeScreen()
    }
}
