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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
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
import com.example.ammarsiddhi.Viewmodel.ProductViewModel
import com.example.ammarsiddhi.model.ProductModel
import com.example.ammarsiddhi.repo.CategoryRepoImpl
import com.example.ammarsiddhi.repo.ImageRepoImpl
import com.example.ammarsiddhi.repo.ProductRepoImpl
import com.example.ammarsiddhi.ui.theme.AmmarsiddhiTheme
import com.example.ammarsiddhi.ui.theme.GREEN
import com.example.ammarsiddhi.utils.ImageUtils

class AddProductActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AmmarsiddhiTheme {
                AddProductScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddProductScreen() {

    val context = LocalContext.current
    val activity = context as? ComponentActivity
    val productId = activity?.intent?.getStringExtra("productId")

    var productName by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var stock by remember { mutableStateOf("") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var existingImageUrl by remember {
        mutableStateOf("")
    }
    var isActive by remember { mutableStateOf(true) }

    var expanded by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf("") }
    var selectedCategoryId by remember { mutableStateOf("") }

    val categoryViewModel = remember { CategoryViewModel(CategoryRepoImpl()) }
    val productViewModel = remember { ProductViewModel(ProductRepoImpl()) }
    val categoryList by categoryViewModel.categoryList.observeAsState(emptyList())
    val product by productViewModel.product.observeAsState()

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

        categoryViewModel.getAllCategory()

        productId?.let {
            productViewModel.getProductById(it)
        }

    }
    LaunchedEffect(product) {

        product?.let {

            productName = it.productName

            description = it.description

            price = it.price.toString()

            stock = it.stock.toString()

            selectedCategory = it.categoryName

            selectedCategoryId = it.categoryId

            isActive = it.isActive

            existingImageUrl = it.imageUrl

        }

    }


    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (productId == null)
                            "Add Product"
                        else
                            "Update Product"
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            activity?.finish()
                        }
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Image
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
                when {

                    imageUri != null -> {

                        AsyncImage(
                            model = imageUri,
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )

                    }

                    existingImageUrl.isNotEmpty() -> {

                        AsyncImage(
                            model = existingImageUrl,
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )

                    }

                    else -> {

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

                    }

                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            OutlinedButton(
                onClick = {
                    imageUtils?.launchImagePicker()
                }
            ) {
                Text("Select Product Image")
            }

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = productName,
                onValueChange = { productName = it },
                label = { Text("Product Name") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Description") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = price,
                onValueChange = { price = it },
                label = { Text("Price") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = stock,
                onValueChange = {
                    stock = it
                },
                label = {
                    Text("Stock Quantity")
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(15.dp))

            // Category Dropdown
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = {
                    expanded = !expanded
                }
            ) {
                OutlinedTextField(
                    value = selectedCategory,
                    onValueChange = {},
                    readOnly = true,
                    label = {
                        Text("Select Category")
                    },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = {
                        expanded = false
                    }
                ) {
                    categoryList.forEach { category ->
                        DropdownMenuItem(
                            text = {
                                Text(category.categoryName)
                            },
                            onClick = {
                                selectedCategory = category.categoryName
                                selectedCategoryId = category.categoryId
                                expanded = false
                            }
                        )
                    }
                }
            }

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
                Text("Active Product")
            }

            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = {

                    if (
                        productName.isEmpty() ||
                        description.isEmpty() ||
                        price.isEmpty() ||
                        stock.isEmpty() ||
                        selectedCategory.isEmpty() ||
                        (productId == null && imageUri == null)
                    ) {

                        Toast.makeText(
                            context,
                            "Please fill all fields",
                            Toast.LENGTH_SHORT
                        ).show()

                        return@Button
                    }

                    // ADD PRODUCT
                    if (productId == null) {

                        ImageRepoImpl().uploadImage(
                            context,
                            imageUri!!
                        ) { imageUrl ->

                            if (imageUrl != null) {

                                val model = ProductModel(

                                    productName = productName,

                                    description = description,

                                    price = price.toDoubleOrNull() ?: 0.0,

                                    stock = stock.toIntOrNull() ?: 0,

                                    imageUrl = imageUrl,

                                    categoryId = selectedCategoryId,

                                    categoryName = selectedCategory,

                                    isActive = isActive

                                )
                                Toast.makeText(
                                    context,
                                    "Price String = $price\nModel Price = ${model.price}",
                                    Toast.LENGTH_LONG
                                ).show()

                                productViewModel.addProduct(model) { success, message ->

                                    Toast.makeText(
                                        context,
                                        message,
                                        Toast.LENGTH_SHORT
                                    ).show()

                                    if (success) {

                                        activity?.finish()

                                    }

                                }

                            }

                        }

                    }

                    // UPDATE PRODUCT
                    else {

                        // If user doesn't choose new image
                        if (imageUri == null) {

                            val model = ProductModel(

                                productId = productId,

                                productName = productName,

                                description = description,

                                price = price.toDoubleOrNull() ?: 0.0,

                                stock = stock.toIntOrNull() ?: 0,

                                imageUrl = existingImageUrl,

                                categoryId = selectedCategoryId,

                                categoryName = selectedCategory,

                                isActive = isActive

                            )

                            productViewModel.updateProduct(model) { success, message ->

                                Toast.makeText(
                                    context,
                                    message,
                                    Toast.LENGTH_SHORT
                                ).show()

                                if (success) {

                                    activity?.finish()

                                }

                            }

                        }

                        // User selected new image
                        else {

                            ImageRepoImpl().uploadImage(
                                context,
                                imageUri!!
                            ) { imageUrl ->

                                if (imageUrl != null) {

                                    val model = ProductModel(

                                        productId = productId,

                                        productName = productName,

                                        description = description,

                                        price = price.toDoubleOrNull() ?: 0.0,

                                        stock = stock.toIntOrNull() ?: 0,

                                        imageUrl = imageUrl,

                                        categoryId = selectedCategoryId,

                                        categoryName = selectedCategory,

                                        isActive = isActive

                                    )

                                    productViewModel.updateProduct(model) { success, message ->

                                        Toast.makeText(
                                            context,
                                            message,
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        if (success) {

                                            activity?.finish()

                                        }

                                    }

                                }

                            }

                        }

                    }

                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = GREEN
                )
            ) {
                Text(
                    if (productId == null)
                        "Add Product"
                    else
                        "Update Product",
                    fontSize = 18.sp
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview5() {
    AmmarsiddhiTheme {
        AddProductScreen()
    }
}
