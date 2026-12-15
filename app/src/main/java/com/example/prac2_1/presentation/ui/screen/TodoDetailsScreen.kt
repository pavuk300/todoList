package com.example.prac2_1.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.prac2_1.presentation.viewmodel.TodoViewModel


@Composable
fun TodoDetailsScreen(
    viewModel: TodoViewModel,
    todoId : Int,
    onBack : () -> Unit
) {
    val todos by viewModel.todos.collectAsStateWithLifecycle()
    val card = todos.find { it.id == todoId }

    if (card == null) {
        Text("Задача пока недоступна")
        Button(onClick = onBack) {
            Text("Назад")
        }
        return
    }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        IconButton(onClick = onBack) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Назад"
            )
        }

        Text(text = card.title)

        Text(text = card.description)

        if(card.isCompleted)
            Text(text = "Выполнено",
                color = Color.Green)
        else
            Text(text = "Не выполнено",
                color = Color.Red)
    }
}