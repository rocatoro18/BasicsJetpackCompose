package com.rocatoro.basicsjetpackcompose.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.rocatoro.basicsjetpackcompose.ui.counter.CounterScreen
import com.rocatoro.basicsjetpackcompose.ui.home.HomeScreen
import com.rocatoro.basicsjetpackcompose.ui.profile.ProfileScreen
import com.rocatoro.basicsjetpackcompose.ui.todo.TodoScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController)
        }
        composable(Screen.Counter.route) {
            CounterScreen()
        }
        composable(Screen.Todo.route) {
            TodoScreen()
        }
        composable(Screen.Profile.route) {
            ProfileScreen()
        }
    }

}