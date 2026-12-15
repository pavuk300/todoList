package com.example.prac2_1

import com.example.prac2_1.domain.usecase.GetTodosUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Test


class GetTodosUseCaseTest {
    @Test
    fun getTodosReturnsThreeTasks(): Unit = runTest {
        val fakeTodoRepository = FakeTodoRepository()
        val getTodosUseCase = GetTodosUseCase(fakeTodoRepository)
        val result = getTodosUseCase()
        assert(result.size == 3)
    }
}