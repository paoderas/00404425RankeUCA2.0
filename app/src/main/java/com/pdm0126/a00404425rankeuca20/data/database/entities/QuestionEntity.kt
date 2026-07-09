package com.pdm0126.a00404425rankeuca20.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.pdm0126.a00404425rankeuca20.data.model.Question

@Entity(tableName = "questions")
data class QuestionEntity(
    @PrimaryKey
    val id: Int,
    val title: String,
)

fun QuestionEntity.toModel(): Question {
    return Question(
        id = id,
        title = title,
        optionCount = 0,
    )
}