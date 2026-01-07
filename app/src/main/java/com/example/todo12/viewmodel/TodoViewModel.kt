package com.example.todo12.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todo12.model.Todo
import com.example.todo12.model.TodosApi
import kotlinx.coroutines.launch

class TodoViewModel : ViewModel() {

    // Todo 1 (hardcoded values from ViewModel)
    val testTodos = mutableListOf<String>().apply {
        add("Test 1")
        add("Test 2")
        add("Test 3")
    }

    // Todo 2 (API todos) - State-list, jotta Compose päivittyy kun async-haku valmistuu
    var todos = mutableStateListOf<Todo>()
        private set

    init {
        // Todo 2: fetch on init (ohjeen mukaan)
        getTodosList()
    }

    private fun getTodosList() {
        viewModelScope.launch {
            var todosApi: TodosApi? = null
            try {
                todosApi = TodosApi.getInstance()
                todos.clear()
                todos.addAll(todosApi.getTodos())
            } catch (e: Exception) {
                Log.d("TODOVIEWMODEL", e.message.toString())
            }
        }
    }
}