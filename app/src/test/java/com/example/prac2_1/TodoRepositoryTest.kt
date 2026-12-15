package com.example.prac2_1

import com.example.prac2_1.data.repository.TodoRepositoryImpl
import kotlinx.coroutines.test.runTest
import org.junit.Test

class TodoRepositoryTest {

    @Test
    fun toggleTodoChangesStatus() = runTest {
        val fakeTodoRepository = FakeTodoDataSource()
        val repository = TodoRepositoryImpl(fakeTodoRepository)

        val before = requireNotNull(
            repository.getTodos().find { it.id == 1 }
        )

        assert(repository.getTodos().find { it.id == 1 }?.isCompleted == false)

        repository.toggleTodo(1)

        assert(repository.getTodos().find { it.id == 1 }?.isCompleted == true)
    }
}