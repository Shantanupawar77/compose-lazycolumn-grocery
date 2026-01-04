package com.shantanu.groceryapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mastercoding.jetpack.Item
import com.shantanu.groceryapp.ui.theme.JetpackAppTheme


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JetpackAppTheme {
                LazyColumnWithStickyHeader()
            }
        }
    }

    @OptIn(ExperimentalFoundationApi::class)
    @Composable
    fun LazyColumnWithStickyHeader() {

        val groupedItems = mapOf(
            "🍎 Fruits" to listOf(
                Item("Apple", "A sweet red fruit", R.drawable.apple),
                Item("Banana", "A long yellow fruit", R.drawable.bananas),
                Item("Cherry", "A small red fruit", R.drawable.cherry),
                Item("Mango", "A delicious fruit", R.drawable.mango),
                Item("Watermelon", "A big juicy fruit", R.drawable.watermelon),
                Item("Grapes", "Fresh and tasty", R.drawable.grapes)
            ),
            "🥕 Vegetables" to listOf(
                Item("Carrot", "Rich in Vitamin A", R.drawable.carrot),
                Item("Lettuce", "Fresh leafy green", R.drawable.lettuce),
                Item("Broccoli", "Healthy green veggie", R.drawable.brocoli),
                Item("Onion", "Essential kitchen veggie", R.drawable.onion),
                Item("Potato", "All-rounder vegetable", R.drawable.potato),
                Item("Tomato", "Juicy and fresh", R.drawable.tomato),
                Item("Pea", "Sweet green peas", R.drawable.pea)
            )
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF5F5F5)),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            groupedItems.forEach { (header, items) ->

                stickyHeader {
                    MyCustomHeader(title = header)
                }

                items(items) { item ->
                    MyCustomItem(item)
                }
            }
        }
    }

    @Composable
    fun MyCustomHeader(title: String) {
        Text(
            text = title,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1B5E20),
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFC8E6C9))
                .padding(vertical = 12.dp, horizontal = 16.dp)
        )
    }

    @Composable
    fun MyCustomItem(item: Item) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(6.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column {

                Image(
                    painter = painterResource(id = item.image),
                    contentDescription = item.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(160.dp),
                    contentScale = ContentScale.Crop
                )

                Column(modifier = Modifier.padding(16.dp)) {

                    Text(
                        text = item.title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Black
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = item.desc,
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }
            }
        }
    }
}

