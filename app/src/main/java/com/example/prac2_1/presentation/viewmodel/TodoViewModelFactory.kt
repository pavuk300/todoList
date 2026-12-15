package com.example.prac2_1.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.prac2_1.domain.usecase.GetTodosUseCase
import com.example.prac2_1.domain.usecase.ToggleTodoUseCase

class TodoViewModelFactory(
    private val getTodosUseCase: GetTodosUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TodoViewModel::class.java))
            return TodoViewModel(
                getTodosUseCase,
                toggleTodoUseCase
            ) as T
        throw IllegalArgumentException("Unknown viewModel class")
    }
}