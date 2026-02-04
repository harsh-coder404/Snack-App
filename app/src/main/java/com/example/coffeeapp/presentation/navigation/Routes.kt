package com.example.coffeeapp.presentation.navigation

import kotlinx.serialization.Serializable

sealed class Routes {

    @Serializable                       // Just Serializable is used when we just want to navigate from 1 screen to another, without passing any data
    object WelcomeScreen: Routes()

    @Serializable
    object HomeScreen: Routes()

    // if we want to pass any data or want to navigate according to certain condition , use data class (show only that description which is selected)
    @Serializable
    data class DetailScreen(val productId: Int): Routes()

    @Serializable
    object CartScreen: Routes()

    @Serializable
    object FavouritesScreen: Routes()

    @Serializable
    object ProfileScreen: Routes()
}