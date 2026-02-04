package com.example.coffeeapp.presentation.screens.homescreen

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.coffeeapp.domain.model.Product

@Composable
fun ProductsGrid(
    products: List<Product>,
    navController: NavController,
    topContent: @Composable () -> Unit
) {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {

        item {
            topContent()   // passed the working through topContent() and worked like this here
        }

        items(products.chunked(2)) { rowItems ->  // divide the whole items in group of 2

            Row(
                modifier = Modifier.fillMaxWidth()
            ) {

                ProductCard(                          // 1st part
                    product = rowItems[0],
                    modifier = Modifier.weight(1f),
                    navController = navController
                )

                if (rowItems.size == 2) {               // if 2nd part is available , otherwise leave blank space
                    ProductCard(
                        product = rowItems[1],
                        modifier = Modifier.weight(1f),
                        navController
                    )
                } else {
                    Spacer(modifier = Modifier.weight(1f))  // occupies remaining space to push UI elements apart
                }
            }
        }
    }
}