package com.example.coffeeapp.presentation.ui_component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.coffeeapp.R
import com.example.coffeeapp.presentation.navigation.Routes
import com.example.coffeeapp.presentation.ui_theme.LightBrown

@Composable
fun MyBottomNavBar(navController: NavController, routes: String) {

    // Bottom Nav Items

    val navItems = listOf(
        NavItem("Home", R.drawable.regular_outline_home, Routes.HomeScreen),
        NavItem("Cart", R.drawable.regular_outline_bag, Routes.CartScreen),
        NavItem("Favourites", R.drawable.regular_outline_heart, Routes.FavouritesScreen),
        NavItem("Profile", R.drawable.outline_account_circle_24, Routes.ProfileScreen)
    )

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = Modifier.height(100.dp)
    ) {

        navItems.forEachIndexed { index, item ->   // hve access to both index and element
            NavigationBarItem(
                icon = {
                    Icon(
                        painter = painterResource(item.icon),
                        contentDescription = item.title
                    )
                },
                label = { Text(item.title) },   // label is for name below icon
                modifier = Modifier.size(30.dp),

                // Handling Bottom Bar Navigation
                onClick = {
                    navController.navigate(item.routes){
                        // ensure that single screen is not added multiple times
                        popUpTo(navController.graph.startDestinationId) {    // pop up previous all redundant screen but only till startDestination screen
                            saveState = true                     //  just save previous state i.e if scrolled or state changed then it should be saved and will be brought to same state when going back to that screen
                        }
                        launchSingleTop = true    // if the same screen is at top of stack then use it rather creating multiple entries (clicking home screen 10 times will not make 10 entries , just 1)
                        restoreState = true       // if any previous screen state was saved , the opening that screen again , it will restore the state
                    }
                },

                selected = item.title == routes,
                alwaysShowLabel = false,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = LightBrown,
                    selectedTextColor = LightBrown,
                    unselectedIconColor = Color.DarkGray,
                    unselectedTextColor = Color.DarkGray,
                    indicatorColor = LightBrown.copy(alpha = 0.02f)
                )
            )
        }
    }
}

data class NavItem(
    val title: String,
    val icon: Int,
    val routes: Routes
)