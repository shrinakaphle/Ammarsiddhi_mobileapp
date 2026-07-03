package com.example.ammarsiddhi

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import androidx.compose.ui.graphics.Color
import com.example.ammarsiddhi.model.ProductModel
import com.example.ammarsiddhi.ui.theme.GREEN

@Composable
fun ProductCard(

    product: ProductModel,

    onEdit: () -> Unit = {},

    onDelete: () -> Unit = {}

) {

    Card(

        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(16.dp),

        elevation = CardDefaults.cardElevation(6.dp)

    ) {

        Column(
            modifier = Modifier.fillMaxWidth()
        ) {

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                shape = RoundedCornerShape(
                    topStart = 16.dp,
                    topEnd = 16.dp
                ),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFF8F8F8)
                )
            ) {

                AsyncImage(
                    model = product.imageUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    contentScale = ContentScale.Fit
                )

            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(15.dp)
            ) {

                Text(
                    text = product.productName,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Category : ${product.categoryName}"
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Price : Rs. ${product.price}"
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Stock : ${product.stock}"
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = if (product.isActive)
                        "🟢 Active"
                    else
                        "🔴 Inactive"
                )

                Spacer(modifier = Modifier.height(15.dp))

                Row(

                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement = Arrangement.SpaceEvenly

                ) {

                    OutlinedButton(

                        onClick = onEdit,

                        border = BorderStroke(
                            1.dp,
                            GREEN
                        )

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