package com.example.prac2_1.data.model

import kotlinx.serialization.Serializable

@Serializable
data class TodoItemDto(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean
)

