package com.example.prac2_1.data.local

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json


@Serializable
data class TodoCard(
    val id : Int,
    val title : String,
    val description : String,
    val isComplete : Boolean
)

fun parseJson(json : String) : List<TodoCard> {
    return Json.decodeFromString(json)
}