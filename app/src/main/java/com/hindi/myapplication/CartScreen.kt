package com.hindi.myapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.hindi.myapplication.Item.ItemCart
import com.hindi.myapplication.ui.theme.GreenMain

data class CartProduct(
    val name: String,
    val details: String,
    val price: String,
    val image: Int
)

val cartList = listOf(
    CartProduct("Michelin Corn", "2x items  |  5Kg", "29.5 SR", R.drawable.salmon),
    CartProduct("Michelin Corn", "2x items  |  5Kg", "29.5 SR", R.drawable.broccoli),
    CartProduct("Michelin Corn", "2x items  |  14Kg", "29.5 SR", R.drawable.corn),
    CartProduct("Michelin Corn", "2x items  |  5Kg", "29.5 SR", R.drawable.salmon),
    CartProduct("Michelin Corn", "2x items  |  5Kg", "29.5 SR", R.drawable.broccoli),
    CartProduct("Michelin Corn", "2x items  |  14Kg", "29.5 SR", R.drawable.corn)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Cart") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigate("welcome") }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "back")
                    }
                },
                actions = { Text(text = "5 items", modifier = Modifier.padding(end = 16.dp)) },
                colors = TopAppBarDefaults.smallTopAppBarColors(
                    containerColor = GreenMain,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .background(GreenMain),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Check Out  (25 SR)", color = Color.White, fontSize = 20.sp)            }
        },
        content = { padding ->
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
            ) {
                items(cartList) { product ->
                    ItemCart(product)
                }
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun CartScreenPreview() {
    CartScreen(rememberNavController())
}
