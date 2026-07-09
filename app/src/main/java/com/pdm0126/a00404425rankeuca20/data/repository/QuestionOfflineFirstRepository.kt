package com.pdm0126.a00404425rankeuca20.data.repository

import com.pdm0126.a00404425rankeuca20.data.api.dtos.VotoItemDto
import com.pdm0126.a00404425rankeuca20.data.model.Option
import com.pdm0126.a00404425rankeuca20.data.model.Question
import kotlinx.coroutines.flow.Flow

interface QuestionOfflineFirstRepository {


    fun getQuestions(): Flow<List<Question>>
    fun getOptions(questionId: Int): Flow<List<Option>>


    suspend fun refreshCuestionario()


    suspend fun addQuestion(title: String)
    suspend fun deleteQuestion(question: Question)

    suspend fun addOption(name: String, imageUrl: String, questionId: Int)
    suspend fun deleteOption(option: Option)


    suspend fun enviarVotoMasivo(votos: List<VotoItemDto>)
}