package com.pdm0126.a00404425rankeuca20.data.api.dtos

import com.pdm0126.a00404425rankeuca20.data.database.entities.OptionEntity
import com.pdm0126.a00404425rankeuca20.data.database.entities.QuestionEntity
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class QuestionDto(
    val id: Int,
    @SerialName("text") val title: String,
    val options: List<OptionDto> = emptyList()
)

@Serializable
data class OptionDto(
    val id: Int,
    val value: String,
    val votes: Int = 0
)

@Serializable
data class VotoMasivoRequest(
    val votes: List<VotoItemDto>
)

@Serializable
data class VotoItemDto(
    val questionId: Int,
    val optionId: Int
)



fun QuestionDto.toEntity(): QuestionEntity {
    return QuestionEntity(
        id = this.id,
        title = this.title
    )
}


fun OptionDto.toEntity(questionId: Int): OptionEntity {
    return OptionEntity(
        id = this.id,
        name = this.value,
        imageUrl = "",
        questionId = questionId
    )
}