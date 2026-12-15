package com.example.prac2_1

import com.example.prac2_1.data.local.TodoDataSource
import com.example.prac2_1.data.model.TodoItemDto

class FakeTodoDataSource : TodoDataSource {
    override fun readJson(): List<TodoItemDto> {
        return List<TodoItemDto>(3, {
            TodoItemDto(it, "123", "123123", it % 2 == 0)
        })
    }
}