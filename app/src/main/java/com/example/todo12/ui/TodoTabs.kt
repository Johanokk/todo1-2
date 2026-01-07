package com.example.todo12.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.example.todo12.model.Todo

@Composable
fun TodoTabs(
    modifier: Modifier = Modifier,
    testTodos: List<String>,
    apiTodos: List<Todo>
) {
    val selectedTab = remember { mutableIntStateOf(0) }
    val tabs = listOf("Todo 1", "Todo 2")

    Column(modifier = modifier) {
        TabRow(selectedTabIndex = selectedTab.intValue) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab.intValue == index,
                    onClick = { selectedTab.intValue = index },
                    text = { Text(title) }
                )
            }
        }

        when (selectedTab.intValue) {
            0 -> TodoListStrings(todos = testTodos)
            1 -> TodoListTodos(todos = apiTodos)
        }
    }
}