package com.example.prac2_1

import com.example.prac2_1.domain.model.TodoItem
import com.example.prac2_1.domain.repository.TodoRepository

class FakeTodoRepository : TodoRepository{
    override suspend fun getTodos(): List<TodoItem> {
        return List<TodoItem>(3, {
            TodoItem(it, "123", "123123", it % 2 == 0)
        })
    }

    override suspend fun toggleTodo(id: Int) {
    }

}