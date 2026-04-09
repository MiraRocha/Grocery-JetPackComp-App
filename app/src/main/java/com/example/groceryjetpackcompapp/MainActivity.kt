package com.example.groceryjetpackcompapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.groceryjetpackcompapp.ui.theme.GroceryJetPackCompAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        setContent {
            GroceryJetPackCompAppTheme {

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    LazyColumnWithStickyHeader(
                        modifier = Modifier
                            .padding(innerPadding)
                            .statusBarsPadding()
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun LazyColumnWithStickyHeader(modifier: Modifier = Modifier) {

    val groupedItems = mapOf(
        "Fruits" to listOf(
            Item("Apple", "A sweet red fruit", R.drawable.apple),
            Item("Banana", "A yellow fruit", R.drawable.bananas),
            Item("Cherry", "A Small red fruit", R.drawable.cherry),
            Item("Mango", "A delicious fruit", R.drawable.mango),
            Item("WaterMelon", "A juicy fruit", R.drawable.watermelon),
            Item("Grapes", "Tasty fruits", R.drawable.grapes)
        ),

        "Vegetables" to listOf(
            Item("Carrot", "A long orange vegetable", R.drawable.carrot),
            Item("Lettuce", "A leafy green vegetable", R.drawable.lettuce),
            Item("Broccoli", "A green vegetable", R.drawable.brocoli),
            Item("Onion", "Amazing vegetable", R.drawable.onion),
            Item("Potato", "A fast growing vegetable", R.drawable.potato),
            Item("Tomato", "A red vegetable", R.drawable.tomato),
            Item("Pea", "A green vegetable", R.drawable.pea)
        )
    )

    LazyColumn(modifier = modifier) {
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
        fontSize = 32.sp,
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Magenta)
            .padding(8.dp)
    )
}

@Composable
fun MyCustomItem(item: Item) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Image(
                painter = painterResource(id = item.image),
                contentDescription = "Item Image",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = item.title, fontSize = 24.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = item.description, fontSize = 18.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GroceryJetPackCompAppTheme {
        LazyColumnWithStickyHeader()
    }
}
