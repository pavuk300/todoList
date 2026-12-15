package com.example.prac2_1.presentation.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.prac2_1.domain.model.TodoItem


@Composable
fun TodoCard(
    todo : TodoItem,
    onNavigate : () -> Unit,
    onToggle : (Boolean) -> Unit
) {
    Card(onClick = onNavigate,
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)) {
        Row(modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = todo.isCompleted,
                onCheckedChange = onToggle,
                modifier = Modifier.testTag("todo_checkbox_${todo.id}")
            )
            Column {
                Text(todo.title)
                Text(todo.description)
            }
        }
    }
}
