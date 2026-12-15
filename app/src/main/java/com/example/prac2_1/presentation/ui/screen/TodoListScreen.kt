package com.example.prac2_1.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.prac2_1.presentation.ui.component.TodoCard
import com.example.prac2_1.presentation.viewmodel.TodoViewModel


@Composable
fun TodoListScreen(
    viewModel: TodoViewModel,
    onNavigate : (Int) -> Unit
) {
    val todos by viewModel.todos.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = Modifier.padding(15.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) { items(todos) { todo ->
        TodoCard(
            todo = todo,
            onNavigate = { onNavigate(todo.id) },
            onToggle = { _ -> viewModel.toggleTodo(todo.id) }
        ) }
    }
}