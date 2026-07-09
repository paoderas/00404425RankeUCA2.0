package com.pdm0126.a00404425rankeuca20.data.repository

import com.pdm0126.a00404425rankeuca20.data.api.KtorClient
import com.pdm0126.a00404425rankeuca20.data.api.dtos.QuestionDto
import com.pdm0126.a00404425rankeuca20.data.api.dtos.VotoMasivoRequest
import com.pdm0126.a00404425rankeuca20.data.api.dtos.VotoItemDto
import com.pdm0126.a00404425rankeuca20.data.api.dtos.toEntity
import com.pdm0126.a00404425rankeuca20.data.database.dao.OptionDao
import com.pdm0126.a00404425rankeuca20.data.database.dao.QuestionDao
import com.pdm0126.a00404425rankeuca20.data.database.entities.toModel
import com.pdm0126.a00404425rankeuca20.data.model.Option
import com.pdm0126.a00404425rankeuca20.data.model.Question
import com.pdm0126.a00404425rankeuca20.data.model.toEntity
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class QuestionOfflineFirstRepositoryImpl(
    private val questionDao: QuestionDao,
    private val optionDao: OptionDao
) : QuestionOfflineFirstRepository {


    override fun getQuestions(): Flow<List<Question>> {
        return questionDao.getQuestionsWithOptions().map { list ->
            list.map { it.toModel() }
        }
    }

    override fun getOptions(questionId: Int): Flow<List<Option>> {
        return optionDao.getOptionsForQuestion(questionId).map { entities ->
            entities.map { it.toModel() }
        }
    }


    override suspend fun refreshCuestionario() {

        val response: List<QuestionDto> = KtorClient.client.get("parcialtres/questions").body()


        val questionEntities = response.map { it.toEntity() }
        val optionEntities = response.flatMap { questionDto ->
            questionDto.options.map { it.toEntity(questionId = questionDto.id) }
        }


        questionDao.upsertAllQuestions(questionEntities)
        optionDao.upsertAllOptions(optionEntities)
    }


    override suspend fun addQuestion(title: String) {

        KtorClient.client.post("questions") {
            setBody(mapOf("text" to title))
        }
        refreshCuestionario()
    }

    override suspend fun deleteQuestion(question: Question) {
        KtorClient.client.delete("questions/${question.id}")
        questionDao.deleteQuestion(question.toEntity())
        refreshCuestionario()
    }

    override suspend fun addOption(name: String, imageUrl: String, questionId: Int) {
        KtorClient.client.post("options") {
            setBody(mapOf(
                "value" to name,
                "questionId" to questionId
            ))
        }
        refreshCuestionario()
    }

    override suspend fun deleteOption(option: Option) {
        KtorClient.client.delete("options/${option.id}")
        optionDao.deleteOption(option.toEntity())
        refreshCuestionario()
    }


    override suspend fun enviarVotoMasivo(votos: List<VotoItemDto>) {
        KtorClient.client.post("parcialtres/votes") {
            setBody(VotoMasivoRequest(votes = votos))
        }
        refreshCuestionario()
    }
}