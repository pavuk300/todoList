package com.example.prac2_1.domain.repository

import com.example.prac2_1.domain.model.TodoItem

interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun toggleTodo(id: Int)
}
