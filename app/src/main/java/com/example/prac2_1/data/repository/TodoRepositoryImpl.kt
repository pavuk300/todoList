package com.example.prac2_1.data.repository

import com.example.prac2_1.data.local.TodoJsonDataSource
import com.example.prac2_1.domain.model.TodoItem
import com.example.prac2_1.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {

    private val todoItems = mutableListOf<TodoItem>()
    private var isLoaded = false

    override suspend fun getTodos(): List<TodoItem> {
        if (!isLoaded) {
            val items = withContext(Dispatchers.IO) {
                dataSource.readJson().map {
                    TodoItem(
                        it.id,
                        it.title,
                        it.description,
                        it.isCompleted
                    )
                }
            }

            todoItems.addAll(items)
            todoItems.sortBy { it.id }
            isLoaded = true
        }

        return todoItems.toList()
    }

    override suspend fun toggleTodo(id: Int) {
        getTodos()

        val index = todoItems.indexOfFirst { it.id == id }

        if (index != -1) {
            val item = todoItems[index]

            todoItems[index] = item.copy(
                isCompleted = !item.isCompleted
            )
        }
    }
}