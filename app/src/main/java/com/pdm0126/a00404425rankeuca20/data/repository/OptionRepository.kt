package com.pdm0126.a00404425rankeuca20.data.repository

import androidx.compose.ui.graphics.ImageBitmap
import com.pdm0126.a00404425rankeuca20.data.database.entities.OptionEntity
import com.pdm0126.a00404425rankeuca20.data.model.Option
import kotlinx.coroutines.flow.Flow

interface OptionRepository {
    fun getOptions(questionId: Int): Flow<List<Option>>
    suspend fun addOption(name: String, imageUrl: String, questionId: Int)
    suspend fun deleteOption(option: Option)
}