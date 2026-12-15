package com.example.prac2_1.domain.usecase

import com.example.prac2_1.domain.model.TodoItem
import com.example.prac2_1.domain.repository.TodoRepository

class GetTodosUseCase (private val repository: TodoRepository) {
    suspend operator fun invoke(): List<TodoItem> = repository.getTodos()
}
