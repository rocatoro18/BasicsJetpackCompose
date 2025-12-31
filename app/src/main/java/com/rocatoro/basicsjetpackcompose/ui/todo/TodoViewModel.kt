package com.rocatoro.basicsjetpackcompose.ui.todo

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class TodoViewModel: ViewModel() {
    var tasks by mutableStateOf(listOf<String>())
        private set

    fun addTask(task: String) {
        if(task.isNotBlank()){
            tasks = tasks + task
        }
    }

}