package com.example.prac2_1.data.local

import android.content.Context
import com.example.prac2_1.data.model.TodoItemDto
import kotlinx.serialization.json.Json



class TodoJsonDataSource(private val context: Context) : TodoDataSource {

    override fun readJson(): List<TodoItemDto> {
        val json = context.assets
            .open("cards.json")
            .bufferedReader()
            .use { it.readText() }

        return Json.decodeFromString<List<TodoItemDto>>(json)
    }
}