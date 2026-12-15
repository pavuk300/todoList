package com.example.prac2_1.data.local

import com.example.prac2_1.data.model.TodoItemDto

interface TodoDataSource {
    fun readJson(): List<TodoItemDto>
}