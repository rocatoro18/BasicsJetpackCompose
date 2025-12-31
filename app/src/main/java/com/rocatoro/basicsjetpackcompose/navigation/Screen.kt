package com.rocatoro.basicsjetpackcompose.navigation

sealed class Screen(val route: String){
    object Home: Screen("home")
    object Counter: Screen("counter")
    object Todo: Screen("todo")
    object Profile: Screen("profile")
}