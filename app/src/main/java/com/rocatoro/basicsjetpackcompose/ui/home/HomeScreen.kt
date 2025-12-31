package com.rocatoro.basicsjetpackcompose.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.rocatoro.basicsjetpackcompose.navigation.Screen

@Composable
fun HomeScreen(navController: NavController){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = {navController.navigate(Screen.Counter.route)}) {
            Text("Contador")
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick = {navController.navigate(Screen.Todo.route)}) {
            Text("To-Do List")
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick = {navController.navigate(Screen.Profile.route)}) {
            Text("Perfil")
        }
    }


}