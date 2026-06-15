package com.pdm0126.a00404425rankeuca20.data.repository

import androidx.compose.ui.graphics.ImageBitmap
import com.pdm0126.a00404425rankeuca20.data.database.entities.OptionEntity
import com.pdm0126.a00404425rankeuca20.data.model.Option
import kotlinx.coroutines.flow.Flow

fun OptionEntity.toModel(): Option {
    return Option(
        id = id,
        name = name,
        imageUrl = imageUrl
    )
}

fun Option.toEntity(): OptionEntity {
    return OptionEntity(
        id = id,
        name = name,
        imageUrl = imageUrl
    )
}

interface OptionRepository {
    fun getOptions(): Flow<List<Option>>
    suspend fun addOption(option: Option)
    suspend fun deleteOption(option: Option)
}