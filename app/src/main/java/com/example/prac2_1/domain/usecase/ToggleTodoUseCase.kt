package com.example.prac2_1.domain.usecase

import com.example.prac2_1.domain.repository.TodoRepository

class ToggleTodoUseCase (private val repository: TodoRepository) {
    suspend operator fun invoke(id: Int) = repository.toggleTodo(id)
}
